package com.ss.android.ugc.aweme.feed.ui.colouring;

import X.C1678470tfe;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillColor$1", f = "HorizontalVideoColouring.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HorizontalVideoLocalColouring$fillColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ String $id;
    public int label;
    public final /* synthetic */ HorizontalVideoLocalColouring this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoLocalColouring$fillColor$1(String str, Aweme aweme, HorizontalVideoLocalColouring horizontalVideoLocalColouring, Continuation<? super HorizontalVideoLocalColouring$fillColor$1> continuation) {
        super(2, continuation);
        this.$id = str;
        this.$aweme = aweme;
        this.this$0 = horizontalVideoLocalColouring;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HorizontalVideoLocalColouring$fillColor$1(this.$id, this.$aweme, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1678470tfe c1678470tfe = C1678470tfe.LIZ;
            String str = this.$id;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.$aweme);
            ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(this.this$0, 294);
            this.label = 1;
            obj = c1678470tfe.LIZ(listListOf, aLambdaS835S0100000_4, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        if (this.this$0.LIZIZ()) {
            return Unit.INSTANCE;
        }
        this.this$0.LJ(iIntValue, this.$aweme);
        this.this$0.e.setVisibility(0);
        return Unit.INSTANCE;
    }
}
