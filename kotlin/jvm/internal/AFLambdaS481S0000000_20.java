package kotlin.jvm.internal;

import X.C1393100mFN;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.TransparentCircleIconView;
import com.ss.android.ugc.gamora.editor.beauty.view.EditBeautyContentView;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import my.maya.sdk.xrtc.business.effect.XRBeautyContentView;

/* loaded from: classes14.dex */
public class AFLambdaS481S0000000_20 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(13);
    public final int $t;

    public static AFLambdaS481S0000000_20 get$arr$(int i) {
        AFLambdaS481S0000000_20 aFLambdaS481S0000000_20 = (AFLambdaS481S0000000_20) arr$.get(i);
        if (aFLambdaS481S0000000_20 != null) {
            return aFLambdaS481S0000000_20;
        }
        arr$.compareAndSet(i, null, new AFLambdaS481S0000000_20(i));
        return (AFLambdaS481S0000000_20) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS481S0000000_20(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        Context context = (Context) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        C1393100mFN beautyPanelConfig = (C1393100mFN) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(beautyPanelConfig, "beautyPanelConfig");
        return new EditBeautyContentView(context, viewGroup, beautyPanelConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        Context context = (Context) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        C1393100mFN beautyPanelConfig = (C1393100mFN) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(beautyPanelConfig, "beautyPanelConfig");
        return new XRBeautyContentView(context, viewGroup, beautyPanelConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((ViewGroup) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((C1393100mFN) obj3, "<unused var>");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        TransparentCircleIconView transparentCircleIconView = (TransparentCircleIconView) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter(transparentCircleIconView, "transparentCircleIconView");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float width = (float) (transparentCircleIconView.getWidth() / 2.0d);
        canvas.drawCircle(width - 40.0f, width, width, paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        TransparentCircleIconView view = (TransparentCircleIconView) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawRect(0.0f, UtilityKotlinExtentionsKt.LJIIIZ(11), view.getWidth(), UtilityKotlinExtentionsKt.LJIIIZ(13), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter((TransparentCircleIconView) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawCircle(UtilityKotlinExtentionsKt.LJIIIZ(20), UtilityKotlinExtentionsKt.LJIIIZ(19), UtilityKotlinExtentionsKt.LJIIIZ(8), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter((TransparentCircleIconView) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawCircle(UtilityKotlinExtentionsKt.LJIIIZ(21), UtilityKotlinExtentionsKt.LJIIIZ(12), UtilityKotlinExtentionsKt.LJIIIZ(8), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter((TransparentCircleIconView) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawCircle(UtilityKotlinExtentionsKt.LJIIIZ(14), UtilityKotlinExtentionsKt.LJIIIZ(19), UtilityKotlinExtentionsKt.LJIIIZ(8), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        TransparentCircleIconView view = (TransparentCircleIconView) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawRect(0.0f, UtilityKotlinExtentionsKt.LJIIIZ(11), view.getWidth(), UtilityKotlinExtentionsKt.LJIIIZ(13), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        TransparentCircleIconView view = (TransparentCircleIconView) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float f = 12;
        canvas.drawCircle(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(19), UtilityKotlinExtentionsKt.LJIIIZ(8), paint);
        canvas.drawRect(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(11), view.getWidth(), UtilityKotlinExtentionsKt.LJIIIZ(13), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        TransparentCircleIconView view = (TransparentCircleIconView) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float f = 13;
        canvas.drawCircle(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(12), UtilityKotlinExtentionsKt.LJIIIZ(8), paint);
        canvas.drawRect(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(4), view.getWidth(), UtilityKotlinExtentionsKt.LJIIIZ(6), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        TransparentCircleIconView view = (TransparentCircleIconView) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float f = 18;
        canvas.drawCircle(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(19), UtilityKotlinExtentionsKt.LJIIIZ(8), paint);
        canvas.drawRect(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(11), view.getWidth(), UtilityKotlinExtentionsKt.LJIIIZ(13), paint);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS481S0000000_20 aFLambdaS481S0000000_20, Object obj, Object obj2, Object obj3) {
        TransparentCircleIconView view = (TransparentCircleIconView) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float f = 19;
        canvas.drawCircle(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(12), UtilityKotlinExtentionsKt.LJIIIZ(8), paint);
        canvas.drawRect(UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(4), view.getWidth(), UtilityKotlinExtentionsKt.LJIIIZ(6), paint);
        return Unit.INSTANCE;
    }
}
