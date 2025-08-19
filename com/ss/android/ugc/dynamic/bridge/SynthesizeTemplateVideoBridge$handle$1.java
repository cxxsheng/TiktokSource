package com.ss.android.ugc.dynamic.bridge;

import X.C1388430m7q;
import X.C1388460m7t;
import X.C706280RgN;
import X.InterfaceC1388480m7v;
import android.os.CancellationSignal;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.dynamic.bridge.SynthesizeTemplateVideoBridge$handle$1", f = "SynthesizeTemplateVideoBridge.kt", i = {}, l = {105, 108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class SynthesizeTemplateVideoBridge$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ C706280RgN $bulletViewProvider;
    public final /* synthetic */ CancellationSignal $cancellationSignal;
    public final /* synthetic */ DynamicRecordContext $dynamicRecordContext;
    public final /* synthetic */ InterfaceC1388480m7v $params;
    public final /* synthetic */ long $startTimeMillis;
    public final /* synthetic */ C1388430m7q $synthesizeParams;
    public final /* synthetic */ List<String> $videoList;
    public int label;
    public final /* synthetic */ C1388460m7t this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SynthesizeTemplateVideoBridge$handle$1(InterfaceC1388480m7v interfaceC1388480m7v, C1388460m7t c1388460m7t, List<String> list, FragmentActivity fragmentActivity, C1388430m7q c1388430m7q, CancellationSignal cancellationSignal, DynamicRecordContext dynamicRecordContext, C706280RgN c706280RgN, long j, Continuation<? super SynthesizeTemplateVideoBridge$handle$1> continuation) {
        super(2, continuation);
        this.$params = interfaceC1388480m7v;
        this.this$0 = c1388460m7t;
        this.$videoList = list;
        this.$activity = fragmentActivity;
        this.$synthesizeParams = c1388430m7q;
        this.$cancellationSignal = cancellationSignal;
        this.$dynamicRecordContext = dynamicRecordContext;
        this.$bulletViewProvider = c706280RgN;
        this.$startTimeMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SynthesizeTemplateVideoBridge$handle$1(this.$params, this.this$0, this.$videoList, this.$activity, this.$synthesizeParams, this.$cancellationSignal, this.$dynamicRecordContext, this.$bulletViewProvider, this.$startTimeMillis, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.dynamic.bridge.SynthesizeTemplateVideoBridge$handle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
