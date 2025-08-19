package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C1077650e2a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.CommonText;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PriceStrengthenContainer extends FrameLayout {
    public final int a;
    public final int b;
    public final TextView c;
    public final SmartImageView d;
    public final SmartImageView e;
    public final SmartImageView f;
    public final UnderlinePriceTextView g;
    public final PriceWithExtraInfoTextView h;

    public final float getFontScale() {
        C1077650e2a.LIZ.getClass();
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        if (currentFontScale <= 0.0f) {
            return 1.0f;
        }
        return currentFontScale;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.pri18", "com_ss_android_ugc_aweme_widget_PriceStrengthenContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static int LIZJ(int i, String str) {
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.pri18", "gtecol", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public final void LIZIZ(TextView textView, CommonText commonText) {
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
            textView.setTextColor(LIZJ(this.a, textColor));
        }
    }

    public static void LIZ(SmartImageView smartImageView, UrlModel urlModel) {
        List<String> urlList;
        String str;
        List<String> urlList2;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && urlList.size() > 0 && smartImageView != null) {
            GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            }
            if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
                str = urlList2.get(0);
            } else {
                str = null;
            }
            smartImageView.setImageURI(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceStrengthenContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060156);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2f90, this);
        if (viewInflate != null) {
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w0h);
            this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.umw);
            this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.umo);
            this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.umv);
            this.g = (UnderlinePriceTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.um0);
            this.h = (PriceWithExtraInfoTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ul__res_0x7f0a8747);
        }
    }
}
