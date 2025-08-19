package com.bytedance.bdp.app.interactgame.biz.hostmethod;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.auth.InteractAuthSettingDialog;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS38S0102000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpInteractHostMethodServiceImpl implements BdpInteractHostMethodService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService
    public final boolean setSurface(String appId, Surface surface) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            ((InteractViewService) appContextByAppId.getService(InteractViewService.class)).bindSurface(surface);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService
    public final boolean getSetting(String appId, Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            callback.invoke(((PreferenceService) appContextByAppId.getService(PreferenceService.class)).getAuthSetting());
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService
    public final boolean openSetting(String appId, final Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId == null || appContextByAppId.getCurrentActivity() == null) {
            return false;
        }
        final InteractAuthSettingDialog interactAuthSettingDialog = new InteractAuthSettingDialog(appContextByAppId, callback);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(interactAuthSettingDialog, new DialogInterface.OnDismissListener() { // from class: X.0Itc
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                JSONObject authSetting = ((PreferenceService) interactAuthSettingDialog.getAppContext().getService(PreferenceService.class)).getAuthSetting();
                try {
                    Result.m1866constructorimpl(authSetting.put("authStatus", "success"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.biz.hos4.BdpInteractHostMethodServiceImpl$openSetting$1$1$1", "odis", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                callback.invoke(authSetting);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(interactAuthSettingDialog);
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService
    public final boolean startAuthorize(String appId, AppPermissionRequest request, AppAuthorizeCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            ((AuthorizationService) appContextByAppId.getService(AuthorizationService.class)).getAuthorizeManager().requestBdpAppPermission(request, callback);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService
    public final void screenshot(String appId, int i, int i2, final Function1<? super Bitmap, Unit> onSuccess, final Function1<? super Throwable, Unit> onFail) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            InteractViewService interactViewService = (InteractViewService) appContextByAppId.getService(InteractViewService.class);
            String sonicViewIdOrNull = interactViewService.getSonicViewIdOrNull();
            if (sonicViewIdOrNull != null && sonicViewIdOrNull.length() != 0) {
                Chain chainJoin = Chain.Companion.create().join(new ALambdaS948S0100000_11(interactViewService, 23)).join(new ALambdaS38S0102000_11(appContextByAppId, i, i2, 0));
                chainJoin.runOnAsync();
                chainJoin.certain(new Function3<Flow, Bitmap, Throwable, Unit>() { // from class: com.bytedance.bdp.app.interactgame.biz.hostmethod.BdpInteractHostMethodServiceImpl$screenshot$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Bitmap bitmap, Throwable th) {
                        Flow certain = flow;
                        Bitmap bitmap2 = bitmap;
                        Throwable th2 = th;
                        Intrinsics.checkNotNullParameter(certain, "$this$certain");
                        if (th2 != null) {
                            onFail.invoke(th2);
                        } else if (bitmap2 != null) {
                            onSuccess.invoke(bitmap2);
                        } else {
                            onFail.invoke(new Throwable("bitmap is null"));
                        }
                        return Unit.INSTANCE;
                    }
                }).start();
            } else {
                onFail.invoke(new IllegalStateException("sonic id is null"));
            }
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appContext is null, appId: ");
        sb.append(appId);
        onFail.invoke(new Throwable(StringBuilderCache.release(sb)));
    }
}
