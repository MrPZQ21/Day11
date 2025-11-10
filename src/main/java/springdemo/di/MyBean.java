package springdemo.di;

public class MyBean {
    private OtherBean otherBean;
    public void hello(){
        otherBean.hello();
    }

    public void setOtherBean(OtherBean otherBean) {
        this.otherBean = otherBean;
    }
}
