package com.ss.android.ugc.aweme.pad_impl.channel.common.card.controller;

import android.net.Uri;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.card.controller.PadChannelCardControllerKt$displayOpt$1", f = "PadChannelCardController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadChannelCardControllerKt$displayOpt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $data;
    public final /* synthetic */ SmartImageView $imageView;
    public final /* synthetic */ LightenImageRequestBuilder $this_displayOpt;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChannelCardControllerKt$displayOpt$1(LightenImageRequestBuilder lightenImageRequestBuilder, SmartImageView smartImageView, Object obj, Continuation<? super PadChannelCardControllerKt$displayOpt$1> continuation) {
        super(2, continuation);
        this.$this_displayOpt = lightenImageRequestBuilder;
        this.$imageView = smartImageView;
        this.$data = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadChannelCardControllerKt$displayOpt$1(this.$this_displayOpt, this.$imageView, this.$data, continuation);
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
            final LightenImageRequestBuilder lightenImageRequestBuilder = this.$this_displayOpt;
            final SmartImageView smartImageView = this.$imageView;
            final Object obj2 = this.$data;
            lightenImageRequestBuilder.loadBitmap(new ImageLoadListener() { // from class: X.0hOV
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    C10CT.LIZIZ.onCoverEvent(obj2, lightenImageRequestBuilder.LIZ, null, null, -1, false, "cancel");
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    C10CT c10ct = C10CT.LIZIZ;
                    Object obj3 = obj2;
                    Uri uri = lightenImageRequestBuilder.LIZ;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    c10ct.onCoverEvent(obj3, uri, null, null, -1, false, message);
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCompleted(android.graphics.Bitmap r10) {
                    /*
                        r9 = this;
                        X.C1275970jCS.LIZ(r10)
                        com.bytedance.lighten.loader.SmartImageView r2 = r2
                        com.bytedance.lighten.core.LightenImageRequestBuilder r0 = r1
                        com.bytedance.lighten.core.ScaleType r0 = r0.LJJI
                        if (r0 == 0) goto L4a
                        int[] r1 = X.C1206550hOU.LIZ
                        int r0 = r0.ordinal()
                        r1 = r1[r0]
                        r0 = 1
                        if (r1 == r0) goto L47
                        r0 = 2
                        if (r1 != r0) goto L4a
                        android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
                    L1b:
                        r2.setScaleType(r0)
                        com.bytedance.lighten.loader.SmartImageView r0 = r2
                        r0.setImageBitmap(r10)
                        X.10CT r1 = X.C10CT.LIZIZ
                        java.lang.Object r2 = r3
                        com.bytedance.lighten.core.LightenImageRequestBuilder r0 = r1
                        android.net.Uri r3 = r0.LIZ
                        r8 = 0
                        if (r10 == 0) goto L44
                        int r0 = r10.getWidth()
                        java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                        int r0 = r10.getHeight()
                        java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                    L3e:
                        r7 = 1
                        r6 = -1
                        r1.onCoverEvent(r2, r3, r4, r5, r6, r7, r8)
                        return
                    L44:
                        r4 = r8
                        r5 = r8
                        goto L3e
                    L47:
                        android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_START
                        goto L1b
                    L4a:
                        android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.CENTER_CROP
                        goto L1b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1206560hOV.onCompleted(android.graphics.Bitmap):void");
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
