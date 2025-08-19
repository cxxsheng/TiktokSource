package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C938603ev;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.CommonText;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class NewerPriceContainer extends LinearLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f13711t = 0;
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public PriceWithExtraInfoTextView l;

    /* renamed from: m, reason: collision with root package name */
    public SmartImageView f13712m;
    public SmartImageView n;
    public SmartImageView o;
    public TextView p;
    public TextView q;
    public final int r;
    public final int s;

    public final void LJ(boolean z) {
        ConstraintLayout.LayoutParams layoutParams;
        TextView textView = this.q;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (textView != null) {
            layoutParams2 = textView.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            if (z) {
                layoutParams.startToEnd = -1;
                layoutParams.startToStart = 0;
                layoutParams.setMarginStart(0);
            } else {
                layoutParams.startToStart = -1;
                layoutParams.startToEnd = R.id._11w_res_0x7f0ab623;
                layoutParams.setMarginStart((int) C938603ev.LIZ(6));
            }
            TextView textView2 = this.q;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
            }
        }
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.new55", "com_ss_android_ugc_aweme_widget_NewerPriceContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPriceAndSalesGap(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        SmartImageView smartImageView = this.f13712m;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (smartImageView != null) {
            layoutParams = smartImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.topMargin = i;
            SmartImageView smartImageView2 = this.f13712m;
            if (smartImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, marginLayoutParams2);
            }
        }
        SmartImageView smartImageView3 = this.n;
        if (smartImageView3 != null) {
            layoutParams2 = smartImageView3.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = i;
            SmartImageView smartImageView4 = this.n;
            if (smartImageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView4, marginLayoutParams);
            }
        }
    }

    public static int LIZLLL(int i, String str) {
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.new55", "gtecol", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public final void LIZJ(TextView textView, CommonText commonText) {
        String text;
        String textColor = null;
        if (textView != null) {
            if (commonText != null) {
                text = commonText.getText();
            } else {
                text = null;
            }
            textView.setText(text);
            if (commonText != null) {
                textColor = commonText.getTextColor();
            }
            textView.setTextColor(LIZLLL(this.s, textColor));
        }
    }

    public static void LIZIZ(SmartImageView smartImageView, UrlModel urlModel) {
        List<String> urlList;
        String str;
        List<String> urlList2;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && urlList.size() > 0 && smartImageView != null) {
            if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
                str = urlList2.get(0);
            } else {
                str = null;
            }
            smartImageView.setImageURI(str);
            smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewerPriceContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 11.0f;
        this.b = 11.0f;
        this.c = (int) C938603ev.LIZ(2);
        this.d = (int) C938603ev.LIZ(2);
        this.e = 12.0f;
        this.f = 22.0f;
        this.g = 12.0f;
        this.h = 36;
        this.i = 28;
        this.j = 76;
        this.k = 54;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060156);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2f8f, this);
        if (viewInflate != null) {
            this.l = (PriceWithExtraInfoTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u4z);
            this.f13712m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ndc);
            this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ndd);
            this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mta);
            this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._11w_res_0x7f0ab623);
            this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._28j_res_0x7f0abd7f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.widget.NewerPriceContainer.LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, boolean, boolean):void");
    }
}
