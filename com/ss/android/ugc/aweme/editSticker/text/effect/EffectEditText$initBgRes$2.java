package com.ss.android.ugc.aweme.editSticker.text.effect;

import X.C1761060vor;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import com.bytedance.jedi.arch.Tuple4;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextBgConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.text.effect.EffectEditText$initBgRes$2", f = "EffectEditText.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class EffectEditText$initBgRes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InnerEffectTextConfig $finalConfig;
    public int label;
    public final /* synthetic */ C1761060vor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectEditText$initBgRes$2(InnerEffectTextConfig innerEffectTextConfig, C1761060vor c1761060vor, Continuation<? super EffectEditText$initBgRes$2> continuation) {
        super(2, continuation);
        this.$finalConfig = innerEffectTextConfig;
        this.this$0 = c1761060vor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectEditText$initBgRes$2(this.$finalConfig, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.text.effect.EffectEditText$initBgRes$2$2", f = "EffectEditText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.editSticker.text.effect.EffectEditText$initBgRes$2$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ArrayList<Tuple4<InnerEffectTextBgConfig, Bitmap, NinePatch, Rect>> $finalBgList;
        public final /* synthetic */ InnerEffectTextConfig $finalConfig;
        public int label;
        public final /* synthetic */ C1761060vor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InnerEffectTextConfig innerEffectTextConfig, C1761060vor c1761060vor, ArrayList<Tuple4<InnerEffectTextBgConfig, Bitmap, NinePatch, Rect>> arrayList, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$finalConfig = innerEffectTextConfig;
            this.this$0 = c1761060vor;
            this.$finalBgList = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$finalConfig, this.this$0, this.$finalBgList, continuation);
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
                if (Intrinsics.areEqual(this.$finalConfig, this.this$0.getInnerTextConfig())) {
                    ((ArrayList) this.this$0.e).clear();
                    ((ArrayList) this.this$0.e).addAll(this.$finalBgList);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0028 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r7 = 1
            if (r0 == 0) goto L11
            if (r0 != r7) goto Lee
            kotlin.ResultKt.throwOnFailure(r14)
        Le:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L11:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig r0 = r13.$finalConfig
            r4 = 0
            if (r0 == 0) goto Lda
            java.util.List r0 = r0.getBgConfigs()
            if (r0 == 0) goto Lda
            java.util.Iterator r12 = r0.iterator()
        L28:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lda
            java.lang.Object r8 = r12.next()
            com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextBgConfig r8 = (com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextBgConfig) r8
            java.lang.String r0 = r8.getBgName()     // Catch: java.lang.Exception -> L9e
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0)     // Catch: java.lang.Exception -> L9e
            boolean r0 = r8.isNinePatch()     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto Lc8
            X.0vot r9 = X.C1761070vos.LIZIZ()     // Catch: java.lang.Exception -> L9c
            java.util.List<com.ss.android.ugc.aweme.editSticker.text.bean.NinePatchDiv> r1 = r9.LIZ     // Catch: java.lang.Exception -> L9c
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch r0 = r8.getNinePatchInfo()     // Catch: java.lang.Exception -> L9c
            java.util.List r0 = r0.getDivX()     // Catch: java.lang.Exception -> L9c
            r1.addAll(r0)     // Catch: java.lang.Exception -> L9c
            java.util.List<com.ss.android.ugc.aweme.editSticker.text.bean.NinePatchDiv> r1 = r9.LIZIZ     // Catch: java.lang.Exception -> L9c
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch r0 = r8.getNinePatchInfo()     // Catch: java.lang.Exception -> L9c
            java.util.List r0 = r0.getDivY()     // Catch: java.lang.Exception -> L9c
            r1.addAll(r0)     // Catch: java.lang.Exception -> L9c
            android.graphics.Rect r11 = new android.graphics.Rect     // Catch: java.lang.Exception -> L9c
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch r0 = r8.getNinePatchInfo()     // Catch: java.lang.Exception -> L9c
            int r10 = r0.getPaddingLeft()     // Catch: java.lang.Exception -> L9c
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch r0 = r8.getNinePatchInfo()     // Catch: java.lang.Exception -> L9c
            int r2 = r0.getPaddingTop()     // Catch: java.lang.Exception -> L9c
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch r0 = r8.getNinePatchInfo()     // Catch: java.lang.Exception -> L9c
            int r1 = r0.getPaddingRight()     // Catch: java.lang.Exception -> L9c
            com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch r0 = r8.getNinePatchInfo()     // Catch: java.lang.Exception -> L9c
            int r0 = r0.getPaddingBottom()     // Catch: java.lang.Exception -> L9c
            r11.<init>(r10, r2, r1, r0)     // Catch: java.lang.Exception -> L9c
            r9.LIZJ = r11     // Catch: java.lang.Exception -> L9c
            int r1 = r3.getWidth()     // Catch: java.lang.Exception -> L9c
            int r0 = r3.getHeight()     // Catch: java.lang.Exception -> L9c
            X.C1761070vos.LIZ(r9, r1, r0)     // Catch: java.lang.Exception -> L9c
            android.graphics.NinePatch r2 = new android.graphics.NinePatch     // Catch: java.lang.Exception -> L9c
            byte[] r0 = r9.LIZ()     // Catch: java.lang.Exception -> L9c
            r2.<init>(r3, r0, r4)     // Catch: java.lang.Exception -> L9c
            goto Lc9
        L9c:
            r10 = move-exception
            goto La0
        L9e:
            r10 = move-exception
            r3 = r4
        La0:
            java.lang.String r9 = "c.s.a.u.aw.edi1.tex.ef.EffectEditText$initBgRes$2"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r9, r2, r1, r0)
            X.0T1D r2 = X.C728670SbO.LIZIZ()
            if (r2 == 0) goto Lc8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "EffectEditText"
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r10)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r0)
        Lc8:
            r2 = r4
        Lc9:
            if (r3 == 0) goto L28
            com.bytedance.jedi.arch.Tuple4 r1 = new com.bytedance.jedi.arch.Tuple4
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.<init>(r8, r3, r2, r0)
            r5.add(r1)
            goto L28
        Lda:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            com.ss.android.ugc.aweme.editSticker.text.effect.EffectEditText$initBgRes$2$2 r2 = new com.ss.android.ugc.aweme.editSticker.text.effect.EffectEditText$initBgRes$2$2
            com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig r1 = r13.$finalConfig
            X.0vor r0 = r13.this$0
            r2.<init>(r1, r0, r5, r4)
            r13.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r13)
            if (r0 != r6) goto Le
            return r6
        Lee:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editSticker.text.effect.EffectEditText$initBgRes$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
