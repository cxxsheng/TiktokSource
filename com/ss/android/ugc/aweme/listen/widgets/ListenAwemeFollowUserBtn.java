package com.ss.android.ugc.aweme.listen.widgets;

import X.C0XNL;
import X.InterfaceC1382030lxW;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ListenAwemeFollowUserBtn extends FrameLayout implements InterfaceC1382030lxW {
    public final Lazy a;

    private final int getMFollowedBackgroundResId() {
        return R.drawable.__res_0x7f0842a4;
    }

    private final int getMFollowedTextColorResId() {
        return R.color.__res_0x7f060291;
    }

    private final int getMUnFollowedBackgroundResId() {
        return R.drawable.__res_0x7f0842a3;
    }

    private final int getMUnFollowedTextColorResId() {
        return R.color.ConstTextInverse;
    }

    private final TextView getMTextView() {
        return (TextView) this.a.getValue();
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        Activity activity = ViewUtils.getActivity(this);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (ComponentActivity) activity;
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) throws Resources.NotFoundException {
        LJIIIZ(i, 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.wid.ListenAwemeFollowUserBtn", "com_ss_android_ugc_aweme_listen_widgets_ListenAwemeFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeFollowUserBtn(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS832S0100000_1(this, 328));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21bc, this, true);
        setBackground(ContextCompat.getDrawable(context, getMUnFollowedBackgroundResId()));
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        CharSequence text;
        int mFollowedTextColorResId;
        int mFollowedBackgroundResId;
        int i3;
        setVisibility(0);
        int i4 = R.string.__res_0x7f1125b7;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Resources resources = getResources();
                        if (i2 == 1) {
                            i3 = R.string.__res_0x7f1174ff;
                        } else {
                            i3 = R.string.__res_0x7f11314f;
                        }
                        text = resources.getText(i3);
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        mFollowedTextColorResId = getMUnFollowedTextColorResId();
                        mFollowedBackgroundResId = getMUnFollowedBackgroundResId();
                    } else {
                        text = getResources().getText(R.string.__res_0x7f113291);
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        mFollowedTextColorResId = getMFollowedTextColorResId();
                        mFollowedBackgroundResId = getMFollowedBackgroundResId();
                    }
                } else {
                    setVisibility(8);
                    return;
                }
            } else {
                text = getResources().getText(R.string.__res_0x7f1125b7);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                mFollowedTextColorResId = getMFollowedTextColorResId();
                mFollowedBackgroundResId = getMFollowedBackgroundResId();
            }
        } else {
            Resources resources2 = getResources();
            if (i2 != 1) {
                i4 = R.string.__res_0x7f1132a2;
            }
            text = resources2.getText(i4);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            mFollowedTextColorResId = getMFollowedTextColorResId();
            mFollowedBackgroundResId = getMFollowedBackgroundResId();
        }
        getMTextView().setText(text);
        getMTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), mFollowedTextColorResId));
        setBackground(ContextCompat.getDrawable(getContext(), mFollowedBackgroundResId));
    }
}
