package com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact;

import O.O;
import X.AbstractC1339370kqi;
import X.C1339240kqV;
import X.C1339340kqf;
import X.InterfaceC1339410kqm;
import X.InterpolatorC836940Wld;
import Y.AConsumerS106S0100000_19;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.MusicAnchorStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class MusicActivityController extends AbstractC1339370kqi {
    public static final InterpolatorC836940Wld LJIILL = new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 0.1f);
    public static final InterpolatorC836940Wld LJIILLIIL = new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 0.1f);
    public final ViewStub LJFF;
    public final InterfaceC1339410kqm LJI;
    public final MusicActivityRepository LJII;
    public final ArrayList<Disposable> LJIIIIZZ;
    public TextView LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public Animator LJIIL;
    public Integer LJIILIIL;
    public int LJIILJJIL;

    @Override // X.AbstractC1339370kqi
    public final void LIZJ() {
        Iterator<Disposable> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            Disposable next = it.next();
            if (!next.isDisposed()) {
                next.dispose();
            }
        }
    }

    public final void LJI() {
        this.LJII.getClass();
        LJFF(MusicActivityRepository.LIZIZ(), new ALambdaS912S0100000_28(this, 132));
    }

    @Override // X.AbstractC1339370kqi
    public final void LIZLLL() {
        View viewLIZIZ = this.LIZIZ;
        if (viewLIZIZ == null) {
            viewLIZIZ = LIZIZ();
            this.LIZIZ = viewLIZIZ;
        }
        TimonTransmit.android_view_View_post(viewLIZIZ, new Runnable() { // from class: X.0kqj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                MusicActivityController musicActivityController = this.a;
                View view2 = musicActivityController.LIZIZ;
                if (view2 != null && view2.getVisibility() == 0 && (view = musicActivityController.LIZIZ) != null && view.getGlobalVisibleRect(musicActivityController.LIZ)) {
                    this.a.LJI();
                }
            }
        });
        this.LJII.getClass();
        LJFF(MusicActivityRepository.LIZIZ(), new ALambdaS912S0100000_28(this, 133));
    }

    public final void LJII() {
        Music music;
        MusicAnchorStruct musicAnchorStruct;
        String str;
        TextView textView;
        C1339240kqV c1339240kqV = this.LIZJ;
        if (c1339240kqV != null && (music = c1339240kqV.LIZJ) != null && (musicAnchorStruct = music.musicAnchor) != null && (str = musicAnchorStruct.title) != null && (textView = this.LJIIIZ) != null) {
            textView.setText(str);
        }
        View view = this.LJIIJJI;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LJIIJ;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        InterfaceC1339410kqm interfaceC1339410kqm = this.LJI;
        if (interfaceC1339410kqm != null) {
            interfaceC1339410kqm.LIZ(false);
        }
    }

    public final void LJIIIIZZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TextView textView = this.LJIIIZ;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f117a5c);
        }
        View view = this.LJIIJJI;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = this.LJIILJJIL;
                view.requestLayout();
            }
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
        View view2 = this.LJIIJ;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        InterfaceC1339410kqm interfaceC1339410kqm = this.LJI;
        if (interfaceC1339410kqm != null) {
            interfaceC1339410kqm.LIZ(true);
        }
    }

    @Override // X.AbstractC1339370kqi
    public final View LIZIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewInflate = this.LJFF.inflate();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new DebounceOnClickListener() { // from class: X.0kqS
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                String mid;
                MusicAnchorStruct musicAnchorStruct;
                String str;
                Context context = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1339240kqV c1339240kqV = this.a.LIZJ;
                if (c1339240kqV != null) {
                    Music music = c1339240kqV.LIZJ;
                    if (music != null && (musicAnchorStruct = music.musicAnchor) != null && (str = musicAnchorStruct.schemaUrl) != null) {
                        String strC = O.C(str, "&enter_from=", c1339240kqV.LIZIZ, "&enter_method=video_bottom");
                        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                        SmartRouter.buildRoute(context, strC).open();
                    }
                    Music music2 = c1339240kqV.LIZJ;
                    String str2 = c1339240kqV.LJ;
                    String str3 = c1339240kqV.LJFF;
                    String str4 = c1339240kqV.LIZIZ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("news_ticker_type", "douyin_music_activity");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "video_bottom");
                    eventMapBuilderNewBuilder.appendParam("enter_from", str4);
                    eventMapBuilderNewBuilder.appendParam("author_id", str3);
                    eventMapBuilderNewBuilder.appendParam("group_id", str2);
                    if (music2 != null) {
                        mid = music2.getMid();
                    } else {
                        mid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("music_id", mid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_news_ticker_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController", "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController", "logViewClicked", "(Lcom/ss/android/ugc/aweme/feed/widget/feedbottommusicanchor/controller/common/AnchorData;)V", "0");
                }
            }
        });
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._29k_res_0x7f0abda8);
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j4j);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pqf);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            this.LJIILJJIL = marginLayoutParams.leftMargin;
        }
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    public final void LJIIIZ() {
        View view;
        Animator animator = this.LJIIL;
        Animator animator2 = animator;
        if (animator == null) {
            Integer num = this.LJIILIIL;
            if (num != null) {
                int iIntValue = num.intValue();
                View view2 = this.LJIIJJI;
                if (view2 != null && (view = this.LJIIJ) != null) {
                    int i = this.LJIILJJIL;
                    ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(i, i - iIntValue);
                    valueAnimatorOfInt.setDuration(500L);
                    valueAnimatorOfInt.setInterpolator(LJIILLIIL);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0100000_28(this, 13));
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(300L);
                    InterpolatorC836940Wld interpolatorC836940Wld = LJIILL;
                    objectAnimatorOfFloat.setInterpolator(interpolatorC836940Wld);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat2.setStartDelay(233L);
                    objectAnimatorOfFloat2.setDuration(100L);
                    objectAnimatorOfFloat2.setInterpolator(interpolatorC836940Wld);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setStartDelay(PageSessionHandleDelay.DEFAULT);
                    animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfInt, objectAnimatorOfFloat2);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0kqk
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            InterfaceC1339410kqm interfaceC1339410kqm = this.a.LJI;
                            if (interfaceC1339410kqm != null) {
                                interfaceC1339410kqm.LIZ(false);
                            }
                        }
                    });
                    this.LJIIL = animatorSet;
                    animator2 = animatorSet;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (!animator2.isStarted() && !animator2.isRunning()) {
            animator2.start();
        }
    }

    public MusicActivityController(ViewStub vsSeeMusic, C1339340kqf c1339340kqf) {
        Intrinsics.checkNotNullParameter(vsSeeMusic, "vsSeeMusic");
        this.LJFF = vsSeeMusic;
        this.LJI = c1339340kqf;
        this.LJII = MusicActivityRepository.LIZ;
        this.LJIIIIZZ = new ArrayList<>();
    }

    public final <T> void LJFF(Observable<T> observable, Function1<? super T, Unit> function1) {
        this.LJIIIIZZ.add(observable.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS893S0100000_9((Function1) function1, 184), 142), new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(345), 142)));
    }
}
