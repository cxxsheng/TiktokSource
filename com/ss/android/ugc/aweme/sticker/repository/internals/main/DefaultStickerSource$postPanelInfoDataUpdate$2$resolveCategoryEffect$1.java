package com.ss.android.ugc.aweme.sticker.repository.internals.main;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1", f = "DefaultStickerSource.kt", i = {}, l = {451, 467}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CategoryEffectModel>, Object> {
    public final /* synthetic */ PanelInfoModel $panelInfoModel;
    public Object L$0;
    public int label;
    public final /* synthetic */ DefaultStickerSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1(PanelInfoModel panelInfoModel, DefaultStickerSource defaultStickerSource, Continuation<? super DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1> continuation) {
        super(2, continuation);
        this.$panelInfoModel = panelInfoModel;
        this.this$0 = defaultStickerSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1(this.$panelInfoModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CategoryEffectModel> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1$1", f = "DefaultStickerSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ PanelInfoModel $panelInfoModel;
        public int label;
        public final /* synthetic */ DefaultStickerSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PanelInfoModel panelInfoModel, DefaultStickerSource defaultStickerSource, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$panelInfoModel = panelInfoModel;
            this.this$0 = defaultStickerSource;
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
                this.this$0.LIZLLL.getValue().LIZIZ(mutableList);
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
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r8 = 0
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L15
            if (r0 == r6) goto L2c
            if (r0 != r7) goto L7e
            java.lang.Object r8 = r9.L$0
            kotlin.ResultKt.throwOnFailure(r10)
        L14:
            return r8
        L15:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDL.LIZ
            com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1$1 r2 = new com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1$1
            com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel r1 = r9.$panelInfoModel
            com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource r0 = r9.this$0
            r2.<init>(r1, r0, r8)
            r9.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r9)
            if (r0 != r5) goto L2f
            return r5
        L2c:
            kotlin.ResultKt.throwOnFailure(r10)
        L2f:
            com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel r0 = r9.$panelInfoModel
            com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel r4 = r0.getCategoryEffectModel()
            if (r4 == 0) goto L14
            com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource r3 = r9.this$0
            java.util.List r0 = r4.getCollectEffects()
            r3.LJIIIIZZ(r0)
            java.util.List r0 = r4.getBindEffects()
            r3.LJIIZILJ(r0)
            java.util.Map<java.lang.String, java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>> r2 = r3.LJIIL
            java.lang.String r1 = r4.getCategoryKey()
            java.util.List r0 = r4.getEffects()
            if (r0 != 0) goto L57
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L57:
            r2.put(r1, r0)
            java.lang.String r1 = r4.getCategoryKey()
            java.lang.String r0 = r3.LJJIFFI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L72
            boolean r0 = X.C414580G7h.LIZ
            if (r0 == 0) goto L72
            boolean r0 = r3.LJIJ
            if (r0 != 0) goto L86
            r3.LJIJ = r6
        L72:
            r9.L$0 = r4
            r9.label = r7
            r0 = 0
            java.lang.Object r0 = r3.LJJIIZ(r4, r0, r9)
            if (r0 != r5) goto L86
            return r5
        L7e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L86:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource$postPanelInfoDataUpdate$2$resolveCategoryEffect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
