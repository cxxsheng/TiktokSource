package com.ss.android.ugc.aweme.feed.ui.wight;

import X.C0XNL;
import X.InterfaceC1382030lxW;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class DuxButtonForFollowUser extends DuxButton implements InterfaceC1382030lxW {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public boolean E;
    public LifecycleOwner F;
    public final String y;
    public final String z;

    public final boolean getAutoCheckFollowStatus() {
        return this.E;
    }

    public final LifecycleOwner getOutInjectLifecycleOwner() {
        return this.F;
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        LifecycleOwner lifecycleOwner = this.F;
        if (lifecycleOwner != null) {
            return lifecycleOwner;
        }
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return (LifecycleOwner) context;
    }

    public final void setAutoCheckFollowStatus(boolean z) {
        this.E = z;
    }

    public final void setOutInjectLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.F = lifecycleOwner;
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) {
        LJIIIZ(i, 0);
    }

    @Override // com.bytedance.dux.button.DuxButton, com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.wight.DuxButtonForFollowUser", "com_ss_android_ugc_aweme_feed_ui_wight_DuxButtonForFollowUser_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxButtonForFollowUser(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) {
        String str;
        int i3;
        int i4;
        Drawable drawable;
        if (!this.E) {
            return;
        }
        setVisibility(0);
        if (i != 1 && i != 2) {
            if (i != 3) {
                str = this.y;
                i3 = this.A;
                i4 = this.C;
                drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082e4b);
            } else {
                setVisibility(8);
                return;
            }
        } else {
            str = this.z;
            i3 = this.B;
            i4 = this.D;
            drawable = null;
        }
        setText(str);
        setTextColor(i3);
        setBackgroundTintList(ColorStateList.valueOf(i4));
        if (drawable != null) {
            setIcon(drawable);
            setIconSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            setIconTint(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)));
            return;
        }
        setIcon(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxButtonForFollowUser(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.E = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405dd, R.attr.__res_0x7f0405de, R.attr.__res_0x7f0405df, R.attr.__res_0x7f0405e0, R.attr.__res_0x7f0405e4, R.attr.__res_0x7f0405e5, R.attr.__res_0x7f0405e6});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.D = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060078));
        this.C = typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
        this.B = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
        this.A = typedArrayObtainStyledAttributes.getColor(6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        String string = typedArrayObtainStyledAttributes.getString(2);
        this.z = string == null ? "已关注" : string;
        String string2 = typedArrayObtainStyledAttributes.getString(5);
        this.y = string2 == null ? "关注" : string2;
        this.E = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
