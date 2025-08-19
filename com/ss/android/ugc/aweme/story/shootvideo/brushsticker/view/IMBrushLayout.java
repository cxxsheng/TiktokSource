package com.ss.android.ugc.aweme.story.shootvideo.brushsticker.view;

import X.C0SYC;
import X.C0XNL;
import X.C1362860lSb;
import X.InterfaceC1372180lhd;
import X.InterfaceC727150SXm;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS78S0101000_17;
import Y.ATListenerS251S0000000_17;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import defpackage.v2;

/* loaded from: classes10.dex */
public class IMBrushLayout extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public View a;
    public ColorSelectLayout b;
    public ImageView c;
    public View d;
    public boolean e;
    public View f;
    public C0SYC g;
    public InterfaceC727150SXm h;
    public IMBrushView i;
    public int j;

    public View getBrushView() {
        return this.i;
    }

    public View getCancelView() {
        return this.d;
    }

    public void setStoryEditViewShowListener(C0SYC c0syc) {
        this.g = c0syc;
    }

    public void setStoryBrushListener(InterfaceC727150SXm interfaceC727150SXm) {
        this.h = interfaceC727150SXm;
        IMBrushView iMBrushView = this.i;
        if (iMBrushView != null) {
            iMBrushView.setStoryBrushListener(interfaceC727150SXm);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.brushsticker.v.IMBrushLayout", "com_ss_android_ugc_aweme_story_shootvideo_brushsticker_view_IMBrushLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public IMBrushLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = true;
        this.j = 2;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2122, (ViewGroup) null);
        this.a = viewInflate;
        this.i = (IMBrushView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cbw);
        this.b = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.d7__res_0x7f0a1f80);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.cbv);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.cbn);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.zjx);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS54S0100000_17(this, 86));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new DebounceOnClickListener() { // from class: X.0SXN
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                InterfaceC727150SXm interfaceC727150SXm = this.a.h;
                if (interfaceC727150SXm != null) {
                    C0SXM c0sxm = (C0SXM) interfaceC727150SXm;
                    C0S1H c0s1h = c0sxm.LIZ.LIZIZ;
                    if (c0s1h != null) {
                        int iLJIJJ = c0s1h.LJIJJ();
                        if (c0sxm.LIZ.LIZ.getCancelView().getVisibility() == 0 && iLJIJJ == 0) {
                            c0sxm.LIZ.LIZ.getCancelView().setVisibility(8);
                        }
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS54S0100000_17(this, 87));
        this.b.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0SXO
            @Override // X.InterfaceC1372180lhd
            public final void LIZ(int i) {
                InterfaceC727150SXm interfaceC727150SXm = this.LIZ.h;
                if (interfaceC727150SXm != null) {
                    C0SXM c0sxm = (C0SXM) interfaceC727150SXm;
                    C0S1H c0s1h = c0sxm.LIZ.LIZIZ;
                    if (c0s1h != null) {
                        c0s1h.LLILZLL(i);
                        c0sxm.LIZ.LJ = i;
                    }
                    CreativeMonitorExperiment.LJII("select_brush_color", new AObjectS78S0101000_17(c0sxm, i, 2));
                }
            }
        });
        addView(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zub).setPadding(0, (int) UIUtils.dip2Px(getContext(), 40.0f), 0, 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(3L);
        objectAnimatorOfFloat.start();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.c, new ATListenerS251S0000000_17(1));
        C1362860lSb.LIZJ(this.d);
        C1362860lSb.LIZJ(this.f);
    }
}
