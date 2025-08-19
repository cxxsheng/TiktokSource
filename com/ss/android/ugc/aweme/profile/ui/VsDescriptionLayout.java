package com.ss.android.ugc.aweme.profile.ui;

import X.C0XNL;
import X.C2180508Zk;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class VsDescriptionLayout extends ConstraintLayout {
    public final float a;
    public final float b;
    public String c;
    public final DmtTextView d;
    public final DmtTextView e;
    public float f;

    public final void setExpendClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, clickListener);
        }
    }

    public final void setTextSize(float f) {
        LiveOuterService.LLLLLLIL().LJJLIIIJJIZ(this.d, Float.valueOf(f));
        LiveOuterService.LLLLLLIL().LJJLIIIJJIZ(this.e, Float.valueOf(f));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.VsDescriptionLayout", "com_ss_android_ugc_aweme_profile_ui_VsDescriptionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextInner(String str) throws Resources.NotFoundException {
        TextPaint paint;
        int i;
        int i2;
        int i3;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        TextPaint paint2;
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f0850dd);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            drawable = null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "i");
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new C2180508Zk(drawable, (int) this.b), 0, 1, 17);
        int width = getWidth();
        DmtTextView dmtTextView3 = this.d;
        if (dmtTextView3 != null && (paint = dmtTextView3.getPaint()) != null) {
            if (this.f <= 0.0f && (dmtTextView2 = this.e) != null && (paint2 = dmtTextView2.getPaint()) != null) {
                this.f = paint2.measureText("... 查看详情") + this.a;
            }
            DynamicLayout dynamicLayout = new DynamicLayout(spannableStringBuilder, paint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            int lineCount = dynamicLayout.getLineCount();
            if (lineCount <= 1) {
                i = 0;
            } else if (lineCount <= 2) {
                i = 1;
            } else {
                i = 1;
            }
            int lineEnd = dynamicLayout.getLineEnd(i);
            int lineStart = dynamicLayout.getLineStart(i);
            if (dynamicLayout.getWidth() - ((int) (paint.measureText(spannableStringBuilder.subSequence(lineStart, lineEnd).toString()) + 0.5d)) < this.f) {
                int iMeasureText = 0;
                int i4 = 0;
                while (iMeasureText + r7 < this.f && (i3 = lineEnd + (i4 - 1)) > lineStart && (dmtTextView = this.e) != null && dmtTextView.getVisibility() == 0) {
                    iMeasureText = (int) (paint.measureText(spannableStringBuilder.subSequence(i3, lineEnd).toString()) + 0.5d);
                }
                i2 = i4 + lineEnd;
            } else {
                i2 = lineEnd;
            }
            CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(0, i2);
            Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "subSequence(...)");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequenceSubSequence);
            if (i2 < lineEnd) {
                spannableStringBuilder2.append((CharSequence) "...");
            }
            DmtTextView dmtTextView4 = this.d;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(spannableStringBuilder2);
            }
            LiveOuterService.LLLLLLIL().LJJLIIIJJIZ(this.d, Float.valueOf(14.0f));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VsDescriptionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(String str, boolean z) {
        int i;
        this.c = str;
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            dmtTextView.setVisibility(i);
        }
        if (TextUtils.isEmpty(str)) {
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(str);
                return;
            }
            return;
        }
        final String str2 = this.c;
        if (str2 != null) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08Xc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.setTextInner(str2);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VsDescriptionLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.dip2Px(context, 24.0f);
        this.b = UIUtils.dip2Px(context, 4.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2beb, this, true);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.d = dmtTextView;
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_j_res_0x7f0ab77e);
        if (dmtTextView != null) {
            dmtTextView.setMaxLines(2);
        }
    }
}
