package com.ss.android.ugc.aweme.legoImp.task;

import X.C709802j7;
import android.content.Context;
import android.os.SystemClock;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.caijing.sdk.biz.ccm.CJCcm;
import com.bytedance.caijing.sdk.biz.googleiap.api.CJIAPService;
import com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJPayInitTask implements LegoTask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(639));

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            SystemClock.elapsedRealtime();
            ((ICJApiService) this.a.getValue()).LIZJ("CJPayInitTask", new CJCallback<PluginState>() { // from class: X.11KX
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Boolean boolValueOf;
                    float currentFontScale;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.isSuccess()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cjplugin ready, isReady before: ");
                        PluginState data = result.getData();
                        if (data != null) {
                            boolValueOf = Boolean.valueOf(data.isReadyBefore());
                        } else {
                            boolValueOf = null;
                        }
                        sb.append(boolValueOf);
                        Logger.i("CJPayInitTask", StringBuilderCache.release(sb));
                        try {
                            TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
                            companion.setContext(context);
                            companion.setAid(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                            companion.setDid(AppLog.getServerDeviceId());
                            companion.setIsUsingGecko(true);
                            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                            if (iLargeFontModeServiceLIZ != null) {
                                currentFontScale = iLargeFontModeServiceLIZ.getCurrentFontScale();
                            } else {
                                currentFontScale = 1.0f;
                            }
                            companion.setFontScale(currentFontScale);
                            companion.init();
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.CJPayInitTask$run$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                            Logger.throwException(th);
                            CrashlyticsWrapper.log("TTCJPaySDK init Failed!");
                            return;
                        }
                    }
                    Logger.throwException(new RuntimeException("CJPlugin not ready..."));
                    CrashlyticsWrapper.log("TTCJPaySDK init Failed!");
                }
            }, null);
            if (C709802j7.LIZIZ()) {
                CJOuterPay.LIZ.getClass();
                CJOuterPay.LIZIZ();
                CJCcm.INSTANCE.initInMainProcess();
                ((ICJApiService) this.a.getValue()).LJII();
                CJServiceManager.INSTANCE.getService(CJIAPService.class);
            }
        }
    }
}
