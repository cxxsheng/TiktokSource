package com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc;

import X.C537940KwX;
import X.InterfaceC537950KwY;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.MiniAppWidgetKevaManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MiniAppAwemeIpcProviderImpl implements MiniAppAwemeIpcProvider {
    public final String LIZ = "MiniAppAwemeIpcProviderImpl";

    public static final class a implements InterfaceC537950KwY {
        public final /* synthetic */ IpcBaseCallback<Bundle> LIZ;

        @Override // X.InterfaceC537950KwY
        public final void onDenied() {
            IpcBaseCallback<Bundle> ipcBaseCallback = this.LIZ;
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", 1);
            bundle.putString("err_msg", "user deny");
            ipcBaseCallback.onResponse(100, null, bundle);
        }

        @Override // X.InterfaceC537950KwY
        public final void onWidgetInstalled() {
            IpcBaseCallback<Bundle> ipcBaseCallback = this.LIZ;
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", 0);
            ipcBaseCallback.onResponse(100, null, bundle);
        }

        public a(IpcBaseCallback<Bundle> ipcBaseCallback) {
            this.LIZ = ipcBaseCallback;
        }

        @Override // X.InterfaceC537950KwY
        public final void onFailed(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            IpcBaseCallback<Bundle> ipcBaseCallback = this.LIZ;
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", 1);
            bundle.putString("err_msg", errMsg);
            ipcBaseCallback.onResponse(100, null, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniAppAwemeIpcProvider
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
        ALambdaS601S0200000_25 aLambdaS601S0200000_25 = new ALambdaS601S0200000_25(this, (MiniAppAwemeIpcProviderImpl) callback, (IpcBaseCallback<Boolean>) 12);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS601S0200000_25);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniAppAwemeIpcProvider
    public void showDesktopGuide(String mpId, String icon, String mpName, String schema, String sceneName, String enterFrom, IpcBaseCallback<Bundle> callback) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = MiniAppWidgetKevaManager.LIZ;
        C537940KwX c537940KwX = new C537940KwX(0, mpId, mpName, icon, schema, new a(callback));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setToInstallWidgetData: ");
        sb.append(c537940KwX);
        ALog.i("MiniAppWidgetKevaManager", StringBuilderCache.release(sb));
        MiniAppWidgetKevaManager.LIZIZ = c537940KwX;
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
