package com.bytedance.oscar.common.screen;

import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.oscar.common.screen.ScreenUtils$getScreenShotV1$1", f = "ScreenUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ScreenUtils$getScreenShotV1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2 $callback;
    public final /* synthetic */ Window $window;
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ ScreenUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenUtils$getScreenShotV1$1(ScreenUtils screenUtils, Window window, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenUtils;
        this.$window = window;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenUtils$getScreenShotV1$1 screenUtils$getScreenShotV1$1 = new ScreenUtils$getScreenShotV1$1(this.this$0, this.$window, this.$callback, continuation);
        screenUtils$getScreenShotV1$1.p$ = (CoroutineScope) obj;
        return screenUtils$getScreenShotV1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.$window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "it.decorView");
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(true);
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheQuality(524288);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.scr1.ScreenUtils$getScreenShotV1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                this.$callback.invoke(null, Boxing.boxLong(jCurrentTimeMillis));
                LLog.LJIIIZ.getClass();
                LLog.LJFF("ScreenUtils", th, "screenShot failed", new Object[0]);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() != 0 && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() != 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getDrawingCache(), RangesKt___RangesKt.coerceAtLeast((int) Math.ceil(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() * 1.0d), 1), RangesKt___RangesKt.coerceAtLeast((int) Math.ceil(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() * 1.0d), 1), false);
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(false);
                this.$callback.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, Boxing.boxLong(jCurrentTimeMillis));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("screenShot success, scale=");
                sb.append(1.0d);
                sb.append(", maxArea=");
                sb.append(this.this$0.LIZ);
                LLog.LIZIZ("ScreenUtils", StringBuilderCache.release(sb), new Object[0]);
                return Unit.INSTANCE;
            }
            this.$callback.invoke(null, Boxing.boxLong(jCurrentTimeMillis));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
