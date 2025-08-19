package com.bytedance.locallife.pdp.headimage.view.rate;

import X.C0XNL;
import X.C1906080zal;
import X.C2182508a4;
import X.C2198708cg;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MultiPicRateView extends LinearLayout {
    public final SmartImageView a;
    public final DuxTextView b;
    public final SmartImageView c;
    public final SmartImageView d;
    public final DuxTextView e;
    public final LinearLayout f;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.v.rate.MultiPicRateView", "com_bytedance_locallife_pdp_headimage_view_rate_MultiPicRateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVO(C2198708cg vo) {
        int i;
        Intrinsics.checkNotNullParameter(vo, "vo");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) vo.LIZIZ);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(C2182508a4.LIZJ(C1906080zal.LIZIZ(8)));
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.into(this.a);
        lightenImageRequestBuilderLoad.display();
        this.b.setText(vo.LIZ);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) vo.LIZJ);
        lightenImageRequestBuilderLoad2.into(this.c);
        lightenImageRequestBuilderLoad2.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load((Object) vo.LIZLLL);
        lightenImageRequestBuilderLoad3.into(this.d);
        lightenImageRequestBuilderLoad3.display();
        this.e.setText(vo.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f);
        List<String> list = vo.LJFF;
        if (list != null) {
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                SmartImageView smartImageView = new SmartImageView(getContext());
                LinearLayout linearLayout = this.f;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C2182508a4.LIZJ(C1906080zal.LIZIZ(73)), C2182508a4.LIZJ(C1906080zal.LIZIZ(73)));
                if (i2 == 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                layoutParams.leftMargin = C1906080zal.LIZIZ(i);
                linearLayout.addView(smartImageView, layoutParams);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(str);
                CircleOptions.Builder builder2 = new CircleOptions.Builder();
                builder2.cornersRadius(C1906080zal.LIZIZ(8));
                lightenImageRequestBuilderLoad4.circle(builder2.build());
                lightenImageRequestBuilderLoad4.into(smartImageView);
                lightenImageRequestBuilderLoad4.display();
                i2 = i3;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPicRateView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2197, this, true);
        setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bep);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.avatar_imageview)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = smartImageView;
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        layoutParams.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(16));
        layoutParams.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(16));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_5_res_0x7f0a7879);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.nickname)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = duxTextView;
        C2182508a4.LJ(duxTextView, 12.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oq3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.level_imageview)");
        SmartImageView smartImageView2 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = smartImageView2;
        ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
        layoutParams2.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(22));
        layoutParams2.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vet);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.rate_imageview)");
        SmartImageView smartImageView3 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = smartImageView3;
        ViewGroup.LayoutParams layoutParams3 = smartImageView3.getLayoutParams();
        layoutParams3.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(58));
        layoutParams3.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(10));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.content)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.e = duxTextView2;
        C2182508a4.LJ(duxTextView2, 12.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i20);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.image_container)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }
}
