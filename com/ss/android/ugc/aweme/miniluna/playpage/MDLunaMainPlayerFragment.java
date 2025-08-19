package com.ss.android.ugc.aweme.miniluna.playpage;

import X.AbstractC2192671Akw;
import X.AbstractC2194381Anh;
import X.C0GZH;
import X.C1363370lTQ;
import X.C2189261AfR;
import X.C2189291AfU;
import X.C2189431Afi;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2191661AjJ;
import X.C2192291AkK;
import X.C2192341AkP;
import X.C2192381AkT;
import X.C2192411AkW;
import X.C2192911AlK;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C510070Jsg;
import X.InterfaceC2191431Aiw;
import X.InterfaceC2192251AkG;
import X.InterfaceC2193831Amo;
import X.InterfaceC2199061AvF;
import X.InterpolatorC836940Wld;
import Y.AConsumerS133S0100000_46;
import Y.ADListenerS725S0100000_46;
import Y.AOSubscribeS762S0100000_9;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.LunaShareCollectDialogManager;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerFragment;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MDLunaMainPlayerFragment extends MDLunaBasePlayerFragment implements InterfaceC2192251AkG {
    public final TabInfo L;
    public final Lazy M;
    public Disposable N;

    /* renamed from: O, reason: collision with root package name */
    public final ADListenerS725S0100000_46 f11275O;
    public boolean P;
    public final C2192341AkP Q;
    public final long R;
    public final ValueAnimator S;
    public final ValueAnimator T;
    public final AUListenerS228S0100000_46 U;
    public final AUListenerS228S0100000_46 V;
    public C2192911AlK W;

    /* renamed from: X, reason: collision with root package name */
    public Boolean f11276X;

    /* renamed from: Y, reason: collision with root package name */
    public InterfaceC2191431Aiw f11277Y;
    public AlphaAnimation Z;

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniluna/playpage/MDLunaMainPlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDLunaMainPlayerFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final TabInfo KV() {
        return this.L;
    }

    @Override // X.InterfaceC2193541AmL
    public final AbstractC2194381Anh LJLLLL() {
        return this.W;
    }

    @Override // X.InterfaceC2192251AkG
    public final void NK() {
        dp();
    }

    public MDLunaMainPlayerFragment() {
        this(null);
    }

    @Override // X.InterfaceC2192251AkG
    public final void dp() {
        this.f11276X = Boolean.TRUE;
        VV();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final void RV() {
        C2192911AlK c2192911AlK = this.W;
        if (c2192911AlK != null) {
            C2189261AfR.LIZIZ.LIZJ(c2192911AlK);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, X.InterfaceC2197911AtO
    public final void onClean() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final boolean OV() {
        PageParam pageParam;
        PageContext pageContext = this.e;
        if (pageContext == null || (pageParam = pageContext.d) == null || !pageParam.getPlayWhenEnter()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.f11277Y = null;
        AlphaAnimation alphaAnimation = this.Z;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
        }
        this.Z = null;
        AccountProxyService.userService().removeUserChangeListener(this.Q);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        EventBusWrapper.unregister(this);
        LunaShareCollectDialogManager.j = null;
        C2192911AlK c2192911AlK = this.W;
        if (c2192911AlK != null) {
            c2192911AlK.LJIJ(this);
        }
        super.onDetach();
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        RequestParam requestParam;
        boolean z;
        MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel = (MDLunaMainPlayerViewModel) ViewModelProviders.of(this).get(MDLunaMainPlayerViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            requestParam = (RequestParam) arguments.getParcelable("EXTRA_KEY_REQUEST_PARAM");
        } else {
            requestParam = null;
        }
        mDLunaMainPlayerViewModel.I = requestParam;
        if (requestParam != null) {
            z = true;
        } else {
            z = false;
        }
        mDLunaMainPlayerViewModel.G = z;
        return mDLunaMainPlayerViewModel;
    }

    public final void UV() {
        if (!C2192411AkW.LIZ()) {
            this.S.addUpdateListener(this.U);
            this.S.setDuration(580L);
            this.S.setInterpolator(new InterpolatorC836940Wld(21));
            TimonTransmit.android_animation_Animator_addListener(this.S, new AnimatorListenerAdapter() { // from class: X.07ns
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
            ((Handler) this.w.getValue()).postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerFragment$handlerSwitchSongGuide$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this.a, 847);
                    if (!C2192411AkW.LIZ()) {
                        Lazy lazy = MusicKVUtils.LIZ;
                        MusicKVUtils.LJI(Boolean.TRUE, "switch_song");
                        aLambdaS877S0100000_46.invoke();
                    }
                }
            }, this.R);
            this.T.addUpdateListener(this.V);
            this.T.setDuration(580L);
            this.T.setInterpolator(new InterpolatorC836940Wld(21));
            TimonTransmit.android_animation_Animator_addListener(this.T, new AnimatorListenerAdapter() { // from class: X.1AkQ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    MDLunaDataSource mDLunaDataSource;
                    IPlayable lunaOriginData;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C2192911AlK c2192911AlK = this.a.W;
                    C2194581Ao1 current = null;
                    if (c2192911AlK != null) {
                        current = c2192911AlK.getCurrent();
                    }
                    if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && C2193501AmH.LIZJ(lunaOriginData)) {
                        this.a.IV(false);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    MDLunaDataSource mDLunaDataSource;
                    IPlayable lunaOriginData;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C2192911AlK c2192911AlK = this.a.W;
                    C2194581Ao1 current = null;
                    if (c2192911AlK != null) {
                        current = c2192911AlK.getCurrent();
                    }
                    if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && C2193501AmH.LIZJ(lunaOriginData)) {
                        this.a.IV(false);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel;
        super.observeLiveData();
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if ((abstractC2192671AkwNV instanceof MDLunaMainPlayerViewModel) && (mDLunaMainPlayerViewModel = (MDLunaMainPlayerViewModel) abstractC2192671AkwNV) != null) {
            mDLunaMainPlayerViewModel.f.observe(this, new C0GZH(new ALambdaS930S0100000_46(this, 535)));
            mDLunaMainPlayerViewModel.F.observe(this, new C0GZH(new ALambdaS930S0100000_46(this, 536)));
            C510070Jsg.LIZ(this, mDLunaMainPlayerViewModel.f4587t, new ALambdaS930S0100000_46(this, 537));
            mDLunaMainPlayerViewModel.v.observe(this, new C0GZH(new ALambdaS518S0200000_46(this, mDLunaMainPlayerViewModel, 117)));
            AccountProxyService.userService().addUserChangeListener(this.Q);
        }
    }

    public final void VV() {
        boolean zBooleanValue;
        boolean z;
        DiversionEntranceParam diversionEntranceParam;
        PageContext pageContext = this.e;
        boolean z2 = true;
        if (pageContext != null && (diversionEntranceParam = pageContext.e) != null && diversionEntranceParam.LIZ()) {
            return;
        }
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if ((abstractC2192671AkwNV instanceof MDLunaMainPlayerViewModel) && abstractC2192671AkwNV != null) {
            boolean zAreEqual = Intrinsics.areEqual(abstractC2192671AkwNV.f.getValue(), Boolean.FALSE);
            Boolean bool = this.f11276X;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C2192911AlK c2192911AlK = this.W;
            if (c2192911AlK != null && c2192911AlK.getCurrent() != null) {
                z = true;
            } else {
                z = false;
            }
            if (!getUserVisibleHint() || !isAdded()) {
                z2 = false;
            }
            if (zAreEqual && zBooleanValue && z2 && z) {
                Disposable disposable = this.N;
                if (disposable != null) {
                    disposable.dispose();
                }
                Observable observableCreate = Observable.create(new AOSubscribeS762S0100000_9(this, 9));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                Disposable disposableSubscribe = RxExtKt.io2main(observableCreate).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 533), 88), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 534), 88));
                this.N = disposableSubscribe;
                if (disposableSubscribe != null) {
                    C2189431Afi.LIZ(disposableSubscribe, abstractC2192671AkwNV);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        DiversionEntranceParam diversionEntranceParam;
        AbstractC2192671Akw abstractC2192671Akw;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC2192671Akw abstractC2192671Akw2;
        MutableLiveData<Boolean> mutableLiveData2;
        AbstractC2192671Akw abstractC2192671Akw3;
        MutableLiveData<Boolean> mutableLiveData3;
        AbstractC2192671Akw abstractC2192671Akw4;
        MutableLiveData<Boolean> mutableLiveData4;
        super.onResume();
        if (getUserVisibleHint()) {
            TabInfo tabInfo = this.L;
            PageContext pageContext = this.e;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
            } else {
                diversionEntranceParam = null;
            }
            MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(pageContext);
            C2192291AkK c2192291AkK = MiniLunaPage.Companion;
            PageContext pageContext2 = this.e;
            c2192291AkK.getClass();
            MiniLunaPage miniLunaPageLIZ = C2192291AkK.LIZ(pageContext2);
            C2192381AkT c2192381AkT = MiniLunaSceneName.Companion;
            PageContext pageContext3 = this.e;
            c2192381AkT.getClass();
            MusicLoggerUtil.LJJJI(tabInfo, diversionEntranceParam, miniLunaEnterDataLIZJ, miniLunaPageLIZ, C2192381AkT.LIZIZ(pageContext3), null);
            C1363370lTQ c1363370lTQ = this.f;
            if ((c1363370lTQ instanceof MDLunaMainPlayerViewModel) && (abstractC2192671Akw = (AbstractC2192671Akw) c1363370lTQ) != null && (mutableLiveData = abstractC2192671Akw.u) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                C1363370lTQ c1363370lTQ2 = this.f;
                if (!(c1363370lTQ2 instanceof MDLunaMainPlayerViewModel) || (abstractC2192671Akw4 = (AbstractC2192671Akw) c1363370lTQ2) == null || (mutableLiveData4 = abstractC2192671Akw4.f4587t) == null || !Intrinsics.areEqual(mutableLiveData4.getValue(), Boolean.TRUE)) {
                    C1363370lTQ c1363370lTQ3 = this.f;
                    if ((c1363370lTQ3 instanceof MDLunaMainPlayerViewModel) && (abstractC2192671Akw2 = (AbstractC2192671Akw) c1363370lTQ3) != null && (mutableLiveData2 = abstractC2192671Akw2.f4587t) != null) {
                        mutableLiveData2.postValue(Boolean.TRUE);
                    }
                }
                C1363370lTQ c1363370lTQ4 = this.f;
                if ((c1363370lTQ4 instanceof MDLunaMainPlayerViewModel) && (abstractC2192671Akw3 = (AbstractC2192671Akw) c1363370lTQ4) != null && (mutableLiveData3 = abstractC2192671Akw3.u) != null) {
                    mutableLiveData3.postValue(Boolean.FALSE);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, X.InterfaceC2193541AmL
    public final Object uO(CollectStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == CollectStatus.COLLECTED) {
            GV(CompleteMethod.ACTION_COMPLETE);
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        C2192911AlK c2192911AlK = this.W;
        if (c2192911AlK != null) {
            c2192911AlK.LJIJ(new InterfaceC2199061AvF() { // from class: X.1AkN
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
                    int i = C1216530hea.LIZ[currentState.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            MDLunaMainPlayerFragment mDLunaMainPlayerFragment = this.a;
                            CompleteMethod completeMethod = CompleteMethod.CLICK_PAGE;
                            mDLunaMainPlayerFragment.GV(completeMethod);
                            MDLunaMainPlayerFragment mDLunaMainPlayerFragment2 = this.a;
                            ViewTooltip viewTooltip = mDLunaMainPlayerFragment2.z;
                            if (viewTooltip != null && viewTooltip.LIZJ.getMIsShowing()) {
                                C2192441AkZ.LIZIZ(mDLunaMainPlayerFragment2.L, DspTutorialType.SLIDE_TO_MY_COLLECTION, completeMethod);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    MDLunaMainPlayerFragment mDLunaMainPlayerFragment3 = this.a;
                    if (mDLunaMainPlayerFragment3.y) {
                        return;
                    }
                    mDLunaMainPlayerFragment3.SV();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment
    public final void IV(boolean z) {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        if (!C2191661AjJ.LIZ().LJIIIIZZ() && LunaCommercializationAB.LIZ()) {
            if (!this.P) {
                this.P = C2192411AkW.LIZ();
            }
            if (this.P) {
                super.IV(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        InterfaceC2191431Aiw interfaceC2191431Aiw;
        C2191221Aib c2191221AibLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        EventBusWrapper.register(this);
        C2192911AlK c2192911AlK = null;
        if (context instanceof InterfaceC2191431Aiw) {
            interfaceC2191431Aiw = (InterfaceC2191431Aiw) context;
        } else {
            interfaceC2191431Aiw = null;
        }
        this.f11277Y = interfaceC2191431Aiw;
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            c2192911AlK = c2191221AibLIZLLL.LIZ;
        }
        this.W = c2192911AlK;
        LunaShareCollectDialogManager.j = this.f11275O;
        if (c2192911AlK != null) {
            c2192911AlK.LJIJ(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1AkP] */
    public MDLunaMainPlayerFragment(InterfaceC2193831Amo interfaceC2193831Amo) {
        MiniLunaSceneName.Companion.getClass();
        MiniLunaSceneName miniLunaSceneName = MiniLunaSceneName.TRACK_RECOMMEND;
        MiniLunaPage.Companion.getClass();
        super(interfaceC2193831Amo, new Page(miniLunaSceneName, MiniLunaPage.TRACK_RECOMMEND, null));
        this.L = TabInfo.DSP_GUESS_LIKE;
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(437));
        this.f11275O = new ADListenerS725S0100000_46(this, 4);
        this.Q = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1AkP
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MDLunaMainPlayerFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel;
                boolean z;
                AbstractC2192671Akw abstractC2192671AkwNV = this.a.NV();
                if ((abstractC2192671AkwNV instanceof MDLunaMainPlayerViewModel) && (mDLunaMainPlayerViewModel = (MDLunaMainPlayerViewModel) abstractC2192671AkwNV) != null) {
                    AbstractC2194381Anh abstractC2194381AnhAl1 = mDLunaMainPlayerViewModel.al1();
                    if (abstractC2194381AnhAl1 != null) {
                        abstractC2194381AnhAl1.stop(null);
                    }
                    if (mDLunaMainPlayerViewModel.I != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mDLunaMainPlayerViewModel.G = z;
                    mDLunaMainPlayerViewModel.H = true;
                    mDLunaMainPlayerViewModel.el1(true);
                }
            }
        };
        this.R = 1500L;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.S = valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt2, "ofInt(...)");
        this.T = valueAnimatorOfInt2;
        this.U = new AUListenerS228S0100000_46(this, 22);
        this.V = new AUListenerS228S0100000_46(this, 21);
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
        C2192911AlK c2192911AlK = this.W;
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

    @Override // com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        DiversionEntranceParam diversionEntranceParam;
        MutableLiveData<Boolean> mutableLiveData;
        super.setUserVisibleHint(z);
        AbstractC2192671Akw abstractC2192671AkwNV = NV();
        if (abstractC2192671AkwNV != null && (mutableLiveData = abstractC2192671AkwNV.p) != null) {
            mutableLiveData.postValue(Boolean.valueOf(z));
        }
        boolean z2 = NV() instanceof MDLunaMainPlayerViewModel;
        if (z && isAdded()) {
            TabInfo tabInfo = this.L;
            PageContext pageContext = this.e;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
            } else {
                diversionEntranceParam = null;
            }
            MiniLunaEnterData miniLunaEnterDataLIZJ = C2189291AfU.LIZJ(pageContext);
            C2192291AkK c2192291AkK = MiniLunaPage.Companion;
            PageContext pageContext2 = this.e;
            c2192291AkK.getClass();
            MiniLunaPage miniLunaPageLIZ = C2192291AkK.LIZ(pageContext2);
            C2192381AkT c2192381AkT = MiniLunaSceneName.Companion;
            PageContext pageContext3 = this.e;
            c2192381AkT.getClass();
            MusicLoggerUtil.LJJJI(tabInfo, diversionEntranceParam, miniLunaEnterDataLIZJ, miniLunaPageLIZ, C2192381AkT.LIZIZ(pageContext3), null);
            VV();
        }
    }
}
