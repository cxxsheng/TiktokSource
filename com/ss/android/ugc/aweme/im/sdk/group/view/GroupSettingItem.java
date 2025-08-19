package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.C0XNL;
import X.C1435805cv;
import X.C1865790yXm;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class GroupSettingItem extends RelativeLayout {
    public final Lazy a;
    public final Lazy b;
    public Function1<? super Boolean, Boolean> c;
    public String d;

    private final DmtTextView getTitleTv() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final SwitchCompat getSwitch() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SwitchCompat) value;
    }

    public final void setOnSwitchChangeListener(Function1<? super Boolean, Boolean> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = v;
    }

    public final void setIsChecked(boolean z) {
        getSwitch().setChecked(z);
        C1435805cv.LIZLLL(this, this.d, z);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.GroupSettingItem", "com_ss_android_ugc_aweme_im_sdk_group_view_GroupSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406eb, R.attr.__res_0x7f0406ed});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(1);
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        if (string != null && string.length() > 0) {
            getTitleTv().setText(string);
        }
        this.d = string;
        if (dimension != -1.0f) {
            getTitleTv().setTextSize(dimension / getContext().getResources().getDisplayMetrics().density);
        }
    }

    public GroupSettingItem(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet, 0);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 311));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 310));
        View.inflate(getContext(), R.layout.__res_0x7f0d1ab1, this);
        if (C1865790yXm.LJIILJJIL()) {
            i = R.color.__res_0x7f0607ec;
        } else {
            i = R.color.__res_0x7f0607eb;
        }
        if (C1865790yXm.LJIILJJIL()) {
            i2 = R.color.__res_0x7f0607ea;
        } else {
            i2 = R.color.__res_0x7f0607e9;
        }
        getSwitch().setTrackTintList(AppCompatResources.getColorStateList(getContext(), i));
        getSwitch().setThumbTintList(AppCompatResources.getColorStateList(getContext(), i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 2800));
        LIZ(attributeSet);
        LIZ(attributeSet);
    }
}
