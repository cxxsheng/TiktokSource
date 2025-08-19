package com.bytedance.bdp.app.miniapp.se.facialverify;

import X.C0JIY;
import X.C494010JIu;
import X.InterfaceC487050Iwe;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.contextservice.verify.FacialVerifyService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FacialVerifyServiceImpl extends FacialVerifyService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacialVerifyServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.verify.FacialVerifyService
    public void startFacialRecognitionVerify(String ticket, String scene, String certAppId, C0JIY callback) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(certAppId, "certAppId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContext appContext = getAppContext();
        final C494010JIu c494010JIu = new C494010JIu(appContext);
        c494010JIu.LIZIZ = ticket;
        c494010JIu.LIZJ = scene;
        c494010JIu.LIZLLL = certAppId;
        c494010JIu.LJ = callback;
        final Activity currentActivity = appContext.getCurrentActivity();
        if (!((UserInfoManager) appContext.getService(UserInfoManager.class)).getHostClientUserInfo().isLogin) {
            ((UserInfoManager) appContext.getService(UserInfoManager.class)).requestLoginHostClient(new InterfaceC487050Iwe() { // from class: X.0JIt
                @Override // X.InterfaceC487050Iwe
                public final void LIZJ() {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("FacialVerifyProcessor", "onTriggerHostClientLogin");
                    }
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginUnSupport() {
                    BdpLogger.i("FacialVerifyProcessor", "onLoginUnSupport");
                    C0JIY c0jiy = c494010JIu.LJ;
                    if (c0jiy != null) {
                        c0jiy.LIZ(2203, null, "");
                    }
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginWhenBackground() {
                    BdpLogger.i("FacialVerifyProcessor", "onLoginWhenBackground");
                    C0JIY c0jiy = c494010JIu.LJ;
                    if (c0jiy != null) {
                        c0jiy.LIZ(2203, null, "");
                    }
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginFail(String str) {
                    BdpLogger.i("FacialVerifyProcessor", "onLoginFail");
                    C0JIY c0jiy = c494010JIu.LJ;
                    if (c0jiy != null) {
                        c0jiy.LIZ(2203, null, "");
                    }
                }

                @Override // X.InterfaceC487050Iwe
                public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("FacialVerifyProcessor", "FacialVerifyProcessor:onLoginSuccess");
                    }
                    c494010JIu.LIZ(currentActivity);
                }
            }, null, null);
        } else {
            c494010JIu.LIZ(currentActivity);
        }
    }
}
