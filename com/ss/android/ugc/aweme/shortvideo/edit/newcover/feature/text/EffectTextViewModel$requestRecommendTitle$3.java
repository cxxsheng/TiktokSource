package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text;

import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel$requestRecommendTitle$3", f = "EffectTextViewModel.kt", i = {}, l = {116, 119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class EffectTextViewModel$requestRecommendTitle$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ICoverEditData $coverEditData;
    public final /* synthetic */ String $currentPath;
    public final /* synthetic */ Function0<Unit> $error;
    public final /* synthetic */ Ref.LongRef $startTIme;
    public final /* synthetic */ Function0<Unit> $success;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ EffectTextViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextViewModel$requestRecommendTitle$3(EffectTextViewModel effectTextViewModel, String str, ICoverEditData iCoverEditData, Function0<Unit> function0, Function0<Unit> function02, Ref.LongRef longRef, Continuation<? super EffectTextViewModel$requestRecommendTitle$3> continuation) {
        super(2, continuation);
        this.this$0 = effectTextViewModel;
        this.$currentPath = str;
        this.$coverEditData = iCoverEditData;
        this.$error = function0;
        this.$success = function02;
        this.$startTIme = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTextViewModel$requestRecommendTitle$3(this.this$0, this.$currentPath, this.$coverEditData, this.$error, this.$success, this.$startTIme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel$requestRecommendTitle$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
