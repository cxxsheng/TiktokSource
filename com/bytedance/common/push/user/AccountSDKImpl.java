package com.bytedance.common.push.user;

import X.C0HKM;
import X.C0I1Q;
import X.C449240Hcl;
import X.C449250Hcm;
import X.C449260Hcn;
import X.C804050VZg;
import X.InterfaceC449270Hco;
import X.InterfaceC449280Hcp;
import X.InterfaceC453850HkC;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.IAccountService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes3.dex */
public class AccountSDKImpl implements IAccountService {
    @Override // com.bytedance.common.push.interfaze.IAccountService
    public String getSecUid() {
        InterfaceC449270Hco interfaceC449270Hco = (InterfaceC449270Hco) C0HKM.LIZ(InterfaceC449270Hco.class);
        if (interfaceC449270Hco == null) {
            return null;
        }
        return interfaceC449270Hco.getSecUid();
    }

    @Override // com.bytedance.common.push.interfaze.IAccountService
    public List<String> getLoginHistoryUids() throws InterruptedException {
        InterfaceC449270Hco interfaceC449270Hco = (InterfaceC449270Hco) C0HKM.LIZ(InterfaceC449270Hco.class);
        if (interfaceC449270Hco == null) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final ArrayList arrayList = new ArrayList();
        interfaceC449270Hco.LJJJJL(new InterfaceC449280Hcp() { // from class: com.bytedance.common.push.user.AccountSDKImpl.1
            @Override // X.InterfaceC449280Hcp
            public void onError() {
                countDownLatch.countDown();
            }

            @Override // X.InterfaceC449280Hcp
            public void onSucc(List<C449260Hcn> list) {
                if (list != null) {
                    Iterator<C449260Hcn> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().LIZIZ);
                    }
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
            return arrayList;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.us.AccountSDKImpl", "getLoginHistoryUids", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return arrayList;
        }
    }

    @Override // com.bytedance.common.push.interfaze.IAccountService
    public void registerOnAccountSwitchListener(InterfaceC453850HkC<C449250Hcm> interfaceC453850HkC) {
        C0I1Q.LIZIZ(null, interfaceC453850HkC);
    }

    @Override // com.bytedance.common.push.interfaze.IAccountService
    public void registerOnLoginListener(InterfaceC453850HkC<C449240Hcl> interfaceC453850HkC) {
        C0I1Q.LIZIZ(null, interfaceC453850HkC);
    }

    @Override // com.bytedance.common.push.interfaze.IAccountService
    public void registerOnLogoutListener(InterfaceC453850HkC<C804050VZg> interfaceC453850HkC) {
        C0I1Q.LIZIZ(null, interfaceC453850HkC);
    }
}
