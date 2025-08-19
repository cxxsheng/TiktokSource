package com.ss.android.ugc.aweme.teen.commonfeed.core;

import X.AbstractC1304120jvr;
import X.AbstractC1306010jyu;
import X.AbstractC1309620k4j;
import X.C1295300jhd;
import X.C1305840jyd;
import X.C1305870jyg;
import X.C1308400k2l;
import X.C1308740k3J;
import X.C1309260k49;
import X.C1309880k59;
import X.C1310410k60;
import X.C1311970k8W;
import X.C1318760kJT;
import X.C14HE;
import X.C1669240tQl;
import X.C2282308qA;
import X.C903803Yj;
import X.C920003bv;
import X.InterfaceC1306000jyt;
import X.InterfaceC1306040jyx;
import X.InterfaceC1308480k2t;
import X.InterfaceC20091213cZ;
import X.InterfaceC835210Wiq;
import Y.ATListenerS0S0433002_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.ab.abs.TeenPlayerEnableSurfaceViewExp;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumFeedViewHolder;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeGuideEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenEyeRemindEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobStickerModule;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.SupportPinchFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenPlayerImpl;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenVideoPlayerManager;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.ProgressRelatedGuideHelper;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public abstract class TeenBaseFeedViewHolder implements InterfaceC1306000jyt, InterfaceC20091213cZ, ViewModelStoreOwner, WeakHandler.IHandler {
    public final TeenVideoPlayerManager A;
    public final Lazy B;
    public final Lazy C;
    public boolean D;
    public AbstractC1309620k4j E;
    public boolean F;
    public final WeakHandler G;
    public final C1309260k49 H;
    public final View a;
    public final Fragment b;
    public final MobParams c;
    public final C1308400k2l d;
    public final int e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final FrameLayout j;
    public final SmartImageView k;
    public final LongPressLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f12911m;
    public final View n;
    public Bitmap o;
    public final ImageView p;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final View f12912t;
    public final View u;
    public final View v;
    public FlashMobStickerModule w;
    public Aweme x;
    public int y;
    public C1318760kJT z;

    @Override // X.InterfaceC1306000jyt
    public boolean LJII() {
        return false;
    }

    public abstract C1308740k3J LJIIL();

    public abstract String LJIILLIIL();

    public void LJIJ(MotionEvent motionEvent) {
    }

    public boolean LJIJJ() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // X.InterfaceC1306000jyt
    public final WeakHandler LJ() {
        return this.G;
    }

    public int LJIILJJIL() {
        return this.e;
    }

    @Override // X.InterfaceC1306000jyt
    public final Aweme getAweme() {
        return this.x;
    }

    @Override // X.InterfaceC1306000jyt
    public final View getCoverView() {
        return this.k;
    }

    @Override // X.InterfaceC1306000jyt
    public final C1318760kJT getDataCenter() {
        return this.z;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        return this.j;
    }

    @Override // X.InterfaceC1306000jyt
    public final View getRootView() {
        return this.a;
    }

    @Override // X.InterfaceC1306000jyt
    public final View getVideoView() {
        return this.j;
    }

    @Override // X.InterfaceC1306000jyt
    public boolean isLandscape() {
        return this.F;
    }

    public List<View> LJIIJJI() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1306000jyt
    public void LIZIZ() {
        UiExtKt.LJIILL(this.f12912t);
        UiExtKt.LJIILL(this.u);
    }

    @Override // X.InterfaceC1306000jyt
    public void LIZLLL() {
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Unit.INSTANCE, "on_page_pause");
        }
    }

    @Override // X.InterfaceC1306000jyt
    public void LJFF() {
        UiExtKt.LJJIFFI(this.f12912t, true);
        UiExtKt.LJJIFFI(this.u, true);
    }

    public final C1305840jyd LJIILIIL() {
        return (C1305840jyd) this.f.getValue();
    }

    public final TeenSharedVideoStateVM LJIILL() {
        return (TeenSharedVideoStateVM) this.g.getValue();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return (ViewModelStore) this.C.getValue();
    }

    public final VerticalViewPager LJIIZILJ() {
        View view = this.b.getView();
        if (view != null) {
            return (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifb);
        }
        return null;
    }

    public final void LJIJI() {
        if (TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.i.getValue())) {
            return;
        }
        this.n.setVisibility(8);
    }

    public final boolean LJIJJLI() {
        AbstractC1306010jyu abstractC1306010jyu;
        TeenBaseFeedPanel teenBaseFeedPanelHV;
        Fragment fragment = this.b;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = null;
        if ((fragment instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null) {
            interfaceC1306000jytLLIIIL = teenBaseFeedPanelHV.LLIIIL();
        }
        return Intrinsics.areEqual(interfaceC1306000jytLLIIIL, this);
    }

    public final void LJIL() {
        if (isLandscape() || TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.i.getValue())) {
            return;
        }
        this.n.setVisibility(0);
        this.n.setAlpha(1.0f);
    }

    @Override // X.InterfaceC1306000jyt
    public void onViewHolderUnSelected() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTranslationX(UiExtKt.LJIILIIL() * 2.0f);
        }
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "on_page_unselected");
        }
        this.A.LJIIJ(this.H);
        TeenVideoPlayerManager teenVideoPlayerManager = this.A;
        teenVideoPlayerManager.g = false;
        teenVideoPlayerManager.h = false;
        teenVideoPlayerManager.i = false;
        LJIIIIZZ(true);
        FlashMobStickerModule flashMobStickerModule = this.w;
        if (flashMobStickerModule != null) {
            flashMobStickerModule.LJIIZILJ(false);
        }
    }

    @Override // X.InterfaceC1306000jyt
    public void unBind() {
        C1305840jyd c1305840jydLJIILIIL;
        MutableLiveData<Integer> mutableLiveData;
        TeenVideoPlayerManager teenVideoPlayerManager = this.A;
        teenVideoPlayerManager.a.LJI(teenVideoPlayerManager);
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "stop_animation");
        }
        if (LJIILJJIL() == 0 && (c1305840jydLJIILIIL = LJIILIIL()) != null && (mutableLiveData = c1305840jydLJIILIIL.f) != null) {
            mutableLiveData.removeObserver((Observer) this.B.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
    @Override // X.InterfaceC1306000jyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ() {
        /*
            r6 = this;
            int r3 = X.C14HE.LJIJ
            boolean r0 = r6.LJII()
            r1 = 0
            r4 = 1
            r2 = 6
            if (r0 == 0) goto L71
            if (r3 != 0) goto L71
            kotlin.Lazy r0 = r6.h
            java.lang.Object r0 = r0.getValue()
            X.0jwr r0 = (X.C1304740jwr) r0
            if (r0 == 0) goto L6f
            android.view.View r0 = r0.b
            if (r0 == 0) goto L6f
            android.view.ViewGroup$LayoutParams r5 = r0.getLayoutParams()
        L1f:
            boolean r0 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L6d
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            if (r5 == 0) goto L6d
            double r0 = (double) r2
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            r5.bottomMargin = r0
        L2e:
            kotlin.Lazy r0 = r6.h
            java.lang.Object r0 = r0.getValue()
            X.0jwr r0 = (X.C1304740jwr) r0
            if (r0 == 0) goto L3f
            android.view.View r0 = r0.b
            if (r0 == 0) goto L3f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r5)
        L3f:
            kotlin.Lazy r0 = r6.h
            java.lang.Object r0 = r0.getValue()
            X.0jwr r0 = (X.C1304740jwr) r0
            if (r0 == 0) goto L50
            android.view.View r0 = r0.c
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.teen.base.utils.UiExtKt.LJJIFFI(r0, r4)
        L50:
            double r0 = (double) r2
            int r5 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
        L55:
            java.util.List r0 = r6.LJIIJJI()
            java.util.Iterator r1 = r0.iterator()
        L5d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r1.next()
            android.view.View r0 = (android.view.View) r0
            LJIIIZ(r3, r5, r0)
            goto L5d
        L6d:
            r5 = r1
            goto L2e
        L6f:
            r5 = r1
            goto L1f
        L71:
            kotlin.Lazy r0 = r6.h
            java.lang.Object r0 = r0.getValue()
            X.0jwr r0 = (X.C1304740jwr) r0
            if (r0 == 0) goto L82
            android.view.View r0 = r0.c
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.teen.base.utils.UiExtKt.LJIILL(r0)
        L82:
            X.14HE r1 = X.C920003bv.LIZ
            androidx.fragment.app.Fragment r0 = r6.b
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            r1.getClass()
            int r0 = X.C14HE.LJIIIZ(r0)
            double r0 = (double) r0
            int r5 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            goto L55
        L97:
            int r0 = r6.LJIILJJIL()
            if (r0 != r2) goto Lbc
            androidx.fragment.app.Fragment r2 = r6.b
            boolean r0 = r2 instanceof X.AbstractC1306010jyu
            if (r0 == 0) goto Lbc
            X.0jyu r2 = (X.AbstractC1306010jyu) r2
            r1 = 0
            if (r2 == 0) goto Lbc
            com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel r0 = r2.HV()
            if (r0 == 0) goto Lbc
            boolean r0 = r0.LLIFFJFJJ()
            if (r0 != r4) goto Lbc
        Lb4:
            android.view.View r0 = r6.v
            if (r0 == 0) goto Lbb
            LJIIIZ(r3, r1, r0)
        Lbb:
            return
        Lbc:
            X.14HE r1 = X.C920003bv.LIZ
            androidx.fragment.app.Fragment r0 = r6.b
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            r1.getClass()
            int r0 = X.C14HE.LJIIIZ(r0)
            double r0 = (double) r0
            int r1 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder.LIZJ():void");
    }

    public final void LJJIII() {
        if (isLandscape() || TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.i.getValue())) {
            return;
        }
        if (this.A.c == 2) {
            this.n.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.0k2p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.n.setVisibility(8);
                }
            }).start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.n, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.n, "scaleX", 2.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.34f, 0.69f, 0.1f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.n, "scaleY", 2.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(300L);
        objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.34f, 0.69f, 0.1f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0k2o
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.n.setVisibility(0);
            }
        });
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
    }

    @Override // X.InterfaceC1306000jyt
    public void handlePageResume() {
        AbstractC1306010jyu abstractC1306010jyu;
        TeenBaseFeedPanel teenBaseFeedPanelHV;
        TeenVideoMobPresenter teenVideoMobPresenter;
        C1309880k59 c1309880k59;
        Bitmap bitmap;
        if (!(this instanceof TeenAlbumFeedViewHolder)) {
            if (!this.D) {
                LJJI(0L, LJIILLIIL(), true);
            } else {
                C1309880k59 c1309880k592 = C1305870jyg.LIZIZ;
                String aid = null;
                C1305870jyg.LIZIZ = null;
                if (c1309880k592 != null) {
                    TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL = LJIILL();
                    if (teenSharedVideoStateVMLJIILL != null) {
                        teenSharedVideoStateVMLJIILL.Zk1(c1309880k592);
                    }
                    TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL2 = LJIILL();
                    if (teenSharedVideoStateVMLJIILL2 != null && (c1309880k59 = teenSharedVideoStateVMLJIILL2.b) != null && (bitmap = c1309880k59.LJIIIZ) != null) {
                        this.o = bitmap;
                        this.k.setImageBitmap(bitmap);
                        LJIIIIZZ(true);
                    }
                    boolean z = c1309880k592.LIZLLL;
                    Fragment fragment = this.b;
                    if ((fragment instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null) {
                        AbstractC1304120jvr abstractC1304120jvrLLIIJI = teenBaseFeedPanelHV.LLIIJI();
                        if (abstractC1304120jvrLLIIJI != null) {
                            abstractC1304120jvrLLIIJI.LIZ(teenBaseFeedPanelHV);
                        }
                        if (z) {
                            AbstractC1304120jvr abstractC1304120jvrLLIIJI2 = teenBaseFeedPanelHV.LLIIJI();
                            if ((abstractC1304120jvrLLIIJI2 instanceof TeenVideoMobPresenter) && (teenVideoMobPresenter = (TeenVideoMobPresenter) abstractC1304120jvrLLIIJI2) != null) {
                                Aweme aweme = this.x;
                                if (aweme != null) {
                                    aid = aweme.getAid();
                                }
                                teenVideoMobPresenter.LJIILIIL.onPlaying(aid);
                            }
                        }
                    }
                    LJJII(true);
                } else {
                    Aweme aweme2 = this.x;
                    if (aweme2 != null) {
                        this.A.LJIIJJI(aweme2, this);
                    }
                    this.A.resume();
                }
            }
        }
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Unit.INSTANCE, "on_page_resume");
        }
    }

    @Override // X.InterfaceC1306000jyt
    public final void LIZ(View.OnTouchListener onTouchListener) {
        SupportPinchFrameLayout supportPinchFrameLayout;
        View view = this.a;
        if ((view instanceof SupportPinchFrameLayout) && (supportPinchFrameLayout = (SupportPinchFrameLayout) view) != null) {
            supportPinchFrameLayout.setPinchSeekBarListener(onTouchListener);
        }
    }

    @Override // X.InterfaceC1306000jyt
    public final void LJI(View.OnTouchListener listener) {
        SupportPinchFrameLayout supportPinchFrameLayout;
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.a;
        if ((view instanceof SupportPinchFrameLayout) && (supportPinchFrameLayout = (SupportPinchFrameLayout) view) != null) {
            supportPinchFrameLayout.setPinchListener(listener);
        }
    }

    public void LJIIIIZZ(boolean z) {
        if (z) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1306000jyt
    public void onViewHolderSelected(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTranslationX(0.0f);
        }
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LJI("drag_pager");
        FlashMobStickerModule flashMobStickerModule = this.w;
        if (flashMobStickerModule != null) {
            flashMobStickerModule.LJIIZILJ(true);
        }
    }

    public void handleMsg(Message message) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        boolean z;
        Fragment fragment = this.b;
        if (fragment instanceof TeenAmeBaseFragment) {
            teenAmeBaseFragment = (TeenAmeBaseFragment) fragment;
        } else {
            teenAmeBaseFragment = null;
        }
        if (teenAmeBaseFragment != null) {
            z = teenAmeBaseFragment.d;
        } else {
            z = false;
        }
        if (message != null && message.what == 0 && z) {
            this.A.LIZ();
            LJJIII();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEyeRemindEvent(TeenEyeRemindEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String aid2 = event.getAid();
        Aweme aweme = this.x;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid) && !event.isShow()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ihn));
            C903803Yj.LIZ(arrayList).start();
        }
    }

    public void LJIIJ(Aweme aweme) {
        int height;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        VerticalViewPager verticalViewPagerLJIIZILJ = LJIIZILJ();
        if (verticalViewPagerLJIIZILJ != null) {
            height = verticalViewPagerLJIIZILJ.getHeight();
        } else {
            height = 0;
        }
        this.d.getClass();
        C1308400k2l c1308400k2l = this.d;
        Context context = this.a.getContext();
        Video video = aweme.getVideo();
        FrameLayout frameLayout = this.j;
        SmartImageView smartImageView = this.k;
        aweme.getOcrLocation();
        c1308400k2l.getClass();
        C1308400k2l.LIZIZ(context, video, frameLayout, smartImageView, height);
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        ViewUtils.LJIILJJIL(c14he.LJIIJ, this.p, this.q);
        ViewUtils.LJIILJJIL(c14he.LJIIJJI, this.r, this.s);
    }

    public void LJJII(boolean z) {
        TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL;
        C1309880k59 c1309880k59;
        InterfaceC1308480k2t interfaceC1308480k2t;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        Aweme aweme = this.x;
        if (aweme == null || (teenSharedVideoStateVMLJIILL = LJIILL()) == null || (c1309880k59 = teenSharedVideoStateVMLJIILL.b) == null || !Intrinsics.areEqual(c1309880k59.LIZJ, C1310410k60.LIZJ(aweme))) {
            return;
        }
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.valueOf(c1309880k59.LJ), "on_buffering");
        }
        this.A.LIZLLL(this.H);
        this.A.LJIIJJI(aweme, this);
        if (z && (interfaceC1308480k2t = c1309880k59.LIZ) != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2t.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isPaused()) {
            this.A.LJIIIIZZ();
            LJJIII();
        } else if (c1309880k59.LIZLLL) {
            this.A.resume();
        } else {
            LJJI(0L, LJIILLIIL(), true);
        }
        TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL2 = LJIILL();
        if (teenSharedVideoStateVMLJIILL2 != null) {
            teenSharedVideoStateVMLJIILL2.Zk1(null);
            teenSharedVideoStateVMLJIILL2.d = null;
        }
        this.j.setKeepScreenOn(true);
        this.D = true;
    }

    public final void LJJ(long j, boolean z) {
        String aid;
        C1311970k8W c1311970k8W = C1311970k8W.a;
        Aweme aweme = this.x;
        boolean zIsLandscape = isLandscape();
        if (c1311970k8W.LIZJ() && aweme != null) {
            if (C1311970k8W.g == null) {
                C1311970k8W.g = aweme;
            }
            C1311970k8W.h = zIsLandscape;
            if (C1311970k8W.e) {
                if (TeenTimeManager.LJFF() < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                    C1311970k8W.g = aweme;
                    return;
                }
                Calendar calendar = Calendar.getInstance(TeenTimeManager.LJIIJJI());
                calendar.setTimeInMillis(TeenTimeManager.LIZJ());
                int i = calendar.get(11);
                int i2 = calendar.get(12);
                int i3 = calendar.get(13);
                if (i == 21 && (3600 - ((i2 * 60) + i3)) * 1000 >= 0 && TeenTimeManager.LJFF() < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                    C1311970k8W.g = aweme;
                    return;
                }
                if (C1311970k8W.f.size() > 0) {
                    C1311970k8W.g = aweme;
                    return;
                }
                if (!z && Intrinsics.areEqual(C1311970k8W.g, aweme)) {
                    C1311970k8W.g = aweme;
                    if (j < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                        return;
                    }
                } else {
                    C1311970k8W.g = aweme;
                }
                C1311970k8W.e = false;
                C1308740k3J c1308740k3JLJIIL = LJIIL();
                this.A.LJIIIIZZ();
                ArrayList arrayList = new ArrayList();
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ihn));
                C903803Yj.LIZIZ(arrayList, new ALambdaS553S0200000_28(this, c1308740k3JLJIIL, 77)).start();
                VerticalViewPager verticalViewPagerLJIIZILJ = LJIIZILJ();
                if (verticalViewPagerLJIIZILJ != null) {
                    verticalViewPagerLJIIZILJ.setDisableScroll(true);
                }
                Aweme aweme2 = this.x;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                EventBusWrapper.post(new TeenEyeRemindEvent(true, aid));
                return;
            }
            C1311970k8W.g = aweme;
            c1311970k8W.LJIIIIZZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1306000jyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bind(com.ss.android.ugc.aweme.feed.model.Aweme r12, int r13) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }

    public static void LJIIIZ(int i, int i2, View view) {
        int iIntValue;
        Integer num;
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = UiExtKt.LJIIJJI(view);
        if (marginLayoutParamsLJIIJJI == null) {
            return;
        }
        if (view.getTag() == null) {
            view.setTag(Integer.valueOf(marginLayoutParamsLJIIJJI.bottomMargin));
        }
        Object tag = view.getTag();
        if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (i == 0) {
            int i3 = iIntValue + i2;
            if (marginLayoutParamsLJIIJJI.bottomMargin != i3) {
                marginLayoutParamsLJIIJJI.bottomMargin = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParamsLJIIJJI);
                return;
            }
            return;
        }
        if (marginLayoutParamsLJIIJJI.bottomMargin < i2) {
            return;
        }
        marginLayoutParamsLJIIJJI.bottomMargin = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParamsLJIIJJI);
    }

    public final void LJJI(final long j, final String str, final boolean z) {
        final Aweme aweme = this.x;
        if (aweme == null) {
            return;
        }
        if (!this.A.LJII()) {
            TeenVideoPlayerManager teenVideoPlayerManager = this.A;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder$tryPlay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    TeenBaseFeedViewHolder.LJJIFFI(this.this$0, aweme, z, j, str);
                    return Unit.INSTANCE;
                }
            };
            teenVideoPlayerManager.getClass();
            teenVideoPlayerManager.f12934m = function0;
            return;
        }
        LJJIFFI(this, aweme, z, j, str);
    }

    public static final void LJJIFFI(TeenBaseFeedViewHolder teenBaseFeedViewHolder, Aweme aweme, boolean z, long j, String str) {
        InterfaceC1306040jyx interfaceC1306040jyx;
        teenBaseFeedViewHolder.A.LIZLLL(teenBaseFeedViewHolder.H);
        teenBaseFeedViewHolder.A.LJIIL(aweme, z, j, true, str);
        ActivityResultCaller activityResultCaller = teenBaseFeedViewHolder.b;
        if ((activityResultCaller instanceof InterfaceC1306040jyx) && (interfaceC1306040jyx = (InterfaceC1306040jyx) activityResultCaller) != null) {
            interfaceC1306040jyx.onStartPlay();
        }
        teenBaseFeedViewHolder.j.setKeepScreenOn(true);
        teenBaseFeedViewHolder.D = true;
    }

    /* JADX WARN: Type inference failed for: r0v64, types: [X.0k49] */
    public TeenBaseFeedViewHolder(View itemView, Fragment fragment, MobParams mobParams, C1308400k2l feedAdaptationHelper, int i) {
        InterfaceC1308480k2t teenPlayerImpl;
        LiveData<Pair<Integer, Boolean>> cleanModeEvent;
        FragmentActivity activity;
        AbstractC1306010jyu abstractC1306010jyu;
        TeenBaseFeedPanel teenBaseFeedPanelHV;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        this.a = itemView;
        this.b = fragment;
        this.c = mobParams;
        this.d = feedAdaptationHelper;
        this.e = i;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 706));
        this.g = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 709));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 708));
        Lazy lazyLJJI = UiExtKt.LJJI(new ALambdaS835S0100000_4(this, 665));
        this.i = lazyLJJI;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        LongPressLayout longPressLayout = (LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.l = longPressLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z79);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f12911m = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.q = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.r = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.s = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie__res_0x7f0a3a5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f12912t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iey);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ie7);
        C1305840jyd c1305840jydLJIILIIL = LJIILIIL();
        if (c1305840jydLJIILIIL == null || (teenPlayerImpl = c1305840jydLJIILIIL.a) == null) {
            InterfaceC1308480k2t.G1.getClass();
            teenPlayerImpl = new TeenPlayerImpl();
        }
        boolean zLIZ = true;
        if (((Number) TeenPlayerEnableSurfaceViewExp.LIZ.getValue()).intValue() == 2) {
            if ((fragment instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null && teenBaseFeedPanelHV.b == 3) {
                zLIZ = false;
            }
        } else {
            zLIZ = TeenPlayerEnableSurfaceViewExp.LIZ();
        }
        this.A = new TeenVideoPlayerManager(frameLayout, teenPlayerImpl, zLIZ, LJIILIIL());
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 707));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(551));
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "TeenBaseFeedViewHolder_<init>_weakHandler");
        WeakHandler weakHandler2 = weakHandler;
        this.G = weakHandler2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1214604iL.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1214604iL viewOnClickListenerC1214604iL, View view) {
                String simpleName;
                viewOnClickListenerC1214604iL.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1214604iL.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.co.TeenBaseFeedViewHolder$initView$1", "com_ss_android_ugc_aweme_teen_commonfeed_core_TeenBaseFeedViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.z = C1318760kJT.Yk1(C1669240tQl.LIZ(fragment, this), fragment);
        longPressLayout.setTapListener(new ATListenerS0S0433002_20(itemView.getContext(), weakHandler2, new InterfaceC835210Wiq() { // from class: X.0k3A
            @Override // X.InterfaceC835210Wiq
            public final void LIZ() {
            }

            @Override // X.InterfaceC835210Wiq
            public final void LIZIZ(MotionEvent motionEvent, View view) {
                this.LIZ.LJIJ(motionEvent);
            }
        }, 0));
        longPressLayout.setClickable(false);
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 705), AFLambdaS326S0000000_28.get$arr$(550));
        if (C1295300jhd.LIZ() && (activity = fragment.getActivity()) != null) {
            ScrollSwitchViewModel.Companion.get(activity).getScreenOrientation().observe(fragment, new C2282308qA(new ALambdaS501S0200000_28(this, activity, 81)));
        }
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) lazyLJJI.getValue();
        if (teenFeedStatusVM != null && (cleanModeEvent = teenFeedStatusVM.getCleanModeEvent()) != null) {
            cleanModeEvent.observe(fragment, new C2282308qA(new ALambdaS912S0100000_28(this, 409)));
        }
        this.H = new IPlayListener() { // from class: X.0k49
            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                IPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                IPlayListener.CC.$default$onPlayCompleted(this, str, i2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                IPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                IPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                IPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                IPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                IPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                IPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                IPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                IPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final void onPreRenderReady(String str) {
                TeenBaseFeedViewHolder teenBaseFeedViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPreRenderReady sourceId:");
                sb.append(str);
                StringBuilderCache.release(sb);
                teenBaseFeedViewHolder.getClass();
                this.a.LJIIIIZZ(false);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPausePlay(String str) {
                CountDownTimer countDownTimer;
                TeenBaseFeedViewHolder teenBaseFeedViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPausePlay sourceId:");
                sb.append(str);
                StringBuilderCache.release(sb);
                teenBaseFeedViewHolder.getClass();
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_video_pause");
                }
                CountDownTimer countDownTimer2 = C1311970k8W.b;
                if ((countDownTimer2 != null && countDownTimer2.isPaused()) || (countDownTimer = C1311970k8W.b) == null) {
                    return;
                }
                countDownTimer.pause();
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompleted(String str) {
                TeenBaseFeedViewHolder teenBaseFeedViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayCompleted sourceId:");
                sb.append(str);
                StringBuilderCache.release(sb);
                teenBaseFeedViewHolder.getClass();
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(str, "on_play_completed");
                }
                TeenBaseFeedViewHolder teenBaseFeedViewHolder2 = this.a;
                teenBaseFeedViewHolder2.getClass();
                if (!(teenBaseFeedViewHolder2 instanceof TeenAlbumFeedViewHolder)) {
                    this.a.LJJ(0L, true);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayPrepare(String str) {
                TeenBaseFeedViewHolder teenBaseFeedViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayPrepare sourceId:");
                sb.append(str);
                StringBuilderCache.release(sb);
                teenBaseFeedViewHolder.getClass();
                this.a.LJIIIIZZ(true);
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_play_prepare");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlaying(String str) {
                TeenBaseFeedViewHolder teenBaseFeedViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlaying sourceId:");
                sb.append(str);
                StringBuilderCache.release(sb);
                teenBaseFeedViewHolder.getClass();
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_playing");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onResumePlay(String str) {
                TeenBaseFeedViewHolder teenBaseFeedViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResumePlay sourceId:");
                sb.append(str);
                StringBuilderCache.release(sb);
                teenBaseFeedViewHolder.getClass();
                final TeenBaseFeedViewHolder teenBaseFeedViewHolder2 = this.a;
                TimonTransmit.android_view_View_postDelayed(teenBaseFeedViewHolder2.k, new Runnable() { // from class: X.0k4B
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        teenBaseFeedViewHolder2.LJIIIIZZ(false);
                    }
                }, 5L);
                TeenBaseFeedViewHolder teenBaseFeedViewHolder3 = this.a;
                teenBaseFeedViewHolder3.o = null;
                teenBaseFeedViewHolder3.LJJIII();
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_video_resume");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBuffering(String str, boolean z) {
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.valueOf(z), "on_buffering");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.valueOf(z), "on_buffering");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(mediaError, "on_play_failed");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekEnd(String str, boolean z) {
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.valueOf(z), "on_seek_end");
                }
                this.a.LJJ(0L, true);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                C1305840jyd c1305840jydLJIILIIL2;
                MutableLiveData<Integer> mutableLiveData;
                TeenBaseFeedViewHolder teenBaseFeedViewHolder = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRenderFirstFrame sourceId:");
                sb.append(str);
                StringBuilderCache.release(sb);
                teenBaseFeedViewHolder.getClass();
                final TeenBaseFeedViewHolder teenBaseFeedViewHolder2 = this.a;
                TimonTransmit.android_view_View_post(teenBaseFeedViewHolder2.k, new Runnable() { // from class: X.0k4A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        teenBaseFeedViewHolder2.LJIIIIZZ(false);
                    }
                });
                this.a.LJJIII();
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(null, "on_first_frame_render");
                }
                if (this.a.LJIILJJIL() == 0 && (c1305840jydLJIILIIL2 = this.a.LJIILIIL()) != null && (mutableLiveData = c1305840jydLJIILIIL2.f) != null) {
                    mutableLiveData.setValue(Integer.valueOf(this.a.y + 1));
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBufferedPercent(String str, long j, int i2) {
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Long.valueOf(j), "on_buffer_progress");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekStart(String str, int i2, float f) {
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Float.valueOf(f), "on_seek_start");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                ISimPlayer.IPlayState playState;
                String aid;
                AbstractC1308970k3g abstractC1308970k3g;
                C1318760kJT c1318760kJT = this.a.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Long.valueOf(j), "on_play_progress_change");
                }
                if (this.a.LJIJJ()) {
                    Aweme aweme = this.a.x;
                    String aid2 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (SubscribeGuideHelper.LIZJ && aid != null) {
                        String str2 = SubscribeGuideHelper.LIZIZ;
                        if (str2 == null) {
                            SubscribeGuideHelper.LIZIZ = aid;
                        } else if (!Intrinsics.areEqual(str2, aid) && j2 - j < 5000) {
                            EventBusWrapper.post(new SubscribeGuideEvent(aid));
                            SubscribeGuideHelper.LIZJ = false;
                            Keva.getRepo("teen_subscribe_guide_repo").storeBoolean("teen_subscribe_guide_key", false);
                        }
                    }
                    Lazy lazy = ProgressRelatedGuideHelper.LIZ;
                    Aweme aweme2 = this.a.x;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    }
                    Lazy lazy2 = ProgressRelatedGuideHelper.LIZ;
                    if ((!((HashMap) lazy2.getValue()).isEmpty()) && aid2 != null) {
                        HashSet<String> hashSet = ProgressRelatedGuideHelper.LIZIZ;
                        hashSet.add(aid2);
                        if (((HashMap) lazy2.getValue()).containsKey(Integer.valueOf(hashSet.size())) && (abstractC1308970k3g = (AbstractC1308970k3g) ((HashMap) lazy2.getValue()).get(Integer.valueOf(hashSet.size()))) != null && abstractC1308970k3g.LIZIZ(j, j2, aid2)) {
                            ((HashMap) lazy2.getValue()).remove(Integer.valueOf(hashSet.size()));
                        }
                    }
                    if (TeenEnableAutoPlayExperiment.LIZJ) {
                        boolean z = C1308890k3Y.LIZ;
                        if (j2 - j < 5000 && !Intrinsics.areEqual(C1308860k3V.LIZ.getValue(), Boolean.FALSE) && !C1308890k3Y.LIZ && j2 >= 5000 && C1295300jhd.LIZ()) {
                            EventBusWrapper.post(new C1308710k3G(true));
                        }
                    }
                }
                ISimPlayer iSimPlayerLLIIJLIL = this.a.A.a.LLIIJLIL();
                if (iSimPlayerLLIIJLIL != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isPlaying()) {
                    this.a.LJJ(j2 - j, false);
                }
            }
        };
    }
}
