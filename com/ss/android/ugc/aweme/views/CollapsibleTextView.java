package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C1069103zy;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class CollapsibleTextView extends C1069103zy {
    public int a;
    public String b;
    public boolean c;
    public String d;
    public final String e;

    public final void LJJ() {
        boolean z;
        String str;
        int intrinsicWidth;
        int intrinsicWidth2;
        try {
            if (!TextUtils.isEmpty(this.b) && getLayout() != null && !TextUtils.isEmpty(this.d)) {
                String strSubstring = this.b;
                if (this.a - 1 >= 0) {
                    if (getLayout().getLineCount() >= this.a) {
                        int lineStart = getLayout().getLineStart(this.a - 1);
                        int lineEnd = getLayout().getLineEnd(this.a - 1);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.e);
                        sb.append(this.d);
                        String strRelease = StringBuilderCache.release(sb);
                        int iMin = Math.min(lineEnd, this.b.length());
                        TextPaint paint = getPaint();
                        if (getCompoundDrawables()[0] == null) {
                            intrinsicWidth = 0;
                        } else {
                            intrinsicWidth = getCompoundDrawables()[0].getIntrinsicWidth() + getCompoundDrawablePadding();
                        }
                        if (getCompoundDrawables()[2] == null) {
                            intrinsicWidth2 = 0;
                        } else {
                            intrinsicWidth2 = getCompoundDrawables()[2].getIntrinsicWidth() + getCompoundDrawablePadding();
                        }
                        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - (intrinsicWidth + intrinsicWidth2);
                        while (lineStart < iMin) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strSubstring.substring(lineStart, iMin));
                            sb2.append(strRelease);
                            if (paint.measureText(StringBuilderCache.release(sb2)) <= measuredWidth) {
                                break;
                            } else {
                                iMin--;
                            }
                        }
                        if (iMin != this.b.length()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        strSubstring = strSubstring.substring(0, iMin);
                    } else {
                        z = false;
                    }
                    Object[] objArr = new Object[3];
                    objArr[0] = strSubstring;
                    if (!z) {
                        str = "";
                    } else {
                        str = this.e;
                    }
                    objArr[1] = str;
                    objArr[2] = this.d;
                    String str2 = String.format("%s%s%s", objArr);
                    if (!TextUtils.equals(getText().toString(), str2)) {
                        super.setText(str2, TextView.BufferType.SPANNABLE);
                        return;
                    }
                    return;
                }
                throw new RuntimeException("CollapsedLines must equal or greater than 1");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vie3.col16", "app1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            this.c = true;
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        this.a = i;
        LJJ();
    }

    public void setSuffixText(String str) {
        if (!TextUtils.equals(str, this.d)) {
            this.d = str;
            LJJ();
        }
    }

    @Override // X.C1069103zy, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.col16", "com_ss_android_ugc_aweme_views_CollapsibleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CollapsibleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (getLayout() == null) {
            z = true;
        } else {
            z = false;
        }
        super.onMeasure(i, i2);
        if (z) {
            this.c = true;
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String string;
        if (charSequence != null && charSequence.length() != 0 && !TextUtils.isEmpty(this.d)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append(this.e);
            sb.append(this.d);
            super.setText(StringBuilderCache.release(sb), bufferType);
            this.b = charSequence.toString();
            LJJ();
            return;
        }
        super.setText(charSequence, bufferType);
        if (charSequence == null) {
            string = "";
        } else {
            string = charSequence.toString();
        }
        this.b = string;
    }

    public CollapsibleTextView(Context context, AttributeSet attributeSet, int i) {
        String string;
        super(context, attributeSet, 0);
        this.a = 1;
        this.c = true;
        this.d = "";
        this.e = "…";
        this.a = getMaxLines();
        this.d = "";
        if (getText() == null) {
            string = null;
        } else {
            string = getText().toString();
        }
        this.b = string;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c || getLineCount() > 0) {
            this.c = false;
            LJJ();
        }
    }
}
