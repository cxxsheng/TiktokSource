package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.C0SW1;
import X.C0XNL;
import X.C2283581EJt;
import X.C759160TjT;
import X.InterfaceC2152408Op;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TrackEditView extends RelativeLayout {
    public Map<Integer, View> a;
    public final UnifyTrimTrackClipView b;
    public final C2283581EJt c;
    public final View d;
    public final View e;
    public final View f;
    public View g;
    public View h;
    public final float i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13582m;
    public int n;
    public int o;
    public NLETrackSlot p;
    public float q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13583t;
    public boolean u;
    public InterfaceC2152408Op v;

    public final InterfaceC2152408Op getCallBack() {
        return this.v;
    }

    public final int getLeftClipTime() {
        return this.f13582m;
    }

    public final float getPaddingDp() {
        return this.i;
    }

    public final View getPlayHead() {
        return this.g;
    }

    public final View getPlayHeadTip() {
        return this.h;
    }

    public final int getContentLeftBorder() {
        return this.d.getRight();
    }

    public final int getContentRightBorder() {
        return this.e.getLeft();
    }

    public final int getRightClipTime() {
        return this.o - this.n;
    }

    public final void setCallBack(InterfaceC2152408Op interfaceC2152408Op) {
        this.v = interfaceC2152408Op;
    }

    public final void setPlayHead(View view) {
        this.g = view;
    }

    public final void setPlayHeadTip(View view) {
        this.h = view;
    }

    public final int LIZIZ(int i) {
        float f = this.q;
        if (f == 0.0f) {
            return 0;
        }
        return (int) ((i - this.r) / f);
    }

    public final void LIZJ(int i) {
        if (this.u) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            return;
        }
        View view2 = this.g;
        if (view2 == null) {
            return;
        }
        C759160TjT.LIZ(view2);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.TrackEditView", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_editpanel_trim_TrackEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TrackEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new LinkedHashMap();
        this.i = 50.0f;
        int iLIZ = C0SW1.LIZ(18.0f);
        this.j = iLIZ;
        this.k = C0SW1.LIZ(9.0f);
        int iLIZ2 = C0SW1.LIZ(50.0f);
        this.l = iLIZ2;
        int iLIZ3 = C0SW1.LIZ(41.0f);
        this.r = iLIZ + iLIZ2;
        this.s = 20;
        this.u = true;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3776, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dv_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        UnifyTrimTrackClipView unifyTrimTrackClipView = (UnifyTrimTrackClipView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = unifyTrimTrackClipView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.opc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_k_res_0x7f0a91e4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b0q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: X.04ia
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1216104ia.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1216104ia viewOnClickListenerC1216104ia, View view) {
                String simpleName;
                viewOnClickListenerC1216104ia.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1216104ia.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.TrackEditView$1", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_editpanel_trim_TrackEditView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        unifyTrimTrackClipView.getTrackClipHandler().LIZJ.LIZLLL = new ALambdaS933S0100000_49(this, 259);
        unifyTrimTrackClipView.getTrackClipHandler().LIZJ.LIZIZ = new ALambdaS985S0100000_49(this, 17);
        unifyTrimTrackClipView.getTrackClipHandler().LIZJ.LIZJ = new ALambdaS933S0100000_49(this, 260);
        unifyTrimTrackClipView.getTrackClipHandler().LIZLLL.LIZLLL = new ALambdaS933S0100000_49(this, 261);
        unifyTrimTrackClipView.getTrackClipHandler().LIZLLL.LIZIZ = new ALambdaS985S0100000_49(this, 18);
        unifyTrimTrackClipView.getTrackClipHandler().LIZLLL.LIZJ = new ALambdaS933S0100000_49(this, 262);
        IndicatorExternalsKt.LIZ(LIZ(R.id.os6), iLIZ3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.os6), new ACListenerS42S0100000_4(this, 574));
        IndicatorExternalsKt.LIZ(LIZ(R.id.right_btn), iLIZ3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.right_btn), new ACListenerS42S0100000_4(this, 575));
        TrimEditPanelScene.w.getClass();
        this.c = new C2283581EJt(unifyTrimTrackClipView, TrimEditPanelScene.y);
    }
}
