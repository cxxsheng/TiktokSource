package com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc;

import X.C464620I3t;
import X.C537910KwU;
import X.InterfaceC536510KuE;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.MiniGameWidgetKevaManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MiniGameAwemeIpcProviderImpl implements MiniGameAwemeIpcProvider {
    public final String LIZ = "MiniGameAwemeIpcProviderImpl";

    public static final class a implements InterfaceC536510KuE {
        public final /* synthetic */ IpcBaseCallback<Bundle> LIZ;

        @Override // X.InterfaceC536510KuE
        public final void onDenied() {
            IpcBaseCallback<Bundle> ipcBaseCallback = this.LIZ;
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", 1);
            bundle.putString("err_msg", "user deny");
            ipcBaseCallback.onResponse(100, null, bundle);
        }

        @Override // X.InterfaceC536510KuE
        public final void onWidgetInstalled() {
            IpcBaseCallback<Bundle> ipcBaseCallback = this.LIZ;
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", 0);
            ipcBaseCallback.onResponse(100, null, bundle);
        }

        public a(IpcBaseCallback<Bundle> ipcBaseCallback) {
            this.LIZ = ipcBaseCallback;
        }

        @Override // X.InterfaceC536510KuE
        public final void onFailed(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            IpcBaseCallback<Bundle> ipcBaseCallback = this.LIZ;
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", 1);
            bundle.putString("err_msg", errMsg);
            ipcBaseCallback.onResponse(100, null, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniGameAwemeIpcProvider
    public void onCouponPageClose(String str) {
        C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, AppWidgetKey.MICRO_GAME_WIDGET_11);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniGameAwemeIpcProvider
    public void checkCanShowDesktopGuide(String sceneName, String enterFrom, IpcBaseCallback<Boolean> callback) {
        String str;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        if (!Intrinsics.areEqual(enterFrom, "api") && !Intrinsics.areEqual(enterFrom, "user_setting")) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            str = "passAll";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(sceneName, enterFrom, "none_guide", str, "0", StringBuilderCache.release(sb), null);
        ALambdaS601S0200000_25 aLambdaS601S0200000_25 = new ALambdaS601S0200000_25(this, (MiniGameAwemeIpcProviderImpl) callback, (IpcBaseCallback<Boolean>) 13);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS601S0200000_25);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniGameAwemeIpcProvider
    public void onGameEnter(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGameEnter: mpId:");
        sb.append(str);
        sb.append(", launchFrom:");
        sb.append(str2);
        sb.append(", bubbleKey:");
        sb.append(str3);
        ALog.d("DesktopIconMiniGame", StringBuilderCache.release(sb));
        boolean z = true;
        if (str2 != null && str2.equals("desktop")) {
            Lazy lazy = MiniGameWidgetKevaManager.LIZ;
            if (str != null && str.length() != 0 && str3 != null && str3.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('_');
                sb2.append(str3);
                ((Keva) MiniGameWidgetKevaManager.LIZIZ.getValue()).storeBoolean(StringBuilderCache.release(sb2), true);
            } else {
                z = false;
            }
            if (DebugUtil.DEBUG) {
                ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("【红点消除");
                sb3.append(z);
                sb3.append((char) 12305);
                globalInstance.showToast(applicationContext, StringBuilderCache.release(sb3));
            }
            C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, AppWidgetKey.MICRO_GAME_WIDGET_11);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniGameAwemeIpcProvider
    public void showDesktopGuide(String mpId, String icon, String mpName, String schema, String sceneName, String enterFrom, IpcBaseCallback<Bundle> callback) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = MiniGameWidgetKevaManager.LIZ;
        C537910KwU c537910KwU = new C537910KwU(0, mpId, mpName, icon, schema, new a(callback));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setToInstallWidgetData: ");
        sb.append(c537910KwU);
        ALog.i("MiniGameWidgetKevaManager", StringBuilderCache.release(sb));
        MiniGameWidgetKevaManager.LIZJ = c537910KwU;
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        if (!Intrinsics.areEqual(enterFrom, "api") && !Intrinsics.areEqual(enterFrom, "user_setting")) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            str = "passAll";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb2.append(strTryGetDeviceId);
        sb2.append('_');
        sb2.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(sceneName, enterFrom, "none_guide", str, "0", StringBuilderCache.release(sb2), null);
        desktopAppManager.getClass();
        DesktopAppManager.LJIIZILJ(false, desktopRequestData);
    }
}
