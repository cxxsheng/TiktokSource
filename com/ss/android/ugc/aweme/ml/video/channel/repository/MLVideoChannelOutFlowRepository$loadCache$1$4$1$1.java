package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C08E3;
import X.C20201113uI;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadCache$1$4$1$1", f = "MLVideoChannelOutFlowRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MLVideoChannelOutFlowRepository$loadCache$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C08E3>, Object> {
    public final /* synthetic */ ArrayList<C20201113uI> $requestItemList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelOutFlowRepository$loadCache$1$4$1$1(ArrayList<C20201113uI> arrayList, Continuation<? super MLVideoChannelOutFlowRepository$loadCache$1$4$1$1> continuation) {
        super(2, continuation);
        this.$requestItemList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLVideoChannelOutFlowRepository$loadCache$1$4$1$1(this.$requestItemList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C08E3> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
            ArrayList<C20201113uI> arrayList = this.$requestItemList;
            safetyControlManager.getClass();
            return SafetyControlManager.LJ("homepage_mediumvideo", arrayList);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
