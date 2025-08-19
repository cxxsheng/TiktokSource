package kotlin.jvm.internal;

import X.C04B6;
import X.C04B7;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagImages;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS2S0103000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public int i3;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0103000_1 aLambdaS2S0103000_1, Object obj) {
        long numberInterval;
        long numberDuration;
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        if (aLambdaS2S0103000_1.i2 == aLambdaS2S0103000_1.i3 - 1) {
            numberInterval = ((FlipNumberView) aLambdaS2S0103000_1.l0).getNumberInterval();
        } else {
            numberInterval = (aLambdaS2S0103000_1.i1 + r1) * ((FlipNumberView) aLambdaS2S0103000_1.l0).getNumberInterval();
        }
        setText.setStartDelay(numberInterval);
        if (aLambdaS2S0103000_1.i2 == aLambdaS2S0103000_1.i3 - 1) {
            numberDuration = ((FlipNumberView) aLambdaS2S0103000_1.l0).getMaxNumberDuration();
        } else {
            numberDuration = ((FlipNumberView) aLambdaS2S0103000_1.l0).getNumberDuration();
        }
        setText.setDuration(numberDuration);
        setText.setInterpolator(((FlipNumberView) aLambdaS2S0103000_1.l0).getNumberInterpolator());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0103000_1 aLambdaS2S0103000_1, Object obj) {
        List bitmapList = (List) obj;
        Intrinsics.checkNotNullParameter(bitmapList, "bitmapList");
        int i = aLambdaS2S0103000_1.i2;
        int size = i + ((i - aLambdaS2S0103000_1.i3) * (bitmapList.size() - 1));
        int i2 = aLambdaS2S0103000_1.i2 + (aLambdaS2S0103000_1.i1 * 2);
        Context context = ((TemplateTagImages) aLambdaS2S0103000_1.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C04B6 c04b6 = new C04B6(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04b6, new ViewGroup.LayoutParams(size, i2));
        ((TemplateTagImages) aLambdaS2S0103000_1.l0).addView(c04b6);
        C04B7 c04b7 = new C04B7(bitmapList, aLambdaS2S0103000_1.i1, aLambdaS2S0103000_1.i2, aLambdaS2S0103000_1.i3);
        List<Bitmap> list = c04b6.b;
        int i3 = 0;
        if (list != null && !((ArrayList) list).isEmpty()) {
            C04B6.LIZ(list);
            c04b6.b = null;
        }
        List<Bitmap> list2 = c04b7.LIZLLL;
        if (!list2.isEmpty()) {
            c04b6.b = new ArrayList();
            for (Object obj2 : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Bitmap bitmap = (Bitmap) obj2;
                if (i3 == 0) {
                    List<Bitmap> list3 = c04b6.b;
                    if (list3 != null) {
                        ((ArrayList) list3).add(i3, C04B6.LIZIZ(bitmap, c04b7));
                    }
                } else {
                    List<Bitmap> list4 = c04b6.b;
                    if (list4 != null) {
                        Bitmap bitmapLIZIZ = C04B6.LIZIZ(bitmap, c04b7);
                        int i5 = c04b7.LIZ;
                        int i6 = c04b7.LIZIZ;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i5, i5, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        Paint paint = new Paint();
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint.setShader(new BitmapShader(bitmapLIZIZ, tileMode, tileMode));
                        float f = i5;
                        float f2 = f / 2.0f;
                        canvas.drawCircle(f2, f2, f2, paint);
                        paint.reset();
                        paint.setAntiAlias(true);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                        float f3 = f / 2;
                        canvas.drawCircle(i6 - f3, f3, c04b7.LIZJ + f3, paint);
                        ((ArrayList) list4).add(i3, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    }
                }
                i3 = i4;
            }
            c04b6.a = c04b7;
            c04b6.invalidate();
        }
        ((TemplateTagImages) aLambdaS2S0103000_1.l0).a = c04b6;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0103000_1(int i, int i2, FlipNumberView flipNumberView, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.i2 = i;
        this.i3 = i2;
        this.l0 = flipNumberView;
        this.i1 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0103000_1(int i, int i2, int i3, TemplateTagImages templateTagImages, int i4) {
        super(1);
        this.$t = i4;
        this.i2 = i;
        this.i3 = i2;
        this.i1 = i3;
        this.l0 = templateTagImages;
    }
}
