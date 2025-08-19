package com.ss.android.ugc.aweme.autoretry;

import X.C0GHI;
import X.C0LC6;
import X.C0TYF;
import X.C0TYG;
import X.C0TYH;
import X.C0TYK;
import X.C1G59;
import X.C748050TFw;
import X.C748320TGx;
import X.C750150TNy;
import Y.AConsumerS105S0100000_18;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsHardEncodeFailAutoRetrySwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$SingleVideoHardEncodeFailAutoRetrySwitch;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS40S0310000_18;
import kotlin.jvm.internal.ALambdaS62S0010000_18;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class AutoRetryController {
    public static volatile boolean LIZJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(23));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(25));
    public static final Waiter LIZLLL = new Waiter(CollectionsKt__CollectionsKt.listOf((Object[]) new C0TYK[]{new C0TYK() { // from class: X.0Tnt
        @Override // X.C0TYK
        public final void LIZ(final Function0<Unit> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            NetworkStateManager.getInstance().registerChangeListener(new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0Tnu
                @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
                public final void onChange(NetworkUtils.NetworkType networkType) {
                    observer.invoke();
                }
            });
        }
    }, new C0TYK() { // from class: X.0TYI
        @Override // X.C0TYK
        public final void LIZ(Function0<Unit> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            C0TYJ c0tyj = (C0TYJ) AutoRetryController.LIZIZ.getValue();
            if (c0tyj != null) {
                c0tyj.a = observer;
                C501460Jen.LIZ(new ALambdaS849S0100000_18(c0tyj, 6));
            }
        }
    }}), AFLambdaS316S0000000_18.get$arr$(24));

    public static C0TYG LIZIZ() {
        return (C0TYG) LIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZLLL.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public static AutoRetryInfo LIZJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return LIZIZ().LIZ(creationId);
    }

    public static void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoRetryControl ");
        sb.append(msg);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIIIZZ(String str) {
        String creationId;
        C0TYG c0tygLIZIZ = LIZIZ();
        if (str != null) {
            AutoRetryInfo autoRetryInfo = c0tygLIZIZ.LIZ;
            if (autoRetryInfo != null) {
                creationId = autoRetryInfo.getCreationId();
            } else {
                creationId = null;
            }
            if (!Intrinsics.areEqual(creationId, str)) {
                return;
            }
        }
        c0tygLIZIZ.LIZJ(null);
        C748050TFw.LJIILLIIL("");
    }

    @JvmStatic
    public static final boolean LJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        AutoRetryInfo autoRetryInfoLIZIZ = LIZIZ().LIZIZ(creationId);
        if (!autoRetryInfoLIZIZ.isFailed()) {
            return true;
        }
        return LJFF(autoRetryInfoLIZIZ.getCurrentAutoRetriedCount(), autoRetryInfoLIZIZ.getFirstAutoRetryTimeMs(), !LIZ(autoRetryInfoLIZIZ));
    }

    public static boolean LJIIIZ(boolean z) {
        boolean z2;
        if (LIZLLL.LIZIZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        final ALambdaS62S0010000_18 aLambdaS62S0010000_18 = new ALambdaS62S0010000_18(z, 0);
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            aLambdaS62S0010000_18.invoke();
            return z2;
        }
        Task.call(new Callable() { // from class: X.01mO
            @Override // java.util.concurrent.Callable
            public final Object call() {
                aLambdaS62S0010000_18.invoke();
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return z2;
    }

    public static boolean LIZ(AutoRetryInfo retryModel) {
        boolean z;
        String errorCode;
        Intrinsics.checkNotNullParameter(retryModel, "retryModel");
        if (!ABManager.getInstance().getBooleanValue(true, "enable_auto_retry_hardEncode", 31744, false) && !((Boolean) InfiniPublishExpOptExperiments$SingleVideoHardEncodeFailAutoRetrySwitch.LIZ.getValue()).booleanValue() && !((Boolean) InfiniPublishExpOptExperiments$MixedMaterialsHardEncodeFailAutoRetrySwitch.LIZ.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hard_code_failed ab: ");
        sb.append(z);
        sb.append(" errorCode: ");
        sb.append(retryModel.getErrorCode());
        sb.append(" retryCount: ");
        sb.append(retryModel.getCurrentAutoRetriedCount());
        LJI(StringBuilderCache.release(sb));
        if (z) {
            if (retryModel.isCompileError()) {
                if (retryModel.getCurrentAutoRetriedCount() == 0 && (errorCode = retryModel.getErrorCode()) != null && errorCode.length() != 0) {
                    if (!Intrinsics.areEqual(errorCode, "-211") && !Intrinsics.areEqual(errorCode, "-214")) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        if (!retryModel.isCompileError()) {
            return true;
        }
        return false;
    }

    public static void LJII(String str, boolean z, C0LC6 c0lc6) {
        String str2;
        String str3;
        AutoRetryInfo autoRetryInfoLIZ = LIZIZ().LIZ(str);
        if (autoRetryInfoLIZ == null) {
            return;
        }
        autoRetryInfoLIZ.setFailed(true);
        autoRetryInfoLIZ.setCompileError(z);
        String str4 = "";
        if (c0lc6 == null || (str2 = c0lc6.LIZ) == null) {
            str2 = "";
        }
        autoRetryInfoLIZ.setErrorCode(str2);
        if (c0lc6 != null && (str3 = c0lc6.LIZJ) != null) {
            str4 = str3;
        }
        autoRetryInfoLIZ.setStage(str4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed creationId:");
        sb.append(str);
        sb.append(" isCompileError:");
        sb.append(z);
        sb.append(" error: ");
        sb.append(c0lc6);
        LJI(StringBuilderCache.release(sb));
        LIZIZ().LIZLLL(autoRetryInfoLIZ);
    }

    public static boolean LJFF(int i, long j, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAllowAutoRetry currentAutoRetriedCount:");
        sb.append(i);
        sb.append(" firstAutoRetryTimeMs:");
        sb.append(j);
        sb.append(" isMustBeFailedCase:");
        sb.append(z);
        LJI(StringBuilderCache.release(sb));
        if (z) {
            return false;
        }
        if (i >= SettingsManager.getInstance().getIntValue("auto_retry_publish_max_times", 10)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isAllowAutoRetry false AutoRetryPublishMaxTimes:");
            sb2.append(SettingsManager.getInstance().getIntValue("auto_retry_publish_max_times", 10));
            LJI(StringBuilderCache.release(sb2));
            return false;
        }
        if (System.currentTimeMillis() - j >= TimeUnit.HOURS.toMillis(SettingsManager.getInstance().getIntValue("auto_retry_publish_max_dur_hour", 72))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isAllowAutoRetry false AutoRetryPublishMaxDurHour.getDur():");
            sb3.append(SettingsManager.getInstance().getIntValue("auto_retry_publish_max_dur_hour", 72));
            LJI(StringBuilderCache.release(sb3));
            return false;
        }
        return true;
    }

    public static boolean LJIIJ(AwemeDraft draft, FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draft, "draft");
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if ((c750150TNyLJJJJI != null && c750150TNyLJJJJI.LJJLI()) || draft.LJJIJIL() == 1060) {
            return false;
        }
        C0TYG c0tygLIZIZ = LIZIZ();
        String strLJJIII = draft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        AutoRetryInfo autoRetryInfoLIZIZ = c0tygLIZIZ.LIZIZ(strLJJIII);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retryModel:");
        sb.append(autoRetryInfoLIZIZ);
        sb.append("  isAppRecover: ");
        sb.append(z);
        LJI(StringBuilderCache.release(sb));
        if (!LJFF(autoRetryInfoLIZIZ.getCurrentAutoRetriedCount(), autoRetryInfoLIZIZ.getFirstAutoRetryTimeMs(), !LIZ(autoRetryInfoLIZIZ))) {
            return false;
        }
        if (z) {
            LJIIJJI(autoRetryInfoLIZIZ, draft, z, activity);
            return true;
        }
        Waiter waiter = LIZLLL;
        ALambdaS40S0310000_18 aLambdaS40S0310000_18 = new ALambdaS40S0310000_18(autoRetryInfoLIZIZ, draft, z, activity, 0);
        waiter.getClass();
        if (!waiter.LIZ.invoke().booleanValue()) {
            aLambdaS40S0310000_18.invoke();
            return true;
        }
        LJI("tryStart add action");
        waiter.LIZIZ = new C0TYH(aLambdaS40S0310000_18);
        return true;
    }

    public static final void LJIIJJI(AutoRetryInfo autoRetryInfo, AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity) {
        RealStartPublishServiceFrom realStartPublishServiceFrom;
        List<CanvasSegment> sourceInfo;
        CanvasSegment canvasSegment;
        String sourcePath;
        CanvasVideoData canvasVideoDataLJIJJ = awemeDraft.LJIJJ();
        if (canvasVideoDataLJIJJ != null && (sourceInfo = canvasVideoDataLJIJJ.getSourceInfo()) != null && (canvasSegment = sourceInfo.get(0)) != null && (sourcePath = canvasSegment.getSourcePath()) != null && StringsKt__StringsJVMKt.startsWith$default(sourcePath, "http", false, 2, null)) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().createFileDownloader(sourcePath, null, 0L, 0L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retryAction creationId:");
        sb.append(awemeDraft.LJJIII());
        sb.append(" isAppRecover:");
        sb.append(z);
        LJI(StringBuilderCache.release(sb));
        if (z) {
            String creationId = autoRetryInfo.getCreationId();
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            CreativeMonitorExperiment.LJII("continue_uploading_toast_show", new ALambdaS67S1000000_16(creationId, 4));
            Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(13), 2));
        }
        autoRetryInfo.setFailed(false);
        autoRetryInfo.setCurrentAutoRetriedCount(autoRetryInfo.getCurrentAutoRetriedCount() + 1);
        LIZIZ().LIZLLL(autoRetryInfo);
        C0TYF.LIZ(autoRetryInfo.getCreationId());
        if (z) {
            realStartPublishServiceFrom = RealStartPublishServiceFrom.APP_RESTART_AUTO_RETRY;
        } else {
            realStartPublishServiceFrom = RealStartPublishServiceFrom.AUTO_RETRY;
        }
        C748320TGx.LIZ.LIZJ(realStartPublishServiceFrom, awemeDraft, fragmentActivity, "auto_retry", true, true);
    }
}
