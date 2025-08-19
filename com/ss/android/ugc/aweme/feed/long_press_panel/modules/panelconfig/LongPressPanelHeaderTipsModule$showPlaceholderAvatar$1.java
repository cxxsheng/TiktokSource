package com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1", f = "LongPressPanelHeaderTipsModule.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LongPressPanelHeaderTipsModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1(LongPressPanelHeaderTipsModule longPressPanelHeaderTipsModule, Continuation<? super LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1> continuation) {
        super(2, continuation);
        this.this$0 = longPressPanelHeaderTipsModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1$1", f = "LongPressPanelHeaderTipsModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bitmap $placeholder;
        public int label;
        public final /* synthetic */ LongPressPanelHeaderTipsModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LongPressPanelHeaderTipsModule longPressPanelHeaderTipsModule, Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = longPressPanelHeaderTipsModule;
            this.$placeholder = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$placeholder, continuation);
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
                ImageView imageView = this.this$0.j;
                if (imageView != null) {
                    imageView.setImageBitmap(this.$placeholder);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0069 A[PHI: r6
      0x0069: PHI (r6v1 android.graphics.Bitmap) = (r6v0 android.graphics.Bitmap), (r6v3 android.graphics.Bitmap) binds: [B:9:0x0018, B:11:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r7 = 1
            if (r0 == 0) goto L11
            if (r0 != r7) goto L7e
            kotlin.ResultKt.throwOnFailure(r15)
        Le:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L11:
            kotlin.ResultKt.throwOnFailure(r15)
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule r4 = r14.this$0
            android.graphics.Bitmap r6 = r4.i
            if (r6 != 0) goto L69
            java.lang.String r0 = "#EDEDED"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r9 = 0
            int r0 = r4.k
            float r1 = (float) r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            java.lang.Float r11 = java.lang.Float.valueOf(r1)
            int r0 = r4.k
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r4.k
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r13 = kotlin.TuplesKt.to(r1, r0)
            r10 = r9
            r12 = r9
            android.graphics.drawable.GradientDrawable r6 = X.C299240BhP.LIZLLL(r7, r8, r9, r10, r11, r12, r13)
            r0 = 3
            android.graphics.Bitmap[] r3 = new android.graphics.Bitmap[r0]
            r2 = 0
            r1 = 7
            android.graphics.Bitmap r0 = X.C1077180e1p.LJ(r6, r2, r2, r1)
            r3[r2] = r0
            android.graphics.Bitmap r0 = X.C1077180e1p.LJ(r6, r2, r2, r1)
            r3[r7] = r0
            android.graphics.Bitmap r1 = X.C1077180e1p.LJ(r6, r2, r2, r1)
            r0 = 2
            r3[r0] = r1
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r3)
            android.graphics.Bitmap r6 = r4.LJJIL(r0)
            r4.i = r6
            if (r6 == 0) goto Le
        L69:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1$1 r2 = new com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1$1
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule r1 = r14.this$0
            r0 = 0
            r2.<init>(r1, r6, r0)
            r14.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r14)
            if (r0 != r5) goto Le
            return r5
        L7e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$showPlaceholderAvatar$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
