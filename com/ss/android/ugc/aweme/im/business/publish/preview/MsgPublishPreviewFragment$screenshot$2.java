package com.ss.android.ugc.aweme.im.business.publish.preview;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment$screenshot$2", f = "MsgPublishPreviewFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {585}, m = "invokeSuspend", n = {"recyclerView", "outBitmap", "bitmapWidth", "bitmapHeight", "needRetry", "compressRatio", "compressedWidth", "compressedHeight"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "F$0", "I$3", "I$4"})
/* loaded from: classes5.dex */
public final class MsgPublishPreviewFragment$screenshot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public float F$0;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ MsgPublishPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgPublishPreviewFragment$screenshot$2(MsgPublishPreviewFragment msgPublishPreviewFragment, Continuation<? super MsgPublishPreviewFragment$screenshot$2> continuation) {
        super(2, continuation);
        this.this$0 = msgPublishPreviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgPublishPreviewFragment$screenshot$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* renamed from: com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment$screenshot$2$2, reason: invalid class name */
    /* loaded from: classes17.dex */
    public /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, MsgPublishPreviewFragment.class, "showErrorToast", "showErrorToast(Ljava/lang/String;)Lcom/bytedance/dux/toast/IDuxToastOperation;", 8);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((MsgPublishPreviewFragment) this.receiver).TV(null);
        }
    }

    /* JADX WARN: Path cross not found for [B:25:0x0083, B:18:0x0062], limit reached: 88 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0180  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment$screenshot$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
