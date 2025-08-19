package com.ss.android.ugc.gamora.recorder.sticker.page;

import X.C0MDL;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.property.FixCategoryEffectListAoobe;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.util.List;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1", f = "CategoryEffectPageSource.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CategoryEffectPageSource$postPanelInfoDataUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PanelInfoModel $panelInfoModel;
    public final /* synthetic */ LiveDataWrapper<PanelInfoModel> $successLiveData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CategoryEffectPageSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryEffectPageSource$postPanelInfoDataUpdate$1(CategoryEffectPageSource categoryEffectPageSource, PanelInfoModel panelInfoModel, LiveDataWrapper<PanelInfoModel> liveDataWrapper, Continuation<? super CategoryEffectPageSource$postPanelInfoDataUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = categoryEffectPageSource;
        this.$panelInfoModel = panelInfoModel;
        this.$successLiveData = liveDataWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CategoryEffectPageSource$postPanelInfoDataUpdate$1 categoryEffectPageSource$postPanelInfoDataUpdate$1 = new CategoryEffectPageSource$postPanelInfoDataUpdate$1(this.this$0, this.$panelInfoModel, this.$successLiveData, continuation);
        categoryEffectPageSource$postPanelInfoDataUpdate$1.L$0 = obj;
        return categoryEffectPageSource$postPanelInfoDataUpdate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$2", f = "CategoryEffectPageSource.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ PanelInfoModel $panelInfoModel;
        public final /* synthetic */ Deferred<Unit> $resolveCategoryEffect;
        public final /* synthetic */ LiveDataWrapper<PanelInfoModel> $successLiveData;
        public int label;
        public final /* synthetic */ CategoryEffectPageSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Deferred<Unit> deferred, CategoryEffectPageSource categoryEffectPageSource, PanelInfoModel panelInfoModel, LiveDataWrapper<PanelInfoModel> liveDataWrapper, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$resolveCategoryEffect = deferred;
            this.this$0 = categoryEffectPageSource;
            this.$panelInfoModel = panelInfoModel;
            this.$successLiveData = liveDataWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$resolveCategoryEffect, this.this$0, this.$panelInfoModel, this.$successLiveData, continuation);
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
                Deferred<Unit> deferred = this.$resolveCategoryEffect;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Lazy lazy = FixCategoryEffectListAoobe.LIZ;
            if (FixCategoryEffectListAoobe.LIZIZ) {
                CategoryEffectPageSource categoryEffectPageSource = this.this$0;
                List<EffectCategoryModel> list = categoryEffectPageSource.LJIIJJI;
                PanelInfoModel panelInfoModel = this.$panelInfoModel;
                synchronized (list) {
                    categoryEffectPageSource.LJJIJIIJI(panelInfoModel);
                }
            } else if (!FixCategoryEffectListAoobe.LIZLLL) {
                this.this$0.LJJIJIIJI(this.$panelInfoModel);
            }
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1(this.$panelInfoModel, this.this$0, null), 3, null);
            HandlerDispatcher handlerDispatcher = C0MDL.LIZ;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(deferredAsync$default, this.this$0, this.$panelInfoModel, this.$successLiveData, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
