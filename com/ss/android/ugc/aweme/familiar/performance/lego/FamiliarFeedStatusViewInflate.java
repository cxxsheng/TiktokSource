package com.ss.android.ugc.aweme.familiar.performance.lego;

import X.C08EA;
import X.C1501805nZ;
import X.C565930M1k;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.BootInflateExperiment;
import com.ss.android.ugc.aweme.familiar.performance.exp.FamiliarFirstFrameDurationOptExp;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import defpackage.v2;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public final class FamiliarFeedStatusViewInflate implements LegoInflate {
    public SoftReference<DmtStatusView> a;
    public WeakReference<Function0<Boolean>> b;
    public SoftReference<Function0<Unit>> c;
    public GetStatusViewWay d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final Class<? extends Activity> activity() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoInflate.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return ResourceType.DIRECT;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return ScheduleType.IMMEDIATELY;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "FamiliarFeedStatusViewInflate";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoInflate.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final /* synthetic */ boolean threadSafe() {
        return LegoInflate.CC.$default$threadSafe(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        if (BootInflateExperiment.LIZ(2)) {
            return BootFinishCondition.INSTANCE;
        }
        return LegoComponent.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        if ((FamiliarFirstFrameDurationOptExp.LIZ() & 1) != 0) {
            return -1;
        }
        return Task.CC.$default$getPriority(this);
    }

    public final void LIZJ(boolean z) {
        String way;
        if (z) {
            GetStatusViewWay getStatusViewWay = this.d;
            if (getStatusViewWay == null || (way = getStatusViewWay.getWay()) == null) {
                way = "";
            }
            boolean z2 = this.e;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", way);
            eventMapBuilderNewBuilder.appendParam("again", Boolean.valueOf(z2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_status_view_get", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarStatusMob", "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarStatusMob", "mobStatusViewGet", "(Ljava/lang/String;Z)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final void inflate(Context context, Activity activity) {
        if (context != null && (FamiliarFirstFrameDurationOptExp.LIZ() & 2) != 0) {
            C08EA.LIZ("execute");
            LIZ(context, false, true);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0M1k, com.bytedance.ies.dmt.ui.widget.DmtStatusView, java.lang.Object] */
    public final C565930M1k LIZ(final Context context, boolean z, boolean z2) {
        GetStatusViewWay getStatusViewWay;
        if (z2) {
            this.d = GetStatusViewWay.PRELOAD_TASK;
        } else {
            if (z) {
                getStatusViewWay = GetStatusViewWay.CREATE_NOW;
            } else {
                getStatusViewWay = GetStatusViewWay.DOT_TRIGGER;
            }
            this.d = getStatusViewWay;
            LIZJ(z);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setColorMode(1);
        if (SeekBarBufferBlockTypeExperiment.LIZ()) {
            builderCreateDefaultBuilder.setErrorView(C1501805nZ.LIZ(context, new ACListenerS40S0100000_2(this, 4508)));
        } else {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.needLimitedRefreshWhenFestival();
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4509));
            builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
        }
        ?? r2 = new DmtStatusView(context) { // from class: X.0M1k
            @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
            public final void showEmpty() {
                Function0<Unit> function0;
                SoftReference<Function0<Unit>> softReference = this.c;
                if (softReference != null && (function0 = softReference.get()) != null) {
                    function0.invoke();
                }
                super.showEmpty();
            }

            @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.pe.leg1.FamiliarFeedStatusViewInflate$createDmtStatusView$2", "com_ss_android_ugc_aweme_familiar_performance_lego_FamiliarFeedStatusViewInflate$createDmtStatusView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        r2.setBuilder(builderCreateDefaultBuilder);
        r2.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a68));
        r2.setForceDarkTheme(Boolean.TRUE);
        this.a = new SoftReference<>(r2);
        return r2;
    }
}
