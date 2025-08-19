package com.ss.android.ugc.gamora.recorder.sticker.page;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1", f = "CategoryEffectPageSource.kt", i = {}, l = {76, 94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PanelInfoModel $panelInfoModel;
    public Object L$0;
    public int label;
    public final /* synthetic */ CategoryEffectPageSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1(PanelInfoModel panelInfoModel, CategoryEffectPageSource categoryEffectPageSource, Continuation<? super CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1> continuation) {
        super(2, continuation);
        this.$panelInfoModel = panelInfoModel;
        this.this$0 = categoryEffectPageSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1(this.$panelInfoModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1$1", f = "CategoryEffectPageSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ PanelInfoModel $panelInfoModel;
        public int label;
        public final /* synthetic */ CategoryEffectPageSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PanelInfoModel panelInfoModel, CategoryEffectPageSource categoryEffectPageSource, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$panelInfoModel = panelInfoModel;
            this.this$0 = categoryEffectPageSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$panelInfoModel, this.this$0, continuation);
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
                List<EffectCategoryModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.$panelInfoModel.getCategoryList());
                this.this$0.LJJIJL.getValue().LIZIZ(mutableList);
                this.$panelInfoModel.setCategoryList(mutableList);
                ((LiveData) this.this$0.LJIJI.getValue()).setValue(mutableList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L14
            if (r0 == r6) goto L2c
            if (r0 != r7) goto L7e
            kotlin.ResultKt.throwOnFailure(r9)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.android.HandlerDispatcher r4 = X.C0MDL.LIZ
            com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1$1 r3 = new com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1$1
            com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel r2 = r8.$panelInfoModel
            com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource r1 = r8.this$0
            r0 = 0
            r3.<init>(r2, r1, r0)
            r8.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r8)
            if (r0 != r5) goto L2f
            return r5
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)
        L2f:
            boolean r0 = com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment.panelInfoRequestMerge()
            if (r0 == 0) goto L11
            com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel r0 = r8.$panelInfoModel
            com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel r4 = r0.getCategoryEffectModel()
            if (r4 == 0) goto L11
            com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource r3 = r8.this$0
            java.util.List r0 = r4.getCollectEffects()
            r3.LJIIIIZZ(r0)
            java.util.List r0 = r4.getBindEffects()
            r3.LJIIZILJ(r0)
            java.util.Map<java.lang.String, java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>> r2 = r3.LJIIL
            java.lang.String r1 = r4.getCategoryKey()
            java.util.List r0 = r4.getEffects()
            r2.put(r1, r0)
            java.lang.String r1 = r4.getCategoryKey()
            java.lang.String r0 = r3.LJJIFFI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L72
            boolean r0 = X.C414580G7h.LIZ
            if (r0 == 0) goto L72
            boolean r0 = r3.LJIJ
            if (r0 != 0) goto L11
            r3.LJIJ = r6
        L72:
            r8.L$0 = r4
            r8.label = r7
            r0 = 0
            java.lang.Object r0 = r3.LJJIIZ(r4, r0, r8)
            if (r0 != r5) goto L11
            return r5
        L7e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource$postPanelInfoDataUpdate$1$resolveCategoryEffect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
