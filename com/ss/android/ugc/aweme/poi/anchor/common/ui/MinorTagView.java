package com.ss.android.ugc.aweme.poi.anchor.common.ui;

import X.C0XNL;
import X.C835900Wjx;
import X.C835910Wjy;
import X.C835920Wjz;
import X.C836010Wk8;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTagView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class MinorTagView extends FrameLayout {
    public final AttributeSet a;
    public final int b;
    public MinorTag c;
    public boolean d;
    public boolean e;
    public final TextPaint f;
    public View g;
    public final Lazy h;
    public final C835920Wjz i;

    public final MinorTag getData() {
        return this.c;
    }

    private final ILargeFontModeService getFontModeService() {
        return (ILargeFontModeService) this.h.getValue();
    }

    public final void setText(String str) {
        View view = this.g;
        if (view instanceof DmtTextView) {
            ((TextView) view).setText(str);
        } else {
            if (!(view instanceof C835900Wjx)) {
                return;
            }
            ((C835900Wjx) view).setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.ui.MinorTagView", "com_ss_android_ugc_aweme_poi_anchor_common_ui_MinorTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(MinorTag data, boolean z) {
        String strRelease;
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(data, "data");
        this.c = data;
        this.e = z;
        this.d = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        float fLIZ = 11.0f;
        if (FeedUiOptAB.LIZJ()) {
            fLIZ = FeedUiOptAB.LIZ(11.0f);
        }
        int iSp2px = UnitUtils.sp2px(fLIZ);
        float f = iSp2px;
        this.f.setTextSize(f);
        if (data.LIZJ instanceof C836010Wk8) {
            if (data.LJII) {
                DmtTextView dmtTextView2 = new DmtTextView(getContext(), this.a, this.b);
                dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
                dmtTextView2.setSingleLine(true);
                dmtTextView2.setGravity(16);
                dmtTextView2.setFontType("BOLD");
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060078));
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(dmtTextView2.getContext(), 2.0f));
                dmtTextView2.setBackgroundDrawable(gradientDrawable);
                dmtTextView2.setMaxLines(1);
                dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
                dmtTextView2.setTextSize(0, f);
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060097));
                int iDip2Px = (int) UIUtils.dip2Px(dmtTextView2.getContext(), 2.0f);
                dmtTextView2.setPadding(iDip2Px, 0, iDip2Px, 0);
                dmtTextView2.setText(data.LIZ);
                dmtTextView = dmtTextView2;
            } else {
                C835910Wjy c835910Wjy = new C835910Wjy();
                c835910Wjy.LIZ = iSp2px;
                c835910Wjy.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097);
                c835910Wjy.LIZJ = (int) UIUtils.dip2Px(getContext(), 2.0f);
                c835910Wjy.LJFF = true;
                c835910Wjy.LJ = true;
                c835910Wjy.LJI = true;
                c835910Wjy.LIZLLL = true;
                C835900Wjx c835900Wjx = new C835900Wjx(getContext(), c835910Wjy);
                int iDip2Px2 = (int) UIUtils.dip2Px(c835900Wjx.getContext(), 2.0f);
                c835900Wjx.setPadding(iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
                c835900Wjx.setText(data.LIZ);
                dmtTextView = c835900Wjx;
            }
        } else {
            boolean z2 = data.LJII;
            DmtTextView dmtTextView3 = new DmtTextView(getContext(), this.a, this.b);
            dmtTextView3.setEllipsize(TextUtils.TruncateAt.END);
            dmtTextView3.setSingleLine(true);
            dmtTextView3.setGravity(16);
            dmtTextView3.setFontType("MEDIUM");
            dmtTextView3.setBackgroundColor(0);
            dmtTextView3.setMaxLines(1);
            dmtTextView3.setEllipsize(TextUtils.TruncateAt.END);
            dmtTextView3.setTextSize(0, f);
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f060097));
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(data.LIZ);
                sb.append((char) 183);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = data.LIZ;
            }
            dmtTextView3.setText(strRelease);
            dmtTextView = dmtTextView3;
        }
        this.g = dmtTextView;
        addView(dmtTextView, new FrameLayout.LayoutParams(-2, -1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Wjz] */
    public MinorTagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = attributeSet;
        this.b = i;
        this.f = new TextPaint();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(517));
        this.i = new TextUtils.EllipsizeCallback() { // from class: X.0Wjz
            @Override // android.text.TextUtils.EllipsizeCallback
            public final void ellipsized(int i2, int i3) {
                MinorTag minorTag = this.LIZ.c;
                if (minorTag == null) {
                    return;
                }
                int i4 = i3 - i2;
                StringBuffer stringBuffer = new StringBuffer();
                List<Pair<String, Integer>> list = minorTag.LIZIZ;
                int size = list.size();
                int i5 = 0;
                for (Object obj : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Pair pair = (Pair) obj;
                    String str = (String) pair.getFirst();
                    int iMin = Math.min(((Number) pair.getSecond()).intValue(), str.length());
                    if (i4 > 0 && iMin >= 0 && i6 < size) {
                        int i7 = i4 + 3;
                        int iMin2 = Math.min(str.length() - iMin, i7);
                        stringBuffer.append(str.subSequence(0, str.length() - iMin2));
                        stringBuffer.append("...");
                        i4 = i7 - iMin2;
                    } else {
                        stringBuffer.append(str);
                    }
                    i5 = i6;
                }
                if (this.LIZ.e) {
                    stringBuffer.append("·");
                }
                MinorTagView minorTagView = this.LIZ;
                String string = stringBuffer.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                minorTagView.setText(string);
                final MinorTagView minorTagView2 = this.LIZ;
                TimonTransmit.android_view_View_post(minorTagView2, new Runnable() { // from class: X.0Wk0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        minorTagView2.requestLayout();
                    }
                });
            }
        };
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        MinorTag minorTag;
        float measuredWidth;
        super.onLayout(z, i, i2, i3, i4);
        if (this.g != null && z && (minorTag = this.c) != null && this.d) {
            if (this.f.measureText(minorTag.LIZ) > (getMeasuredWidth() - r4.getPaddingStart()) - r4.getPaddingEnd()) {
                measuredWidth = getMeasuredWidth() - this.f.measureText("...");
            } else {
                measuredWidth = getMeasuredWidth();
            }
            TextUtils.ellipsize(minorTag.LIZ, this.f, measuredWidth, TextUtils.TruncateAt.END, false, this.i);
            this.d = false;
        }
    }
}
