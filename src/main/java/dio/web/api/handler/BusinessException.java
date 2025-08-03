package dio.web.api.handler;

public class BusinessException extends RuntimeException {
    public BusinessException(String mensagem) {
        super(mensagem);
    }
    public BusinessException(String menagem, Object ... params) {
        super(String.format(menagem, params));
    }
}
