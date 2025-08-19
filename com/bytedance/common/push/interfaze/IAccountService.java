package com.bytedance.common.push.interfaze;

import X.C449240Hcl;
import X.C449250Hcm;
import X.C804050VZg;
import X.InterfaceC453850HkC;
import com.ss.android.ug.bus.IUgBusService;
import java.util.List;

/* loaded from: classes3.dex */
public interface IAccountService extends IUgBusService {
    List<String> getLoginHistoryUids();

    String getSecUid();

    void registerOnAccountSwitchListener(InterfaceC453850HkC<C449250Hcm> interfaceC453850HkC);

    void registerOnLoginListener(InterfaceC453850HkC<C449240Hcl> interfaceC453850HkC);

    void registerOnLogoutListener(InterfaceC453850HkC<C804050VZg> interfaceC453850HkC);
}
