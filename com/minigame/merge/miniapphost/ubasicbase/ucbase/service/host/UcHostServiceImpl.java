package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.host;

import X.InterfaceC487020Iwb;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UcHostServiceImpl extends HostService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UcHostServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService
    public void loginHostApp(final HostService.HostAppLoginListener hostAppLoginListener) {
        Intrinsics.checkNotNullParameter(hostAppLoginListener, "hostAppLoginListener");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestLoginHostClient(getAppContext().getCurrentActivity(), new InterfaceC487020Iwb() { // from class: X.0JJ1
            @Override // X.InterfaceC487020Iwb
            public final void onTriggerHostClientLogin(String str) {
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginUnSupport() {
                hostAppLoginListener.onLoginUnSupport();
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginWhenBackground() {
                hostAppLoginListener.onLoginWhenBackground();
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginFail(String str) {
                HostService.HostAppLoginListener hostAppLoginListener2 = hostAppLoginListener;
                if (str == null) {
                    str = "";
                }
                hostAppLoginListener2.onLoginFail(str);
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                hostAppLoginListener.onLoginSuccess(userInfo);
            }
        }, new HashMap<>(), true, "");
    }
}
