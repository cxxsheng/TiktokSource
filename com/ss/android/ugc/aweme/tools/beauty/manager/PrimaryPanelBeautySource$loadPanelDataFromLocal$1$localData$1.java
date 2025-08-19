package com.ss.android.ugc.aweme.tools.beauty.manager;

import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$loadPanelDataFromLocal$1$localData$1", f = "PrimaryPanelBeautySource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource$loadPanelDataFromLocal$1$localData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<BeautyCategory>>, Object> {
    public int label;
    public final /* synthetic */ PrimaryPanelBeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryPanelBeautySource$loadPanelDataFromLocal$1$localData$1(PrimaryPanelBeautySource primaryPanelBeautySource, Continuation<? super PrimaryPanelBeautySource$loadPanelDataFromLocal$1$localData$1> continuation) {
        super(2, continuation);
        this.this$0 = primaryPanelBeautySource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrimaryPanelBeautySource$loadPanelDataFromLocal$1$localData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<BeautyCategory>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<BeautyCategory> panelDataFromLocal = this.this$0.LIZ.getPanelDataFromLocal();
            if (panelDataFromLocal != null) {
                PrimaryPanelBeautySource primaryPanelBeautySource = this.this$0;
                if (!primaryPanelBeautySource.LJIILLIIL.LIZJ(primaryPanelBeautySource.LIZIZ, panelDataFromLocal)) {
                    return null;
                }
                return panelDataFromLocal;
            }
            return panelDataFromLocal;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
