package ru.markin.LaboratoryWork_4.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.markin.LaboratoryWork_4.exception.UnsupportedCodException;
import ru.markin.LaboratoryWork_4.exception.ValidationFailedException;
import ru.markin.LaboratoryWork_4.model.Request;

@Slf4j
@Service
public class RequestValidationService implements ValidationService {
    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException, UnsupportedCodException {
        Object object = bindingResult.getTarget();
        if(bindingResult.hasErrors()) {
            log.error(bindingResult.getFieldError().toString());
            throw new ValidationFailedException(bindingResult.getFieldError().toString());
        }else if(((Request) object).getUid().equals("123")){
            log.error("Ошибка несопоставимых данных, значение uid не должно равняться \"123\"");
            throw new UnsupportedCodException("Ошибка несопоставимых данных, значение uid не должно равняться \"123\"");
        }
    }
}
