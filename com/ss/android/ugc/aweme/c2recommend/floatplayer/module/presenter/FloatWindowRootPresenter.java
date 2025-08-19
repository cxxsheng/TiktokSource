package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import X.C14HE;
import X.C1682640tmN;
import X.C507900JpB;
import X.C920003bv;
import X.InterfaceC1682730tmW;
import Y.ACListenerS33S0200000_20;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatWindowRootPresenter;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class FloatWindowRootPresenter extends AbsFloatWindowPresenter {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 268));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 269));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 267));

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void V() {
        Z(this);
        getView().setHapticFeedbackEnabled(false);
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS33S0200000_20(this, view, 30));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getView(), new View.OnTouchListener() { // from class: X.0lV6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View v, MotionEvent event) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getAction() == 2) {
                    v.setPressed(false);
                }
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(getView(), new View.OnLongClickListener() { // from class: X.050f
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13246050f.class.getName());
                return LIZ(this, view2);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13246050f viewOnLongClickListenerC13246050f, View view2) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13246050f.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.floatplayer.mod.pre.FloatWindowRootPresenter$initView$3", "com_ss_android_ugc_aweme_c2recommend_floatplayer_module_presenter_FloatWindowRootPresenter$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13246050f.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void W() {
        View viewViewNullable;
        int width;
        super.W();
        U().a.observe(getQContext().lifecycleOwner(), new C507900JpB(new ALambdaS930S0100000_46(this, 134)));
        InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) this.g.getValue();
        if (interfaceC1682730tmW == null || (viewViewNullable = interfaceC1682730tmW.la1()) == null) {
            viewViewNullable = getQuery().viewNullable();
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        int height = 0;
        if (viewViewNullable != null) {
            width = viewViewNullable.getWidth();
        } else {
            width = 0;
        }
        intRef.element = width;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (viewViewNullable != null) {
            height = viewViewNullable.getHeight();
        }
        intRef2.element = height;
        if (viewViewNullable != null) {
            viewViewNullable.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: X.1BI7
                public final /* synthetic */ FloatWindowRootPresenter c;

                {
                    this.c = this;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9 = i3 - i;
                    Ref.IntRef intRef3 = intRef;
                    if (i9 != intRef3.element || i4 - i2 != intRef2.element) {
                        intRef3.element = i9;
                        intRef2.element = i4 - i2;
                        View view2 = (View) this.c.e.getValue();
                        final FloatWindowRootPresenter floatWindowRootPresenter = this.c;
                        final Ref.IntRef intRef4 = intRef;
                        final Ref.IntRef intRef5 = intRef2;
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.1BI8
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                floatWindowRootPresenter.Y(intRef4.element, intRef5.element);
                            }
                        });
                    }
                }
            });
        }
    }

    public static void Z(FloatWindowRootPresenter floatWindowRootPresenter) {
        int width;
        VerticalViewPager verticalViewPagerLa1;
        InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) floatWindowRootPresenter.g.getValue();
        VerticalViewPager verticalViewPagerLa12 = null;
        if (interfaceC1682730tmW != null) {
            verticalViewPagerLa12 = interfaceC1682730tmW.la1();
        }
        int height = 0;
        if (verticalViewPagerLa12 != null) {
            width = verticalViewPagerLa12.getWidth();
        } else {
            width = 0;
        }
        InterfaceC1682730tmW interfaceC1682730tmW2 = (InterfaceC1682730tmW) floatWindowRootPresenter.g.getValue();
        if (interfaceC1682730tmW2 != null && (verticalViewPagerLa1 = interfaceC1682730tmW2.la1()) != null) {
            height = verticalViewPagerLa1.getHeight();
        }
        floatWindowRootPresenter.Y(width, height);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void X(C1682640tmN awemeInfo) {
        Integer videoViewBackGroundColor;
        IFeedViewHolder iFeedViewHolderHK;
        IFeedPlayerView feedPlayerView;
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        Z(this);
        InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) this.g.getValue();
        if (interfaceC1682730tmW != null && (iFeedViewHolderHK = interfaceC1682730tmW.HK()) != null && (feedPlayerView = iFeedViewHolderHK.getFeedPlayerView()) != null) {
            videoViewBackGroundColor = feedPlayerView.getVideoViewBackGroundColor();
        } else {
            videoViewBackGroundColor = null;
        }
        View view = getQuery().find(R.id.tki).view();
        if (videoViewBackGroundColor != null) {
            view.setBackgroundColor(videoViewBackGroundColor.intValue());
        } else {
            view.setBackground(null);
        }
    }

    public final void Y(int i, int i2) {
        int i3 = C14HE.LJIIL;
        if (!C920003bv.LIZ.LJIIIIZZ) {
            C2ViewHelper.LIZ.getClass();
            i2 -= C2ViewHelper.LJ();
        }
        if (i > 0 && i2 > 0) {
            int i4 = (int) (i * 0.24f);
            int i5 = (int) (i2 * 0.24f);
            ViewExKt.updateLayout((View) this.e.getValue(), i4, i5);
            ViewExKt.updateLayout((View) this.f.getValue(), i4, i5);
            U().h.postValue(new Size(i4, i5));
        }
    }
}
