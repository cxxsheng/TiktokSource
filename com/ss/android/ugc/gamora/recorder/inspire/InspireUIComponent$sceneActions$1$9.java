package com.ss.android.ugc.gamora.recorder.inspire;

import X.C2268221DjV;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionUnreadRecordListQueryDowngrade;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireUIComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public InspireUIComponent$sceneActions$1$9(Object obj) {
        super(0, obj, InspireUIComponent.class, "getUnreadRecordList", "getUnreadRecordList()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InspireUIComponent inspireUIComponent = (InspireUIComponent) this.receiver;
        Job job = inspireUIComponent.k;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Iterator<Job> it = inspireUIComponent.l.iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default(it.next(), (CancellationException) null, 1, (Object) null);
        }
        inspireUIComponent.l.clear();
        long jLongValue = ((Number) AigcUgcFusionUnreadRecordListQueryDowngrade.LIZ.getValue()).longValue();
        inspireUIComponent.k = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(inspireUIComponent), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InspireUIComponent$getUnreadRecordList$2(C2268221DjV.LIZ().LJIIIZ(), inspireUIComponent, jLongValue, null), 2, null);
    }
}
