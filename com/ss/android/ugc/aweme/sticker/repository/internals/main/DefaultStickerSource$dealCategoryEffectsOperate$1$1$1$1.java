package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import X.C0MDL;
import X.InterfaceC414550G7e;
import X.InterfaceC414880G8l;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$dealCategoryEffectsOperate$1$1$1$1", f = "DefaultStickerSource.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DefaultStickerSource$dealCategoryEffectsOperate$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC414550G7e $it;
    public final /* synthetic */ CategoryEffectModel $model;
    public int label;
    public final /* synthetic */ DefaultStickerSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultStickerSource$dealCategoryEffectsOperate$1$1$1$1(CategoryEffectModel categoryEffectModel, InterfaceC414550G7e interfaceC414550G7e, DefaultStickerSource defaultStickerSource, Continuation<? super DefaultStickerSource$dealCategoryEffectsOperate$1$1$1$1> continuation) {
        super(2, continuation);
        this.$model = categoryEffectModel;
        this.$it = interfaceC414550G7e;
        this.this$0 = defaultStickerSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultStickerSource$dealCategoryEffectsOperate$1$1$1$1(this.$model, this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$dealCategoryEffectsOperate$1$1$1$1$3", f = "DefaultStickerSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$dealCategoryEffectsOperate$1$1$1$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC414550G7e $it;
        public final /* synthetic */ CategoryEffectModel $model;
        public int label;
        public final /* synthetic */ DefaultStickerSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DefaultStickerSource defaultStickerSource, InterfaceC414550G7e interfaceC414550G7e, CategoryEffectModel categoryEffectModel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = defaultStickerSource;
            this.$it = interfaceC414550G7e;
            this.$model = categoryEffectModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$it, this.$model, continuation);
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
                this.this$0.LJJ(this.$it.LIZIZ()).setValue(LiveDataWrapper.LJ(this.$model));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            ArrayList arrayList = new ArrayList(this.$model.getEffects());
            Iterator<T> it = this.$it.LIZ().iterator();
            while (it.hasNext()) {
                ((InterfaceC414880G8l) it.next()).LIZ();
            }
            Map<String, List<Effect>> map = this.this$0.LJIIL;
            String strLIZIZ = this.$it.LIZIZ();
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (hashSet.add(((Effect) next).getEffectId())) {
                    arrayList2.add(next);
                }
            }
            map.put(strLIZIZ, arrayList2);
            CategoryEffectModel categoryEffectModel = this.$model;
            List<? extends Effect> arrayList3 = (List) ((LinkedHashMap) this.this$0.LJIIL).get(this.$it.LIZIZ());
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
            }
            categoryEffectModel.setEffects(arrayList3);
            HandlerDispatcher handlerDispatcher = C0MDL.LIZ;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$it, this.$model, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
