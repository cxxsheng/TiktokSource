package com.ss.android.ugc.aweme.sticker.slideslip;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.slideslip.CategoryEffectEditSource$postCategoryDataUpdate$2$2", f = "CategoryEffectEditSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CategoryEffectEditSource$postCategoryDataUpdate$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CategoryEffectModel $categoryEffectModel;
    public final /* synthetic */ String $categoryKey;
    public final /* synthetic */ String $extraLiveDataKey;
    public final /* synthetic */ boolean $forceUpdate;
    public final /* synthetic */ Pair<List<Effect>, Boolean> $pinResult;
    public int label;
    public final /* synthetic */ CategoryEffectEditSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategoryEffectEditSource$postCategoryDataUpdate$2$2(Pair<? extends List<? extends Effect>, Boolean> pair, CategoryEffectEditSource categoryEffectEditSource, String str, String str2, CategoryEffectModel categoryEffectModel, boolean z, Continuation<? super CategoryEffectEditSource$postCategoryDataUpdate$2$2> continuation) {
        super(2, continuation);
        this.$pinResult = pair;
        this.this$0 = categoryEffectEditSource;
        this.$extraLiveDataKey = str;
        this.$categoryKey = str2;
        this.$categoryEffectModel = categoryEffectModel;
        this.$forceUpdate = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryEffectEditSource$postCategoryDataUpdate$2$2(this.$pinResult, this.this$0, this.$extraLiveDataKey, this.$categoryKey, this.$categoryEffectModel, this.$forceUpdate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$pinResult.getSecond().booleanValue()) {
                this.this$0.LJJIIJZLJL.getValue().setValue(Boxing.boxBoolean(true));
            }
            String str = this.$extraLiveDataKey;
            if (str == null) {
                str = this.$categoryKey;
            }
            MutableLiveData<LiveDataWrapper<CategoryEffectModel>> mutableLiveDataLJJ = this.this$0.LJJ(str);
            LiveDataWrapper<CategoryEffectModel> liveDataWrapperLJ = LiveDataWrapper.LJ(this.$categoryEffectModel);
            liveDataWrapperLJ.LJ = this.$forceUpdate;
            mutableLiveDataLJJ.setValue(liveDataWrapperLJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
