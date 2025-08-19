package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.AbstractC1306010jyu;
import X.AbstractC1309620k4j;
import X.AbstractC1309630k4k;
import X.C08SS;
import X.C09BC;
import X.C0BE5;
import X.C1304650jwi;
import X.C1306820k0D;
import X.C1309120k3v;
import X.C1309160k3z;
import X.C1309230k46;
import X.C1309640k4l;
import X.C1311660k81;
import X.C1318760kJT;
import X.C1322290kPA;
import X.C1429005bp;
import X.C1D7C;
import X.C2272008oV;
import X.InterfaceC1306000jyt;
import X.InterfaceC1309030k3m;
import X.InterfaceC1309380k4L;
import X.InterfaceC544290LGe;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS40S0200000_28;
import Y.AConsumerS115S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLegoShowIconExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastUIInitHelper;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenAlbumLandscapePlayControlWidgetView;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.TeenDiggWidget;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapeSpeedPlayWidgetView;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS42S0001000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS97S0110000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public abstract class TeenLandscapePlayControlWidgetView extends AbstractC1309630k4k implements Observer<C09BC>, SeekBar.OnSeekBarChangeListener, InterfaceC1309380k4L {
    public DmtTextView A;
    public int B;
    public Disposable C;
    public FlowableEmitter<Float> D;
    public ViewGroup E;
    public TeenLandscapeSeekBar F;
    public DmtTextView G;
    public DmtTextView H;
    public C1322290kPA I;

    /* renamed from: J, reason: collision with root package name */
    public View f12918J;
    public ImageView K;
    public View L;
    public View M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public final TransmitHandler f12919O;
    public WidgetManager P;
    public TeenDiggWidget Q;
    public C1309120k3v R;
    public C2272008oV S;
    public final Lazy T;
    public final Lazy U;
    public ValueAnimator V;
    public ValueAnimator W;
    public boolean j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f12920m;
    public View n;
    public DmtTextView o;
    public final Lazy p;
    public final Lazy q;
    public boolean r;
    public TeenLandscapeGestureSeekContainer s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12921t;
    public boolean u;
    public boolean v;
    public ViewGroup w;
    public ViewGroup x;
    public ImageView y;
    public DmtTextView z;

    public abstract void LJIILJJIL();

    public abstract void LJIIZILJ();

    public abstract void LJIJ();

    public abstract void LJJIII(View view);

    public final Animator LJIILL() {
        Object value = this.U.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animator) value;
    }

    public final Animator LJIILLIIL() {
        Object value = this.T.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animator) value;
    }

    public C1304650jwi LJIJI() {
        return (C1304650jwi) this.q.getValue();
    }

    public final C1309160k3z LJIJJ() {
        return (C1309160k3z) this.p.getValue();
    }

    public void LJJII() {
        ImageView imageView = this.K;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0200000_28(this, imageView, 28));
        }
    }

    @Override // X.InterfaceC1309380k4L
    public final void LJI() {
        ViewGroup viewGroup = this.E;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            LJJI();
        } else {
            LJJIIZI();
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
        WidgetManager widgetManager = this.P;
        if (widgetManager != null) {
            widgetManager.unload(this.Q);
        }
        WidgetManager widgetManager2 = this.P;
        if (widgetManager2 != null) {
            widgetManager2.unload(this.R);
        }
    }

    public final void LJIILIIL() {
        QmiHandler.removeCallbacksAndMessages2(this.f12919O, null);
        this.f12919O.postDelayed(new Runnable() { // from class: X.0k42
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJJ();
            }
        }, 5000L);
    }

    public final void LJJI() {
        QmiHandler.removeCallbacksAndMessages2(this.f12919O, null);
        this.f12919O.post(new Runnable() { // from class: X.0k43
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJJ();
            }
        });
    }

    @Override // X.InterfaceC1309380k4L
    public final void LIZ() {
        if (this.v) {
            LJIL(this.F, true);
            TeenLandscapeSeekBar teenLandscapeSeekBar = this.F;
            if (teenLandscapeSeekBar != null) {
                teenLandscapeSeekBar.setHasScroll(false);
            }
            this.v = false;
            C08SS.LIZ(this.d, this.f, false, "immersive", "drag", this instanceof TeenAlbumLandscapePlayControlWidgetView);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIL() throws JSONException {
        Resources resources;
        Configuration configuration;
        this.i = true;
        Fragment fragment = this.e;
        boolean z = false;
        if (fragment != null && (resources = fragment.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            z = true;
        }
        if (!this.j && z) {
            LJIJJ().LIZ(true);
        }
    }

    public final void LJJIJIIJIL() {
        int iLIZJ;
        InterfaceC1309030k3m interfaceC1309030k3m = this.h;
        if (interfaceC1309030k3m == null || ((iLIZJ = interfaceC1309030k3m.LIZJ()) != 0 && iLIZJ != 3 && iLIZJ != 4)) {
            ImageView imageView = this.K;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f085dce);
                return;
            }
            return;
        }
        ImageView imageView2 = this.K;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f085dcf);
    }

    public void LJJIFFI() {
        AbstractC1306010jyu abstractC1306010jyu;
        TeenBaseFeedPanel teenBaseFeedPanelHV;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL;
        Resources resources;
        Configuration configuration;
        ViewGroup viewGroup = this.E;
        boolean z = false;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.E;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f);
        }
        LJIJJ().LIZIZ(this.o);
        Fragment fragment = this.e;
        if (fragment != null && (resources = fragment.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            z = true;
        }
        Fragment fragment2 = this.e;
        Aweme aweme = null;
        if ((fragment2 instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment2) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null && (interfaceC1306000jytLLIIIL = teenBaseFeedPanelHV.LLIIIL()) != null) {
            aweme = interfaceC1306000jytLLIIIL.getAweme();
        }
        boolean zAreEqual = Intrinsics.areEqual(aweme, this.d);
        if (z && zAreEqual) {
            LJIJJ().LIZ(true);
        }
        LJIILIIL();
    }

    public void LJJIIJZLJL() {
        this.u = false;
        C1429005bp.LIZ(new View[]{this.w, this.N});
        if (!this.j) {
            C1429005bp.LIZIZ(new View[]{this.L, this.M});
            ValueAnimator valueAnimator = this.V;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                ValueAnimator valueAnimator2 = this.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                }
                ValueAnimator valueAnimator3 = this.V;
                if (valueAnimator3 != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.0k3d
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view = this.a.k;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            View view2 = this.a.f12918J;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                            this.a.LJJIJ();
                        }
                    });
                }
                ValueAnimator valueAnimator4 = this.V;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                    return;
                }
                return;
            }
            LJJIJ();
        }
    }

    public final void LJJIIZ() {
        this.u = true;
        C1429005bp.LIZIZ(new View[]{this.w, this.N});
        if (!this.j) {
            C1429005bp.LIZ(new View[]{this.L, this.M});
            if (this.V == null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                this.V = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setDuration(200L);
                }
            }
            ValueAnimator valueAnimator = this.V;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                return;
            }
            ValueAnimator valueAnimator2 = this.V;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
            }
            ValueAnimator valueAnimator3 = this.V;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator4 = this.V;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(new AUListenerS212S0100000_28(this, 25));
            }
            ValueAnimator valueAnimator5 = this.V;
            if (valueAnimator5 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator5, new AnimatorListenerAdapter() { // from class: X.0k3T
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.k;
                        if (view != null) {
                            view.setAlpha(1.0f);
                        }
                        View view2 = this.a.f12918J;
                        if (view2 != null) {
                            view2.setAlpha(1.0f);
                        }
                        View view3 = this.a.k;
                        if (view3 != null) {
                            view3.setVisibility(8);
                        }
                        View view4 = this.a.f12918J;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.k;
                        if (view != null) {
                            view.setAlpha(1.0f);
                        }
                        View view2 = this.a.f12918J;
                        if (view2 != null) {
                            view2.setAlpha(1.0f);
                        }
                        View view3 = this.a.k;
                        if (view3 != null) {
                            view3.setVisibility(8);
                        }
                        View view4 = this.a.f12918J;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.k;
                        if (view != null) {
                            view.setAlpha(1.0f);
                        }
                        View view2 = this.a.f12918J;
                        if (view2 != null) {
                            view2.setAlpha(1.0f);
                        }
                        View view3 = this.a.k;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        View view4 = this.a.f12918J;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                    }
                });
            }
            ValueAnimator valueAnimator6 = this.V;
            if (valueAnimator6 == null) {
                return;
            }
            valueAnimator6.start();
        }
    }

    public void LJJIIZI() {
        AbstractC1306010jyu abstractC1306010jyu;
        TeenBaseFeedPanel teenBaseFeedPanelHV;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL;
        this.j = false;
        C1429005bp.LIZIZ(new View[]{this.E, this.L, this.M});
        LJIILIIL();
        Fragment fragment = this.e;
        Aweme aweme = null;
        if ((fragment instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null && (interfaceC1306000jytLLIIIL = teenBaseFeedPanelHV.LLIIIL()) != null) {
            aweme = interfaceC1306000jytLLIIIL.getAweme();
        }
        if (Intrinsics.areEqual(aweme, this.d)) {
            LJIJJ().LIZ(true);
        }
        LJIJJ().LIZIZ(this.o);
    }

    public final void LJJIJ() {
        if (this.W == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(200L);
            }
        }
        ValueAnimator valueAnimator = this.W;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.W;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.W;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.W;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new AUListenerS212S0100000_28(this, 22));
        }
        ValueAnimator valueAnimator5 = this.W;
        if (valueAnimator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator5, new AnimatorListenerAdapter() { // from class: X.0k3S
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.k;
                    if (view != null) {
                        view.setAlpha(1.0f);
                    }
                    View view2 = this.a.f12918J;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                    View view3 = this.a.k;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = this.a.f12918J;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.k;
                    if (view != null) {
                        view.setAlpha(1.0f);
                    }
                    View view2 = this.a.f12918J;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                    View view3 = this.a.k;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = this.a.f12918J;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.k;
                    if (view != null) {
                        view.setAlpha(0.0f);
                    }
                    View view2 = this.a.f12918J;
                    if (view2 != null) {
                        view2.setAlpha(0.0f);
                    }
                    View view3 = this.a.k;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = this.a.f12918J;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                }
            });
        }
        ValueAnimator valueAnimator6 = this.W;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }

    public final void LJJ() throws JSONException {
        Aweme aweme;
        AbstractC1306010jyu abstractC1306010jyu;
        TeenBaseFeedPanel teenBaseFeedPanelHV;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL;
        this.j = true;
        C1429005bp.LIZ(new View[]{this.E, this.L, this.M});
        Integer numValueOf = null;
        QmiHandler.removeCallbacksAndMessages2(this.f12919O, null);
        Fragment fragment = this.e;
        if ((fragment instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null && (interfaceC1306000jytLLIIIL = teenBaseFeedPanelHV.LLIIIL()) != null) {
            aweme = interfaceC1306000jytLLIIIL.getAweme();
        } else {
            aweme = null;
        }
        if (Intrinsics.areEqual(aweme, this.d)) {
            LJIJJ().LIZ(false);
        }
        C1309160k3z c1309160k3zLJIJJ = LJIJJ();
        DmtTextView dmtTextView = this.o;
        c1309160k3zLJIJJ.getClass();
        if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
            if (System.currentTimeMillis() - C1309230k46.LIZ.getLong("teen_cast_guide_show_timestamp", 0L) >= 1000) {
                dmtTextView.setVisibility(8);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideGuideView：visibility=");
            if (dmtTextView != null) {
                numValueOf = Integer.valueOf(dmtTextView.getVisibility());
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        LJIJJLI(true);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        String str;
        LJIL(seekBar, true);
        if (this.r) {
            str = "click";
        } else {
            str = "drag";
        }
        C08SS.LIZ(this.d, this.f, false, LiveAudienceAvatarConfig.DEFAULT, str, this instanceof TeenAlbumLandscapePlayControlWidgetView);
        this.r = true;
    }

    @Override // X.AbstractC1309630k4k
    public void LJIIIIZZ(View view) {
        if (view instanceof ViewGroup) {
            LJJIII(view);
            ViewGroup viewGroup = this.E;
            if (viewGroup != null) {
                UiExtKt.LJ(viewGroup, new ALambdaS42S0001000_28(StatusBarUtil.getStatusBarHeight() + UnitUtils.dp2px(4), 3));
            }
            LJJII();
            TeenLandscapeGestureSeekContainer teenLandscapeGestureSeekContainer = this.s;
            if (teenLandscapeGestureSeekContainer != null) {
                teenLandscapeGestureSeekContainer.setOnGestureContainerTouchListener(this);
                teenLandscapeGestureSeekContainer.a.b.add(new C0BE5() { // from class: X.0k44
                    @Override // X.C0BE5
                    public final void LIZ() {
                        this.LIZ.LJJIIZ();
                    }

                    @Override // X.C0BE5
                    public final void LIZIZ() {
                        this.LIZ.LJJIIJZLJL();
                    }
                });
            }
            ViewGroup viewGroup2 = this.w;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
    }

    @Override // X.AbstractC1309630k4k
    public void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("on_page_unselected", this, false);
        c1318760kJT.al1("on_page_selected", this, false);
        c1318760kJT.al1("stop_animation", this, false);
        c1318760kJT.al1("on_play_progress_change", this, false);
        c1318760kJT.al1("on_buffer_progress", this, false);
        c1318760kJT.al1("on_play_completed", this, false);
        c1318760kJT.al1("on_video_pause", this, false);
        c1318760kJT.al1("on_video_resume", this, false);
        c1318760kJT.al1("on_first_frame_render", this, false);
        c1318760kJT.al1("on_playing", this, false);
        c1318760kJT.al1("on_play_prepare", this, false);
        c1318760kJT.al1("hide_landscape_play_control_now", this, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenLandscapePlayControlWidgetView(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(557));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 721));
        this.r = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TeenLandscapePlayControlWidgetView_<init>_handler");
        this.f12919O = transmitHandler;
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 718));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 717));
    }

    public void LJIJJLI(boolean z) {
        TeenLandscapeSeekBar teenLandscapeSeekBar;
        C1322290kPA c1322290kPA;
        this.f12921t = true;
        if (z && (c1322290kPA = this.I) != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C1322290kPA.LIZJ, C1322290kPA.LIZLLL);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(c1322290kPA, 23));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat.start();
        }
        QmiHandler.removeCallbacksAndMessages2(this.f12919O, null);
        if (JxSeekBarBrandColorAdaptExp.LIZ() && (teenLandscapeSeekBar = this.F) != null) {
            teenLandscapeSeekBar.setProgressTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b, R.color.__res_0x7f060156)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.08oV] */
    @Override // X.AbstractC1309630k4k
    public void LJII(C1309640k4l c1309640k4l) {
        int duration;
        Video video;
        String desc;
        super.LJII(c1309640k4l);
        Fragment fragment = this.e;
        if (fragment != null && this.P == null) {
            WidgetManager widgetManagerOf = WidgetManager.of(fragment, this.c);
            widgetManagerOf.setDataCenter(this.a);
            LJIIZILJ();
            TeenDiggWidget teenDiggWidget = new TeenDiggWidget(true);
            teenDiggWidget.k = new ALambdaS859S0100000_28(this, 719);
            this.Q = teenDiggWidget;
            LJIIZILJ();
            widgetManagerOf.load(R.id.ihq, this.Q);
            LJIILJJIL();
            C1309120k3v c1309120k3v = new C1309120k3v(true);
            c1309120k3v.j = new ALambdaS859S0100000_28(this, OpenOptimizeTakePhotoMaxW.OPTION_W);
            this.R = c1309120k3v;
            LJIILJJIL();
            widgetManagerOf.load(R.id.ihp, this.R);
            LJIJ();
            this.S = new AbstractC1309620k4j() { // from class: X.08oV
                @Override // X.AbstractC1330370kcC
                public final int LJIILLIIL() {
                    View view = this.b;
                    if (view != null) {
                        UiExtKt.LJJIFFI(view, true);
                        return R.layout.__res_0x7f0d365b;
                    }
                    return R.layout.__res_0x7f0d365b;
                }

                @Override // X.AbstractC1309620k4j
                public final AbstractC1309630k4k LJIJJLI(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    return new TeenLandscapeSpeedPlayWidgetView(view);
                }
            };
            LJIJ();
            widgetManagerOf.load(R.id.ihr, this.S);
            this.P = widgetManagerOf;
        }
        DmtTextView dmtTextView = this.f12920m;
        if (dmtTextView != null) {
            Aweme aweme = this.d;
            if (aweme != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            dmtTextView.setText(desc);
        }
        View view = this.l;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_CALL_BACK));
        }
        final C1309160k3z c1309160k3zLJIJJ = LJIJJ();
        final Context context = this.b;
        View view2 = this.n;
        DmtTextView dmtTextView2 = this.o;
        final Aweme aweme2 = this.d;
        final Fragment fragment2 = this.e;
        final String str = this.f;
        final MobParams mobParams = this.g;
        final InterfaceC1309030k3m interfaceC1309030k3m = this.h;
        final C1304650jwi c1304650jwiLJIJI = LJIJI();
        c1309160k3zLJIJJ.getClass();
        int curPosition = 0;
        if (CastLegoShowIconExperiment.getDistance() && C1D7C.LIZIZ()) {
            c1309160k3zLJIJJ.LJFF = null;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            c1309160k3zLJIJJ.LIZ = aweme2;
            c1309160k3zLJIJJ.LIZIZ = str;
            c1309160k3zLJIJJ.LIZJ = mobParams;
            c1309160k3zLJIJJ.LIZLLL = view2;
            C1311660k81.LIZIZ(aweme2);
            if (C1311660k81.LIZ(aweme2)) {
                if (view2 != null) {
                    view2.setSelected(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.0k80
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) throws JSONException {
                            ViewEventTracker.onViewClick(view3);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view3);
                            } else {
                                OperateMonitor.onClick(view3, ViewOnClickListenerC1311650k80.class.getName());
                                LIZ(this, view3);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1311650k80 viewOnClickListenerC1311650k80, View view3) throws JSONException {
                            String simpleName;
                            MutableLiveData<Boolean> mutableLiveData;
                            C1304650jwi c1304650jwi;
                            MutableLiveData<Boolean> mutableLiveData2;
                            viewOnClickListenerC1311650k80.getClass();
                            if (!NoDoubleClickUtils.isDoubleClick(view3)) {
                                int i = 0;
                                if (!C1311660k81.LIZ(aweme2)) {
                                    Aweme aweme3 = aweme2;
                                    String str2 = str;
                                    MobParams mobParams2 = mobParams;
                                    boolean z = c1309160k3zLJIJJ.LJ;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("video_id", C1311660k81.LIZIZ(aweme3));
                                    jSONObject.put("has_bubble", z ? 1 : 0);
                                    if (CastSourceUIManager.INSTANCE.getCastingDevice() != null) {
                                        i = 1;
                                    }
                                    jSONObject.put("is_screencasting", i);
                                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "disable");
                                    C1312790k9q.LIZIZ("castsdk_mobile_screen_cast_intercept", jSONObject, aweme3, str2, mobParams2);
                                    Context context2 = context;
                                    if (context2 != null) {
                                        DmtToast.makeNeutralToast(context2, context2.getResources().getString(R.string.__res_0x7f1188a6)).show();
                                    }
                                } else {
                                    Aweme aweme4 = aweme2;
                                    String str3 = str;
                                    MobParams mobParams3 = mobParams;
                                    boolean z2 = c1309160k3zLJIJJ.LJ;
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("video_id", C1311660k81.LIZIZ(aweme4));
                                    jSONObject2.put("has_bubble", z2 ? 1 : 0);
                                    C1312790k9q.LIZIZ("castsdk_mobile_screen_cast_click", jSONObject2, aweme4, str3, mobParams3);
                                    C1312800k9r c1312800k9r = C1312800k9r.a;
                                    Context context3 = context;
                                    Aweme aweme5 = aweme2;
                                    Fragment fragment3 = fragment2;
                                    String str4 = str;
                                    MobParams mobParams4 = mobParams;
                                    InterfaceC1309030k3m interfaceC1309030k3m2 = interfaceC1309030k3m;
                                    C1304650jwi c1304650jwi2 = c1304650jwiLJIJI;
                                    boolean z3 = c1309160k3zLJIJJ.LJ;
                                    c1312800k9r.getClass();
                                    CastUIInitHelper.INSTANCE.initCastUI();
                                    if (!C1312800k9r.o) {
                                        C1312800k9r.o = true;
                                        CastSourceUIManager.INSTANCE.addGlobalPlayListener(c1312800k9r);
                                    }
                                    CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                                    if (castSourceUIManager.getCastingDevice() != null) {
                                        C1312800k9r.LIZJ(context3, aweme5, fragment3, str4, mobParams4, interfaceC1309030k3m2, c1304650jwi2);
                                        WeakReference<C1304650jwi> weakReference = C1312800k9r.e;
                                        if (weakReference != null && (c1304650jwi = weakReference.get()) != null && (mutableLiveData2 = c1304650jwi.q) != null) {
                                            mutableLiveData2.setValue(Boolean.FALSE);
                                        }
                                        if (c1304650jwi2 != null && (mutableLiveData = c1304650jwi2.q) != null) {
                                            mutableLiveData.setValue(Boolean.TRUE);
                                        }
                                        c1312800k9r.getClass();
                                        castSourceUIManager.forceReplay(C1312800k9r.n);
                                    } else {
                                        C1312800k9r depend = C1312800k9r.n;
                                        Intrinsics.checkNotNullParameter(depend, "depend");
                                        castSourceUIManager.logScreenCastEnter(new ALambdaS97S0110000_28(depend, z3, 5));
                                        C1312800k9r.LIZJ(context3, aweme5, fragment3, str4, mobParams4, interfaceC1309030k3m2, c1304650jwi2);
                                        if (context3 != null) {
                                            castSourceUIManager.startCastLandscapeSearchActivity(context3, depend);
                                        }
                                    }
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1311650k80.toString());
                                    sb.append(',');
                                    if (view3 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view3.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.pro49.TeenLandscapeCastIconPresenter$bind$1", "com_ss_android_ugc_aweme_teen_commonfeed_projectscreen_TeenLandscapeCastIconPresenter$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            } else {
                if (view2 != null) {
                    view2.setSelected(true);
                }
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.0k80
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) throws JSONException {
                            ViewEventTracker.onViewClick(view3);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view3);
                            } else {
                                OperateMonitor.onClick(view3, ViewOnClickListenerC1311650k80.class.getName());
                                LIZ(this, view3);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1311650k80 viewOnClickListenerC1311650k80, View view3) throws JSONException {
                            String simpleName;
                            MutableLiveData<Boolean> mutableLiveData;
                            C1304650jwi c1304650jwi;
                            MutableLiveData<Boolean> mutableLiveData2;
                            viewOnClickListenerC1311650k80.getClass();
                            if (!NoDoubleClickUtils.isDoubleClick(view3)) {
                                int i = 0;
                                if (!C1311660k81.LIZ(aweme2)) {
                                    Aweme aweme3 = aweme2;
                                    String str2 = str;
                                    MobParams mobParams2 = mobParams;
                                    boolean z = c1309160k3zLJIJJ.LJ;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("video_id", C1311660k81.LIZIZ(aweme3));
                                    jSONObject.put("has_bubble", z ? 1 : 0);
                                    if (CastSourceUIManager.INSTANCE.getCastingDevice() != null) {
                                        i = 1;
                                    }
                                    jSONObject.put("is_screencasting", i);
                                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "disable");
                                    C1312790k9q.LIZIZ("castsdk_mobile_screen_cast_intercept", jSONObject, aweme3, str2, mobParams2);
                                    Context context2 = context;
                                    if (context2 != null) {
                                        DmtToast.makeNeutralToast(context2, context2.getResources().getString(R.string.__res_0x7f1188a6)).show();
                                    }
                                } else {
                                    Aweme aweme4 = aweme2;
                                    String str3 = str;
                                    MobParams mobParams3 = mobParams;
                                    boolean z2 = c1309160k3zLJIJJ.LJ;
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("video_id", C1311660k81.LIZIZ(aweme4));
                                    jSONObject2.put("has_bubble", z2 ? 1 : 0);
                                    C1312790k9q.LIZIZ("castsdk_mobile_screen_cast_click", jSONObject2, aweme4, str3, mobParams3);
                                    C1312800k9r c1312800k9r = C1312800k9r.a;
                                    Context context3 = context;
                                    Aweme aweme5 = aweme2;
                                    Fragment fragment3 = fragment2;
                                    String str4 = str;
                                    MobParams mobParams4 = mobParams;
                                    InterfaceC1309030k3m interfaceC1309030k3m2 = interfaceC1309030k3m;
                                    C1304650jwi c1304650jwi2 = c1304650jwiLJIJI;
                                    boolean z3 = c1309160k3zLJIJJ.LJ;
                                    c1312800k9r.getClass();
                                    CastUIInitHelper.INSTANCE.initCastUI();
                                    if (!C1312800k9r.o) {
                                        C1312800k9r.o = true;
                                        CastSourceUIManager.INSTANCE.addGlobalPlayListener(c1312800k9r);
                                    }
                                    CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                                    if (castSourceUIManager.getCastingDevice() != null) {
                                        C1312800k9r.LIZJ(context3, aweme5, fragment3, str4, mobParams4, interfaceC1309030k3m2, c1304650jwi2);
                                        WeakReference<C1304650jwi> weakReference = C1312800k9r.e;
                                        if (weakReference != null && (c1304650jwi = weakReference.get()) != null && (mutableLiveData2 = c1304650jwi.q) != null) {
                                            mutableLiveData2.setValue(Boolean.FALSE);
                                        }
                                        if (c1304650jwi2 != null && (mutableLiveData = c1304650jwi2.q) != null) {
                                            mutableLiveData.setValue(Boolean.TRUE);
                                        }
                                        c1312800k9r.getClass();
                                        castSourceUIManager.forceReplay(C1312800k9r.n);
                                    } else {
                                        C1312800k9r depend = C1312800k9r.n;
                                        Intrinsics.checkNotNullParameter(depend, "depend");
                                        castSourceUIManager.logScreenCastEnter(new ALambdaS97S0110000_28(depend, z3, 5));
                                        C1312800k9r.LIZJ(context3, aweme5, fragment3, str4, mobParams4, interfaceC1309030k3m2, c1304650jwi2);
                                        if (context3 != null) {
                                            castSourceUIManager.startCastLandscapeSearchActivity(context3, depend);
                                        }
                                    }
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1311650k80.toString());
                                    sb.append(',');
                                    if (view3 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view3.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.pro49.TeenLandscapeCastIconPresenter$bind$1", "com_ss_android_ugc_aweme_teen_commonfeed_projectscreen_TeenLandscapeCastIconPresenter$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        } else {
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
        }
        C1322290kPA c1322290kPA = new C1322290kPA();
        c1322290kPA.LIZ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b, R.color.ConstTextInverse));
        this.I = c1322290kPA;
        Aweme aweme3 = this.d;
        if (aweme3 != null && (video = aweme3.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        this.B = duration;
        InterfaceC1309030k3m interfaceC1309030k3m2 = this.h;
        if (interfaceC1309030k3m2 != null) {
            curPosition = (int) interfaceC1309030k3m2.getCurPosition();
        }
        TeenLandscapeSeekBar teenLandscapeSeekBar = this.F;
        if (teenLandscapeSeekBar != null) {
            teenLandscapeSeekBar.setThumb(this.I);
            teenLandscapeSeekBar.setMax(this.B);
            teenLandscapeSeekBar.setProgress(curPosition);
            teenLandscapeSeekBar.setOnSeekBarChangeListener(this);
            teenLandscapeSeekBar.a.add(new C0BE5() { // from class: X.0k45
                @Override // X.C0BE5
                public final void LIZ() {
                    this.LIZ.LJJIIZ();
                }

                @Override // X.C0BE5
                public final void LIZIZ() {
                    this.LIZ.LJJIIJZLJL();
                }
            });
        }
        DmtTextView dmtTextView3 = this.G;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(C1306820k0D.LIZ.LIZJ(curPosition));
        }
        DmtTextView dmtTextView4 = this.H;
        if (dmtTextView4 != null) {
            dmtTextView4.setText(C1306820k0D.LIZ.LIZJ(this.B));
        }
        DmtTextView dmtTextView5 = this.A;
        if (dmtTextView5 != null) {
            dmtTextView5.setText(C1306820k0D.LIZ.LIZJ(this.B));
        }
        LJJIFFI();
        LJJIJIIJIL();
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public void onChanged(C09BC c09bc) {
        if (c09bc == null) {
            return;
        }
        String str = c09bc.LIZ;
        Object obj = null;
        switch (str.hashCode()) {
            case -2083594543:
                if (!str.equals("on_video_resume") || LJIILL().isRunning() || LJIILLIIL().isRunning()) {
                    return;
                }
                LJJIJIIJIL();
                return;
            case -1731745070:
                if (!str.equals("on_video_pause") || LJIILL().isRunning() || LJIILLIIL().isRunning()) {
                    return;
                }
                LJJIJIIJIL();
                return;
            case -1553928980:
                if (!str.equals("on_buffer_progress")) {
                    return;
                }
                Object obj2 = c09bc.LIZIZ;
                if (obj2 != null) {
                    obj = obj2;
                }
                Long l = (Long) obj;
                if (l == null) {
                    return;
                }
                long jLongValue = l.longValue();
                TeenLandscapeSeekBar teenLandscapeSeekBar = this.F;
                if (teenLandscapeSeekBar == null) {
                    return;
                }
                teenLandscapeSeekBar.setSecondaryProgress((int) jLongValue);
                return;
            case -1121670825:
                if (!str.equals("on_play_progress_change")) {
                    return;
                }
                Object obj3 = c09bc.LIZIZ;
                if (obj3 != null) {
                    obj = obj3;
                }
                Long l2 = (Long) obj;
                if (l2 == null) {
                    return;
                }
                long jLongValue2 = l2.longValue();
                if (this.f12921t) {
                    return;
                }
                int i = (int) jLongValue2;
                TeenLandscapeSeekBar teenLandscapeSeekBar2 = this.F;
                if (teenLandscapeSeekBar2 != null) {
                    teenLandscapeSeekBar2.setProgress(i);
                }
                DmtTextView dmtTextView = this.G;
                if (dmtTextView == null) {
                    return;
                }
                dmtTextView.setText(C1306820k0D.LIZ.LIZJ(i));
                return;
            case -771430052:
                if (!str.equals("on_play_prepare")) {
                    return;
                }
                break;
            case -659563465:
                if (!str.equals("on_first_frame_render")) {
                    return;
                }
                break;
            case 275002830:
                if (!str.equals("on_playing")) {
                    return;
                }
                break;
            case 350216171:
                if (!str.equals("on_page_selected")) {
                    return;
                }
                LJJIIZI();
                return;
            case 954860170:
                if (!str.equals("hide_landscape_play_control_now")) {
                    return;
                }
                LJJI();
                return;
            case 1293554016:
                if (!str.equals("on_play_completed")) {
                    return;
                }
                LJJI();
                return;
            default:
                return;
        }
        LJJIJIIJIL();
    }

    public void LJIL(SeekBar seekBar, boolean z) {
        TeenLandscapeSeekBar teenLandscapeSeekBar;
        C1322290kPA c1322290kPA;
        this.f12921t = false;
        if (z && (c1322290kPA = this.I) != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C1322290kPA.LIZLLL, C1322290kPA.LIZJ);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(c1322290kPA, 24));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
            valueAnimatorOfFloat.start();
        }
        if (seekBar != null) {
            float progress = (seekBar.getProgress() / seekBar.getMax()) * 100.0f;
            InterfaceC1309030k3m interfaceC1309030k3m = this.h;
            if (interfaceC1309030k3m != null) {
                interfaceC1309030k3m.seek(progress);
            }
        }
        LJIILIIL();
        if (JxSeekBarBrandColorAdaptExp.LIZ() && (teenLandscapeSeekBar = this.F) != null) {
            teenLandscapeSeekBar.setProgressTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b, R.color.ConstTextInverse)));
        }
    }

    public final void LJJIJIIJI(final ImageView view, final int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (LJIILLIIL().isRunning()) {
            LJIILLIIL().cancel();
        }
        if (LJIILL().isRunning()) {
            LJIILL().cancel();
        }
        LJIILLIIL().removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(LJIILLIIL(), new AnimatorListenerAdapter() { // from class: X.0k40
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                view.setImageResource(i);
                this.LJIILL().start();
            }
        });
        LJIILLIIL().start();
    }

    @Override // X.InterfaceC1309380k4L
    public final void LIZLLL(MotionEvent down, MotionEvent event, float f) {
        Intrinsics.checkNotNullParameter(down, "down");
        Intrinsics.checkNotNullParameter(event, "event");
        TeenLandscapeSeekBar teenLandscapeSeekBar = this.F;
        if (teenLandscapeSeekBar == null || teenLandscapeSeekBar.getWidth() <= 0) {
            return;
        }
        if (!this.v) {
            LJIJJLI(true);
            TeenLandscapeSeekBar teenLandscapeSeekBar2 = this.F;
            if (teenLandscapeSeekBar2 != null) {
                teenLandscapeSeekBar2.setHasScroll(true);
            }
            this.v = true;
        }
        int progress = teenLandscapeSeekBar.getProgress() - ((int) ((f / ((teenLandscapeSeekBar.getWidth() - teenLandscapeSeekBar.getPaddingLeft()) - teenLandscapeSeekBar.getPaddingRight())) * this.B));
        if (progress < 0) {
            progress = 0;
        } else {
            int i = this.B;
            if (progress > i) {
                progress = i;
            }
        }
        teenLandscapeSeekBar.setProgress(progress);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (this.f12921t) {
            DmtTextView dmtTextView = this.G;
            if (dmtTextView != null) {
                dmtTextView.setText(C1306820k0D.LIZ.LIZJ(i));
            }
            DmtTextView dmtTextView2 = this.z;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(C1306820k0D.LIZ.LIZJ(i));
            }
            if (this.u && this.h != null) {
                if (this.C == null) {
                    this.C = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0k41
                        @Override // X.InterfaceC544290LGe
                        public final void LIZ(FlowableEmitter<Float> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            this.LIZ.D = emitter;
                        }
                    }, BackpressureStrategy.LATEST).LJJIIJZLJL(100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 412), 106), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(562), 106));
                }
                FlowableEmitter<Float> flowableEmitter = this.D;
                if (flowableEmitter != null) {
                    flowableEmitter.onNext(Float.valueOf(i / this.B));
                }
            }
            TeenLandscapeSeekBar teenLandscapeSeekBar = this.F;
            if (teenLandscapeSeekBar != null && teenLandscapeSeekBar.getHasScroll() && z) {
                this.r = false;
            }
        }
    }
}
