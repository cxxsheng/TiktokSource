package kotlin.jvm.internal;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS26S0102000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0102000_1 aLambdaS26S0102000_1, Object obj) {
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        setText.setStartDelay(((aLambdaS26S0102000_1.i1 - aLambdaS26S0102000_1.i2) - 1) * ((FlipNumberNormalView) aLambdaS26S0102000_1.l0).getNumberInterval());
        setText.setDuration(((FlipNumberNormalView) aLambdaS26S0102000_1.l0).getNumberDuration());
        setText.setInterpolator(((FlipNumberNormalView) aLambdaS26S0102000_1.l0).getNumberInterpolator());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0102000_1 aLambdaS26S0102000_1, Object obj) {
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        setText.setStartDelay((aLambdaS26S0102000_1.i1 + aLambdaS26S0102000_1.i2) * ((FlipNumberNormalView) aLambdaS26S0102000_1.l0).getNumberInterval());
        setText.setDuration(((FlipNumberNormalView) aLambdaS26S0102000_1.l0).getNumberDuration());
        setText.setInterpolator(((FlipNumberNormalView) aLambdaS26S0102000_1.l0).getNumberInterpolator());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S0102000_1 aLambdaS26S0102000_1, Object obj) {
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        setText.setStartDelay(((aLambdaS26S0102000_1.i1 - aLambdaS26S0102000_1.i2) - 1) * ((FlipNumberView) aLambdaS26S0102000_1.l0).getNumberInterval());
        setText.setDuration(((FlipNumberView) aLambdaS26S0102000_1.l0).getNumberDuration());
        setText.setInterpolator(((FlipNumberView) aLambdaS26S0102000_1.l0).getNumberInterpolator());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0102000_1 aLambdaS26S0102000_1, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!bitmap.isRecycled()) {
            try {
                ((HSImageView) aLambdaS26S0102000_1.l0).getLayoutParams().width = aLambdaS26S0102000_1.i1 - aLambdaS26S0102000_1.i2;
                ((HSImageView) aLambdaS26S0102000_1.l0).getLayoutParams().height = (int) (((r1 * bitmap.getHeight()) * 1.0f) / bitmap.getWidth());
                ((HSImageView) aLambdaS26S0102000_1.l0).setImageBitmap(bitmap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.gu.GuideHelper$bindScaleImg$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("GuideHelper", "绑定图片失败", e);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0102000_1(int i, int i2, HSImageView hSImageView, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = hSImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0102000_1(int i, int i2, FlipNumberView flipNumberView, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = flipNumberView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0102000_1(int i, int i2, FlipNumberNormalView flipNumberNormalView, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = flipNumberNormalView;
    }
}
