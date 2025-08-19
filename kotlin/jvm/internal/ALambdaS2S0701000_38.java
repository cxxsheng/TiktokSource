package kotlin.jvm.internal;

import X.C10V1;
import X.C10V2;
import X.C10V4;
import android.view.View;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.profile.pad.PadBannerViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS2S0701000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0701000_38 aLambdaS2S0701000_38, Object obj) {
        int iIntValue;
        Integer num = (Integer) obj;
        PadBannerViewHolder padBannerViewHolder = (PadBannerViewHolder) aLambdaS2S0701000_38.l6;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = ((C10V4) aLambdaS2S0701000_38.l2).LIZIZ;
        }
        View view = (View) aLambdaS2S0701000_38.l3;
        View view2 = (View) aLambdaS2S0701000_38.l0;
        padBannerViewHolder.getClass();
        PadBannerViewHolder.LIZIZ(view, view2, iIntValue);
        PadBannerViewHolder padBannerViewHolder2 = (PadBannerViewHolder) aLambdaS2S0701000_38.l6;
        LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) aLambdaS2S0701000_38.l1;
        SmartImageView smartImageView = (SmartImageView) aLambdaS2S0701000_38.l5;
        C10V1 c10v1 = (C10V1) aLambdaS2S0701000_38.l4;
        int i = aLambdaS2S0701000_38.i7;
        padBannerViewHolder2.getClass();
        if (lightenImageRequestBuilder != null) {
            lightenImageRequestBuilder.actualImageScaleType(ScaleType.FOCUS_CROP);
            lightenImageRequestBuilder.into(smartImageView);
            lightenImageRequestBuilder.display(new C10V2(c10v1, i, num));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0701000_38 aLambdaS2S0701000_38, Object obj) {
        PadBannerViewHolder padBannerViewHolder = (PadBannerViewHolder) aLambdaS2S0701000_38.l6;
        int i = ((C10V4) aLambdaS2S0701000_38.l2).LIZIZ;
        View view = (View) aLambdaS2S0701000_38.l3;
        View view2 = (View) aLambdaS2S0701000_38.l0;
        padBannerViewHolder.getClass();
        PadBannerViewHolder.LIZIZ(view, view2, i);
        PadBannerViewHolder padBannerViewHolder2 = (PadBannerViewHolder) aLambdaS2S0701000_38.l6;
        LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) aLambdaS2S0701000_38.l1;
        SmartImageView smartImageView = (SmartImageView) aLambdaS2S0701000_38.l5;
        C10V1 c10v1 = (C10V1) aLambdaS2S0701000_38.l4;
        int i2 = aLambdaS2S0701000_38.i7;
        padBannerViewHolder2.getClass();
        if (lightenImageRequestBuilder != null) {
            lightenImageRequestBuilder.actualImageScaleType(ScaleType.FOCUS_CROP);
            lightenImageRequestBuilder.into(smartImageView);
            lightenImageRequestBuilder.display(new C10V2(c10v1, i2, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0701000_38(PadBannerViewHolder padBannerViewHolder, C10V4 c10v4, View view, View view2, LightenImageRequestBuilder lightenImageRequestBuilder, SmartImageView smartImageView, C10V1 c10v1, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l6 = padBannerViewHolder;
        this.l2 = c10v4;
        this.l3 = view;
        this.l0 = view2;
        this.l1 = lightenImageRequestBuilder;
        this.l5 = smartImageView;
        this.l4 = c10v1;
        this.i7 = i;
    }
}
