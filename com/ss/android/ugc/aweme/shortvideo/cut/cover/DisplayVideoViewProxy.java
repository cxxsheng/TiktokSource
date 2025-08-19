package com.ss.android.ugc.aweme.shortvideo.cut.cover;

import X.C0R66;
import X.C0S1H;
import X.C0XNL;
import X.C1ALH;
import X.C2181751AKc;
import X.C2181781AKf;
import X.C703150RbK;
import X.RunnableC2181761AKd;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.cutvideo.CutVideoView;
import com.ss.android.ugc.aweme.services.cutvideo.ICutVideo;
import com.ss.android.ugc.aweme.services.cutvideo.IDisplayVideo;
import com.ss.android.ugc.aweme.services.cutvideo.IDisplayVideoInternal;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VEVideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DisplayVideoViewProxy implements IDisplayVideo, IDisplayVideoInternal, C1ALH, View.OnClickListener {
    public Context a;
    public SurfaceView b;
    public C2181781AKf c;
    public ImageView d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 966));
    public final TransmitHandler f;
    public final RunnableC2181761AKd g;

    @Override // X.C1ALH
    public final void LJI() {
    }

    @Override // X.C1ALH
    public final void LJJLIIIJILLIZJL(C0S1H c0s1h) {
    }

    @Override // X.C1ALH
    public final int LLIIIZ() {
        return 0;
    }

    @Override // X.C1ALH
    public final void LLIIZ() {
    }

    @Override // X.C1ALH
    public final void LLJILJILJ() {
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.IDisplayVideoInternal
    public final IDisplayVideo getProxy() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.IDisplayVideoInternal
    public final void setProxy(IDisplayVideo proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }

    public final VECutVideoPresenter LIZIZ() {
        return (VECutVideoPresenter) this.e.getValue();
    }

    @Override // X.C1ALH
    public final SurfaceView LJJI() {
        SurfaceView surfaceView = this.b;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            return null;
        }
        return surfaceView;
    }

    @Override // X.C1ALH
    public final Context LLJJIJI() {
        Context context = this.a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            return null;
        }
        return context;
    }

    @Override // X.C1ALH
    public final long LJJJJIZL() {
        C2181781AKf c2181781AKf = this.c;
        VEVideoEditView vEVideoEditView = null;
        if (c2181781AKf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
            c2181781AKf = null;
        }
        VEVideoEditView vEVideoEditView2 = c2181781AKf.b;
        if (vEVideoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
        } else {
            vEVideoEditView = vEVideoEditView2;
        }
        return vEVideoEditView.getMaxCutDuration();
    }

    @Override // X.C1ALH
    public final void LJJLJ() {
        C2181781AKf c2181781AKf = this.c;
        VEVideoEditView vEVideoEditView = null;
        if (c2181781AKf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
            c2181781AKf = null;
        }
        VEVideoEditView vEVideoEditView2 = c2181781AKf.b;
        if (vEVideoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
        } else {
            vEVideoEditView = vEVideoEditView2;
        }
        vEVideoEditView.LJJIL();
    }

    @Override // X.C1ALH
    public final Pair<Long, Long> LJZ() {
        C2181781AKf c2181781AKf = this.c;
        VEVideoEditView vEVideoEditView = null;
        if (c2181781AKf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
            c2181781AKf = null;
        }
        VEVideoEditView vEVideoEditView2 = c2181781AKf.b;
        if (vEVideoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
        } else {
            vEVideoEditView = vEVideoEditView2;
        }
        Pair<Long, Long> playBoundary = vEVideoEditView.getPlayBoundary();
        Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
        return playBoundary;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1AKd] */
    public DisplayVideoViewProxy() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "DisplayVideoViewProxy_<init>_handler");
        this.f = transmitHandler;
        this.g = new Runnable() { // from class: X.1AKd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1ALG c1alg = this.a.LIZIZ().f12379m;
                if (c1alg != null) {
                    long jLIZ = c1alg.LIZ();
                    if (jLIZ > 0) {
                        C2181781AKf c2181781AKf = this.a.c;
                        VideoEditViewModel videoEditViewModel = null;
                        if (c2181781AKf == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
                            c2181781AKf = null;
                        }
                        CutMultiVideoViewModel cutMultiVideoViewModel = c2181781AKf.d;
                        if (cutMultiVideoViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                            cutMultiVideoViewModel = null;
                        }
                        C2181781AKf c2181781AKf2 = this.a.c;
                        if (c2181781AKf2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
                            c2181781AKf2 = null;
                        }
                        VideoEditViewModel videoEditViewModel2 = c2181781AKf2.f;
                        if (videoEditViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel2 = null;
                        }
                        List<VideoSegment> listFl1 = videoEditViewModel2.fl1();
                        C2181781AKf c2181781AKf3 = this.a.c;
                        if (c2181781AKf3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
                            c2181781AKf3 = null;
                        }
                        VideoEditViewModel videoEditViewModel3 = c2181781AKf3.f;
                        if (videoEditViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                        } else {
                            videoEditViewModel = videoEditViewModel3;
                        }
                        cutMultiVideoViewModel.Yk1(videoEditViewModel.el1(), jLIZ, listFl1);
                    }
                }
                this.a.f.postDelayed(this, 30L);
            }
        };
    }

    @Override // X.C1ALH
    public final LifecycleOwner LLIZLLLIL() {
        C2181781AKf c2181781AKf = this.c;
        Context context = null;
        if (c2181781AKf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
            c2181781AKf = null;
        }
        VEVideoEditView vEVideoEditView = c2181781AKf.b;
        if (vEVideoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
            vEVideoEditView = null;
        }
        Context context2 = this.a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context = context2;
        }
        Activity activityLIZJ = C703150RbK.LIZJ(context);
        Intrinsics.checkNotNull(activityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return C0R66.LJI(vEVideoEditView, (ComponentActivity) activityLIZJ);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, DisplayVideoViewProxy.class.getName());
            LIZ(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.IDisplayVideoInternal
    public final void setCutVideoView(CutVideoView cutVideoView) {
        Intrinsics.checkNotNullParameter(cutVideoView, "cutVideoView");
        ICutVideo proxy = cutVideoView.getProxy();
        Intrinsics.checkNotNull(proxy, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.cut.cover.CutVideoViewProxy");
        this.c = (C2181781AKf) proxy;
    }

    @Override // com.ss.android.ugc.aweme.services.cutvideo.IDisplayVideoInternal
    public final void init(ViewGroup viewGroup) throws Throwable {
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = context;
        VEVideoCutterViewModel vEVideoCutterViewModel = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4475, null, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4bc_res_0x7f0ac4e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mht);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        SurfaceView surfaceView = this.b;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(surfaceView, this);
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        VECutVideoPresenter vECutVideoPresenterLIZIZ = LIZIZ();
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Activity activityLIZJ = C703150RbK.LIZJ(context2);
        Intrinsics.checkNotNull(activityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        vECutVideoPresenterLIZIZ.LIZIZ((FragmentActivity) activityLIZJ);
        C2181781AKf c2181781AKf = this.c;
        if (c2181781AKf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
            c2181781AKf = null;
        }
        VEVideoCutterViewModel vEVideoCutterViewModel2 = c2181781AKf.e;
        if (vEVideoCutterViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
        } else {
            vEVideoCutterViewModel = vEVideoCutterViewModel2;
        }
        ((LiveData) vEVideoCutterViewModel.a.getValue()).observe(LLIZLLLIL(), new AObjectS182S0100000_46(this, 195));
    }

    public static void LIZ(DisplayVideoViewProxy displayVideoViewProxy, View view) {
        Integer numValueOf;
        C2181751AKc c2181751AKc;
        displayVideoViewProxy.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id._4bc_res_0x7f0ac4e0) {
            C2181781AKf c2181781AKf = displayVideoViewProxy.c;
            if (c2181781AKf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoView");
                c2181781AKf = null;
            }
            VEVideoCutterViewModel vEVideoCutterViewModel = c2181781AKf.e;
            if (vEVideoCutterViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
                vEVideoCutterViewModel = null;
            }
            if (displayVideoViewProxy.LIZIZ().LJII()) {
                c2181751AKc = new C2181751AKc(2, true);
            } else {
                c2181751AKc = new C2181751AKc(1, true);
            }
            vEVideoCutterViewModel.Yk1(c2181751AKc);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(displayVideoViewProxy.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.cov.DisplayVideoViewProxy", "com_ss_android_ugc_aweme_shortvideo_cut_cover_DisplayVideoViewProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
