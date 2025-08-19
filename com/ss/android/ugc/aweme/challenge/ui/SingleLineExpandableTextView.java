package com.ss.android.ugc.aweme.challenge.ui;

import X.C0XNL;
import X.InterfaceC2256508m0;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.SingleLineExpandableTextView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;

/* loaded from: classes45.dex */
public class SingleLineExpandableTextView extends FrameLayout {
    public static final /* synthetic */ int n = 0;
    public TextView a;
    public TextView b;
    public TextView c;
    public ViewGroup d;
    public CharSequence e;
    public int f;
    public int g;
    public final int h;
    public int i;
    public Drawable j;
    public Drawable k;
    public InterfaceC2256508m0 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8865m;

    public final void LIZIZ() {
        int i = this.g;
        if (i != 0) {
            if (i == 1) {
                this.g = 0;
            }
        } else {
            this.g = 1;
        }
        InterfaceC2256508m0 interfaceC2256508m0 = this.l;
        if (interfaceC2256508m0 != null) {
            interfaceC2256508m0.onChange(this.g);
        }
        setText(this.e);
    }

    public void setCollapseStateListener(InterfaceC2256508m0 interfaceC2256508m0) {
        this.l = interfaceC2256508m0;
    }

    public void setCollapseTipDrawable(Drawable drawable) {
        if (drawable != null) {
            this.k = drawable;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.k.getIntrinsicHeight());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.SingleLineExpandableTextView", "com_ss_android_ugc_aweme_challenge_ui_SingleLineExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setExpandTipDrawable(Drawable drawable) {
        if (drawable != null) {
            this.j = drawable;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.j.getIntrinsicHeight());
            this.c.setText((CharSequence) null);
            this.c.setCompoundDrawablesWithIntrinsicBounds(this.j, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        this.c.setText("more");
        this.c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setText(CharSequence charSequence) {
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i;
        int i2;
        int i3;
        this.e = charSequence;
        if (TextUtils.isEmpty(charSequence)) {
            LIZ(charSequence, false);
            return;
        }
        int width = getWidth();
        if (width <= 0 && (width = this.f) == 0) {
            LIZ(" ", false);
            return;
        }
        TextPaint paint = this.b.getPaint();
        DynamicLayout dynamicLayout = new DynamicLayout(charSequence, paint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int lineCount = dynamicLayout.getLineCount();
        int i4 = this.h;
        if (lineCount > i4) {
            z = true;
        } else {
            z = false;
        }
        this.f8865m = z;
        int i5 = this.g;
        if (i5 != 0) {
            if (i5 == 1) {
                int i6 = this.i;
                if (lineCount > i6) {
                    int lineEnd = dynamicLayout.getLineEnd(i6 - 1);
                    int lineStart = dynamicLayout.getLineStart(this.i - 1);
                    int i7 = (lineEnd - 3) - 4;
                    if (i7 > lineStart) {
                        lineEnd = i7;
                    }
                    int width2 = dynamicLayout.getWidth() - ((int) (paint.measureText(charSequence.subSequence(lineStart, lineEnd).toString()) + 0.5d));
                    float fMeasureText = paint.measureText("...less");
                    float f = width2;
                    if (f > fMeasureText) {
                        int iMeasureText = 0;
                        int i8 = 0;
                        while (f > iMeasureText + fMeasureText && (i3 = lineEnd + (i8 = i8 + 1)) <= charSequence.length()) {
                            iMeasureText = (int) (paint.measureText(charSequence.subSequence(lineEnd, i3).toString()) + 0.5d);
                        }
                        i = lineEnd + (i8 - 1);
                    } else {
                        int iMeasureText2 = 0;
                        int i9 = 0;
                        while (iMeasureText2 + width2 < fMeasureText && (i2 = lineEnd + (i9 - 1)) > lineStart) {
                            iMeasureText2 = (int) (paint.measureText(charSequence.subSequence(i2, lineEnd).toString()) + 0.5d);
                        }
                        i = lineEnd + i9;
                    }
                    CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                    while (charSequenceSubSequence.toString().endsWith("\n")) {
                        charSequenceSubSequence = charSequenceSubSequence.subSequence(0, charSequenceSubSequence.length() - 1);
                    }
                    spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence).append((CharSequence) "...");
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(charSequence);
                }
                if (lineCount > this.h && this.k != null) {
                    spannableStringBuilder.append((CharSequence) "less");
                    spannableStringBuilder.setSpan(new CenterImageSpan(this.k, (Integer) 1), spannableStringBuilder.length() - 4, spannableStringBuilder.length(), 17);
                }
                LIZ(spannableStringBuilder, true);
                return;
            }
            return;
        }
        if (lineCount <= i4) {
            LIZ(charSequence, false);
        } else {
            LIZ(charSequence, true);
        }
    }

    public final void LIZ(CharSequence charSequence, boolean z) {
        int i = this.g;
        if (i != 0) {
            if (i == 1) {
                this.a.setVisibility(0);
                this.d.setVisibility(4);
                this.b.setText(" ");
                this.a.setText(charSequence);
                return;
            }
            return;
        }
        this.a.setVisibility(8);
        this.d.setVisibility(0);
        this.b.setText(charSequence);
        if (z) {
            this.c.setVisibility(0);
        } else {
            this.c.setVisibility(8);
        }
    }

    public SingleLineExpandableTextView(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, 0);
        this.h = 1;
        this.i = UserPublishActiveness.INVALID_VALUE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d065a, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h28);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d5c);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d5d);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d5b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08lz
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                SingleLineExpandableTextView singleLineExpandableTextView = this.a;
                singleLineExpandableTextView.setText(singleLineExpandableTextView.e);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 164));
        if (attributeSet != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040320, R.attr.__res_0x7f040321, R.attr.__res_0x7f040322, R.attr.__res_0x7f040323})) != null) {
            this.g = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.i = typedArrayObtainStyledAttributes.getInteger(3, UserPublishActiveness.INVALID_VALUE);
            setExpandTipDrawable(typedArrayObtainStyledAttributes.getDrawable(1));
            setCollapseTipDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
