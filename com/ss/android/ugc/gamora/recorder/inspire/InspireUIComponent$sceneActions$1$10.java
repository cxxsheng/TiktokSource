package com.ss.android.ugc.gamora.recorder.inspire;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireUIComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function0<Unit> {
    public InspireUIComponent$sceneActions$1$10(Object obj) {
        super(0, obj, InspireUIComponent.class, "cancelGetUnreadRecordList", "cancelGetUnreadRecordList()V", 0);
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
        inspireUIComponent.j = true;
        Iterator<Job> it = inspireUIComponent.l.iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default(it.next(), (CancellationException) null, 1, (Object) null);
        }
        inspireUIComponent.l.clear();
    }
}
