package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.shortcut;

import X.C0H6U;
import X.C537940KwX;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService;
import com.bytedance.bdp.serviceapi.hostimpl.shortcut.OnMiniAppWidgetStatusListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.MiniAppWidgetKevaManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniAppAwemeIpcProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BdpShortcutServiceImpl implements BdpShortcutService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService
    public final String getScene() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        return "021020";
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService
    public final int isRomPermissionGranted() {
        return C0H6U.LJ(ApplicationHolder.getApplication().getApplicationContext());
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService
    public final void goAddDesktopPermissionSettingsPage(Activity activity) throws Throwable {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0H6U.LIZJ(activity);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService
    public final boolean isWidgetInstalled(String mpId) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Lazy lazy = MiniAppWidgetKevaManager.LIZ;
        InstallStatusUtil installStatusUtil = InstallStatusUtil.LIZ;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        AppWidgetKey appWidgetKey = AppWidgetKey.MICRO_APP_WIDGET_11;
        installStatusUtil.getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(applicationContext, appWidgetKey);
        if (iArrLJ.length != 0) {
            C537940KwX c537940KwX = (C537940KwX) GsonUtil.fromJson(MiniAppWidgetKevaManager.LIZIZ().getString(mpId, ""), C537940KwX.class);
            if (c537940KwX != null && (numValueOf = Integer.valueOf(c537940KwX.LJFF())) != null && ArraysKt___ArraysKt.contains(iArrLJ, numValueOf.intValue())) {
                return true;
            }
            MiniAppWidgetKevaManager.LIZIZ().erase(mpId);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService
    public final void checkCanShowDesktopGuide(String sceneName, String enterFrom, final Function1<? super Boolean, Unit> cb) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(cb, "cb");
        ((MiniAppAwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MiniAppAwemeIpcProvider.class)).checkCanShowDesktopGuide(sceneName, enterFrom, new IpcBaseCallback<Boolean>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.shortcut.BdpShortcutServiceImpl.checkCanShowDesktopGuide.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                boolean zBooleanValue = false;
                if (DebugUtil.isLocalTest() && !Intrinsics.areEqual(bool, Boolean.TRUE) && str != null) {
                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                    Context applicationContext = ApplicationHolder.getApplication().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("local:check widget失败！msg：");
                    sb.append(str);
                    toastUtils.showToast(applicationContext, StringBuilderCache.release(sb), 0);
                }
                Function1<Boolean, Unit> function1 = cb;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                function1.invoke(Boolean.valueOf(zBooleanValue));
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService
    public final void showDesktopGuide(String mpId, String icon, String mpName, String schema, String sceneName, String enterFrom, final OnMiniAppWidgetStatusListener callback) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((MiniAppAwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MiniAppAwemeIpcProvider.class)).showDesktopGuide(mpId, icon, mpName, schema, sceneName, enterFrom, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.shortcut.BdpShortcutServiceImpl.showDesktopGuide.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Bundle bundle) {
                Integer numValueOf;
                if (bundle != null && (numValueOf = Integer.valueOf(bundle.getInt("err_code"))) != null) {
                    if (numValueOf.intValue() == 0) {
                        callback.onWidgetInstalled();
                        return;
                    }
                    if (numValueOf.intValue() == 1) {
                        callback.onDenied();
                        return;
                    }
                    if (numValueOf.intValue() != 2) {
                        return;
                    }
                    OnMiniAppWidgetStatusListener onMiniAppWidgetStatusListener = callback;
                    String str2 = "";
                    String string = bundle.getString("err_msg", "");
                    if (string != null) {
                        str2 = string;
                    }
                    onMiniAppWidgetStatusListener.onFailed(str2);
                }
            }
        });
    }
}
