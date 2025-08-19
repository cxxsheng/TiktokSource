package com.ss.android.ugc.aweme.face2face.ui;

import X.C0XNL;
import X.InterfaceC1382030lxW;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.model.F2fCouponInfo;
import defpackage.v2;

/* loaded from: classes12.dex */
public class Face2FaceFollowBtn extends AppCompatTextView implements InterfaceC1382030lxW {
    public int a;
    public F2fCouponInfo b;

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        return (ComponentActivity) ViewUtils.getActivity(this);
    }

    public void setCouponInfo(F2fCouponInfo f2fCouponInfo) {
        this.b = f2fCouponInfo;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ui.Face2FaceFollowBtn", "com_ss_android_ugc_aweme_face2face_ui_Face2FaceFollowBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) throws Resources.NotFoundException {
        if (this.a == i) {
            return;
        }
        this.a = i;
        setVisibility(0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            setText(getResources().getText(R.string.__res_0x7f113291));
                            setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
                            return;
                        }
                        return;
                    }
                    setVisibility(8);
                    return;
                }
                setText(getResources().getText(R.string.__res_0x7f1133b5));
                setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
                return;
            }
            setText(getResources().getText(R.string.__res_0x7f1132a2));
            setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
            return;
        }
        CharSequence text = getResources().getText(R.string.__res_0x7f11314f);
        F2fCouponInfo f2fCouponInfo = this.b;
        if (f2fCouponInfo != null && !TextUtils.isEmpty(f2fCouponInfo.getBtnTxt())) {
            text = f2fCouponInfo.getBtnTxt();
        }
        setText(text);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        setFollowStatus(i);
    }

    public Face2FaceFollowBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
    }
}
