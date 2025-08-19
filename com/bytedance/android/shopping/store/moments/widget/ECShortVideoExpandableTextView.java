package com.bytedance.android.shopping.store.moments.widget;

import X.C0XNL;
import X.C845910X0g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.moments.widget.ECShortVideoExpandableTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ECShortVideoExpandableTextView extends AppCompatTextView {
    public int a;
    public final int b;
    public final int c;
    public boolean d;
    public final String e;
    public final String f;
    public String g;
    public final String h;
    public final int i;
    public CharSequence j;
    public boolean k;
    public final C845910X0g l;

    public final void setTextInner(CharSequence charSequence) {
        super.setText(charSequence, TextView.BufferType.NORMAL);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.mom2.w.ECShortVideoExpandableTextView", "com_bytedance_android_shopping_store_moments_widget_ECShortVideoExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getLayout().getEllipsisCount(getLayout().getLineCount() - 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (getLayout().getLineCount() > this.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
            if (!this.k) {
                return;
            }
        } else {
            z3 = true;
        }
        CharSequence text = getLayout().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (z3) {
            int lineEnd = getLayout().getLineEnd(this.a - 1);
            CharSequence charSequenceSubSequence = text.subSequence(getLayout().getLineStart(this.a - 1), lineEnd);
            TextPaint paint = getPaint();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.h);
            sb.append(this.g);
            float fMeasureText = getPaint().measureText(charSequenceSubSequence, 0, charSequenceSubSequence.length()) - (paint.measureText(StringBuilderCache.release(sb)) + getLayout().getSpacingAdd());
            int i = 1;
            while (getPaint().measureText(charSequenceSubSequence, 0, charSequenceSubSequence.length() - i) > fMeasureText) {
                i++;
            }
            text = text.subSequence(0, (lineEnd - i) - 1);
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(text).append((CharSequence) this.h).append((CharSequence) this.g);
        TextPaint textPaint = new TextPaint();
        textPaint.linkColor = this.i;
        updateDrawState(textPaint);
        spannableStringBuilderAppend.setSpan(this.l, spannableStringBuilderAppend.length() - this.g.length(), spannableStringBuilderAppend.length(), 33);
        setMovementMethod(LinkMovementMethod.getInstance());
        if (this.k) {
            this.k = false;
        }
        setTextInner(spannableStringBuilderAppend);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.j = charSequence;
        super.setText(charSequence, bufferType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0X0g] */
    public ECShortVideoExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 2;
        this.b = 2;
        this.c = 3;
        this.e = "收起";
        this.f = "展开";
        this.g = "展开";
        this.h = "... ";
        this.i = -1;
        this.j = "";
        this.l = new ClickableSpan() { // from class: X.0X0g
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                ECShortVideoExpandableTextView eCShortVideoExpandableTextView = this.a;
                boolean z = !eCShortVideoExpandableTextView.d;
                eCShortVideoExpandableTextView.d = z;
                if (z) {
                    eCShortVideoExpandableTextView.g = eCShortVideoExpandableTextView.f;
                    eCShortVideoExpandableTextView.a = eCShortVideoExpandableTextView.c;
                    eCShortVideoExpandableTextView.k = true;
                } else {
                    eCShortVideoExpandableTextView.g = eCShortVideoExpandableTextView.e;
                    eCShortVideoExpandableTextView.a = eCShortVideoExpandableTextView.b;
                }
                eCShortVideoExpandableTextView.setTextInner(eCShortVideoExpandableTextView.j);
                this.a.invalidate();
            }
        };
        setBreakStrategy(0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040554, R.attr.__res_0x7f040555, R.attr.__res_0x7f040556, R.attr.__res_0x7f040557, R.attr.__res_0x7f04055b});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i = typedArrayObtainStyledAttributes.getInt(0, 2);
            this.b = i;
            this.a = i;
            this.c = typedArrayObtainStyledAttributes.getInt(2, 3);
            String string = typedArrayObtainStyledAttributes.getString(3);
            this.f = string != null ? string : "展开";
            String string2 = typedArrayObtainStyledAttributes.getString(1);
            String str = string2 != null ? string2 : "收起";
            this.e = str;
            this.g = str;
            this.i = typedArrayObtainStyledAttributes.getColor(4, -1);
        }
    }
}
