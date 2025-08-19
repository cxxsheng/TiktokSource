package com.ss.android.ugc.aweme.profile.ui.view;

import X.C0XNL;
import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileCollapseTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class ProfileCollapseTextView extends AppCompatTextView {
    public ProfileCollapseTextView() {
        throw null;
    }

    public final void setText(final SpannableString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.093m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProfileCollapseTextView profileCollapseTextView = this.a;
                SpannableString spannableString = text;
                profileCollapseTextView.getClass();
                try {
                    Layout layoutLJIJJ = profileCollapseTextView.LJIJJ(spannableString);
                    if (layoutLJIJJ.getLineCount() > 2) {
                        int lineStart = layoutLJIJJ.getLineStart(1) - 1;
                        do {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(spannableString.subSequence(0, lineStart).toString());
                            sb.append("...");
                            if (profileCollapseTextView.LJIJJ(StringBuilderCache.release(sb)).getLineCount() <= 1) {
                                break;
                            } else {
                                lineStart--;
                            }
                        } while (lineStart != 0);
                        profileCollapseTextView.setText(new SpannableStringBuilder(spannableString).replace(lineStart, profileCollapseTextView.LJIJJLI(spannableString, spannableString.length() - lineStart) + 1, (CharSequence) "..."));
                        return;
                    }
                    if (layoutLJIJJ.getLineCount() == 2 && layoutLJIJJ.getLineStart(1) == spannableString.length() - 1) {
                        profileCollapseTextView.setText(new SpannableStringBuilder(spannableString).insert(spannableString.length() - 2, (CharSequence) "\n"));
                    } else {
                        profileCollapseTextView.setText((CharSequence) spannableString);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.v.pro210", "hcol13te", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleCollapseText failed: ");
                    sb2.append((Object) spannableString);
                    EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb2));
                    profileCollapseTextView.setText((CharSequence) spannableString);
                }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.v.pro210", "com_ss_android_ugc_aweme_profile_ui_view_ProfileCollapseTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Layout LJIJJ(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i > 23) {
            StaticLayout.Builder ellipsizedWidth = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).setEllipsize(getEllipsize()).setEllipsizedWidth((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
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
        return new StaticLayout(charSequence, getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCollapseTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int LJIJJLI(SpannableString spannableString, int i) {
        int i2;
        if (LJIJJ(spannableString.subSequence(i, spannableString.length()).toString()).getLineCount() == 1) {
            do {
                i2 = i - 1;
                if (LJIJJ(spannableString.subSequence(i2, spannableString.length()).toString()).getLineCount() != 1) {
                    break;
                }
                i = i2;
            } while (i2 != 0);
        } else {
            while (LJIJJ(spannableString.subSequence(i, spannableString.length()).toString()).getLineCount() > 1) {
                i++;
                if (i == spannableString.length()) {
                    return i;
                }
            }
        }
        return i;
    }
}
