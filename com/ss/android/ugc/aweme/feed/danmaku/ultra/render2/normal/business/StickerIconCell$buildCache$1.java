package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XBT;
import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.StickerIconCell$buildCache$1", f = "StickerIconCell.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class StickerIconCell$buildCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ StickerIconCell this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerIconCell$buildCache$1(StickerIconCell stickerIconCell, Continuation<? super StickerIconCell$buildCache$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerIconCell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerIconCell$buildCache$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StickerIconCell stickerIconCell;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                stickerIconCell = (StickerIconCell) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            stickerIconCell = this.this$0;
            C0XBT c0xbt = stickerIconCell.LJII;
            if (c0xbt != null) {
                this.L$0 = stickerIconCell;
                this.label = 1;
                obj = c0xbt.LIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            bitmap = null;
            stickerIconCell.LJIIIZ = bitmap;
            return Unit.INSTANCE;
        }
        bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.this$0.LJIIJ.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        } else {
            bitmap = null;
        }
        stickerIconCell.LJIIIZ = bitmap;
        return Unit.INSTANCE;
    }
}
