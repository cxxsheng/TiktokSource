package com.bytedance.android.shopping.product.flow.indicator;

import X.C0XNL;
import X.InterfaceC341840DLn;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.product.flow.banner.BannerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class MediaBannerIndicatorView extends LinearLayout implements InterfaceC341840DLn {
    public final TextView a;
    public final TextView b;
    public int c;
    public int d;
    public BannerView e;

    @Override // X.InterfaceC341840DLn
    public final void LIZIZ(BannerView bannerView) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        this.e = bannerView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.pro14.flo.ind1.MediaBannerIndicatorView", "com_bytedance_android_shopping_product_flow_indicator_MediaBannerIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(TextView textView) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{ViewCompat.MEASURED_STATE_MASK, -1});
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        textView.setTextSize(11.0f);
        textView.setTextColor(colorStateList);
        textView.setPadding(iRoundToInt, iRoundToInt2, iRoundToInt, iRoundToInt2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBannerIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08110a);
        TextView textView = new TextView(context);
        LIZJ(textView);
        textView.setText(context.getResources().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f118238));
        textView.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08115b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 4689));
        addView(textView, new LinearLayout.LayoutParams(-2, -2));
        this.a = textView;
        TextView textView2 = new TextView(context);
        LIZJ(textView2);
        textView2.setText(ResourceHelper.Companion.getString(context, com.ss.android.ugc.aweme.R.string.__res_0x7f118234, 1, 0));
        textView2.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08115b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 4690));
        addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        this.b = textView2;
    }

    @Override // X.InterfaceC341840DLn
    public final void LIZ(int i, int i2) {
        this.d = i;
        this.c = i2 - 1;
        if (i == 0) {
            this.a.setSelected(true);
            this.b.setSelected(false);
            TextView textView = this.b;
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(companion.getString(context, com.ss.android.ugc.aweme.R.string.__res_0x7f118234, 1, Integer.valueOf(this.c)));
            return;
        }
        this.a.setSelected(false);
        this.b.setSelected(true);
        TextView textView2 = this.b;
        ResourceHelper.Companion companion2 = ResourceHelper.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setText(companion2.getString(context2, com.ss.android.ugc.aweme.R.string.__res_0x7f118234, Integer.valueOf((i - 1) + 1), Integer.valueOf(this.c)));
    }
}
