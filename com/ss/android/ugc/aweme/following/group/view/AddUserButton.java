package com.ss.android.ugc.aweme.following.group.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AddUserButton extends FrameLayout {
    public int a;
    public int b;
    public final Lazy c;

    private final int getMAddBackgroundResId() {
        return R.drawable.__res_0x7f084e83;
    }

    private final int getMAddTextColorResId() {
        return R.color.ConstTextInverse;
    }

    public static /* synthetic */ void getTheme$annotations() {
    }

    public final int getStatus() {
        return this.a;
    }

    public final int getTheme() {
        return this.b;
    }

    private final TextView getMTextView() {
        return (TextView) this.c.getValue();
    }

    private final int getMAddedBackgroundResId() {
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                return R.drawable.__res_0x7f085283;
            }
            return R.drawable.__res_0x7f085281;
        }
        return R.drawable.__res_0x7f085285;
    }

    private final int getMAddedTextColorResId() {
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                return R.color.TextPrimary;
            }
            return R.color.ConstTextInverse;
        }
        return R.color.TextReverse;
    }

    public final void setTheme(int i) {
        this.b = i;
    }

    public final void setText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getMTextView().setText(text);
    }

    public final void setTextSize(float f) {
        getMTextView().setTextSize(1, f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.gr.v.AddUserButton", "com_ss_android_ugc_aweme_following_group_view_AddUserButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAddUserStatus(int i) {
        CharSequence text;
        int mAddedTextColorResId;
        int mAddedBackgroundResId;
        this.a = i;
        setVisibility(0);
        if (i == 0) {
            text = getResources().getText(R.string.__res_0x7f116ee8);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            mAddedTextColorResId = getMAddTextColorResId();
            mAddedBackgroundResId = getMAddBackgroundResId();
        } else {
            text = getResources().getText(R.string.__res_0x7f116eeb);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            mAddedTextColorResId = getMAddedTextColorResId();
            mAddedBackgroundResId = getMAddedBackgroundResId();
        }
        getMTextView().setText(text);
        getMTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), mAddedTextColorResId));
        setBackground(ContextCompat.getDrawable(getContext(), mAddedBackgroundResId));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddUserButton(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS832S0100000_1(this, 261));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2a20, this, true);
        setBackground(ContextCompat.getDrawable(context, getMAddBackgroundResId()));
    }
}
