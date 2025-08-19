package com.ss.android.ugc.aweme.sticker.core;

import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animateImagePathToPreview$1$deferred$1", f = "RecordStickerLogicComponent.kt", i = {}, l = {2507}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecordStickerLogicComponent$animateImagePathToPreview$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Boolean>>, Object> {
    public final /* synthetic */ MediaData $mediaData;
    public final /* synthetic */ String $resizeIndex;
    public final /* synthetic */ Effect $sticker;
    public int label;
    public final /* synthetic */ RecordStickerLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerLogicComponent$animateImagePathToPreview$1$deferred$1(RecordStickerLogicComponent recordStickerLogicComponent, String str, MediaData mediaData, Effect effect, Continuation<? super RecordStickerLogicComponent$animateImagePathToPreview$1$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = recordStickerLogicComponent;
        this.$resizeIndex = str;
        this.$mediaData = mediaData;
        this.$sticker = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordStickerLogicComponent$animateImagePathToPreview$1$deferred$1(this.this$0, this.$resizeIndex, this.$mediaData, this.$sticker, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, Boolean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Boolean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r6 = 1
            if (r0 == 0) goto Lf
            if (r0 != r6) goto L92
            kotlin.ResultKt.throwOnFailure(r10)
        Le:
            return r10
        Lf:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent r0 = r9.this$0
            java.lang.String r0 = r0.H1
            r1.append(r0)
            java.lang.String r0 = "tray"
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r1 = new java.io.File
            r1.<init>(r3)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L39
            r1.mkdirs()
        L39:
            java.lang.String r2 = r9.$resizeIndex
            r8 = 0
            if (r2 == 0) goto L5e
            int r0 = r2.length()
            if (r0 <= 0) goto L5e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = "PixelLoopResize"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ".png"
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r5 != 0) goto L6e
        L5e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = "PixelLoopResize.png"
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L6e:
            com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData r0 = r9.$mediaData
            java.lang.String r4 = r0.LIZ
            if (r4 != 0) goto L76
            java.lang.String r4 = ""
        L76:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r9.$sticker
            X.0Eux r3 = X.C418540GMn.LJJII(r0)
            r0 = 2
            int[] r2 = new int[r0]
            com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData r1 = r9.$mediaData
            int r0 = r1.LJII
            r2[r8] = r0
            int r0 = r1.LJIIIIZZ
            r2[r6] = r0
            r9.label = r6
            java.lang.Object r10 = com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt.LIZLLL(r4, r5, r3, r2, r9)
            if (r10 != r7) goto Le
            return r7
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animateImagePathToPreview$1$deferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
