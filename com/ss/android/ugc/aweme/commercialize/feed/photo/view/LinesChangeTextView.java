package com.ss.android.ugc.aweme.commercialize.feed.photo.view;

import X.C0XNL;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class LinesChangeTextView extends AppCompatTextView {
    public CharSequence a;
    public CharSequence b;
    public final String c;
    public boolean d;
    public int e;
    public boolean f;
    public final int g;
    public int h;
    public int i;
    public boolean j;
    public final int k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public int f9191m;
    public final String n;
    public final String o;
    public int p;
    public boolean q;
    public boolean r;

    public final int getToggleViewStandWidth() {
        return this.f9191m;
    }

    public final void LJIJJ() {
        TextView textView = this.l;
        if (textView != null) {
            textView.setVisibility(0);
            if (this.p == 1) {
                textView.setText(this.n);
            } else {
                textView.setText(this.o);
            }
        }
    }

    public final void setInitState(int i) {
        this.e = i;
    }

    public final void setToggleViewStandWidth(int i) {
        this.f9191m = i;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.d = true;
        this.f = false;
        this.h = 0;
        this.i = 0;
        this.j = true;
        this.b = "";
        this.r = true;
        setText(this.a);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.pho.v.LinesChangeTextView", "com_ss_android_ugc_aweme_commercialize_feed_photo_view_LinesChangeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinesChangeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.q) {
            this.a = String.valueOf(charSequence);
            this.d = true;
            this.f = false;
            this.h = 0;
            this.i = 0;
            this.j = true;
            this.b = "";
            this.r = true;
        }
        super.setText(charSequence, bufferType);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        TextPaint paint;
        super.onMeasure(i, i2);
        if (this.j && this.l == null && this.k != -1) {
            Object parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, this.k);
            this.l = textView;
            if (textView != null) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                this.f9191m = layoutParams2.leftMargin + textView.getMeasuredWidth() + layoutParams2.rightMargin;
            }
        }
        Layout layout = getLayout();
        if (layout == null || (paint = getPaint()) == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = getMeasuredHeight();
        if (this.j && getLineCount() > this.g && this.d) {
            this.f = true;
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            float lineWidth = layout.getLineWidth(getLineCount() - 1);
            int lineEnd = layout.getLineEnd(this.g - 1);
            this.b = ((String) this.a).subSequence(0, lineEnd);
            int lineEnd2 = layout.getLineEnd(this.g - 2);
            CharSequence charSequenceSubSequence = this.b.subSequence(0, lineEnd2);
            CharSequence charSequenceTrimEnd = StringsKt__StringsKt.trimEnd(this.b.subSequence(lineEnd2, lineEnd));
            int iBreakText = paint.breakText(charSequenceTrimEnd.toString(), true, ((getMeasuredWidth() - paddingLeft) - this.f9191m) - paint.measureText(this.c), null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequenceSubSequence);
            sb.append((Object) charSequenceTrimEnd.subSequence(0, iBreakText));
            sb.append(this.c);
            this.b = StringBuilderCache.release(sb);
            int i3 = paint.getFontMetricsInt().bottom - paint.getFontMetricsInt().top;
            float paddingTop = ((((this.g * i3) + getPaddingTop()) + getPaddingBottom()) + (getLineSpacingExtra() * this.g)) - 1;
            if (lineWidth + this.f9191m > getMeasuredWidth() - paddingLeft) {
                measuredHeight += (int) (i3 + getLineSpacingExtra());
            }
            measuredHeight2 = (int) paddingTop;
            if (this.e == 1) {
                CharSequence charSequence = this.b;
                this.q = true;
                setText(charSequence);
                this.q = false;
                setMeasuredDimension(getMeasuredWidth(), measuredHeight2);
                this.p = 1;
            } else {
                this.p = 2;
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
            LJIJJ();
        }
        if (this.j) {
            this.h = measuredHeight;
            this.i = measuredHeight2;
            this.j = false;
            if (!this.f) {
                TextView textView2 = this.l;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView3 = this.l;
            if (textView3 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS42S0100000_4(this, 199));
            return;
        }
        if (!this.r) {
            return;
        }
        if (this.p == 1) {
            setMeasuredDimension(getMeasuredWidth(), this.i);
        } else {
            setMeasuredDimension(getMeasuredWidth(), this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinesChangeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = "";
        this.c = "...";
        this.d = true;
        this.e = 1;
        this.g = 3;
        this.j = true;
        this.k = -1;
        this.p = 1;
        this.r = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403c5, R.attr.__res_0x7f0405ae, R.attr.__res_0x7f0408de, R.attr.__res_0x7f040dfb});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.k = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        this.g = typedArrayObtainStyledAttributes.getInteger(2, UserPublishActiveness.INVALID_VALUE);
        String string = typedArrayObtainStyledAttributes.getString(1);
        this.n = string;
        String string2 = typedArrayObtainStyledAttributes.getString(0);
        this.o = string2;
        if (string == null) {
            this.n = context.getResources().getString(R.string.__res_0x7f1150cc);
        }
        if (string2 == null) {
            this.o = context.getResources().getString(R.string.__res_0x7f1150cb);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
