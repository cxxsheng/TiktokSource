package com.ss.android.ugc.aweme.widget;

import X.C085A;
import X.C0XNL;
import X.C1102804Cx;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DouzuanView extends LinearLayout {
    public final int a;
    public final int b;
    public final int c;

    public final int getCount() {
        return 0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.DouzuanView", "com_ss_android_ugc_aweme_widget_DouzuanView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DouzuanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = 30;
        this.b = 30;
        this.c = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (context != null) {
            int i = 0;
            do {
                int i2 = this.a;
                int i3 = this.b;
                int iLIZIZ = C1102804Cx.LIZIZ(context, 0);
                SmartImageView smartImageView = new SmartImageView(context);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i3);
                layoutParams.rightMargin = iLIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                smartImageView.setVisibility(8);
                addView(smartImageView);
                i++;
            } while (i < 5);
        }
    }

    public final void LIZ(String url, int i, int i2, int i3, Integer num, String str) {
        SimpleDraweeView simpleDraweeView;
        ImageView imageView;
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(url, "url");
        for (int i4 = 0; i4 < i3; i4++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SmartImageView) && (smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (i4 != i3 - 1) {
                    marginLayoutParams.rightMargin = (int) C085A.LIZIZ(1);
                }
                marginLayoutParams.height = C1102804Cx.LIZIZ(smartImageView.getContext(), i);
                marginLayoutParams.width = C1102804Cx.LIZIZ(smartImageView.getContext(), i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, marginLayoutParams);
                smartImageView.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLoad.display();
            }
        }
        int i5 = this.c;
        for (int i6 = i3; i6 < i5; i6++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i6);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof SmartImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                imageView.setVisibility(8);
            }
        }
        if (str != null && num != null) {
            int iIntValue = num.intValue() + i3;
            while (i3 < iIntValue) {
                if (i3 >= this.c) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    int i7 = this.a;
                    int i8 = this.b;
                    int iLIZIZ = C1102804Cx.LIZIZ(getContext(), 0);
                    SmartImageView smartImageView2 = new SmartImageView(context);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i7, i8);
                    layoutParams2.rightMargin = iLIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
                    smartImageView2.setVisibility(8);
                    addView(smartImageView2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof SmartImageView) && (simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3) != null) {
                    ViewGroup.LayoutParams layoutParams3 = simpleDraweeView.getLayoutParams();
                    layoutParams3.height = C1102804Cx.LIZIZ(simpleDraweeView.getContext(), i);
                    layoutParams3.width = C1102804Cx.LIZIZ(simpleDraweeView.getContext(), i2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams3);
                    simpleDraweeView.setVisibility(0);
                    simpleDraweeView.setImageURI(str);
                }
                i3++;
            }
        }
    }
}
