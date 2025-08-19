package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import X.C0MDL;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2", f = "DefaultStickerSource.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DefaultStickerSource$postPanelInfoDataUpdate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PanelInfoModel $panelInfoModel;
    public final /* synthetic */ LiveDataWrapper<PanelInfoModel> $successLiveData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DefaultStickerSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultStickerSource$postPanelInfoDataUpdate$2(PanelInfoModel panelInfoModel, DefaultStickerSource defaultStickerSource, LiveDataWrapper<PanelInfoModel> liveDataWrapper, Continuation<? super DefaultStickerSource$postPanelInfoDataUpdate$2> continuation) {
        super(2, continuation);
        this.$panelInfoModel = panelInfoModel;
        this.this$0 = defaultStickerSource;
        this.$successLiveData = liveDataWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultStickerSource$postPanelInfoDataUpdate$2 defaultStickerSource$postPanelInfoDataUpdate$2 = new DefaultStickerSource$postPanelInfoDataUpdate$2(this.$panelInfoModel, this.this$0, this.$successLiveData, continuation);
        defaultStickerSource$postPanelInfoDataUpdate$2.L$0 = obj;
        return defaultStickerSource$postPanelInfoDataUpdate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$1", f = "DefaultStickerSource.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ PanelInfoModel $panelInfoModel;
        public final /* synthetic */ Deferred<CategoryEffectModel> $resolveCategoryEffect;
        public final /* synthetic */ LiveDataWrapper<PanelInfoModel> $successLiveData;
        public int label;
        public final /* synthetic */ DefaultStickerSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Deferred<? extends CategoryEffectModel> deferred, DefaultStickerSource defaultStickerSource, PanelInfoModel panelInfoModel, LiveDataWrapper<PanelInfoModel> liveDataWrapper, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resolveCategoryEffect = deferred;
            this.this$0 = defaultStickerSource;
            this.$panelInfoModel = panelInfoModel;
            this.$successLiveData = liveDataWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$resolveCategoryEffect, this.this$0, this.$panelInfoModel, this.$successLiveData, continuation);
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
                Deferred<CategoryEffectModel> deferred = this.$resolveCategoryEffect;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.LJIIZILJ.setValue(this.$panelInfoModel.getUrlPrefix());
            this.this$0.LJIJJ.getValue().setValue(this.$successLiveData);
            return Unit.INSTANCE;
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
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1(this.$panelInfoModel, this.this$0, null), 3, null);
            HandlerDispatcher handlerDispatcher = C0MDL.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(deferredAsync$default, this.this$0, this.$panelInfoModel, this.$successLiveData, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
