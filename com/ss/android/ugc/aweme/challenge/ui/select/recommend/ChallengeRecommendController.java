package com.ss.android.ugc.aweme.challenge.ui.select.recommend;

import X.AbstractC1023460cdB;
import X.C0XH9;
import X.C1332070kew;
import X.C1332770kg4;
import X.C1332970kgO;
import X.C1333000kgR;
import X.InterfaceC1332880kgF;
import Y.ACallableS222S0000000_28;
import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback;
import com.ss.android.ugc.aweme.challenge.model.LiveChallenge;
import com.ss.android.ugc.aweme.challenge.model.LiveUserJoinedCircleListResponse;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendController;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendGetter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeRecommendController {
    public final ChallengeSelectParams LIZ;
    public final IChallengeSelectCallback LIZIZ;
    public final BehaviorSubject<Challenge> LIZJ;
    public final BehaviorSubject<LiveCircleItem> LIZLLL;
    public final InterfaceC1332880kgF LJ;
    public final Context LJFF;
    public final FrameLayout LJI;
    public final DoubleColorBallAnimationView LJII;
    public final TextView LJIIIIZZ;
    public final RecyclerView LJIIIZ;
    public final TextView LJIIJ;
    public final LinearLayout LJIIJJI;
    public final RemoteImageView LJIIL;
    public final CompositeDisposable LJIILIIL;
    public final ChallengeRecommendAdapter LJIILJJIL;
    public final C1332970kgO LJIILL;
    public final C1332070kew LJIILLIIL;
    public final ChallengeRecommendPresenter LJIIZILJ;
    public final C1333000kgR LJIJ;
    public final C1332770kg4 LJIJI;
    public List<LiveChallenge> LJIJJ;
    public List<LiveCircleItem> LJIJJLI;
    public int LJIL;

    public final void LIZ(List<LiveChallenge> list, List<LiveCircleItem> list2) {
        if (list != null) {
            this.LJIJJ = list;
        }
        if (list2 != null) {
            this.LJIJJLI = list2;
        }
        int i = this.LJIL + 1;
        this.LJIL = i;
        if (i < 2) {
            return;
        }
        List<LiveChallenge> list3 = this.LJIJJ;
        if (list3 == null && this.LJIJJLI == null) {
            UIUtils.setViewVisibility(this.LJI, 8);
            this.LJII.LIZJ();
            return;
        }
        if (list3 != null && this.LJIJJLI != null) {
            this.LJIIIIZZ.setVisibility(0);
            this.LJIIJ.setVisibility(0);
        } else {
            this.LJIIIIZZ.setVisibility(8);
            this.LJIIJ.setVisibility(8);
        }
        if (this.LJIJJLI != null) {
            this.LJIIIZ.setVisibility(0);
            List<LiveCircleItem> list4 = this.LJIJJLI;
            if (list4 != null) {
                C1332970kgO c1332970kgO = this.LJIILL;
                c1332970kgO.getClass();
                c1332970kgO.d = list4;
                c1332970kgO.notifyDataSetChanged();
            }
        } else {
            this.LJIIIZ.setVisibility(8);
        }
        ChallengeRecommendAdapter challengeRecommendAdapter = this.LJIILJJIL;
        challengeRecommendAdapter.e = this.LJIJJ;
        ((SparseIntArray) challengeRecommendAdapter.f.getValue()).clear();
        ((HashSet) challengeRecommendAdapter.g.getValue()).clear();
        challengeRecommendAdapter.notifyDataSetChanged();
        UIUtils.setViewVisibility(this.LJIIJJI, 0);
        UIUtils.setViewVisibility(this.LJI, 8);
        this.LJII.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.0G80, X.0kgR] */
    public ChallengeRecommendController(View rootView, ChallengeSelectParams params, IChallengeSelectCallback callback, BehaviorSubject<Challenge> currentChallengeSubject, BehaviorSubject<LiveCircleItem> currentLiveCircleSubject, InterfaceC1332880kgF refreshCallback) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(currentChallengeSubject, "currentChallengeSubject");
        Intrinsics.checkNotNullParameter(currentLiveCircleSubject, "currentLiveCircleSubject");
        Intrinsics.checkNotNullParameter(refreshCallback, "refreshCallback");
        this.LIZ = params;
        this.LIZIZ = callback;
        this.LIZJ = currentChallengeSubject;
        this.LIZLLL = currentLiveCircleSubject;
        this.LJ = refreshCallback;
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJFF = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJI = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJII = (DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1xp_res_0x7f0ab57c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vk9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIIIZ = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1v7_res_0x7f0ab53e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vk5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vlc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIIJJI = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ne9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIL = remoteImageView;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIILIIL = compositeDisposable;
        ChallengeRecommendAdapter challengeRecommendAdapter = new ChallengeRecommendAdapter(currentChallengeSubject, compositeDisposable, params, new ALambdaS965S0100000_28(this, 7));
        this.LJIILJJIL = challengeRecommendAdapter;
        C1332970kgO c1332970kgO = new C1332970kgO(currentLiveCircleSubject, compositeDisposable, new ALambdaS965S0100000_28(this, 6));
        this.LJIILL = c1332970kgO;
        recyclerView2.setLayoutManager(new LinearLayoutManager(context));
        recyclerView2.setAdapter(challengeRecommendAdapter);
        recyclerView2.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(c1332970kgO);
        recyclerView.setItemAnimator(null);
        float fDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f);
        remoteImageView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadii(fDip2Px, fDip2Px, 0.0f, 0.0f));
        C0XH9<LiveChallenge> c0xh9 = new C0XH9<LiveChallenge>() { // from class: X.0kg1
            @Override // X.C0XH9
            public final void onLoadLatestResult(List<LiveChallenge> list, boolean z) {
            }

            @Override // X.C0XH9
            public final void onLoadMoreResult(List<LiveChallenge> list, boolean z) {
            }

            @Override // X.C0XH9
            public final void showLoadEmpty() {
            }

            @Override // X.C0XH9
            public final void showLoadLatestError(Exception exc) {
            }

            @Override // X.C0XH9
            public final void showLoadLatestLoading() {
            }

            @Override // X.C0XH9
            public final void showLoadMoreError(Exception exc) {
            }

            @Override // X.C0XH9
            public final void showLoadMoreLoading() {
            }

            @Override // X.C0XH9
            public final void showLoading() {
                UIUtils.setViewVisibility(this.a.LJI, 0);
                if (!this.a.LJII.LIZ()) {
                    this.a.LJII.LIZIZ();
                }
            }

            @Override // X.C0XH9
            public final void showLoadError(Exception exc) {
                this.a.LIZ(null, null);
            }

            @Override // X.C0XH9
            public final void onRefreshResult(List<LiveChallenge> list, boolean z) {
                this.a.LIZ(list, null);
                ChallengeRecommendController challengeRecommendController = this.a;
                InterfaceC1332880kgF interfaceC1332880kgF = challengeRecommendController.LJ;
                challengeRecommendController.LJIILLIIL.getClass();
                interfaceC1332880kgF.refreshCreationId(ChallengeRecommendGetter.LIZ);
                this.a.LJIILLIIL.getClass();
                String str = ChallengeRecommendGetter.LIZ;
                if (str != null) {
                    this.a.LIZIZ.LJ(str);
                }
            }
        };
        C1332070kew c1332070kew = new C1332070kew(params);
        this.LJIILLIIL = c1332070kew;
        ChallengeRecommendPresenter challengeRecommendPresenter = new ChallengeRecommendPresenter();
        challengeRecommendPresenter.bindModel(c1332070kew);
        challengeRecommendPresenter.LJJ(c0xh9);
        this.LJIIZILJ = challengeRecommendPresenter;
        C0XH9<LiveCircleItem> c0xh92 = new C0XH9<LiveCircleItem>() { // from class: X.0kg2
            @Override // X.C0XH9
            public final void onLoadLatestResult(List<LiveCircleItem> list, boolean z) {
            }

            @Override // X.C0XH9
            public final void onLoadMoreResult(List<LiveCircleItem> list, boolean z) {
            }

            @Override // X.C0XH9
            public final void showLoadEmpty() {
            }

            @Override // X.C0XH9
            public final void showLoadLatestError(Exception exc) {
            }

            @Override // X.C0XH9
            public final void showLoadLatestLoading() {
            }

            @Override // X.C0XH9
            public final void showLoadMoreError(Exception exc) {
            }

            @Override // X.C0XH9
            public final void showLoadMoreLoading() {
            }

            @Override // X.C0XH9
            public final void showLoading() {
                UIUtils.setViewVisibility(this.a.LJI, 0);
                if (!this.a.LJII.LIZ()) {
                    this.a.LJII.LIZIZ();
                }
            }

            @Override // X.C0XH9
            public final void showLoadError(Exception exc) {
                this.a.LIZ(null, null);
            }

            @Override // X.C0XH9
            public final void onRefreshResult(List<LiveCircleItem> list, boolean z) {
                this.a.LIZ(null, list);
            }
        };
        ?? r0 = new AbstractC1023460cdB<LiveCircleItem, LiveUserJoinedCircleListResponse>() { // from class: X.0kgR
            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                return true;
            }

            @Override // X.AbstractC1023460cdB
            public final boolean isHasMore() {
                return false;
            }

            @Override // X.AbstractC1023460cdB
            public final void loadMoreList(Object... objArr) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final List<LiveCircleItem> getItems() {
                T t2 = this.mData;
                if (t2 == 0) {
                    return null;
                }
                return ((LiveUserJoinedCircleListResponse) t2).LIZ();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0G80
            public final void handleData(Object obj) {
                if (this.mListQueryType == 1) {
                    this.mData = obj;
                }
            }

            @Override // X.AbstractC1023460cdB
            public final void refreshList(Object... objArr) {
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS222S0000000_28(0), 0);
            }
        };
        this.LJIJ = r0;
        C1332770kg4 c1332770kg4 = new C1332770kg4();
        c1332770kg4.bindModel(r0);
        c1332770kg4.LJJ(c0xh92);
        this.LJIJI = c1332770kg4;
        UIUtils.setViewVisibility(linearLayout, 8);
        challengeRecommendPresenter.sendRequest(1);
        if (params.LIZIZ()) {
            c1332770kg4.sendRequest(1);
        } else {
            LIZ(null, null);
        }
    }
}
