package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C0XNL;
import X.InterfaceC20555715Ou;
import Y.ATListenerS632S0100000_26;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingExpandViewBugfix;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.ImExpandableTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class ImExpandableTextView extends AppCompatTextView {
    public static final /* synthetic */ int j = 0;
    public SpannableString a;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;
    public InterfaceC20555715Ou g;
    public ATListenerS632S0100000_26 h;
    public Function1<? super View, Unit> i;

    public final int getOriginTextHeight() {
        return LJIJJ(this.a).getHeight();
    }

    public final View.OnTouchListener getLinkClickListener() {
        ATListenerS632S0100000_26 aTListenerS632S0100000_26 = this.h;
        if (aTListenerS632S0100000_26 != null) {
            Intrinsics.checkNotNull(aTListenerS632S0100000_26);
            return aTListenerS632S0100000_26;
        }
        ATListenerS632S0100000_26 aTListenerS632S0100000_262 = new ATListenerS632S0100000_26(this, 4);
        this.h = aTListenerS632S0100000_262;
        Intrinsics.checkNotNull(aTListenerS632S0100000_262);
        return aTListenerS632S0100000_262;
    }

    public final void setOutAreaClickListener(Function1<? super View, Unit> function1) {
        this.i = function1;
    }

    public final void setHeightChangeListener(InterfaceC20555715Ou listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    public final void setOriginText(final SpannableString originText) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.15Ot
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImExpandableTextView imExpandableTextView = this.a;
                imExpandableTextView.a = originText;
                imExpandableTextView.LJIJJLI(true);
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.groupowner.exp1.vie.ImExpandableTextView", "com_ss_android_ugc_aweme_im_search_groupowner_exp_viewholder_ImExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Layout LJIJJ(SpannableString spannableString) {
        int i = Build.VERSION.SDK_INT;
        if (i > 23) {
            StaticLayout.Builder ellipsizedWidth = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).setEllipsize(getEllipsize()).setEllipsizedWidth((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            Intrinsics.checkNotNullExpressionValue(ellipsizedWidth, "setEllipsizedWidth(...)");
            if (i > 28) {
                ellipsizedWidth.setUseLineSpacingFromFallbacks(isFallbackLineSpacing());
            } else {
                if (i > 26) {
                }
                StaticLayout staticLayoutBuild = ellipsizedWidth.build();
                Intrinsics.checkNotNull(staticLayoutBuild);
                return staticLayoutBuild;
            }
            ellipsizedWidth.setJustificationMode(getJustificationMode());
            StaticLayout staticLayoutBuild2 = ellipsizedWidth.build();
            Intrinsics.checkNotNull(staticLayoutBuild2);
            return staticLayoutBuild2;
        }
        return new StaticLayout(spannableString, getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), false);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, android.text.SpannableStringBuilder, java.lang.CharSequence] */
    public final void LJIJJLI(boolean z) {
        SpannableString spannableString;
        SpannableString spannableString2 = this.a;
        Layout layoutLJIJJ = LJIJJ(spannableString2);
        Layout layoutLJIJJ2 = LJIJJ(spannableString2);
        if (this.f > 0) {
            int lineCount = layoutLJIJJ.getLineCount();
            int i = this.f;
            if (lineCount > i) {
                int lineStart = layoutLJIJJ.getLineStart(i);
                if (((Boolean) SettingExpandViewBugfix.LIZ.getValue()).booleanValue()) {
                    CharSequence charSequenceSubSequence = spannableString2.subSequence(0, lineStart - 1);
                    if (!(charSequenceSubSequence instanceof SpannableString) || (spannableString = (SpannableString) charSequenceSubSequence) == null) {
                        spannableString = new SpannableString("");
                    }
                } else {
                    CharSequence charSequenceSubSequence2 = spannableString2.subSequence(0, lineStart - 1);
                    Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence2, "subSequence(...)");
                    CharSequence charSequenceTrimEnd = StringsKt__StringsKt.trimEnd(charSequenceSubSequence2);
                    if (!(charSequenceTrimEnd instanceof SpannableString) || (spannableString = (SpannableString) charSequenceTrimEnd) == null) {
                        spannableString = new SpannableString("");
                    }
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? Append = new SpannableStringBuilder().append((CharSequence) spannableString).append((CharSequence) "... ").append((CharSequence) this.b);
                objectRef.element = Append;
                SpannableString spannableStringValueOf = SpannableString.valueOf(Append);
                Intrinsics.checkNotNullExpressionValue(spannableStringValueOf, "valueOf(...)");
                Layout layoutLJIJJ3 = LJIJJ(spannableStringValueOf);
                while (layoutLJIJJ3.getLineCount() > this.f && lineStart - 1 > 0) {
                    if (((Boolean) SettingExpandViewBugfix.LIZ.getValue()).booleanValue()) {
                        CharSequence charSequenceSubSequence3 = spannableString.subSequence(0, lineStart - 1);
                        if (!(charSequenceSubSequence3 instanceof SpannableString) || (spannableString = (SpannableString) charSequenceSubSequence3) == null) {
                            spannableString = new SpannableString("");
                        }
                    } else {
                        CharSequence charSequenceSubSequence4 = spannableString.subSequence(0, lineStart - 1);
                        Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence4, "subSequence(...)");
                        CharSequence charSequenceTrimEnd2 = StringsKt__StringsKt.trimEnd(charSequenceSubSequence4);
                        if (!(charSequenceTrimEnd2 instanceof SpannableString) || (spannableString = (SpannableString) charSequenceTrimEnd2) == null) {
                            spannableString = new SpannableString("");
                        }
                    }
                    ?? Append2 = new SpannableStringBuilder().append((CharSequence) spannableString).append((CharSequence) "... ").append((CharSequence) this.b);
                    objectRef.element = Append2;
                    SpannableString spannableStringValueOf2 = SpannableString.valueOf(Append2);
                    Intrinsics.checkNotNullExpressionValue(spannableStringValueOf2, "valueOf(...)");
                    layoutLJIJJ3 = LJIJJ(spannableStringValueOf2);
                }
                InterfaceC20555715Ou interfaceC20555715Ou = this.g;
                if (interfaceC20555715Ou != null) {
                    interfaceC20555715Ou.LIZ(layoutLJIJJ3.getHeight(), !z, new ALambdaS567S0200000_42(objectRef, (Ref.ObjectRef<SpannableStringBuilder>) this, (ImExpandableTextView) 28));
                    return;
                }
                return;
            }
        }
        setText(this.a);
        InterfaceC20555715Ou interfaceC20555715Ou2 = this.g;
        if (interfaceC20555715Ou2 != null) {
            interfaceC20555715Ou2.LIZ(layoutLJIJJ2.getHeight(), false, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImExpandableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SpannableString("");
        String string = context.getString(R.string.__res_0x7f113d2a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.b = string;
        String string2 = context.getString(R.string.__res_0x7f113f00);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.c = string2;
        this.f = 3;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0400d2, R.attr.__res_0x7f0400d3, R.attr.__res_0x7f0400d4, R.attr.__res_0x7f0400d5, R.attr.__res_0x7f0400d6, R.attr.__res_0x7f0400d8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string3 = typedArrayObtainStyledAttributes.getString(3);
        if (string3 == null) {
            string3 = getContext().getString(R.string.__res_0x7f113d2a);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        }
        this.a = new SpannableString(string3);
        String string4 = typedArrayObtainStyledAttributes.getString(0);
        if (string4 == null) {
            string4 = getContext().getString(R.string.__res_0x7f113f00);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        }
        this.b = string4;
        String string5 = typedArrayObtainStyledAttributes.getString(4);
        if (string5 == null) {
            string5 = getContext().getString(R.string.__res_0x7f113d2a);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        }
        this.c = string5;
        this.d = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        this.e = typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        this.f = typedArrayObtainStyledAttributes.getInt(2, 3);
        typedArrayObtainStyledAttributes.recycle();
    }
}
