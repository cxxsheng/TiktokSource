package com.ss.android.ugc.aweme.share.socialpanel.dialog;

import X.C0XNL;
import X.InterfaceC1083840eCZ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SocialActionsIMEditPanel extends FrameLayout implements LifecycleOwner, InterfaceC1083840eCZ {
    public final DmtEditText a;
    public DmtTextView b;
    public Function1<? super Boolean, Unit> c;
    public final LifecycleRegistry d;
    public SocialActionsPanelVM e;

    @Override // X.InterfaceC1083840eCZ
    public DmtEditText getEditArea() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.d;
    }

    @Override // X.InterfaceC1083840eCZ
    public String getEditContent() {
        Editable text;
        DmtEditText dmtEditText = this.a;
        if (dmtEditText != null) {
            text = dmtEditText.getText();
        } else {
            text = null;
        }
        return String.valueOf(text);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        this.d.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.d.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        super.onDetachedFromWindow();
    }

    @Override // X.InterfaceC1083840eCZ
    public void setShareCallback(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
    }

    public final void setViewModel(SocialActionsPanelVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.e = vm;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.di.SocialActionsIMEditPanel", "com_ss_android_ugc_aweme_share_socialpanel_dialog_SocialActionsIMEditPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1083840eCZ
    public final void LIZ(List<IMContact> selectedContactList) {
        int i;
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(selectedContactList, "selectedContactList");
        if (selectedContactList.size() >= 1) {
            setVisibility(0);
            setClickable(true);
            setFocusable(true);
            if (selectedContactList.isEmpty()) {
                SocialActionsPanelVM socialActionsPanelVM = this.e;
                if (socialActionsPanelVM != null && !socialActionsPanelVM.dl1() && (dmtTextView = this.b) != null) {
                    dmtTextView.setVisibility(8);
                    return;
                }
                return;
            }
            DmtTextView dmtTextView2 = this.b;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.b;
            if (dmtTextView3 == null) {
                return;
            }
            if (selectedContactList.size() == 1) {
                SocialActionsPanelVM socialActionsPanelVM2 = this.e;
                if (socialActionsPanelVM2 != null && socialActionsPanelVM2.dl1()) {
                    i = R.string.__res_0x7f1180ce;
                } else {
                    i = R.string.__res_0x7f1181a8;
                }
            } else {
                SocialActionsPanelVM socialActionsPanelVM3 = this.e;
                if (socialActionsPanelVM3 != null && socialActionsPanelVM3.dl1()) {
                    i = R.string.__res_0x7f1180cf;
                } else {
                    i = R.string.__res_0x7f118136;
                }
            }
            dmtTextView3.setText(i);
            return;
        }
        setVisibility(4);
        setClickable(false);
        setFocusable(false);
        KeyboardUtils.dismissKeyboard(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialActionsIMEditPanel(Context ctx, AttributeSet attributeSet) {
        DmtTextView dmtTextView;
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.d = new LifecycleRegistry(this);
        View.inflate(ctx, R.layout.__res_0x7f0d3379, this);
        this.a = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.he3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fep);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yfl);
        SocialActionsPanelVM socialActionsPanelVM = this.e;
        if (socialActionsPanelVM != null && socialActionsPanelVM.dl1() && (dmtTextView = this.b) != null) {
            dmtTextView.setText(R.string.__res_0x7f1180ce);
        }
        DmtTextView dmtTextView2 = this.b;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 3868));
        }
    }
}
