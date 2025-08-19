package com.ss.android.ugc.aweme.wavepublish;

import X.C0GHI;
import X.C0T70;
import X.C1G59;
import X.C2251841CyB;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryInfo;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PublishProgressFreezeMobHelper {
    public String LIZ;
    public Integer LIZIZ;
    public PublishModel LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public int LJII = -1;
    public final C2251841CyB LJIIIIZZ = new C2251841CyB(ABManager.getInstance().getIntValue(true, "publish_progress_freeze_timeout_threshold_sensitive", 31744, 3000));
    public final C2251841CyB LJIIIZ = new C2251841CyB(ABManager.getInstance().getIntValue(true, "publish_progress_freeze_timeout_threshold_middle_sensitive", 31744, 5000));
    public final C2251841CyB LJIIJ = new C2251841CyB(ABManager.getInstance().getIntValue(true, "publish_progress_freeze_timeout_threshold_insensitive", 31744, 10000));

    public final void LIZ(final C2251841CyB c2251841CyB, final String str, final Integer num, final int i, final PublishModel publishModel) {
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.PublishProgressFreezeMobHelper$triggerMonitor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final Integer numValueOf;
                String creationId;
                AutoRetryInfo autoRetryInfoLIZJ;
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("long time not update progress,timeOutThreshold:");
                sb.append(c2251841CyB.LIZ);
                sb.append(" currentStage:");
                sb.append(str);
                sb.append(", currentStageProgress:");
                sb.append(num);
                sb.append(", visibleProgress:");
                sb.append(i);
                C1G59.LJII(c0ghi, "PublishProgressFreezeMobHelper", StringBuilderCache.release(sb));
                PublishModel publishModel2 = publishModel;
                if (publishModel2 != null && (creationId = publishModel2.getCreationId()) != null && (autoRetryInfoLIZJ = AutoRetryController.LIZJ(creationId)) != null) {
                    numValueOf = Integer.valueOf(autoRetryInfoLIZJ.getCurrentAutoRetriedCount());
                } else {
                    numValueOf = null;
                }
                final PublishModel publishModel3 = publishModel;
                final C2251841CyB c2251841CyB2 = c2251841CyB;
                final String str2 = str;
                final Integer num2 = num;
                final int i2 = i;
                final PublishProgressFreezeMobHelper publishProgressFreezeMobHelper = this;
                CreativeMonitorExperiment.LJII("tool_performance_publish_progress_freeze", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.PublishProgressFreezeMobHelper$triggerMonitor$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        String shootWay;
                        String enterFrom;
                        String contentType;
                        String contentSource;
                        String creationId2;
                        BaseShortVideoContext editModel;
                        EditReportModel editReportModel;
                        BaseShortVideoContext editModel2;
                        EditReportModel editReportModel2;
                        BaseShortVideoContext editModel3;
                        EditReportModel editReportModel3;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        PublishModel publishModel4 = publishModel3;
                        BaseShortVideoContext editModel4 = null;
                        if (publishModel4 != null) {
                            shootWay = publishModel4.getShootWay();
                        } else {
                            shootWay = null;
                        }
                        creativeMobEvent.appendParam("shoot_way", shootWay);
                        PublishModel publishModel5 = publishModel3;
                        if (publishModel5 != null && (editModel3 = publishModel5.getEditModel()) != null && (editReportModel3 = editModel3.getEditReportModel()) != null) {
                            enterFrom = editReportModel3.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        creativeMobEvent.appendParam("enter_from", enterFrom);
                        PublishModel publishModel6 = publishModel3;
                        if (publishModel6 != null && (editModel2 = publishModel6.getEditModel()) != null && (editReportModel2 = editModel2.getEditReportModel()) != null) {
                            contentType = editReportModel2.getContentType();
                        } else {
                            contentType = null;
                        }
                        creativeMobEvent.appendParam("content_type", contentType);
                        PublishModel publishModel7 = publishModel3;
                        if (publishModel7 != null && (editModel = publishModel7.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null) {
                            contentSource = editReportModel.getContentSource();
                        } else {
                            contentSource = null;
                        }
                        creativeMobEvent.appendParam("content_source", contentSource);
                        PublishModel publishModel8 = publishModel3;
                        if (publishModel8 != null) {
                            creationId2 = publishModel8.getCreationId();
                        } else {
                            creationId2 = null;
                        }
                        creativeMobEvent.appendParam("creation_id", creationId2);
                        PublishModel publishModel9 = publishModel3;
                        if (publishModel9 != null) {
                            editModel4 = publishModel9.getEditModel();
                        }
                        C0T70.LIZ(1, creativeMobEvent, "is_infini", editModel4 instanceof CreationData);
                        creativeMobEvent.appendParam("timeOutThreshold", c2251841CyB2.LIZ);
                        creativeMobEvent.appendParam("currentStage", str2);
                        creativeMobEvent.appendParam("currentStageProgress", num2);
                        creativeMobEvent.appendParam("visibleProgress", i2);
                        creativeMobEvent.appendParam("failStageTag", publishProgressFreezeMobHelper.LIZLLL);
                        creativeMobEvent.appendParam("failedException", publishProgressFreezeMobHelper.LJ);
                        creativeMobEvent.appendParam("failedCode", publishProgressFreezeMobHelper.LJFF);
                        creativeMobEvent.appendParam("failedExtraMsg", publishProgressFreezeMobHelper.LJI);
                        creativeMobEvent.appendParam("autoRetriedCount", numValueOf);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        };
        c2251841CyB.getClass();
        PthreadTimer pthreadTimer = c2251841CyB.LIZIZ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        c2251841CyB.LIZIZ = null;
        PthreadTimer pthreadTimer2 = new PthreadTimer("PublishProgressFreezeTimeOutMonitor");
        c2251841CyB.LIZIZ = pthreadTimer2;
        pthreadTimer2.schedule(new TransmitTimerTask() { // from class: X.02hj
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    function0.invoke();
                } finally {
                    StackCarrier.restore(this);
                }
            }
        }, c2251841CyB.LIZ);
    }
}
