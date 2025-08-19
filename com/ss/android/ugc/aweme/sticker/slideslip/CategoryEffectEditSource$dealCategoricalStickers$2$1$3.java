package com.ss.android.ugc.aweme.sticker.slideslip;

import X.C414580G7h;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.slideslip.CategoryEffectEditSource$dealCategoricalStickers$2$1$3", f = "CategoryEffectEditSource.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CategoryEffectEditSource$dealCategoricalStickers$2$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $extraLiveDataKey;
    public final /* synthetic */ CategoryEffectModel $it;
    public int label;
    public final /* synthetic */ CategoryEffectEditSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryEffectEditSource$dealCategoricalStickers$2$1$3(CategoryEffectModel categoryEffectModel, CategoryEffectEditSource categoryEffectEditSource, String str, Continuation<? super CategoryEffectEditSource$dealCategoricalStickers$2$1$3> continuation) {
        super(2, continuation);
        this.$it = categoryEffectModel;
        this.this$0 = categoryEffectEditSource;
        this.$extraLiveDataKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryEffectEditSource$dealCategoricalStickers$2$1$3(this.$it, this.this$0, this.$extraLiveDataKey, continuation);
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
            if (Intrinsics.areEqual(this.$it.getCategoryKey(), this.this$0.LJJIFFI()) && C414580G7h.LIZ) {
                CategoryEffectEditSource categoryEffectEditSource = this.this$0;
                if (categoryEffectEditSource.LJIJ) {
                    return Unit.INSTANCE;
                }
                categoryEffectEditSource.LJIJ = true;
            }
            CategoryEffectEditSource categoryEffectEditSource2 = this.this$0;
            CategoryEffectModel categoryEffectModel = this.$it;
            String str = this.$extraLiveDataKey;
            this.label = 1;
            if (categoryEffectEditSource2.LJJIJ(categoryEffectModel, false, str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
