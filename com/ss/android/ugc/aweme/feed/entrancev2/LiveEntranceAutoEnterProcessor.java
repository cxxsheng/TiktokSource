package com.ss.android.ugc.aweme.feed.entrancev2;

import X.C1EWD;
import X.C915890Zpg;
import X.C919230Zv4;
import X.C919260Zv7;
import X.C920340Zwr;
import X.C920400Zwx;
import X.C922180Zzp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC837490WmW;
import X.RunnableC919220Zv3;
import Y.AConsumerS109S0100000_22;
import Y.AUListenerS207S0100000_22;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.VSPreviewUtils;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterFrequencyControlManager;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterProgressBar;
import com.ss.android.ugc.aweme.feed.entrancev2.LiveEntranceAutoEnterProcessor;
import com.ss.android.ugc.aweme.feed.model.PreviewEnterLiveEvent;
import com.ss.android.ugc.aweme.feed.utils.LimitedSizeHashMap;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.specact.f2.FestivalF2Impl;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LiveEntranceAutoEnterProcessor extends C922180Zzp {
    public static final float LJJIL;
    public static final float LJJIZ;
    public static final float LJJJ;
    public final TransmitHandler LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public FrameLayout LJIIJJI;
    public float LJIIL;
    public final float LJIILIIL;
    public AutoEnterProgressBar LJIILJJIL;
    public View LJIILL;
    public TextView LJIILLIIL;
    public View LJIIZILJ;
    public VHPreviewContext LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public boolean LJIL;
    public Room LJJ;
    public String LJJI;
    public boolean LJJIFFI;
    public ValueAnimator LJJII;
    public ValueAnimator LJJIII;
    public final ValueAnimator LJJIIJ;
    public final CompositeDisposable LJJIIJZLJL;
    public long LJJIIZ;
    public Disposable LJJIIZI;
    public boolean LJJIJ;
    public long LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public RunnableC919220Zv3 LJJIJIL;
    public C919230Zv4 LJJIJL;
    public final C920340Zwr LJJIJLIJ;

    @Override // X.InterfaceC922090Zzg
    public final void update() {
        LottieAnimationView lottieAnimationView = this.LJII;
        if (lottieAnimationView != null) {
            C915890Zpg.LIZLLL(lottieAnimationView);
        }
        View view = this.LJIIZILJ;
        if (view != null) {
            C915890Zpg.LIZLLL(view);
        }
    }

    @Override // X.InterfaceC922090Zzg
    public final void onHolderPause() {
        LJFF();
        QmiHandler.removeCallbacksAndMessages2(this.LJIIIIZZ, null);
        AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
        if (autoEnterProgressBar != null) {
            autoEnterProgressBar.LIZ();
        }
        this.LJJIFFI = false;
        this.LJJIIJ.removeAllUpdateListeners();
        this.LJJIIJ.removeAllListeners();
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LJJIL = UIUtils.dip2Px(appContextManager.getApplicationContext(), 30.0f);
        LJJIZ = UIUtils.dip2Px(appContextManager.getApplicationContext(), 42.0f);
        LJJJ = UIUtils.dip2Px(appContextManager.getApplicationContext(), 145.0f);
    }

    @Override // X.C922180Zzp, X.InterfaceC922090Zzg
    public final void onHolderResume() {
        long id;
        if (this.LJJIIZ > 0) {
            if (System.currentTimeMillis() - this.LJJIIZ <= PageSessionHandleDelay.DEFAULT) {
                Disposable disposable = this.LJJIIZI;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LJJIIZI = null;
                List<String> list = AutoEnterFrequencyControlManager.LIZ;
                Room room = this.LJJ;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                AutoEnterFrequencyControlManager.LJIIIIZZ(new C919260Zv7(id, this.LJJI));
            } else {
                AutoEnterFrequencyControlManager.LIZJ("enter room success");
            }
        }
        this.LJJIIZ = 0L;
    }

    @Override // X.InterfaceC922090Zzg
    public final void onPause() {
        QmiHandler.removeCallbacks2(this.LJIIIIZZ, (Runnable) this.LJIJJLI.getValue());
        AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
        if (autoEnterProgressBar != null) {
            autoEnterProgressBar.LIZ();
        }
        this.LJJIFFI = false;
        this.LJJIIJ.removeAllUpdateListeners();
        this.LJJIIJ.removeAllListeners();
    }

    @Override // X.InterfaceC922090Zzg
    public final void onViewHolderUnSelected() {
        long id;
        this.LJJIFFI = false;
        AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
        if (autoEnterProgressBar != null) {
            autoEnterProgressBar.LIZ();
        }
        if (this.LJIL) {
            List<String> list = AutoEnterFrequencyControlManager.LIZ;
            Room room = this.LJJ;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            AutoEnterFrequencyControlManager.LJIIIIZZ(new C919260Zv7(id, this.LJJI));
        }
        this.LJIL = false;
        LJFF();
        this.LJJIIJ.removeAllUpdateListeners();
        this.LJJIIJ.removeAllListeners();
    }

    @Override // X.InterfaceC922090Zzg
    public final void unBind() {
        this.LIZLLL = false;
        this.LIZ = null;
        this.LJ = null;
        this.LJFF = false;
        QmiHandler.removeCallbacksAndMessages2(this.LJIIIIZZ, null);
        LJI(false);
        LottieAnimationView lottieAnimationView = this.LJII;
        if (lottieAnimationView != null) {
            C915890Zpg.LJFF(lottieAnimationView);
        }
        View view = this.LJIIIZ;
        if (view != null) {
            C915890Zpg.LJFF(view);
        }
        View view2 = this.LJIIJ;
        if (view2 != null) {
            C915890Zpg.LJFF(view2);
        }
        View view3 = this.LJIIZILJ;
        if (view3 != null) {
            C915890Zpg.LJFF(view3);
        }
        AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
        if (autoEnterProgressBar != null) {
            autoEnterProgressBar.LIZ();
        }
        float f = this.LJIIL;
        if (f == 0.0f) {
            DmtTextView dmtTextView = this.LJI;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(1, 20.0f);
            }
        } else {
            DmtTextView dmtTextView2 = this.LJI;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextSize(0, f);
            }
        }
        this.LJIIL = 0.0f;
        this.LJJIIJZLJL.clear();
        this.LJJIIJ.removeAllUpdateListeners();
        this.LJJIIJ.removeAllListeners();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0Zwr] */
    public LiveEntranceAutoEnterProcessor() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveEntranceAutoEnterProcessor_<init>_mHandler");
        this.LJIIIIZZ = transmitHandler;
        this.LJIIL = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 15.0f);
        this.LJIILIIL = 17.0f;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 670));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 671));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 392));
        this.LJJI = "";
        this.LJJII = ValueAnimator.ofInt(0, 300).setDuration(300L);
        this.LJJIII = ValueAnimator.ofInt(0, CameraPositionSearchWaitTime.DEFAULT).setDuration(200L);
        this.LJJIIJ = ValueAnimator.ofInt(0, 1).setDuration(100L);
        this.LJJIIJZLJL = new CompositeDisposable();
        this.LJJIJIIJI = -1L;
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(770));
        this.LJJIJLIJ = new InterfaceC837490WmW() { // from class: X.0Zwr
            @Override // X.InterfaceC837490WmW
            public final void onEnd() {
                Fragment fragment;
                FragmentActivity activity;
                LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor = this.LIZ;
                liveEntranceAutoEnterProcessor.LJIL = false;
                VHPreviewContext vHPreviewContext = liveEntranceAutoEnterProcessor.LJIJ;
                if (vHPreviewContext != null && (fragment = vHPreviewContext.z) != null && (activity = fragment.getActivity()) != null && FestivalF2Impl.LJ().LIZLLL(activity)) {
                    return;
                }
                this.LIZ.LJJIIZ = System.currentTimeMillis();
                LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor2 = this.LIZ;
                Disposable disposable = liveEntranceAutoEnterProcessor2.LJJIIZI;
                if (disposable != null) {
                    disposable.dispose();
                }
                liveEntranceAutoEnterProcessor2.LJJIIZI = Observable.just(liveEntranceAutoEnterProcessor2).delay(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(154), 138));
                this.LIZ.LJJIIJ.removeAllUpdateListeners();
                this.LIZ.LJJIIJ.removeAllListeners();
                LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor3 = this.LIZ;
                liveEntranceAutoEnterProcessor3.LJJIIJ.addUpdateListener(new AUListenerS207S0100000_22(liveEntranceAutoEnterProcessor3, 8));
                ValueAnimator valueAnimator = this.LIZ.LJJIIJ;
                Intrinsics.checkNotNullExpressionValue(valueAnimator, "access$getMEnterAnimator$p(...)");
                final LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor4 = this.LIZ;
                TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.0Zwg
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        EnterRoomManager enterRoomManager;
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        liveEntranceAutoEnterProcessor4.LJ();
                        VHPreviewContext vHPreviewContext2 = liveEntranceAutoEnterProcessor4.LJIJ;
                        if (vHPreviewContext2 != null && (enterRoomManager = vHPreviewContext2.q) != null) {
                            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
                            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zwf
                                @Override // X.InterfaceC921980ZzV
                                public final String tag() {
                                    return "auto_enter";
                                }

                                @Override // X.InterfaceC921980ZzV
                                public final void LIZ(Bundle params) {
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    params.putInt("is_auto_enter", 1);
                                }
                            });
                            executeManager.LIZ(null);
                        }
                        EventBusWrapper.post(new PreviewEnterLiveEvent(0));
                        final LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor5 = liveEntranceAutoEnterProcessor4;
                        View view = liveEntranceAutoEnterProcessor5.LIZIZ;
                        if (view != null) {
                            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Zwh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AutoEnterProgressBar autoEnterProgressBar = liveEntranceAutoEnterProcessor5.LJIILJJIL;
                                    if (autoEnterProgressBar != null) {
                                        autoEnterProgressBar.setAlpha(1.0f);
                                    }
                                    View view2 = liveEntranceAutoEnterProcessor5.LIZJ;
                                    if (view2 != null) {
                                        view2.setAlpha(1.0f);
                                    }
                                }
                            }, 800L);
                        }
                    }
                });
                this.LIZ.LJJIIJ.start();
            }

            @Override // X.InterfaceC837490WmW
            public final void onStart() {
                long id;
                ViewGroup.LayoutParams layoutParams;
                final ViewGroup.MarginLayoutParams marginLayoutParams;
                String string;
                Context context;
                EpisodeExtraInfo episodeExtraInfo;
                EpisodeMod episodeMod;
                LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor = this.LIZ;
                liveEntranceAutoEnterProcessor.LJIL = true;
                List<String> list = AutoEnterFrequencyControlManager.LIZ;
                Room room = liveEntranceAutoEnterProcessor.LJJ;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                AutoEnterFrequencyControlManager.LJII(new C919260Zv7(id, this.LIZ.LJJI));
                final LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor2 = this.LIZ;
                TextView textView = liveEntranceAutoEnterProcessor2.LJIILLIIL;
                final ViewGroup.LayoutParams layoutParams2 = null;
                final int i = 0;
                if (textView != null) {
                    Room room2 = liveEntranceAutoEnterProcessor2.LJJ;
                    if (room2 != null && room2.isMergeVSRoom()) {
                        Room room3 = liveEntranceAutoEnterProcessor2.LJJ;
                        if (room3 != null && room3.isMergeVSRoom() && (episodeExtraInfo = room3.episodeExtra) != null && (episodeMod = episodeExtraInfo.mod) != null && episodeMod.episodeStage == 2) {
                            string = "自动进入首播间";
                        } else {
                            string = "自动进入直播间";
                        }
                    } else {
                        View view = liveEntranceAutoEnterProcessor2.LIZIZ;
                        if (view != null && (context = view.getContext()) != null) {
                            string = context.getString(R.string.__res_0x7f1151d0);
                        } else {
                            string = null;
                        }
                    }
                    textView.setText(string);
                }
                View view2 = liveEntranceAutoEnterProcessor2.LJIILL;
                if (view2 != null) {
                    layoutParams = view2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                AutoEnterProgressBar autoEnterProgressBar = liveEntranceAutoEnterProcessor2.LJIILJJIL;
                if (autoEnterProgressBar != null) {
                    layoutParams2 = autoEnterProgressBar.getLayoutParams();
                }
                if (marginLayoutParams != null) {
                    i = marginLayoutParams.leftMargin;
                }
                View view3 = liveEntranceAutoEnterProcessor2.LJIILL;
                if (view3 != null) {
                    C915890Zpg.LJFF(view3);
                }
                liveEntranceAutoEnterProcessor2.LJJII.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Zwt
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        View view4 = liveEntranceAutoEnterProcessor2.LJIILL;
                        if (view4 != null) {
                            view4.setAlpha(it.getAnimatedFraction());
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.leftMargin = (int) (i * (1 - it.getAnimatedFraction()));
                        }
                        ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                        if (layoutParams3 != null) {
                            float f = LiveEntranceAutoEnterProcessor.LJJIL;
                            layoutParams3.width = ((int) LiveEntranceAutoEnterProcessor.LJJJ) + ((int) (LiveEntranceAutoEnterProcessor.LJJIZ * it.getAnimatedFraction()));
                        }
                        View view5 = liveEntranceAutoEnterProcessor2.LJIILL;
                        if (view5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams);
                        }
                        AutoEnterProgressBar autoEnterProgressBar2 = liveEntranceAutoEnterProcessor2.LJIILJJIL;
                        if (autoEnterProgressBar2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoEnterProgressBar2, layoutParams2);
                        }
                    }
                });
                liveEntranceAutoEnterProcessor2.LJJII.start();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_timing_start", this.LIZ.LIZ, "com.ss.android.ugc.aweme.feed.entrancev2.LiveEntranceAutoEnterProcessor", "com.ss.android.ugc.aweme.feed.entrancev2.LiveEntranceAutoEnterProcessor", "logTimingStart", "()V", "0");
            }
        };
    }

    public final void LJ() {
        ViewGroup.LayoutParams layoutParams;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final int i;
        CharSequence string;
        Context context;
        TextView textView = this.LJIILLIIL;
        final ViewGroup.LayoutParams layoutParams2 = null;
        if (textView != null) {
            Room room = this.LJJ;
            boolean z = true;
            if (room != null && room.isMergeVSRoom()) {
                Function3 function3LIZIZ = VSPreviewUtils.LIZIZ();
                Room room2 = this.LJJ;
                Boolean boolValueOf = Boolean.valueOf(this.LIZLLL);
                if (!TextUtils.equals(this.LJJI, "homepage_tablive") && !TextUtils.equals(this.LJJI, "homepage_xlive")) {
                    z = false;
                }
                string = (CharSequence) function3LIZIZ.invoke(room2, boolValueOf, Boolean.valueOf(z));
            } else {
                View view = this.LIZIZ;
                if (view != null && (context = view.getContext()) != null) {
                    string = context.getString(R.string.__res_0x7f11148f);
                } else {
                    string = null;
                }
            }
            textView.setText(string);
        }
        View view2 = this.LJIILL;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
        if (autoEnterProgressBar != null) {
            layoutParams2 = autoEnterProgressBar.getLayoutParams();
        }
        final float f = -LJJIL;
        if (layoutParams2 != null) {
            i = layoutParams2.width;
        } else {
            i = 0;
        }
        this.LJJIII.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Zwu
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                View view3 = this.a.LJIILL;
                if (view3 != null) {
                    view3.setAlpha(1 - it.getAnimatedFraction());
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.leftMargin = (int) (f * it.getAnimatedFraction());
                }
                ViewGroup.LayoutParams layoutParams3 = layoutParams2;
                if (layoutParams3 != null) {
                    int i2 = i;
                    float f2 = LiveEntranceAutoEnterProcessor.LJJIL;
                    layoutParams3.width = i2 - ((int) (LiveEntranceAutoEnterProcessor.LJJIZ * it.getAnimatedFraction()));
                }
                View view4 = this.a.LJIILL;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                }
                AutoEnterProgressBar autoEnterProgressBar2 = this.a.LJIILJJIL;
                if (autoEnterProgressBar2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoEnterProgressBar2, layoutParams2);
                }
            }
        });
        ValueAnimator mEndAnimator = this.LJJIII;
        Intrinsics.checkNotNullExpressionValue(mEndAnimator, "mEndAnimator");
        TimonTransmit.android_animation_Animator_addListener(mEndAnimator, new Animator.AnimatorListener() { // from class: X.0Zwv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view3 = this.a.LJIILL;
                if (view3 != null) {
                    C915890Zpg.LIZLLL(view3);
                }
            }
        });
        this.LJIL = false;
        this.LJJIII.start();
    }

    public final void LJFF() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int i;
        CharSequence string;
        Context context;
        TextView textView = this.LJIILLIIL;
        if (textView != null) {
            Room room = this.LJJ;
            boolean z = true;
            if (room != null && room.isMergeVSRoom()) {
                Function3 function3LIZIZ = VSPreviewUtils.LIZIZ();
                Room room2 = this.LJJ;
                Boolean boolValueOf = Boolean.valueOf(this.LIZLLL);
                if (!TextUtils.equals(this.LJJI, "homepage_tablive") && !TextUtils.equals(this.LJJI, "homepage_xlive")) {
                    z = false;
                }
                string = (CharSequence) function3LIZIZ.invoke(room2, boolValueOf, Boolean.valueOf(z));
            } else {
                if (this.LIZLLL) {
                    i = R.string.__res_0x7f11148f;
                } else {
                    i = R.string.__res_0x7f115216;
                }
                View view = this.LIZIZ;
                if (view != null && (context = view.getContext()) != null) {
                    string = context.getString(i);
                } else {
                    string = null;
                }
            }
            textView.setText(string);
        }
        View view2 = this.LJIILL;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
        if (autoEnterProgressBar != null) {
            layoutParams2 = autoEnterProgressBar.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        float f = -LJJIL;
        View view3 = this.LJIILL;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = (int) f;
        }
        View view4 = this.LJIILL;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
        }
        View view5 = this.LJIILL;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        if (layoutParams2 != null) {
            layoutParams2.width = (int) LJJJ;
        }
        AutoEnterProgressBar autoEnterProgressBar2 = this.LJIILJJIL;
        if (autoEnterProgressBar2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoEnterProgressBar2, layoutParams2);
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJIIIIZZ, null);
        this.LJIL = false;
        this.LJJIFFI = false;
    }

    @Subscribe
    public final void onLiveTabSkylightEvent(C920400Zwx event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            Room room = this.LJJ;
            if (room != null) {
                AutoEnterFrequencyControlManager.LIZJ.add(Long.valueOf(room.getId()));
            }
            QmiHandler.removeCallbacks2(this.LJIIIIZZ, (Runnable) this.LJIJJLI.getValue());
            AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
            if (autoEnterProgressBar != null) {
                autoEnterProgressBar.LIZ();
            }
            this.LJJIFFI = false;
            this.LJJIIJ.removeAllUpdateListeners();
            this.LJJIIJ.removeAllListeners();
            this.LJJIIJ.cancel();
            LJFF();
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Zv3] */
    public final void LJI(boolean z) {
        String str;
        long id;
        Long lValueOf;
        String str2;
        List<String> list = AutoEnterFrequencyControlManager.LIZ;
        VHPreviewContext vHPreviewContext = this.LJIJ;
        String str3 = "";
        if (vHPreviewContext == null || (str = vHPreviewContext.j) == null) {
            str = "";
        }
        if (AutoEnterFrequencyControlManager.LJ(str)) {
            Room room = this.LJJ;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            VHPreviewContext vHPreviewContext2 = this.LJIJ;
            if (vHPreviewContext2 != null && (str2 = vHPreviewContext2.j) != null) {
                str3 = str2;
            }
            if (AutoEnterFrequencyControlManager.LIZIZ(new C919260Zv7(id, str3))) {
                this.LJJIJ = false;
                this.LJJIJIIJI = -1L;
                Long lValueOf2 = null;
                this.LJJIJL = null;
                if (z) {
                    if (this.LJJIJIL == null) {
                        this.LJJIJIL = new Runnable() { // from class: X.0Zv3
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Type inference failed for: r0v33, types: [X.0Zv4] */
                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                Long lValueOf3;
                                String ownerUserIdString;
                                Integer numValueOf;
                                Long lValueOf4;
                                Long lValueOf5;
                                Long lValueOf6;
                                Integer numValueOf2;
                                Long lValueOf7;
                                User owner;
                                User owner2;
                                FollowInfo followInfo;
                                User owner3;
                                FollowInfo followInfo2;
                                User owner4;
                                FollowInfo followInfo3;
                                ILiveService iLiveService = (ILiveService) this.a.LJJIJIIJIL.getValue();
                                if (iLiveService != null) {
                                    final LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor = this.a;
                                    liveEntranceAutoEnterProcessor.getClass();
                                    JSONObject jSONObjectPutOpt = new JSONObject().putOpt("enter_from", liveEntranceAutoEnterProcessor.LJJI);
                                    Room room2 = liveEntranceAutoEnterProcessor.LJJ;
                                    Long lValueOf8 = null;
                                    if (room2 != null) {
                                        lValueOf3 = Long.valueOf(room2.getId());
                                    } else {
                                        lValueOf3 = null;
                                    }
                                    JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("room_id", lValueOf3);
                                    Room room3 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room3 != null) {
                                        ownerUserIdString = room3.getOwnerUserIdString();
                                    } else {
                                        ownerUserIdString = null;
                                    }
                                    JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("anchor_id", ownerUserIdString);
                                    Room room4 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room4 != null) {
                                        numValueOf = Integer.valueOf(room4.getUserCount());
                                    } else {
                                        numValueOf = null;
                                    }
                                    JSONObject jSONObjectPutOpt4 = jSONObjectPutOpt3.putOpt("user_count", numValueOf);
                                    Room room5 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room5 != null && (owner4 = room5.getOwner()) != null && (followInfo3 = owner4.getFollowInfo()) != null) {
                                        lValueOf4 = Long.valueOf(followInfo3.getFollowerCount());
                                    } else {
                                        lValueOf4 = null;
                                    }
                                    JSONObject jSONObjectPutOpt5 = jSONObjectPutOpt4.putOpt("anchor_fans_count", lValueOf4);
                                    Room room6 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room6 != null && (owner3 = room6.getOwner()) != null && (followInfo2 = owner3.getFollowInfo()) != null) {
                                        lValueOf5 = Long.valueOf(followInfo2.getFollowingCount());
                                    } else {
                                        lValueOf5 = null;
                                    }
                                    JSONObject jSONObjectPutOpt6 = jSONObjectPutOpt5.putOpt("anchor_follow_count", lValueOf5);
                                    Room room7 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room7 != null && (owner2 = room7.getOwner()) != null && (followInfo = owner2.getFollowInfo()) != null) {
                                        lValueOf6 = Long.valueOf(followInfo.followStatus);
                                    } else {
                                        lValueOf6 = null;
                                    }
                                    JSONObject jSONObjectPutOpt7 = jSONObjectPutOpt6.putOpt("follow_status", lValueOf6);
                                    Room room8 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room8 != null && (owner = room8.getOwner()) != null) {
                                        numValueOf2 = Integer.valueOf(owner.getGender());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    JSONObject jSONObjectPutOpt8 = jSONObjectPutOpt7.putOpt("anchor_gender", numValueOf2);
                                    ArrayList<Long> arrayList = AutoEnterFrequencyControlManager.LIZJ;
                                    JSONObject jSONObjectPutOpt9 = jSONObjectPutOpt8.putOpt("interrupted_room_count", Integer.valueOf(arrayList.size()));
                                    Room room9 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room9 != null) {
                                        lValueOf7 = Long.valueOf(room9.getId());
                                    } else {
                                        lValueOf7 = null;
                                    }
                                    JSONObject jSONObjectPutOpt10 = jSONObjectPutOpt9.putOpt("was_interrupted", Boolean.valueOf(CollectionsKt___CollectionsKt.contains(arrayList, lValueOf7)));
                                    LimitedSizeHashMap<String, Object> limitedSizeHashMap = AutoEnterFrequencyControlManager.LIZIZ;
                                    JSONObject jSONObjectPutOpt11 = jSONObjectPutOpt10.putOpt("triggered_room_count", Integer.valueOf(limitedSizeHashMap.size()));
                                    Room room10 = liveEntranceAutoEnterProcessor.LJJ;
                                    if (room10 != null) {
                                        lValueOf8 = Long.valueOf(room10.getId());
                                    }
                                    JSONObject jSONObjectPutOpt12 = jSONObjectPutOpt11.putOpt("was_triggered", Boolean.valueOf(limitedSizeHashMap.containsKey(String.valueOf(lValueOf8))));
                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt12, "putOpt(...)");
                                    if (liveEntranceAutoEnterProcessor.LJJIJL == null) {
                                        liveEntranceAutoEnterProcessor.LJJIJL = new InterfaceC910970Zhk() { // from class: X.0Zv4
                                            @Override // X.InterfaceC910970Zhk
                                            public final void LIZ(JSONObject jSONObject) {
                                                if (jSONObject != null) {
                                                    LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor2 = liveEntranceAutoEnterProcessor;
                                                    liveEntranceAutoEnterProcessor2.LJJIJ = jSONObject.optBoolean("predict_auto_enter_enable");
                                                    liveEntranceAutoEnterProcessor2.LJJIJIIJI = jSONObject.optLong("predict_auto_enter_stay_duration", -1L);
                                                }
                                            }
                                        };
                                    }
                                    iLiveService.startAiPredict("aweme_live_preview_auto_enter", jSONObjectPutOpt12, liveEntranceAutoEnterProcessor.LJJIJL);
                                }
                            }
                        };
                    }
                    RunnableC919220Zv3 runnableC919220Zv3 = this.LJJIJIL;
                    if (runnableC919220Zv3 != null) {
                        this.LJIIIIZZ.post(runnableC919220Zv3);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("triggerOrResetPrediction: onBind:");
                    sb.append(z);
                    sb.append(", roomId:");
                    Room room2 = this.LJJ;
                    if (room2 != null) {
                        lValueOf2 = Long.valueOf(room2.getId());
                    }
                    sb.append(lValueOf2);
                    C1EWD.LIZJ(3, "LAI-LiveEntranceAutoEnterProcessor", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("triggerOrResetPrediction: onBind:");
                sb2.append(z);
                sb2.append(", roomId:");
                Room room3 = this.LJJ;
                if (room3 != null) {
                    lValueOf = Long.valueOf(room3.getId());
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                C1EWD.LIZJ(3, "LAI-LiveEntranceAutoEnterProcessor", StringBuilderCache.release(sb2));
                RunnableC919220Zv3 runnableC919220Zv32 = this.LJJIJIL;
                if (runnableC919220Zv32 != null) {
                    QmiHandler.removeCallbacks2(this.LJIIIIZZ, runnableC919220Zv32);
                    this.LJJIJIL = null;
                }
                this.LJJIJL = null;
            }
        }
    }

    @Override // X.C922180Zzp, X.InterfaceC922090Zzg
    public final void LIZ(View itemView, Room room, VHPreviewContext vHPreviewContext, Map mobMap, boolean z) {
        Context context;
        InterfaceC1616790s4A<VHEvent> vhEvent;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        super.LIZ(itemView, room, vHPreviewContext, mobMap, z);
        this.LJJ = room;
        String str = (String) ((HashMap) mobMap).get("enter_from_merge");
        if (str == null) {
            str = "";
        }
        this.LJJI = str;
        this.LJII = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_z_res_0x7f0a5f46);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bak);
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bam);
        this.LJIIJJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o05);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o5m);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o5n);
        this.LJIILJJIL = (AutoEnterProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bao);
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bai);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.awg);
        View view = this.LJIILL;
        if (view != null) {
            C915890Zpg.LIZLLL(view);
        }
        LottieAnimationView lottieAnimationView = this.LJII;
        if (lottieAnimationView != null) {
            C915890Zpg.LIZLLL(lottieAnimationView);
        }
        View view2 = this.LJIIZILJ;
        if (view2 != null) {
            C915890Zpg.LIZLLL(view2);
        }
        this.LJIILLIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2l__res_0x7f0ab9fa);
        AutoEnterProgressBar autoEnterProgressBar = this.LJIILJJIL;
        if (autoEnterProgressBar != null) {
            autoEnterProgressBar.LIZ();
        }
        this.LJIL = false;
        AutoEnterProgressBar autoEnterProgressBar2 = this.LJIILJJIL;
        if (autoEnterProgressBar2 != null) {
            autoEnterProgressBar2.setLiveProgressListener(this.LJJIJLIJ);
        }
        this.LJJII = ValueAnimator.ofInt(0, 300).setDuration(300L);
        this.LJJIII = ValueAnimator.ofInt(0, CameraPositionSearchWaitTime.DEFAULT).setDuration(200L);
        this.LJIJ = vHPreviewContext;
        View view3 = this.LIZIZ;
        if (view3 != null) {
            context = view3.getContext();
        } else {
            context = null;
        }
        this.LJIIL = UIUtils.dip2Px(context, 15.0f);
        View view4 = this.LJIILL;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new DebounceOnClickListener() { // from class: X.0Zws
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view5) {
                    long id;
                    LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor = this.a;
                    if (liveEntranceAutoEnterProcessor.LJIL) {
                        ValueAnimator valueAnimator = liveEntranceAutoEnterProcessor.LJJII;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        AutoEnterProgressBar autoEnterProgressBar3 = this.a.LJIILJJIL;
                        if (autoEnterProgressBar3 != null) {
                            autoEnterProgressBar3.LIZ();
                        }
                        this.a.LJ();
                        List<String> list = AutoEnterFrequencyControlManager.LIZ;
                        Room room2 = this.a.LJJ;
                        if (room2 != null) {
                            id = room2.getId();
                        } else {
                            id = 0;
                        }
                        AutoEnterFrequencyControlManager.LJIIIIZZ(new C919260Zv7(id, this.a.LJJI));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_timing_cancel", this.a.LIZ, "com.ss.android.ugc.aweme.feed.entrancev2.LiveEntranceAutoEnterProcessor", "com.ss.android.ugc.aweme.feed.entrancev2.LiveEntranceAutoEnterProcessor", "logTimingCancel", "()V", "0");
                        LiveEntranceAutoEnterProcessor liveEntranceAutoEnterProcessor2 = this.a;
                        liveEntranceAutoEnterProcessor2.LJJIJ = false;
                        liveEntranceAutoEnterProcessor2.LJJIJIIJI = -1L;
                    }
                }
            });
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJIIIIZZ, null);
        if (z) {
            View view5 = this.LJIIIZ;
            if (view5 != null) {
                C915890Zpg.LJ(view5);
            }
            View view6 = this.LJIIJ;
            if (view6 != null) {
                C915890Zpg.LJ(view6);
            }
            DmtTextView dmtTextView = this.LJI;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(1, this.LJIILIIL);
            }
            AutoEnterProgressBar autoEnterProgressBar3 = this.LJIILJJIL;
            if (autoEnterProgressBar3 != null) {
                C915890Zpg.LJFF(autoEnterProgressBar3);
            }
        } else {
            View view7 = this.LJIIIZ;
            if (view7 != null) {
                C915890Zpg.LJFF(view7);
            }
            View view8 = this.LJIIJ;
            if (view8 != null) {
                C915890Zpg.LJFF(view8);
            }
        }
        float f = this.LJIIL;
        if (f == 0.0f) {
            DmtTextView dmtTextView2 = this.LJI;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextSize(1, 20.0f);
            }
        } else {
            DmtTextView dmtTextView3 = this.LJI;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextSize(0, f);
            }
        }
        LJI(true);
        VHPreviewContext vHPreviewContext2 = this.LJIJ;
        if (vHPreviewContext2 != null && (interfaceC1162204ZtQl1 = vHPreviewContext2.ql1()) != null && (observableOnValueChanged = interfaceC1162204ZtQl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 359), 138))) != null) {
            this.LJJIIJZLJL.add(disposableSubscribe2);
        }
        VHPreviewContext vHPreviewContext3 = this.LJIJ;
        if (vHPreviewContext3 != null && (vhEvent = vHPreviewContext3.getVhEvent()) != null && (publishSubjectOnEvent = vhEvent.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 360), 138))) != null) {
            this.LJJIIJZLJL.add(disposableSubscribe);
        }
        this.LJJIIZ = 0L;
    }
}
