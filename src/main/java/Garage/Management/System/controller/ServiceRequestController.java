package Garage.Management.System.controller;

import Garage.Management.System.entity.ServiceRequest;
import Garage.Management.System.repository.ServiceRequestRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service-requests")
@CrossOrigin
public class ServiceRequestController {

    private final ServiceRequestRepository serviceRequestRepository;

    public ServiceRequestController(ServiceRequestRepository serviceRequestRepository) {
        this.serviceRequestRepository = serviceRequestRepository;
    }

    @GetMapping
    public List<ServiceRequest> getAllRequests() {
        return serviceRequestRepository.findAll();
    }

    @GetMapping("/{id}")
    public ServiceRequest getRequest(@PathVariable Long id) {
        return serviceRequestRepository.findById(id).orElse(null);
    }

    @PostMapping
    public ServiceRequest createRequest(@RequestBody ServiceRequest request) {
        return serviceRequestRepository.save(request);
    }

    @PutMapping("/{id}/status")
    public ServiceRequest updateStatus(
            @PathVariable Long id,
            @RequestParam ServiceRequest.Status status) {

        ServiceRequest request =
                serviceRequestRepository.findById(id).orElse(null);

        if (request == null) {
            return null;
        }

        request.setStatus(status);

        return serviceRequestRepository.save(request);
    }

    @DeleteMapping("/{id}")
    public String deleteRequest(@PathVariable Long id) {

        if (!serviceRequestRepository.existsById(id)) {
            return "Service request not found";
        }

        serviceRequestRepository.deleteById(id);
        return "Service request deleted successfully";
    }
}