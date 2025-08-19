package com.ss.android.ugc.aweme.commerce.sdk.feed.module.presenter;

import X.C2264311DdC;
import X.C818410Vwq;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.feed.module.presenter.PhotoLeftProductLoadPresenter$handleSlideImageLoadComplete$1$onCompleted$1", f = "PhotoLeftProductLoadPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PhotoLeftProductLoadPresenter$handleSlideImageLoadComplete$1$onCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public int label;
    public final /* synthetic */ C818410Vwq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoLeftProductLoadPresenter$handleSlideImageLoadComplete$1$onCompleted$1(Bitmap bitmap, C818410Vwq c818410Vwq, Continuation<? super PhotoLeftProductLoadPresenter$handleSlideImageLoadComplete$1$onCompleted$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = c818410Vwq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoLeftProductLoadPresenter$handleSlideImageLoadComplete$1$onCompleted$1(this.$bitmap, this.this$0, continuation);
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
            int iLJIILJJIL = C2264311DdC.LIZIZ.LJIILJJIL(this.$bitmap, new Rect(0, 0, this.$bitmap.getWidth(), this.$bitmap.getHeight()), true);
            float[] fArr = {0.0f, 0.25f, 0.45f};
            ColorUtils.RGBtoHSB(Color.red(iLJIILJJIL), Color.green(iLJIILJJIL), Color.blue(iLJIILJJIL), fArr);
            String hexString = Integer.toHexString(Color.HSVToColor(fArr));
            if (hexString != null && hexString.length() == 8) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                String strSubstring = hexString.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                hexString = StringBuilderCache.release(sb);
            }
            C818410Vwq c818410Vwq = this.this$0;
            Intrinsics.checkNotNull(hexString);
            c818410Vwq.videoItemParams.slidesLynxFontColor = hexString;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
