package com.ss.android.ugc.aweme.sticker.prop.view;

import X.C0XNL;
import Y.ACListenerS1S1102000_4;
import android.content.Context;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes45.dex */
public class CollapsingTextView extends RelativeLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public String a;
    public String b;
    public int c;
    public String d;
    public boolean e;
    public int f;
    public boolean g;
    public boolean h;
    public TextView i;
    public TextView j;
    public ImageView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public TextPaint f12804m;

    public final void LIZ() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d06f9, this, true);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_j_res_0x7f0ab77e);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.myf);
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h2p);
        this.f12804m = this.i.getPaint();
        this.a = getResources().getString(R.string.__res_0x7f112c77);
        String string = getResources().getString(R.string.__res_0x7f11314c);
        this.b = string;
        TextView textView = this.j;
        if (this.e) {
            string = this.a;
        }
        textView.setText(string);
        if (!this.h) {
            this.h = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        String str;
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), this);
        this.h = false;
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        if (!this.d.isEmpty()) {
            DynamicLayout dynamicLayout = new DynamicLayout(this.d, this.f12804m, measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            int lineCount = dynamicLayout.getLineCount();
            int i2 = this.c;
            if (lineCount > i2) {
                int lineStart = dynamicLayout.getLineStart(i2 - 1);
                int lineStart2 = dynamicLayout.getLineStart(this.c) - 1;
                String str2 = this.d;
                TextPaint textPaint = this.f12804m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("...");
                sb.append(this.a);
                int iMeasureText = (int) (measuredWidth - (textPaint.measureText(StringBuilderCache.release(sb)) + ((int) ((13 * getResources().getDisplayMetrics().density) + 0.5d))));
                float fMeasureText = this.f12804m.measureText(str2.subSequence(lineStart, lineStart2).toString());
                float f = iMeasureText;
                if (fMeasureText > f) {
                    float f2 = fMeasureText - f;
                    i = 1;
                    while (this.f12804m.measureText(str2.subSequence(lineStart2 - i, lineStart2).toString()) <= f2 && (i = i + 1) < 15) {
                    }
                } else {
                    i = 0;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) str2.subSequence(0, (lineStart2 - i) - 1));
                sb2.append("...");
                String strRelease = StringBuilderCache.release(sb2);
                this.l.setVisibility(0);
                int iLIZIZ = LIZIZ(measuredWidth, this.i, strRelease);
                int iLIZIZ2 = LIZIZ(measuredWidth, this.i, this.d);
                if (iLIZIZ == iLIZIZ2) {
                    this.e = false;
                    this.i.setText(this.d);
                } else {
                    this.i.setText(strRelease);
                    this.e = true;
                    this.f = this.l.getMeasuredHeight();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.l.getLayoutParams();
                    layoutParams.topMargin = -this.f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, layoutParams);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS1S1102000_4(this, iLIZIZ, iLIZIZ2, strRelease, 1));
            } else {
                this.e = false;
                this.i.setText(this.d);
                this.l.setVisibility(8);
            }
            TextView textView = this.j;
            if (this.e) {
                str = this.a;
            } else {
                str = this.b;
            }
            textView.setText(str);
        }
    }

    public void setMaxLine(int i) {
        this.c = i;
    }

    public void setUseAnimationWhenFold(boolean z) {
        this.g = z;
    }

    public void setExpandImageView(int i) {
        this.k.setImageResource(i);
    }

    public void setExpandTextColor(int i) {
        this.j.setTextColor(i);
    }

    public void setExpandTextSize(int i) {
        this.j.setTextSize(1, i);
    }

    public void setMainTextColor(int i) {
        this.i.setTextColor(i);
    }

    public void setMainTextSize(int i) {
        this.i.setTextSize(1, i);
    }

    public CollapsingTextView(Context context) throws Throwable {
        super(context);
        this.c = 4;
        this.d = "";
        LIZ();
    }

    public void setMainText(String str) {
        this.d = str;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, new RelativeLayout.LayoutParams(-1, -2));
        if (!this.h) {
            this.h = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this);
        }
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.v.CollapsingTextView", "com_ss_android_ugc_aweme_sticker_prop_view_CollapsingTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CollapsingTextView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.c = 4;
        this.d = "";
        LIZ();
    }

    public static int LIZIZ(int i, TextView textView, CharSequence charSequence) {
        TextView textView2 = new TextView(textView.getContext());
        textView2.setTextSize(0, textView.getTextSize());
        textView2.setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier());
        textView2.setTypeface(textView.getTypeface());
        textView2.setIncludeFontPadding(textView.getIncludeFontPadding());
        textView2.setText(charSequence);
        textView2.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
        textView2.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView2.getMeasuredHeight();
    }
}
