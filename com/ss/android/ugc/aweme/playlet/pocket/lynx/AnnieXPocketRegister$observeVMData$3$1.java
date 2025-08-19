package com.ss.android.ugc.aweme.playlet.pocket.lynx;

import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$observeVMData$3$1", f = "AnnieXPocketRegister.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AnnieXPocketRegister$observeVMData$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SeriesFlowDataSet $it;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ SeriesViewModel $viewModel;
    public int label;
    public final /* synthetic */ AnnieXPocketRegister this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXPocketRegister$observeVMData$3$1(AnnieXPocketRegister annieXPocketRegister, SeriesFlowDataSet seriesFlowDataSet, long j, SeriesViewModel seriesViewModel, Continuation<? super AnnieXPocketRegister$observeVMData$3$1> continuation) {
        super(2, continuation);
        this.this$0 = annieXPocketRegister;
        this.$it = seriesFlowDataSet;
        this.$startTime = j;
        this.$viewModel = seriesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXPocketRegister$observeVMData$3$1(this.this$0, this.$it, this.$startTime, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0150  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXPocketRegister$observeVMData$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
