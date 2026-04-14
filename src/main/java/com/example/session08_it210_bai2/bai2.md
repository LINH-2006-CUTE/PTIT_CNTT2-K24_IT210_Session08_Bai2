Phần 1 - Phân tích: Tại sao code đã có kiểm tra bindingResult.hasErrors() và return "employee-form" nhưng hệ thống vẫn quăng lỗi 400 Bad Request và hiển thị trang trắng?
VÌ: 
BindingResult bị đặt sai vị trí , nó phải nằm sai Valid 
-> sửa lại thành :
@Valid @ModelAttribute("employee") EmployeeDto employee,
BindingResult bindingResult,
Model model