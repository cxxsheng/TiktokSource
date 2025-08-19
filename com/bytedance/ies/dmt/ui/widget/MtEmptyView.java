package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import X.C0ZAZ;
import X.C1485805kz;
import android.content.Context;
import android.content.res.Resources;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes22.dex */
public class MtEmptyView extends LinearLayout implements IColorChangeListener, C0ZAZ {
    public static final Float j = Float.valueOf(24.0f);
    public LinearLayout a;
    public FrameLayout b;
    public ImageView c;
    public DmtTextView d;
    public DmtTextView e;
    public int f;
    public DmtDefaultStatus g;
    public FrameLayout h;
    public DmtTextView i;

    public final void LIZIZ() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int i;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (this.a == null || this.g == null) {
            return;
        }
        Resources resources = getResources();
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            if (this.g.LJIIZILJ) {
                if (this.f == 0) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062482);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062481);
                }
                dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            } else {
                if (this.f == 0) {
                    i = R.color.__res_0x7f06247e;
                } else {
                    i = R.color.__res_0x7f06247d;
                }
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
            }
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            if (this.f == 0) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062482);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062481);
            }
            dmtTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.odg);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_empty);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iyu);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hm__res_0x7f0a3558);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wbt);
        if (ViewCompat.getLayoutDirection(this) == 1) {
            setLayoutDirection(0);
            this.a.setLayoutDirection(1);
        }
    }

    public MtEmptyView(Context context) {
        super(context);
        this.f = C1485805kz.LIZ.LIZ;
    }

    public static MtEmptyView LIZ(Context context) {
        return (MtEmptyView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d200d, (ViewGroup) null);
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) throws Resources.NotFoundException {
        if (this.f != i) {
            this.f = i;
            LIZIZ();
        }
    }

    public void setTopUsedHeight(int i) {
        DmtDefaultStatus dmtDefaultStatus = this.g;
        if (dmtDefaultStatus != null && dmtDefaultStatus.LJIJ) {
            this.h.setPadding(0, 0, 0, ((int) UIUtils.dip2Px(getContext(), j.floatValue())) + i);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.MtEmptyView", "com_bytedance_ies_dmt_ui_widget_MtEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0ZAZ
    public void setStatus(DmtDefaultStatus dmtDefaultStatus) {
        if (dmtDefaultStatus == null) {
            return;
        }
        this.g = dmtDefaultStatus;
        if (dmtDefaultStatus.LJIILIIL) {
            this.b.setVisibility(0);
            this.c.setImageDrawable(this.g.LIZLLL);
        } else {
            this.b.setVisibility(8);
        }
        DmtDefaultStatus dmtDefaultStatus2 = this.g;
        if (dmtDefaultStatus2.LJIILJJIL) {
            this.d.setText(dmtDefaultStatus2.LJ);
        }
        if (this.g.LJIIZILJ) {
            TextViewCompat.setTextAppearance(this.d, R.style.__res_0x7f120720);
        }
        DmtDefaultStatus dmtDefaultStatus3 = this.g;
        if (dmtDefaultStatus3.LJIILL) {
            this.e.setText(dmtDefaultStatus3.LJFF);
            if (this.g.LJIILLIIL) {
                this.e.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        DmtDefaultStatus dmtDefaultStatus4 = this.g;
        if (dmtDefaultStatus4.LJIJ) {
            this.i.setText(dmtDefaultStatus4.LJIIIIZZ);
            this.h.setVisibility(0);
            this.i.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this.g.LJIIJ);
        }
        LIZIZ();
    }

    public MtEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = C1485805kz.LIZ.LIZ;
    }
}
