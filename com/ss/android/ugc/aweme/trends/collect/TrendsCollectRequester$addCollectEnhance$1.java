package com.ss.android.ugc.aweme.trends.collect;

import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* loaded from: classes22.dex */
public final /* synthetic */ class TrendsCollectRequester$addCollectEnhance$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public TrendsCollectRequester$addCollectEnhance$1(Object obj) {
        super(0, obj, CoroutinesUtilsKt.class, "dispose", "dispose(Lkotlinx/coroutines/Job;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Job job = (Job) this.receiver;
        KProperty<Object>[] kPropertyArr = CoroutinesUtilsKt.LIZ;
        Intrinsics.checkNotNullParameter(job, "<this>");
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }
}
