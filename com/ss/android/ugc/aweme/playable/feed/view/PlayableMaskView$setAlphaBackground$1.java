package com.ss.android.ugc.aweme.playable.feed.view;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView$setAlphaBackground$1", f = "PlayableMaskView.kt", i = {}, l = {576}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PlayableMaskView$setAlphaBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $color;
    public final /* synthetic */ int $drawableHeight;
    public final /* synthetic */ int $drawableWidth;
    public final /* synthetic */ boolean $isSuccess;
    public int label;
    public final /* synthetic */ PlayableMaskView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableMaskView$setAlphaBackground$1(int i, int i2, int i3, boolean z, PlayableMaskView playableMaskView, Continuation<? super PlayableMaskView$setAlphaBackground$1> continuation) {
        super(2, continuation);
        this.$drawableWidth = i;
        this.$drawableHeight = i2;
        this.$color = i3;
        this.$isSuccess = z;
        this.this$0 = playableMaskView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayableMaskView$setAlphaBackground$1(this.$drawableWidth, this.$drawableHeight, this.$color, this.$isSuccess, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView$setAlphaBackground$1$1", f = "PlayableMaskView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView$setAlphaBackground$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<Bitmap> $maskBitmap;
        public final /* synthetic */ Ref.ObjectRef<Bitmap> $originBitmap;
        public int label;
        public final /* synthetic */ PlayableMaskView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PlayableMaskView playableMaskView, Ref.ObjectRef<Bitmap> objectRef, Ref.ObjectRef<Bitmap> objectRef2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = playableMaskView;
            this.$originBitmap = objectRef;
            this.$maskBitmap = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$originBitmap, this.$maskBitmap, continuation);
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
                View containerView = this.this$0.getContainerView();
                if (containerView != null) {
                    containerView.setBackground(new BitmapDrawable((Resources) null, this.$originBitmap.element));
                }
                View maskBackgroundView = this.this$0.getMaskBackgroundView();
                if (maskBackgroundView != null) {
                    maskBackgroundView.setBackground(new BitmapDrawable((Resources) null, this.$maskBitmap.element));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, android.graphics.Bitmap, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.$drawableWidth, this.$drawableHeight, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(this.$color);
            float f = 2.0f;
            if (this.$isSuccess) {
                PlayableMaskView playableMaskView = this.this$0;
                Bitmap bitmap = (Bitmap) objectRef.element;
                playableMaskView.getClass();
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) width, (int) height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                Canvas canvas = new Canvas(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                Paint paint = new Paint();
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                float f2 = height / 686.0f;
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 62, 90, 100, 100});
                List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(48.0f), Float.valueOf(154.0f), Float.valueOf(221.0f), Float.valueOf(301.0f), Float.valueOf(686.0f)});
                int size = listListOf.size();
                while (i2 < size) {
                    float f3 = width / f;
                    int i3 = i2 - 1;
                    float f4 = 255;
                    paint.setShader(new LinearGradient(f3, f2 * ((Number) listListOf2.get(i3)).floatValue(), f3, f2 * ((Number) listListOf2.get(i2)).floatValue(), MathKt__MathJVMKt.roundToInt((((Number) listListOf.get(i3)).floatValue() / 100.0f) * f4) << 24, MathKt__MathJVMKt.roundToInt((((Number) listListOf.get(i2)).floatValue() / 100.0f) * f4) << 24, Shader.TileMode.CLAMP));
                    canvas.drawRect(0.0f, ((Number) listListOf2.get(i3)).floatValue() * f2, width, ((Number) listListOf2.get(i2)).floatValue() * f2, paint);
                    i2++;
                    canvas = canvas;
                    f = 2.0f;
                }
                bitmap.recycle();
                objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.$drawableWidth, this.$drawableHeight, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, "createBitmap(...)");
            objectRef2.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3;
            Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3.eraseColor(ViewCompat.MEASURED_STATE_MASK);
            PlayableMaskView playableMaskView2 = this.this$0;
            Bitmap bitmap2 = (Bitmap) objectRef2.element;
            playableMaskView2.getClass();
            float width2 = bitmap2.getWidth();
            float height2 = bitmap2.getHeight();
            ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) width2, (int) height2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap4, "createBitmap(...)");
            Canvas canvas2 = new Canvas(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap4);
            canvas2.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            Paint paint2 = new Paint();
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            float f5 = width2 / 2.0f;
            paint2.setShader(new LinearGradient(f5, 0.0f, f5, height2, MathKt__MathJVMKt.roundToInt(0.0f) << 24, MathKt__MathJVMKt.roundToInt(178.5f) << 24, Shader.TileMode.CLAMP));
            canvas2.drawRect(0.0f, 0.0f, width2, height2, paint2);
            bitmap2.recycle();
            objectRef2.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap4;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, objectRef, objectRef2, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
