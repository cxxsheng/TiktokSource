package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import X.C0G78;
import X.C699290ROi;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$2$1$1$1", f = "DefaultStickerSource.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DefaultStickerSource$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C0G78> $filterList;
    public final /* synthetic */ CategoryEffectModel $this_run;
    public int label;
    public final /* synthetic */ DefaultStickerSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultStickerSource$2$1$1$1(DefaultStickerSource defaultStickerSource, CategoryEffectModel categoryEffectModel, List<? extends C0G78> list, Continuation<? super DefaultStickerSource$2$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultStickerSource;
        this.$this_run = categoryEffectModel;
        this.$filterList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultStickerSource$2$1$1$1(this.this$0, this.$this_run, this.$filterList, continuation);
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
            DefaultStickerSource defaultStickerSource = this.this$0;
            CategoryEffectModel categoryEffectModel = this.$this_run;
            List<C0G78> list = this.$filterList;
            Intrinsics.checkNotNull(list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj2 : list) {
                obj2.getClass();
                arrayList.add(Boxing.boxBoolean(obj2 instanceof C699290ROi));
            }
            boolean zContains = arrayList.contains(Boxing.boxBoolean(true));
            this.label = 1;
            if (defaultStickerSource.LJJIIZ(categoryEffectModel, zContains, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
