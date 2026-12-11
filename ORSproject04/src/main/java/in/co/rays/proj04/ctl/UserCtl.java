package in.co.rays.proj04.ctl;

import in.co.rays.proj04.model.BaseModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/UserCtl")
public class UserCtl extends BaseCtl {

	@Override
	protected BaseModel getModel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected String getView() {
		// TODO Auto-generated method stub
		return ORSView.WELCOME_VIEW;
	}

}
