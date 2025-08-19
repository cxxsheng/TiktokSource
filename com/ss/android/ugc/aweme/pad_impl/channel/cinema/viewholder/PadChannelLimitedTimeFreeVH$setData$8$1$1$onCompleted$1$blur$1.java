package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder;

import X.C109X;
import X.C2293861Ejl;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.utils.PadChannelToolUtils;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelLimitedTimeFreeVH$setData$8$1$1$onCompleted$1$blur$1", f = "PadChannelLimitedTimeFreeVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadChannelLimitedTimeFreeVH$setData$8$1$1$onCompleted$1$blur$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Drawable>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ int $height;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChannelLimitedTimeFreeVH$setData$8$1$1$onCompleted$1$blur$1(Bitmap bitmap, int i, Continuation<? super PadChannelLimitedTimeFreeVH$setData$8$1$1$onCompleted$1$blur$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$height = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadChannelLimitedTimeFreeVH$setData$8$1$1$onCompleted$1$blur$1(this.$bitmap, this.$height, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Drawable> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int height;
        Bitmap bitmapLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = this.$bitmap;
            int height2 = this.$height;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            try {
                if (bitmap.getHeight() - height2 > 0) {
                    height = bitmap.getHeight() - height2;
                } else {
                    height = 0;
                }
                if (height2 >= bitmap.getHeight()) {
                    height2 = bitmap.getHeight();
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height, bitmap.getWidth(), height2);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Bitmap bitmapLJFF = C2293861Ejl.LJFF(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.04f, 7.0f);
                if (bitmapLJFF != null) {
                    bitmapLIZ = PadChannelToolUtils.LIZ(bitmapLJFF);
                } else {
                    bitmapLIZ = null;
                }
                Drawable drawableLIZ = C2293861Ejl.LIZ(bitmapLIZ);
                bitmap.recycle();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                if (bitmapLJFF != null) {
                    bitmapLJFF.recycle();
                }
                return drawableLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.ut.pad19", "bluhalgra", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ToolUtils#blurHalfGradient:");
                sb.append(e.getMessage());
                C109X.LIZIZ("ToolUtils", StringBuilderCache.release(sb));
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
