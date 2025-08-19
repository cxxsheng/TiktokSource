package com.ss.android.ugc.aweme.feed.danmaku.widget;

import X.C0X9S;
import X.C0X9W;
import X.C0XNL;
import X.C850720XIt;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DanAuthorEditText extends AppCompatEditText {
    public CharSequence a;
    public CharSequence b;
    public boolean c;
    public final C0X9S d;
    public final C0X9W e;
    public boolean f;
    public Function0<Unit> g;

    public final boolean getShowAuthorTag() {
        return this.f;
    }

    public final void LIZIZ() {
        int leadingMargin;
        int length;
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        if (this.f) {
            leadingMargin = this.e.getLeadingMargin(true);
        } else {
            leadingMargin = 0;
        }
        int i = width - leadingMargin;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = this.a;
        if (charSequence == null) {
            charSequence = "";
        }
        spannableStringBuilder.append(charSequence);
        if (this.f) {
            C0X9W c0x9w = this.e;
            CharSequence charSequence2 = this.a;
            if (charSequence2 != null) {
                length = charSequence2.length();
            } else {
                length = 0;
            }
            spannableStringBuilder.setSpan(c0x9w, 0, length, 18);
        }
        this.b = TextUtils.ellipsize(new SpannedString(spannableStringBuilder), getPaint(), i, TextUtils.TruncateAt.END);
        Editable text = getText();
        if (text == null || text.length() == 0) {
            setHint(this.b);
        }
        requestLayout();
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkNotNullParameter(outAttrs, "outAttrs");
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        outAttrs.imeOptions &= -1073741825;
        return inputConnectionOnCreateInputConnection;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.w.DanAuthorEditText", "com_ss_android_ugc_aweme_feed_danmaku_widget_DanAuthorEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAuthorTagVisibility(boolean z) {
        int length;
        this.f = z;
        setText(getText());
        Editable editableText = getEditableText();
        if (editableText != null) {
            length = editableText.length();
        } else {
            length = 0;
        }
        setSelection(length);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0X9U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DanAuthorEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f040466);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanAuthorEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new C0X9S();
        this.e = new C0X9W();
    }

    public final void LIZ(CharSequence content, long j, Function0<Unit> onTextChangedListener) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onTextChangedListener, "onTextChangedListener");
        int length = 0;
        setFilters(new InputFilter[]{this.d, new C850720XIt(this, new ALambdaS851S0100000_20(this, 386), j), new InputFilter() { // from class: X.0U4c
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                CharSequence charSequenceSubSequence;
                if (charSequence == null || (charSequenceSubSequence = charSequence.subSequence(i, i2)) == null || !StringsKt__StringsKt.contains$default(charSequenceSubSequence, '\n', false, 2, (Object) null)) {
                    return null;
                }
                return CollectionsKt___CollectionsKt.joinToString$default(StringsKt__StringsKt.split$default(charSequenceSubSequence, new char[]{'\n'}, false, 0, 6, (Object) null), "", null, null, 0, null, null, 62, null);
            }
        }});
        this.a = getHint();
        setText(content);
        this.g = onTextChangedListener;
        Editable editableText = getEditableText();
        if (editableText != null) {
            length = editableText.length();
        }
        setSelection(length);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int spanStart;
        int length;
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.c) {
            return;
        }
        this.c = true;
        EmojiViewHelper.checkEmoji(this);
        Editable text = getText();
        if (text != null) {
            spanStart = text.getSpanStart(this.e);
        } else {
            spanStart = -1;
        }
        if (spanStart == -1 && this.f) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) getText());
            spannableStringBuilder.setSpan(this.e, 0, 0, 18);
            setText(new SpannedString(spannableStringBuilder));
            Editable editableText = getEditableText();
            if (editableText != null) {
                length = editableText.length();
            } else {
                length = 0;
            }
            setSelection(length);
        } else if (text != null && text.getSpanStart(this.e) != -1 && !this.f && text != null) {
            text.removeSpan(this.e);
        }
        this.c = false;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0X9T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0<Unit> function0 = this.a.g;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }
}
