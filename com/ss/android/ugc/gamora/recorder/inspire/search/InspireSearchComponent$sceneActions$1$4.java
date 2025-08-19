package com.ss.android.ugc.gamora.recorder.inspire.search;

import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireSearchComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public InspireSearchComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InspireSearchComponent.class, "refreshSugList", "refreshSugList(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InspireSearchComponent inspireSearchComponent = (InspireSearchComponent) this.receiver;
        Job job = inspireSearchComponent.f14008m;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        inspireSearchComponent.f14008m = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(inspireSearchComponent), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InspireSearchComponent$refreshSugList$1(p0, inspireSearchComponent, null), 2, null);
    }
}
