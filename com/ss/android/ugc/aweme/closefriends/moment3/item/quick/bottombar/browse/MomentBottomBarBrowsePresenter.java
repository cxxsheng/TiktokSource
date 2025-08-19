package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.browse;

import X.C1025120cfr;
import X.C114B;
import X.C114G;
import X.C118W;
import X.C1400610mRU;
import X.C1400630mRW;
import X.C1401650mTA;
import X.C1401800mTP;
import X.C1401820mTR;
import X.C1401830mTS;
import X.C1402040mTn;
import X.C1402050mTo;
import X.C1402410mUO;
import X.C1402880mV9;
import X.C508070JpS;
import X.C979603lX;
import X.C983003m5;
import X.InterfaceC1400690mRc;
import X.InterfaceC1402090mTs;
import Y.AObjectS166S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.browse.MomentBrowseWithoutScopeView;
import com.ss.android.ugc.aweme.closefriends.digg.MomentDiggLottieViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.List;
import kotlin.jvm.internal.ALambdaS1014S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentBottomBarBrowsePresenter extends MomentSyncPresenter {
    public InterfaceC1402090mTs n;
    public MomentBrowseWithoutScopeView o;
    public C1401820mTR p;
    public MomentDiggLottieViewModel q;
    public final AObjectS166S0100000_29 r;

    public MomentBottomBarBrowsePresenter() {
        super(0);
        this.r = new AObjectS166S0100000_29(this, 72);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        InterfaceC1402090mTs interfaceC1402090mTs = this.n;
        if (interfaceC1402090mTs != null) {
            interfaceC1402090mTs.jp0("");
        }
    }

    public final void Z() {
        QArchLiveData<Boolean> qArchLiveData;
        String strLJIIJJI;
        String value;
        String strLJIIJJI2;
        QArchLiveData<String> qArchLiveData2;
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            MomentBrowseWithoutScopeView momentBrowseWithoutScopeView = this.o;
            if (momentBrowseWithoutScopeView != null && !ViewExtensionsKt.isVisibile(momentBrowseWithoutScopeView)) {
                return;
            }
            InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
            String strLJIIJJI3 = null;
            if (interfaceC1400690mRc != null) {
                strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            C1402880mV9 c1402880mV9 = this.a.LIZ;
            if (c1402880mV9 != null && (qArchLiveData2 = c1402880mV9.f) != null) {
                value = qArchLiveData2.getValue();
            } else {
                value = null;
            }
            if (Intrinsics.areEqual(strLJIIJJI, value)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mobVideoPlayListEntranceShow: same Aid ");
                InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
                if (interfaceC1400690mRc2 != null) {
                    strLJIIJJI3 = interfaceC1400690mRc2.LJIIJJI();
                }
                sb.append(strLJIIJJI3);
                sb.append(", return");
                StringBuilderCache.release(sb);
                return;
            }
            InterfaceC1402090mTs interfaceC1402090mTs = this.n;
            if (interfaceC1402090mTs != null) {
                InterfaceC1400690mRc interfaceC1400690mRc3 = this.a.LJI;
                if (interfaceC1400690mRc3 != null) {
                    strLJIIJJI2 = interfaceC1400690mRc3.LJIIJJI();
                } else {
                    strLJIIJJI2 = null;
                }
                BrowseListResponse browseListResponseTW0 = interfaceC1402090mTs.tW0(strLJIIJJI2);
                if (browseListResponseTW0 != null) {
                    C1400610mRU c1400610mRU = this.a;
                    C1402880mV9 c1402880mV92 = c1400610mRU.LIZ;
                    if (c1402880mV92 != null) {
                        InterfaceC1400690mRc interfaceC1400690mRc4 = c1400610mRU.LJI;
                        if (interfaceC1400690mRc4 != null) {
                            strLJIIJJI3 = interfaceC1400690mRc4.LJIIJJI();
                        }
                        c1402880mV92.f.setValue(strLJIIJJI3);
                    }
                    long playUvCount = browseListResponseTW0.getPlayUvCount();
                    if (playUvCount == 0) {
                        return;
                    }
                    C1402410mUO.LJIILL(playUvCount);
                }
            }
        }
    }

    public final void a0() {
        QArchLiveData<Boolean> qArchLiveData;
        C1401820mTR c1401820mTR;
        QArchLiveData<C979603lX<C1401800mTP>> qArchLiveData2;
        C979603lX<C1401800mTP> value;
        C1401800mTP c1401800mTPLIZ;
        ViewModel viewModel;
        boolean zAreEqual;
        ViewModel viewModel2;
        BrowseListResponse browseListResponseTW0;
        FragmentActivity activity;
        List<BrowseItem> visitorList;
        long playUvCount;
        String aid;
        C983003m5<Boolean> c983003m5;
        C1025120cfr c1025120cfr;
        FragmentActivity activity2;
        C983003m5<Boolean> c983003m52;
        C1025120cfr c1025120cfr2;
        FragmentActivity activity3;
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && (c1401820mTR = this.p) != null && (qArchLiveData2 = c1401820mTR.a) != null && (value = qArchLiveData2.getValue()) != null) {
            Long lValueOf = null;
            if (((Boolean) new ALambdaS913S0100000_29(this, 180).invoke(value.LIZ)).booleanValue()) {
                c1401800mTPLIZ = value.LIZ();
            } else {
                c1401800mTPLIZ = null;
            }
            C1401800mTP c1401800mTP = c1401800mTPLIZ;
            if (c1401800mTP != null) {
                VideoItemParams videoItemParams = this.a.LJ;
                if (videoItemParams != null && (c1025120cfr2 = videoItemParams.feedItemFragment) != null && (activity3 = c1025120cfr2.getActivity()) != null && !activity3.isDestroyed() && !activity3.isFinishing()) {
                    viewModel = ViewModelProviders.of(activity3).get((Class<ViewModel>) C1400630mRW.class);
                } else {
                    viewModel = null;
                }
                C1400630mRW c1400630mRW = (C1400630mRW) viewModel;
                if (c1400630mRW != null && (c983003m52 = c1400630mRW.l) != null) {
                    zAreEqual = Intrinsics.areEqual(c983003m52.getValue(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                boolean z = !zAreEqual;
                VideoItemParams videoItemParams2 = this.a.LJ;
                if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && (activity2 = c1025120cfr.getActivity()) != null && !activity2.isDestroyed() && !activity2.isFinishing()) {
                    viewModel2 = ViewModelProviders.of(activity2).get((Class<ViewModel>) C1400630mRW.class);
                } else {
                    viewModel2 = null;
                }
                C1400630mRW c1400630mRW2 = (C1400630mRW) viewModel2;
                if ((c1400630mRW2 == null || (c983003m5 = c1400630mRW2.d) == null || !Intrinsics.areEqual(c983003m5.getValue(), Boolean.TRUE)) && !C118W.LIZIZ.LJII() && z) {
                    String str = c1401800mTP.LIZIZ;
                    InterfaceC1402090mTs interfaceC1402090mTs = this.n;
                    if (interfaceC1402090mTs != null) {
                        Aweme aweme = this.l;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        browseListResponseTW0 = interfaceC1402090mTs.tW0(aid);
                    } else {
                        browseListResponseTW0 = null;
                    }
                    Fragment fragment = this.g;
                    if (fragment != null) {
                        activity = fragment.getActivity();
                    } else {
                        activity = null;
                    }
                    Aweme aweme2 = this.l;
                    if (browseListResponseTW0 != null) {
                        visitorList = browseListResponseTW0.getVisitorList();
                        playUvCount = browseListResponseTW0.getPlayUvCount();
                        lValueOf = Long.valueOf(browseListResponseTW0.getExpireTime());
                    } else {
                        visitorList = null;
                        playUvCount = -1;
                    }
                    C1402050mTo.LIZIZ(new C1402040mTn(activity, aweme2, visitorList, playUvCount, lValueOf, "moment_like_notice", "close_friends_moment", str, new ALambdaS1014S0100000_29(this, 1)));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.o = (MomentBrowseWithoutScopeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b5r);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void T(VideoItemParams videoItemParams) {
        FragmentActivity activity;
        MomentBrowseWithoutScopeView momentBrowseWithoutScopeView;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.T(videoItemParams);
        Fragment fragment = videoItemParams.fragment;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            this.p = (C1401820mTR) ViewModelProviders.of(activity).get(C1401820mTR.class);
            InterfaceC1402090mTs interfaceC1402090mTsLIZ = null;
            if (this.o == null) {
                View view = this.f;
                if (view != null) {
                    momentBrowseWithoutScopeView = (MomentBrowseWithoutScopeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5r);
                } else {
                    momentBrowseWithoutScopeView = null;
                }
                this.o = momentBrowseWithoutScopeView;
            }
            MomentBrowseWithoutScopeView momentBrowseWithoutScopeView2 = this.o;
            if ((momentBrowseWithoutScopeView2 instanceof C114B) && momentBrowseWithoutScopeView2 != null) {
                interfaceC1402090mTsLIZ = C114G.LIZIZ.LIZ(activity, momentBrowseWithoutScopeView2);
            }
            this.n = interfaceC1402090mTsLIZ;
            this.q = C1401830mTS.LIZ(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveDataOo0;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<C979603lX<C1401800mTP>> qArchLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401820mTR c1401820mTR = this.p;
        if (c1401820mTR != null && (qArchLiveData3 = c1401820mTR.a) != null) {
            qArchLiveData3.observe(fragment, new C508070JpS(new ALambdaS913S0100000_29(this, 176)));
        }
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData2 = c1401650mTA.a) != null) {
            qArchLiveData2.observe(fragment, new C508070JpS(new ALambdaS913S0100000_29(this, 177)));
        }
        C1401650mTA c1401650mTA2 = this.a.LIZIZ;
        if (c1401650mTA2 != null && (qArchLiveData = c1401650mTA2.d) != null) {
            qArchLiveData.observe(fragment, new C508070JpS(new ALambdaS913S0100000_29(this, 178)));
        }
        InterfaceC1402090mTs interfaceC1402090mTs = this.n;
        if (interfaceC1402090mTs != null && (mutableLiveDataOo0 = interfaceC1402090mTs.oo0()) != null) {
            mutableLiveDataOo0.observe(fragment, new C508070JpS(new ALambdaS913S0100000_29(this, 179)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00ff  */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r13) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.browse.MomentBottomBarBrowsePresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
