package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.AbstractC1691150u06;
import X.C1681250tk8;
import X.C1684710tpi;
import X.C1690790tzW;
import X.C1691180u09;
import X.C1691750u14;
import X.C1692420u29;
import X.C549080LYp;
import X.C960800b07;
import X.InterfaceC1691190u0A;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes28.dex */
public abstract class BaseBottomActionDelegate implements IBottomActionDelegate, InterfaceC1691190u0A {
    public final IFeedBottomBtnAbility LIZIZ;
    public final MutableSharedFlow<AdsPaymentBottomButtonStatus> LIZJ;
    public Aweme LIZLLL;
    public VideoItemParams LJ;
    public QContext LJFF;
    public final TransmitHandler LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC1691190u0A
    public void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC1691190u0A
    public void LJIIJJI(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILJJIL(FeedPausePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIIZILJ(DuxTextView duxTextView) {
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIJJ(FeedPlayProgressParam param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LIZ() {
        ((C1691180u09) this.LJII.getValue()).LIZJ();
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJI, null);
    }

    public final boolean LJIIIIZZ() {
        String eventType;
        C1692420u29 c1692420u29 = PlayletInnerFpsOptExperiment.LIZ;
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "playlet") && PlayletInnerFpsOptExperiment.LIZIZ().LIZJ()) {
            PlayletServiceProvider playletServiceProvider = PlayletServiceProvider.INSTANCE;
            if (playletServiceProvider.getPlayletHelper().LJJIJLIJ() == 1 || playletServiceProvider.getPlayletHelper().LJJIJLIJ() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final LifecycleOwner LJ() {
        FragmentActivity fragmentActivityActivity;
        QUIManager uiManager;
        Fragment fragment;
        Fragment fragment2;
        Fragment fragment3;
        Fragment fragment4;
        QUIManager uiManager2;
        QUIManager uiManager3;
        QUIManager uiManager4;
        QUIManager uiManager5;
        QUIManager uiManager6;
        QContext qContext = this.LJFF;
        Fragment fragment5 = null;
        if (qContext != null) {
            fragmentActivityActivity = qContext.activity();
        } else {
            fragmentActivityActivity = null;
        }
        QContext qContext2 = this.LJFF;
        if (qContext2 != null && (uiManager = qContext2.getUiManager()) != null && uiManager.getFragment() != null) {
            QContext qContext3 = this.LJFF;
            if (qContext3 != null && (uiManager6 = qContext3.getUiManager()) != null) {
                fragment = uiManager6.getFragment();
            } else {
                fragment = null;
            }
            Intrinsics.checkNotNull(fragment);
            if (fragment.isAdded()) {
                QContext qContext4 = this.LJFF;
                if (qContext4 != null && (uiManager5 = qContext4.getUiManager()) != null) {
                    fragment2 = uiManager5.getFragment();
                } else {
                    fragment2 = null;
                }
                Intrinsics.checkNotNull(fragment2);
                if (!fragment2.isDetached()) {
                    QContext qContext5 = this.LJFF;
                    if (qContext5 != null && (uiManager4 = qContext5.getUiManager()) != null) {
                        fragment3 = uiManager4.getFragment();
                    } else {
                        fragment3 = null;
                    }
                    Intrinsics.checkNotNull(fragment3);
                    if (!fragment3.isRemoving()) {
                        QContext qContext6 = this.LJFF;
                        if (qContext6 != null && (uiManager3 = qContext6.getUiManager()) != null) {
                            fragment4 = uiManager3.getFragment();
                        } else {
                            fragment4 = null;
                        }
                        Intrinsics.checkNotNull(fragment4);
                        if (fragment4.getActivity() != null) {
                            QContext qContext7 = this.LJFF;
                            if (qContext7 != null && (uiManager2 = qContext7.getUiManager()) != null) {
                                fragment5 = uiManager2.getFragment();
                            }
                            Intrinsics.checkNotNull(fragment5);
                            if (fragment5.getViewLifecycleOwnerLiveData().getValue() != null) {
                                LifecycleOwner value = fragment5.getViewLifecycleOwnerLiveData().getValue();
                                Intrinsics.checkNotNull(value);
                                return value;
                            }
                            return fragment5;
                        }
                        return fragmentActivityActivity;
                    }
                    return fragmentActivityActivity;
                }
                return fragmentActivityActivity;
            }
            return fragmentActivityActivity;
        }
        return fragmentActivityActivity;
    }

    public BaseBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LIZIZ = feedBottomBtnAbility;
        this.LIZJ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseBottomActionDelegate_<init>_mainHandler");
        this.LJI = transmitHandler;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 745));
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        C1681250tk8 c1681250tk8;
        FragmentActivity activity;
        String aid;
        String string;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZLLL = aweme;
        this.LJ = videoItemParams;
        this.LJFF = qContext;
        ViewModelProvider viewModelProviderLIZIZ = C549080LYp.LIZIZ(qContext.activity());
        if (viewModelProviderLIZIZ != null) {
            c1681250tk8 = (C1681250tk8) viewModelProviderLIZIZ.get(C1681250tk8.class);
        } else {
            c1681250tk8 = null;
        }
        C1691750u14 c1691750u14 = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        Aweme aweme2 = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        Fragment fragment = videoItemParams.fragment;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (!PreloadAdUtils.LIZLLL(aweme2, eventType, activity, c1681250tk8, c1691750u14)) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            LifecycleOwner lifecycleOwnerLJ = LJ();
            if (lifecycleOwnerLJ != null) {
                string = Integer.valueOf(lifecycleOwnerLJ.hashCode()).toString();
            } else {
                string = null;
            }
            C1690790tzW.LIZLLL(aid, string, null);
        }
        ((AbstractC1691150u06) this.LJII.getValue()).LIZIZ(qContext, videoItemParams, aweme);
        C1691180u09 c1691180u09 = (C1691180u09) this.LJII.getValue();
        c1691180u09.getClass();
        c1691180u09.f.add(this);
    }
}
