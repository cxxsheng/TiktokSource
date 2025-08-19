package com.ss.android.ugc.aweme.feed.ui.colouring;

import X.C2293861Ejl;
import X.C2369201Hhz;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.FeedVerticalColouringExperiment;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$targetBitmap$1", f = "VerticalVideoColouring.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class VerticalVideoColouring$fillBottom$targetBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ int $height;
    public int label;
    public final /* synthetic */ VerticalVideoColouring this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalVideoColouring$fillBottom$targetBitmap$1(int i, VerticalVideoColouring verticalVideoColouring, Bitmap bitmap, Continuation<? super VerticalVideoColouring$fillBottom$targetBitmap$1> continuation) {
        super(2, continuation);
        this.$height = i;
        this.this$0 = verticalVideoColouring;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VerticalVideoColouring$fillBottom$targetBitmap$1(this.$height, this.this$0, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapLIZ = null;
            try {
                double height = (this.$height / this.this$0.c.getHeight()) * this.$bitmap.getHeight();
                if (height > this.$bitmap.getHeight() || (i = (int) height) <= 0 || this.$bitmap.getWidth() <= 0) {
                    return null;
                }
                Bitmap bitmap = this.$bitmap;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, bitmap.getHeight() - i, this.$bitmap.getWidth(), i);
                this.this$0.LJ();
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Bitmap bitmapLJFF = C2293861Ejl.LJFF(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, FeedVerticalColouringExperiment.LIZ().getVerticalBlurScale(), FeedVerticalColouringExperiment.LIZ().getVerticalBlurRadius());
                if (bitmapLJFF == null) {
                    return null;
                }
                bitmapLIZ = new C2369201Hhz(bitmapLJFF, 0, (int) (((this.this$0.f / this.$height) * bitmapLJFF.getHeight()) - 1), false, 2).LIZ();
                return bitmapLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.colouring.VerticalVideoColouring$fillBottom$targetBitmap$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                return bitmapLIZ;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
