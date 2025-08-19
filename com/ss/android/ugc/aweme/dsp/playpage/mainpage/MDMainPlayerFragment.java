package com.ss.android.ugc.aweme.dsp.playpage.mainpage;

import X.AbstractC2194381Anh;
import X.C1363370lTQ;
import X.C2189241AfP;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2192411AkW;
import X.C2192911AlK;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C509020Jqz;
import X.InterfaceC2191421Aiv;
import X.InterfaceC2192251AkG;
import X.InterfaceC2199061AvF;
import X.InterpolatorC836940Wld;
import Y.AObjectS182S0100000_46;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.mainpage.MDMainPlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MDMainPlayerFragment extends MDBasePlayerFragment implements InterfaceC2192251AkG {
    public static final /* synthetic */ int R = 0;
    public final TabInfo H = TabInfo.DSP_GUESS_LIKE;
    public final long I = 1500;

    /* renamed from: J, reason: collision with root package name */
    public final ValueAnimator f9631J;
    public final ValueAnimator K;
    public final AUListenerS228S0100000_46 L;
    public final AUListenerS228S0100000_46 M;
    public C2192911AlK N;

    /* renamed from: O, reason: collision with root package name */
    public Boolean f9632O;
    public InterfaceC2191421Aiv P;
    public AlphaAnimation Q;

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final boolean PV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playpage/mainpage/MDMainPlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDMainPlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment
    public final TabInfo KV() {
        return this.H;
    }

    @Override // X.InterfaceC2193541AmL
    public final AbstractC2194381Anh LJLLLL() {
        return this.N;
    }

    @Override // X.InterfaceC2192251AkG
    public final void NK() {
        dp();
    }

    @Override // X.InterfaceC2192251AkG
    public final void dp() {
        this.f9632O = Boolean.TRUE;
        SV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        EventBusWrapper.unregister(this);
        super.onDetach();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, X.InterfaceC2197911AtO
    public final void onClean() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.P = null;
        AlphaAnimation alphaAnimation = this.Q;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
        }
        this.Q = null;
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, X.InterfaceC2193541AmL
    public final C2189241AfP getPlayListType() {
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        C2192911AlK c2192911AlK = this.N;
        if (c2192911AlK == null || (dspPlaylistLJIILIIL = c2192911AlK.LJIILIIL()) == null || (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) == null) {
            return C2189241AfP.LIZJ;
        }
        return c2189241AfPLJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        MainPlayerViewModel mainPlayerViewModel;
        super.observeLiveData();
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        if ((mDPlayerBaseViewModelNV instanceof MainPlayerViewModel) && (mainPlayerViewModel = (MainPlayerViewModel) mDPlayerBaseViewModelNV) != null) {
            mainPlayerViewModel.f.observe(this, new AObjectS182S0100000_46(this, 102));
            mainPlayerViewModel.v.observe(this, new C509020Jqz(new ALambdaS930S0100000_46(this, 363)));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        Object obj;
        MainPlayerViewModel mainPlayerViewModel = (MainPlayerViewModel) ViewModelProviders.of(this).get(MainPlayerViewModel.class);
        Bundle arguments = getArguments();
        if (arguments == null || (obj = arguments.get("KEY_FEED_AUTO_PLAY")) == null) {
            obj = Boolean.TRUE;
        }
        mainPlayerViewModel.u = ((Boolean) obj).booleanValue();
        return mainPlayerViewModel;
    }

    public MDMainPlayerFragment() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.f9631J = valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt2, "ofInt(...)");
        this.K = valueAnimatorOfInt2;
        this.L = new AUListenerS228S0100000_46(this, 12);
        this.M = new AUListenerS228S0100000_46(this, 11);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r12 = this;
            super.onResume()
            boolean r0 = r12.getUserVisibleHint()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.dsp.TabInfo r2 = r12.H
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r12.e
            r10 = 0
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r3 = r0.e
            com.ss.android.ugc.aweme.external.MobParam r0 = r0.c
            if (r0 == 0) goto L40
            java.lang.String r4 = r0.getPreviousPage()
        L1a:
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r12.e
            if (r1 == 0) goto L3d
            X.1AkK r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage r9 = X.C2192291AkK.LIZ(r1)
        L27:
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r12.e
            if (r1 == 0) goto L34
            X.1AkT r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName r10 = X.C2192381AkT.LIZIZ(r1)
        L34:
            r5 = 0
            r6 = r5
            r7 = r5
            r8 = r5
            r11 = r5
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJIFFI(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L3c:
            return
        L3d:
            r9 = r10
            goto L27
        L3f:
            r3 = r10
        L40:
            r4 = r10
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.mainpage.MDMainPlayerFragment.onResume():void");
    }

    public final void SV() {
        boolean zBooleanValue;
        MDPlayerBaseViewModel mDPlayerBaseViewModelNV = NV();
        if ((mDPlayerBaseViewModelNV instanceof MainPlayerViewModel) && mDPlayerBaseViewModelNV != null) {
            boolean zAreEqual = Intrinsics.areEqual(mDPlayerBaseViewModelNV.f.getValue(), Boolean.FALSE);
            Boolean bool = this.f9632O;
            boolean z = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (getUserVisibleHint() && isAdded()) {
                z = true;
            }
            if (zAreEqual && zBooleanValue && z && !C2192411AkW.LIZ()) {
                this.f9631J.addUpdateListener(this.L);
                this.f9631J.setDuration(580L);
                this.f9631J.setInterpolator(new InterpolatorC836940Wld(21));
                TimonTransmit.android_animation_Animator_addListener(this.f9631J, new AnimatorListenerAdapter() { // from class: X.1AkR
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C2192441AkZ.LIZIZ(this.a.H, DspTutorialType.SHIFT, CompleteMethod.ACTION_COMPLETE);
                    }
                });
                this.f9629t.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.dsp.playpage.mainpage.MDMainPlayerFragment$handlerSwitchSongGuide$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this.a, 388);
                        if (!C2192411AkW.LIZ()) {
                            Lazy lazy = MusicKVUtils.LIZ;
                            MusicKVUtils.LJI(Boolean.TRUE, "switch_song");
                            aLambdaS877S0100000_46.invoke();
                        }
                    }
                }, this.I);
                this.K.addUpdateListener(this.M);
                this.K.setDuration(580L);
                this.K.setInterpolator(new InterpolatorC836940Wld(21));
                TimonTransmit.android_animation_Animator_addListener(this.K, new AnimatorListenerAdapter() { // from class: X.1AkS
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C2192441AkZ.LIZIZ(this.a.H, DspTutorialType.SHIFT, CompleteMethod.ACTION_COMPLETE);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C2192441AkZ.LIZIZ(this.a.H, DspTutorialType.SHIFT, CompleteMethod.AUTO_COMPLETE);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, X.InterfaceC2193541AmL
    public final Object uO(CollectStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == CollectStatus.COLLECTED) {
            GV(CompleteMethod.ACTION_COMPLETE);
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        C2192911AlK c2192911AlK = this.N;
        if (c2192911AlK != null) {
            c2192911AlK.LJIJ(new InterfaceC2199061AvF() { // from class: X.1AkO
                @Override // X.InterfaceC2199061AvF
                public final void onBufferingUpdate(float f) {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onCompletion() {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlaybackTimeChanged(long j) {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlaybackTimeChangedFast(long j) {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPrepare() {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPrepared() {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onRenderStart() {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onVideoSizeChanged(int i, int i2) {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onError(C2195581Apd errorCode) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                }

                @Override // X.InterfaceC2199061AvF
                public final void onLoadStateChanged(LoadingState loadingState) {
                    Intrinsics.checkNotNullParameter(loadingState, "loadingState");
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlayableChanged(C2194581Ao1 playable) {
                    Intrinsics.checkNotNullParameter(playable, "playable");
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlayerInfoSet(IPlayable playable) {
                    Intrinsics.checkNotNullParameter(playable, "playable");
                }

                @Override // X.InterfaceC2199061AvF
                public final void onSeekStateChanged(SeekState seekState) {
                    Intrinsics.checkNotNullParameter(seekState, "seekState");
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlaybackStateChanged(PlaybackState currentState) {
                    Intrinsics.checkNotNullParameter(currentState, "currentState");
                    int i = C1216510heY.LIZ[currentState.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            MDMainPlayerFragment mDMainPlayerFragment = this.a;
                            CompleteMethod completeMethod = CompleteMethod.CLICK_PAGE;
                            mDMainPlayerFragment.GV(completeMethod);
                            MDMainPlayerFragment mDMainPlayerFragment2 = this.a;
                            ViewTooltip viewTooltip = mDMainPlayerFragment2.w;
                            if (viewTooltip != null && viewTooltip.LIZJ.getMIsShowing()) {
                                C2192441AkZ.LIZIZ(mDMainPlayerFragment2.H, DspTutorialType.SLIDE_TO_MY_COLLECTION, completeMethod);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    MDMainPlayerFragment mDMainPlayerFragment3 = this.a;
                    if (mDMainPlayerFragment3.v) {
                        return;
                    }
                    mDMainPlayerFragment3.RV();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        InterfaceC2191421Aiv interfaceC2191421Aiv;
        C2191221Aib c2191221AibLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        EventBusWrapper.register(this);
        C2192911AlK c2192911AlK = null;
        if (context instanceof InterfaceC2191421Aiv) {
            interfaceC2191421Aiv = (InterfaceC2191421Aiv) context;
        } else {
            interfaceC2191421Aiv = null;
        }
        this.P = interfaceC2191421Aiv;
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            c2192911AlK = c2191221AibLIZLLL.LIZ;
        }
        this.N = c2192911AlK;
    }

    @Subscribe
    public final void onCollectReceive(CollectStatusChanged event) {
        DspPlaylist dspPlaylistLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        C2194581Ao1 c2194581Ao1;
        CollectStatus collectStatus;
        C2194521Anv c2194521Anv;
        C2194521Anv c2194521Anv2;
        Intrinsics.checkNotNullParameter(event, "event");
        C2192911AlK c2192911AlK = this.N;
        C2194581Ao1 c2194581Ao12 = null;
        if (c2192911AlK != null && (dspPlaylistLJIILIIL = c2192911AlK.LJIILIIL()) != null && (listLIZIZ = dspPlaylistLJIILIIL.LIZIZ()) != null) {
            Iterator<C2194581Ao1> it = listLIZIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(event.LJ.getValue(), it.next().getId())) {
                    if (i >= 0) {
                        CollectStatus collectStatusLIZIZ = event.LIZIZ();
                        if (listLIZIZ != null) {
                            c2194581Ao1 = listLIZIZ.get(i);
                        } else {
                            c2194581Ao1 = null;
                        }
                        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv2 = (C2194521Anv) c2194581Ao1) != null) {
                            collectStatus = c2194521Anv2.LJIILJJIL;
                        } else {
                            collectStatus = null;
                        }
                        if (collectStatusLIZIZ != collectStatus) {
                            if (listLIZIZ != null) {
                                c2194581Ao12 = listLIZIZ.get(i);
                            }
                            if ((c2194581Ao12 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao12) != null) {
                                c2194521Anv.LIZIZ(event.LIZIZ());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r13) {
        /*
            r12 = this;
            super.setUserVisibleHint(r13)
            com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel r0 = r12.NV()
            if (r0 == 0) goto L14
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.p
            if (r1 == 0) goto L14
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            r1.postValue(r0)
        L14:
            if (r13 == 0) goto L52
            boolean r0 = r12.isAdded()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.dsp.TabInfo r2 = r12.H
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r12.e
            r10 = 0
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r3 = r0.e
            com.ss.android.ugc.aweme.external.MobParam r0 = r0.c
            if (r0 == 0) goto L56
            java.lang.String r4 = r0.getPreviousPage()
        L2d:
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r12.e
            if (r1 == 0) goto L53
            X.1AkK r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage r9 = X.C2192291AkK.LIZ(r1)
        L3a:
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r12.e
            if (r1 == 0) goto L47
            X.1AkT r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName r10 = X.C2192381AkT.LIZIZ(r1)
        L47:
            r5 = 0
            r6 = r5
            r7 = r5
            r8 = r5
            r11 = r5
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJIFFI(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.SV()
        L52:
            return
        L53:
            r9 = r10
            goto L3a
        L55:
            r3 = r10
        L56:
            r4 = r10
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.mainpage.MDMainPlayerFragment.setUserVisibleHint(boolean):void");
    }
}
