package com.ss.android.ugc.aweme.deeplink.ab;

import X.AbstractC1022380cbR;
import X.C112J;
import X.C2269161Dl1;
import X.C2269181Dl3;
import X.C549160LYx;
import X.C810860Vkf;
import X.C856600XcF;
import X.InterfaceC2269191Dl4;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.material.MaterialRetryGuideDialog;
import com.bytedance.android.ug.legacy.material.normal.MaterialNormalizePopup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MaterialAbLynxDialogTask extends AbstractC1022380cbR {
    public final boolean a;
    public String b;
    public JsonObject c;

    public MaterialAbLynxDialogTask() {
        Boolean boolIsNormalizePopup = DeepLinkServiceImpl.LIZ().isNormalizePopup();
        Intrinsics.checkNotNullExpressionValue(boolIsNormalizePopup, "isNormalizePopup(...)");
        this.a = boolIsNormalizePopup.booleanValue();
        this.b = DeepLinkServiceImpl.LIZ().getMaterialAbSchema();
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("MaterialAbLynxDialogTask", "canShowByAppEnvironment is called.");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean boolCanShowMaterialRetryDialogSync = DeepLinkServiceImpl.LIZ().canShowMaterialRetryDialogSync();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowBySync is called, isNormalizePopup = ");
        sb.append(this.a);
        sb.append(", lynxScheme = ");
        sb.append(this.b);
        sb.append(" canShowRetryGuideDialogSync = ");
        sb.append(boolCanShowMaterialRetryDialogSync);
        sb.append('.');
        ALog.i("MaterialAbLynxDialogTask", StringBuilderCache.release(sb));
        if (!this.a && !StringExtKt.isNotNullOrEmpty(this.b) && !boolCanShowMaterialRetryDialogSync.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runAsyncTask is called, isNormalizePopup = ");
        sb.append(this.a);
        sb.append(", lynxScheme = ");
        sb.append(this.b);
        sb.append('.');
        ALog.i("MaterialAbLynxDialogTask", StringBuilderCache.release(sb));
        if (this.a) {
            C549160LYx.LIZ(this, true);
            return;
        }
        String str = this.b;
        if (str != null && str.length() != 0) {
            C549160LYx.LIZ(this, true);
        } else {
            DeepLinkServiceImpl.LIZ().getMaterialRetryGuideDialogAsync(new ALambdaS909S0100000_25(this, 64));
        }
    }

    public final void LJFF(C810860Vkf c810860Vkf, C856600XcF c856600XcF) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMaterialNormalizePopup is called, popupInfo = ");
        sb.append(c810860Vkf);
        ALog.i("MaterialAbLynxDialogTask", StringBuilderCache.release(sb));
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (currentActivity != null) {
            String str = c856600XcF.LIZIZ;
            if (str == null) {
                str = "";
            }
            new MaterialNormalizePopup(str, "lahuo", currentActivity, c810860Vkf, new ALambdaS856S0100000_25(c856600XcF, 141), new ALambdaS856S0100000_25(c856600XcF, 142), new ALambdaS856S0100000_25(c856600XcF, 143));
        }
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Object objCreateFailure;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPopView is called, isNormalizePopup = ");
        sb.append(this.a);
        sb.append(", scheme = ");
        sb.append(this.b);
        sb.append(" retryGuideDialog = ");
        sb.append(this.c);
        ALog.i("MaterialAbLynxDialogTask", StringBuilderCache.release(sb));
        if (context.LIZJ() == null) {
            wrapper.LIZJ();
            return;
        }
        if (this.a) {
            try {
                C810860Vkf c810860Vkf = (C810860Vkf) new Gson().fromJson(DeepLinkServiceImpl.LIZ().getNormalizePopupInfo(), C810860Vkf.class);
                Intrinsics.checkNotNull(c810860Vkf);
                LJFF(c810860Vkf, wrapper);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.mat10", "spop1v", "java/lang/Throwable", ProfileManager.VERSION);
                wrapper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("popupInfoJsonElement error msg = ");
                sb2.append(th.getMessage());
                sb2.append('.');
                ALog.i("MaterialAbLynxDialogTask", StringBuilderCache.release(sb2));
                return;
            }
        }
        try {
            JsonObject jsonObject = this.c;
            if (jsonObject != null && (jsonElement = jsonObject.get("lynxScheme")) != null) {
                objCreateFailure = jsonElement.getAsString();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dee.ab.mat10", "spop1v", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            this.c = null;
            this.b = str;
        }
        if (this.c != null) {
            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            if (fragmentActivityLIZJ != null) {
                try {
                    MaterialRetryGuideDialog materialRetryGuideDialog = new MaterialRetryGuideDialog(fragmentActivityLIZJ, new ALambdaS856S0100000_25(wrapper, 144), new ALambdaS856S0100000_25(wrapper, 145));
                    if (materialRetryGuideDialog.checkData(this.c)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(materialRetryGuideDialog);
                        return;
                    } else {
                        wrapper.LIZJ();
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.ab.mat10", "spop1v", "java/lang/Exception", ProfileManager.VERSION);
                    wrapper.LIZJ();
                    return;
                }
            }
            return;
        }
        if (StringExtKt.isNotNullOrEmpty(this.b)) {
            FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
            if (fragmentActivityLIZJ2 != null) {
                C2269161Dl1 c2269161Dl1LIZ = C2269181Dl3.LIZ(fragmentActivityLIZJ2);
                String lynxScheme = this.b;
                Intrinsics.checkNotNullExpressionValue(lynxScheme, "lynxScheme");
                if (c2269161Dl1LIZ.LIZIZ(lynxScheme, new InterfaceC2269191Dl4() { // from class: X.0f1q
                    @Override // X.InterfaceC2269191Dl4
                    public final void LIZ() {
                        ALog.i("MaterialAbLynxDialogTask", "onDismissed");
                        wrapper.LIZIZ();
                    }
                })) {
                    wrapper.LJ();
                    return;
                } else {
                    wrapper.LIZJ();
                    return;
                }
            }
            return;
        }
        wrapper.LIZIZ();
    }
}
