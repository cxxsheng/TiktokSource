package com.ss.android.ugc.aweme.specact.homepage;

import X.C1233220i5V;
import Y.AObjectS155S0300000_28;
import Y.ARunnableS156S0200000_19;
import Y.ARunnableS81S0300000_19;
import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.bargain.BargainServiceImpl;
import com.bytedance.android.ug.legacy.bargain.IBargainService$Page;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes22.dex */
public final class HpSpecactDecoupleHelper {
    public static final HpSpecactDecoupleHelper LIZ = new HpSpecactDecoupleHelper();

    /* renamed from: com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleHelper$1, reason: invalid class name */
    /* loaded from: classes13.dex */
    public class AnonymousClass1 implements LegoTask {
        public final /* synthetic */ AbsFragment a;
        public final /* synthetic */ FrameLayout b;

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
        public final /* synthetic */ int targetProcess() {
            return LegoComponent.CC.$default$targetProcess(this);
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
        public final void run(Context context) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HpSpecactDecoupleHelper$1_run");
            transmitHandler.post(new ARunnableS81S0300000_19(this, this.a, this.b, 1));
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "HpSpecactDecoupleHelper$1_run");
            transmitHandler2.postDelayed(new ARunnableS156S0200000_19(this, this.a, 6), PageSessionHandleDelay.DEFAULT);
        }

        public AnonymousClass1(AbsFragment absFragment, FrameLayout frameLayout) {
            this.a = absFragment;
            this.b = frameLayout;
        }
    }

    public static void LIZ(AbsFragment absFragment) {
        if (absFragment.getActivity() != null && !absFragment.getActivity().isFinishing() && absFragment.isViewValid()) {
            BargainServiceImpl value = BargainServiceImpl.LIZIZ.getValue();
            if (value != null) {
                value.LIZJ(absFragment.requireActivity(), IBargainService$Page.MainPage);
                value.LIZLLL();
            } else {
                CrashlyticsWrapper.log(6, "bargain_count_down", "IBargainService == null");
            }
        }
    }

    public static void LIZIZ(AbsFragment absFragment, FrameLayout frameLayout) {
        if (absFragment.getActivity() != null && !absFragment.getActivity().isFinishing() && absFragment.isViewValid()) {
            GlobalAcViewModelImpl.LJIIJJI().LIZLLL(absFragment, absFragment.requireActivity(), frameLayout);
        }
    }

    public final void LIZJ(AbsFragment absFragment, FrameLayout frameLayout) {
        if (absFragment == null) {
            return;
        }
        if (ABManager.getInstance().getBooleanValue(true, "delay_init_ug_festival_ab", 31744, false)) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new AnonymousClass1(absFragment, frameLayout));
            transaction.commit();
        } else if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZIZ("enable_ug_festival", new AObjectS155S0300000_28(this, absFragment, frameLayout, 0));
        } else {
            C1233220i5V.LIZIZ("enable_ug_festival", new AObjectS155S0300000_28(this, absFragment, frameLayout, 1));
        }
    }
}
