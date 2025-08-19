package com.bytedance.android.xrtc.init;

import X.C1215380hcj;
import X.C18JA;
import X.C19273810Lt;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.android.xrtc.ws.XRtcWsObserver;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* loaded from: classes33.dex */
public final class XRtcInitializer {
    public static final XRtcInitializer INSTANCE = new XRtcInitializer();
    public static final C19273810Lt mLogInOutListener = new IAccountService.ILoginOrLogoutListener() { // from class: X.10Lt
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "XRtcInitializer";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            IXrtcSdkService iXrtcSdkServiceLJ;
            if ((i != 2 && i != 3) || (iXrtcSdkServiceLJ = XrtcSdkProxy.LJ()) == null) {
                return;
            }
            iXrtcSdkServiceLJ.LJJI();
        }
    };

    @JvmStatic
    public static final void forceInit() {
        XRtcWsObserver.a.LIZIZ("forceInit");
    }

    @JvmStatic
    public static final void initHostImpl() {
        AccountProxyService.get().addLoginOrLogoutListener(mLogInOutListener);
    }

    @JvmStatic
    public static final void initFirst() {
        XRtcWsObserver xRtcWsObserver = XRtcWsObserver.a;
        XRtcWsObserver.b = System.currentTimeMillis();
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRtcWsObserver # initFirst, supportWsRegPre = ");
        sb.append(false);
        xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new XRtcPluginLoadTask());
        taskTransaction.commit();
        XBridge xBridge = XBridge.INSTANCE;
        xBridge.registerIDLMethod(C18JA.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerIDLMethod(C1215380hcj.class, XBridgePlatformType.ALL, "DEFAULT");
    }
}
