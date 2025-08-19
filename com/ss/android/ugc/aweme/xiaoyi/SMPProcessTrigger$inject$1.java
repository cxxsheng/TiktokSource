package com.ss.android.ugc.aweme.xiaoyi;

import X.C463920I1b;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.XiaoyiDonationConfig;
import com.ss.android.ugc.aweme.experiment.XiaoyiDonationExperiment;
import com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper;
import java.util.Calendar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.SMPProcessTrigger$inject$1", f = "SMPProcessTrigger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class SMPProcessTrigger$inject$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C463920I1b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SMPProcessTrigger$inject$1(C463920I1b c463920I1b, Continuation<? super SMPProcessTrigger$inject$1> continuation) {
        super(2, continuation);
        this.this$0 = c463920I1b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SMPProcessTrigger$inject$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.SMPProcessTrigger$inject$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!XiaoyiDonationExperiment.LIZ()) {
                return Unit.INSTANCE;
            }
            if (SettingsManager.getInstance().getBooleanValue("donate_start_end_time_opt", false)) {
                DonationReportHelper.LIZJ("ug_depths_process_trigger_donation", null);
                DonationCenterImpl.a.LJ(this.this$0);
            } else {
                getClass();
                Calendar calendar = Calendar.getInstance();
                int i = calendar.get(11);
                int i2 = calendar.get(12);
                int donationStartHour = XiaoyiDonationConfig.LIZ().getDonationStartHour();
                int donationStartMin = XiaoyiDonationConfig.LIZ().getDonationStartMin();
                if (i > donationStartHour || (i == donationStartHour && i2 >= donationStartMin)) {
                    DonationReportHelper.LIZJ("ug_depths_process_trigger_donation", null);
                    DonationCenterImpl.a.LJ(this.this$0);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
