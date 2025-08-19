package com.ss.android.ugc.aweme.services.video;

import X.C01Z8;
import X.C0R65;
import X.C0RZ0;
import X.C0RZI;
import X.C0TRM;
import X.C1339120kqJ;
import X.C1G59;
import X.C417490GIm;
import X.C430610Gno;
import X.C545300LKb;
import X.C702060RYz;
import X.C702680RaZ;
import X.C756900Tfp;
import X.C765560Ttn;
import Y.AObjectS188S0200000_16;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.util.composer.RecordComposerHelperKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoRecordEntranceServiceImpl implements IVideoRecordEntranceService {
    public static final Companion Companion = new Companion();
    public static final Lazy<VideoRecordEntranceServiceImpl> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(433));

    public static final VideoRecordEntranceServiceImpl getINSTANCE() {
        return Companion.getINSTANCE();
    }

    /* loaded from: classes2.dex */
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getINSTANCE$annotations() {
        }

        public final VideoRecordEntranceServiceImpl getINSTANCE() {
            return VideoRecordEntranceServiceImpl.INSTANCE$delegate.getValue();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startToolPermissionActivity(Activity activity, Intent intent) {
        C702060RYz.LJIIL(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startChangeBanMusicEditActivity(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        C756900Tfp.LIZ().LJFF(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startScanPermissionActivity(Context context, Intent intent) {
        Activity activityLIZ;
        if (intent != null && context != null) {
            if (ActivityStack.isAppBackGround()) {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "app is running background");
            }
            if (context instanceof Activity) {
                C0RZ0.LJII((Activity) context, intent);
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("extra_need_permission_activity", false);
            CreativePermissionManager.LJJIIJ();
            if (!booleanExtra && (activityLIZ = C430610Gno.LIZ(context)) != null) {
                C0RZ0.LJII(activityLIZ, intent);
                return;
            }
            C0TRM.LJIIIIZZ(intent);
            intent.setClass(context, VideoRecordPermissionActivity.class);
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startSuperEntranceRecordActivity(Activity activity, Intent intent) {
        String effectTip;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Effect effectLIZ = new C545300LKb().LIZ();
        if (effectLIZ != null) {
            try {
                effectTip = C01Z8.LIZIZ.LIZ.getSuperEntranceConfig().getEffectTip();
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.avt", "stsup2entrecac", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                effectTip = "";
            }
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(effectLIZ.getEffectId());
            intent.putExtra("extra_camera_facing", 1);
            intent.putExtra("extra_super_entrance_pop", effectTip);
            intent.putStringArrayListExtra("reuse_sticker_ids", arrayList);
            intent.putExtra("first_sticker", (Parcelable) effectLIZ);
        }
        intent.putExtra("translation_type", 3);
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        if (TextUtils.isEmpty(editReportModelLIZIZ.getShootWay())) {
            editReportModelLIZIZ.setShootWay("super_entrance");
            C702680RaZ.LJIIIIZZ(intent, editReportModelLIZIZ);
        }
        C702060RYz.LJIIL(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startToolPermissionActivity(Context context, Intent intent) {
        Activity activityLIZ;
        if (intent != null && context != null) {
            if (ActivityStack.isAppBackGround()) {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "app is running background");
            }
            if (context instanceof Activity) {
                C702060RYz.LJIIL((Activity) context, intent);
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("extra_need_permission_activity", false);
            CreativePermissionManager.LJJIIJ();
            if (!booleanExtra && (activityLIZ = C430610Gno.LIZ(context)) != null) {
                C702060RYz.LJIIL(activityLIZ, intent);
                return;
            }
            C0TRM.LJIIIIZZ(intent);
            intent.setClass(context, VideoRecordPermissionActivity.class);
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        IPM.LIZ.getClass();
        IPM.LIZIZ("tool_perf_shoot", "intent_or_context_null");
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startToolPermissionActivityWithComposer(Activity activity, Intent intent, Creation creation) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        RecordComposerHelperKt.LIZ(activity, intent, creation);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startToolPermissionActivityWithComposer(Context context, Intent intent, Creation creation) {
        Activity activityLIZ;
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (intent != null && context != null) {
            if (ActivityStack.isAppBackGround()) {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "app is running background");
            }
            if (context instanceof Activity) {
                RecordComposerHelperKt.LIZ((Activity) context, intent, creation);
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("extra_need_permission_activity", false);
            CreativePermissionManager.LJJIIJ();
            if (!booleanExtra && (activityLIZ = C430610Gno.LIZ(context)) != null) {
                RecordComposerHelperKt.LIZ(activityLIZ, intent, creation);
                return;
            }
            IntentExtKt.putMainShootCreationData(intent, creation);
            C0TRM.LJIIIIZZ(intent);
            intent.setClass(context, VideoRecordPermissionActivity.class);
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        IPM.LIZ.getClass();
        IPM.LIZIZ("tool_perf_shoot", "intent_or_context_null");
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void notifyToolPermissionActivity(Context context, Intent intent, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyToolPermissionActivity,try to restart VideoRecordNewActivity,recreateSupport");
        sb.append(z);
        sb.append(",clearOld:");
        sb.append(z2);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        intent.putExtra("recreate_record_activity_support", z);
        intent.putExtra("recreate_record_and_clear", z2);
        intent.putExtra("navigate_back_to_main", z3);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && orNull.publishService().checkIsAlreadyPublished(context)) {
            if (C0RZI.LIZ() && z && CreativePermissionManager.LIZJ(1, context)) {
                intent.setClass(context, VideoRecordNewActivity.class);
                if (!z2 || !C702060RYz.LJIIJJI(context, intent)) {
                    C417490GIm.LIZ(context, new AObjectS188S0200000_16(context, intent, 5));
                    return;
                }
                return;
            }
            intent.setClass(context, VideoRecordPermissionActivity.class);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startToolPermissionActivity(Activity context, Intent intent, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (ActivityStack.isAppBackGround()) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "app is running background");
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startToolPermissionActivity,try to restart VideoRecordNewActivity,recreateSupport");
        sb.append(z);
        sb.append(",clearOld:");
        sb.append(z2);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        intent.putExtra("recreate_record_activity_support", z);
        intent.putExtra("recreate_record_and_clear", z2);
        intent.putExtra("navigate_back_to_main", z3);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && orNull.publishService().checkIsAlreadyPublished(context)) {
            if (C0RZI.LIZ() && z && CreativePermissionManager.LIZJ(1, context)) {
                intent.setClass(context, VideoRecordNewActivity.class);
                if (z2 && C702060RYz.LJIIJJI(context, intent)) {
                    return;
                }
            } else {
                intent.setClass(context, VideoRecordPermissionActivity.class);
            }
            C702060RYz.LJIIL(context, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void notifyToolPermissionActivityWithComposer(Context context, Intent intent, Creation creation, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(creation, "creation");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyToolPermissionActivity,try to restart VideoRecordNewActivity,recreateSupport");
        sb.append(z);
        sb.append(",clearOld:");
        sb.append(z2);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        IntentExtKt.putMainShootCreationData(intent, creation);
        intent.putExtra("recreate_record_activity_support", z);
        intent.putExtra("recreate_record_and_clear", z2);
        intent.putExtra("navigate_back_to_main", z3);
        if (((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().checkIsAlreadyPublished(context)) {
            if (C0RZI.LIZ() && z) {
                boolean z4 = true;
                if (CreativePermissionManager.LIZJ(1, context)) {
                    intent.setClass(context, VideoRecordNewActivity.class);
                    if (z2 && C702060RYz.LJIIJJI(context, intent)) {
                        return;
                    }
                    Lazy lazy = SCreationConfig.LIZ;
                    if (!SCreationConfig.LJIIIZ() || !(context instanceof C0R65) || !((C0R65) context).LJJJJZI()) {
                        z4 = false;
                    }
                    SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z4);
                    if (singleCreativeCallScope.getEnable()) {
                        CallResult callResult = singleCreativeCallScope.getCallResult();
                        C765560Ttn.LIZJ(context, intent.getExtras(), null, null);
                        callResult.setValue(Unit.INSTANCE);
                    }
                    if (!singleCreativeCallScope.getEnable()) {
                        CallResult callResult2 = singleCreativeCallScope.getCallResult();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        callResult2.setValue(Unit.INSTANCE);
                    }
                    if (singleCreativeCallScope.getCallResult().getValue() != null) {
                        return;
                    }
                    "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
                    throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
                }
            }
            intent.setClass(context, VideoRecordPermissionActivity.class);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoRecordEntranceService
    public void startToolPermissionActivityWithComposer(Activity context, Intent intent, Creation creation, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (ActivityStack.isAppBackGround()) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "app is running background");
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startToolPermissionActivity,try to restart VideoRecordNewActivity,recreateSupport");
        sb.append(z);
        sb.append(",clearOld:");
        sb.append(z2);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        intent.putExtra("recreate_record_activity_support", z);
        intent.putExtra("recreate_record_and_clear", z2);
        intent.putExtra("navigate_back_to_main", z3);
        if (((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().checkIsAlreadyPublished(context)) {
            if (C0RZI.LIZ() && z && CreativePermissionManager.LIZJ(1, context)) {
                intent.setClass(context, VideoRecordNewActivity.class);
                if (z2 && C702060RYz.LJIIJJI(context, intent)) {
                    return;
                }
            } else {
                Intrinsics.checkNotNull(intent.setClass(context, VideoRecordPermissionActivity.class));
            }
            RecordComposerHelperKt.LIZ(context, intent, creation);
        }
    }
}
