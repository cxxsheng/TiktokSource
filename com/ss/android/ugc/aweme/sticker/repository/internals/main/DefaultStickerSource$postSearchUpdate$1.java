package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import X.C0MDL;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postSearchUpdate$1", f = "DefaultStickerSource.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DefaultStickerSource$postSearchUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SearchEffectResponseV2 $response;
    public final /* synthetic */ LiveDataWrapper<SearchEffectResponseV2> $successLiveData;
    public int label;
    public final /* synthetic */ DefaultStickerSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultStickerSource$postSearchUpdate$1(SearchEffectResponseV2 searchEffectResponseV2, DefaultStickerSource defaultStickerSource, LiveDataWrapper<SearchEffectResponseV2> liveDataWrapper, Continuation<? super DefaultStickerSource$postSearchUpdate$1> continuation) {
        super(2, continuation);
        this.$response = searchEffectResponseV2;
        this.this$0 = defaultStickerSource;
        this.$successLiveData = liveDataWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultStickerSource$postSearchUpdate$1(this.$response, this.this$0, this.$successLiveData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postSearchUpdate$1$3", f = "DefaultStickerSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postSearchUpdate$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ LiveDataWrapper<SearchEffectResponseV2> $successLiveData;
        public int label;
        public final /* synthetic */ DefaultStickerSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DefaultStickerSource defaultStickerSource, LiveDataWrapper<SearchEffectResponseV2> liveDataWrapper, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = defaultStickerSource;
            this.$successLiveData = liveDataWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$successLiveData, continuation);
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
                this.this$0.LJIL.getValue().setValue(this.$successLiveData);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Effect> arrayList;
        List<Effect> bindEffects;
        List<Effect> collectionList;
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
            SearchEffectModel data = this.$response.getData();
            if (data == null || (arrayList = data.getEffectList()) == null) {
                arrayList = new ArrayList<>();
            }
            List<Effect> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            this.this$0.LIZ.getValue().LIZ("", mutableList);
            SearchEffectModel data2 = this.$response.getData();
            if (data2 != null) {
                data2.setEffectList(mutableList);
            }
            SearchEffectModel data3 = this.$response.getData();
            if (data3 != null && (collectionList = data3.getCollectionList()) != null) {
                this.this$0.LJIIIIZZ(collectionList);
            }
            SearchEffectModel data4 = this.$response.getData();
            if (data4 != null && (bindEffects = data4.getBindEffects()) != null) {
                this.this$0.LJIIZILJ(bindEffects);
            }
            HandlerDispatcher handlerDispatcher = C0MDL.LIZ;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$successLiveData, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
