package com.ss.android.ugc.aweme.im.sdk.module.subscription;

import X.AbstractC1861480yQp;
import X.C0FTC;
import X.C0FTD;
import X.C0FTE;
import X.C1363380lTR;
import X.C1497605mt;
import X.C1497905mw;
import X.C1738730vEq;
import X.C1748690vUu;
import X.C1859830yOA;
import X.C205048155f;
import X.C205050155h;
import X.C205055155m;
import X.C959700ayL;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS128S0100000_41;
import Y.AObjectS178S0100000_41;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.IMAccountDataManager;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SubscriptionBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.DataSource;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionArticle;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionCard;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageRepo;
import com.ss.android.ugc.aweme.im.sdk.widget.BadgeTextView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SubscriptionMessageBoxFragment extends AmeBaseFragment implements SwipeRefreshLayout.OnRefreshListener, InterfaceC1512505pI {
    public DmtStatusView c;
    public DmtTextView d;
    public SubscriptionRecyclerView e;
    public C1497605mt f;
    public final CompositeDisposable g = new CompositeDisposable();
    public long h;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/subscription/SubscriptionMessageBoxFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SubscriptionMessageBoxFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        IMLog.i("SubscriptionMessageFG", "onRefresh");
        initData();
    }

    public final void initData() {
        SubscriptionMessageRepo subscriptionMessageRepo = IMAccountDataManager.a;
        SubscriptionMessageRepo subscriptionMessageRepo2 = IMAccountDataManager.a;
        if (subscriptionMessageRepo2 == null) {
            return;
        }
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        this.g.add(subscriptionMessageRepo2.LIZ().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new Function1<C205050155h<? extends C205048155f>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionMessageBoxFragment.initData.1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C205050155h<? extends C205048155f> c205050155h) {
                C205048155f c205048155f;
                C205050155h<? extends C205048155f> c205050155h2 = c205050155h;
                if (c205050155h2 != null && (c205048155f = (C205048155f) c205050155h2.LIZIZ) != null) {
                    SubscriptionMessageBoxFragment subscriptionMessageBoxFragment = SubscriptionMessageBoxFragment.this;
                    DataSource dataSource = c205050155h2.LIZ;
                    subscriptionMessageBoxFragment.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getFirstScreenData source:");
                    sb.append(dataSource);
                    sb.append(",cursor:");
                    sb.append(c205048155f.LJFF());
                    sb.append(",hasMore:");
                    sb.append(c205048155f.LIZLLL());
                    IMLog.i("SubscriptionMessageFG", StringBuilderCache.release(sb));
                    C1497605mt c1497605mt = subscriptionMessageBoxFragment.f;
                    if (c1497605mt != null) {
                        List<SubscriptionCardUIModel> list = c1497605mt.w;
                        if (list != null && !list.isEmpty()) {
                            if (dataSource == DataSource.NETWORK) {
                                C1497905mw c1497905mw = SubscriptionCardUIModel.Companion;
                                List<SubscriptionCard> listLIZJ = c205048155f.LIZJ();
                                c1497905mw.getClass();
                                List<SubscriptionCardUIModel> listLIZ = C1497905mw.LIZ(listLIZJ);
                                if (listLIZ != null) {
                                    ArrayList arrayList = (ArrayList) listLIZ;
                                    if (!arrayList.isEmpty()) {
                                        List<SubscriptionCardUIModel> list2 = c1497605mt.w;
                                        if (list2 != null && !list2.isEmpty()) {
                                            Iterator it = arrayList.iterator();
                                            int i = 0;
                                            while (true) {
                                                if (it.hasNext()) {
                                                    Object next = it.next();
                                                    int i2 = i + 1;
                                                    if (i < 0) {
                                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                    }
                                                    SubscriptionCardUIModel subscriptionCardUIModel = (SubscriptionCardUIModel) next;
                                                    Iterator<T> it2 = list2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            Object next2 = it2.next();
                                                            if (subscriptionCardUIModel.getRawServerData().getCardId() == ((SubscriptionCardUIModel) next2).getRawServerData().getCardId()) {
                                                                if (next2 != null) {
                                                                    if (i != 0) {
                                                                        List<SubscriptionCardUIModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList.subList(0, i));
                                                                        mutableList.addAll(list2);
                                                                        c1497605mt.w = mutableList;
                                                                        c1497605mt.notifyItemRangeChanged(0, i);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i = i2;
                                                } else {
                                                    List<SubscriptionCardUIModel> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
                                                    mutableList2.addAll(list2);
                                                    c1497605mt.w = mutableList2;
                                                    c1497605mt.notifyItemRangeChanged(0, arrayList.size());
                                                    break;
                                                }
                                            }
                                        } else {
                                            c1497605mt.w = listLIZ;
                                        }
                                        c1497605mt.setShowFooter(true);
                                        subscriptionMessageBoxFragment.h = c205048155f.LJFF();
                                        if (c205048155f.LIZLLL()) {
                                            c1497605mt.resetLoadMoreState();
                                        } else {
                                            c1497605mt.LLLLLLLLLL();
                                        }
                                    }
                                }
                            }
                        } else {
                            c1497605mt.setShowFooter(true);
                            C1497905mw c1497905mw2 = SubscriptionCardUIModel.Companion;
                            List<SubscriptionCard> listLIZJ2 = c205048155f.LIZJ();
                            c1497905mw2.getClass();
                            List<SubscriptionCardUIModel> listLIZ2 = C1497905mw.LIZ(listLIZJ2);
                            DmtStatusView dmtStatusView2 = subscriptionMessageBoxFragment.c;
                            if (dmtStatusView2 != null) {
                                dmtStatusView2.reset();
                            }
                            if (listLIZ2 != null && !((ArrayList) listLIZ2).isEmpty()) {
                                boolean zLIZLLL = c205048155f.LIZLLL();
                                c1497605mt.setShowFooter(true);
                                subscriptionMessageBoxFragment.h = c205048155f.LJFF();
                                if (zLIZLLL) {
                                    c1497605mt.resetLoadMoreState();
                                } else {
                                    c1497605mt.LLLLLLLLLL();
                                }
                            } else {
                                if (c1497605mt.isShowFooter()) {
                                    c1497605mt.setShowFooter(false);
                                    c1497605mt.notifyDataSetChanged();
                                    c1497605mt.LLLLLLLLLL();
                                }
                                DmtStatusView dmtStatusView3 = subscriptionMessageBoxFragment.c;
                                if (dmtStatusView3 != null) {
                                    dmtStatusView3.showEmpty();
                                }
                            }
                            c1497605mt.w = listLIZ2;
                            c1497605mt.notifyDataSetChanged();
                            SubscriptionRecyclerView subscriptionRecyclerView = subscriptionMessageBoxFragment.e;
                            if (subscriptionRecyclerView != null) {
                                subscriptionRecyclerView.scrollToPosition(0);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 37), new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 59), 37)));
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        IMLog.i("SubscriptionMessageFG", "loadMore");
        C1497605mt c1497605mt = this.f;
        if (c1497605mt != null) {
            c1497605mt.showLoadMoreLoading();
        }
        SubscriptionMessageRepo subscriptionMessageRepo = IMAccountDataManager.a;
        if (subscriptionMessageRepo == null) {
            return;
        }
        Observable<C205048155f> observableDoOnNext = C205055155m.LIZ.getSubscriptionList(this.h, 1, 6, null, null).doOnNext(subscriptionMessageRepo.LIZJ);
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        IMAccountDataManager.LIZJ(observableDoOnNext.subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 60), 37), new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 61), 37)));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        boolean z;
        SubscriptionCardUIModel subscriptionCardUIModel;
        SubscriptionCard rawServerData;
        SubscriptionBoxSessionInteract subscriptionBoxSessionInteract;
        String title;
        List<SubscriptionArticle> articleList;
        SubscriptionArticle subscriptionArticle;
        List<SubscriptionCardUIModel> list;
        List<SubscriptionCardUIModel> list2;
        List<SubscriptionCardUIModel> list3;
        super.onDestroyView();
        this.g.clear();
        C1497605mt c1497605mt = this.f;
        if (c1497605mt != null && ((list3 = c1497605mt.w) == null || list3.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            SubscriptionMessageManager.a.getClass();
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("SubscriptionMessageManager_deleteSession", true);
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJFF("subscription_message", traceLog);
        } else {
            C1497605mt c1497605mt2 = this.f;
            if (c1497605mt2 != null && (list = c1497605mt2.w) != null && !list.isEmpty() && (list2 = c1497605mt2.w) != null) {
                subscriptionCardUIModel = list2.get(0);
            } else {
                subscriptionCardUIModel = null;
            }
            SubscriptionMessageManager.a.getClass();
            if (subscriptionCardUIModel != null && (rawServerData = subscriptionCardUIModel.getRawServerData()) != null) {
                C1859830yOA.LJIIIIZZ().getClass();
                AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("subscription_message");
                if ((abstractC1861480yQpLJII instanceof SubscriptionBoxSessionInteract) && (subscriptionBoxSessionInteract = (SubscriptionBoxSessionInteract) abstractC1861480yQpLJII) != null) {
                    String nickName = rawServerData.getNickName();
                    if (!C1748690vUu.LIZIZ(rawServerData.getArticleList()) || (articleList = rawServerData.getArticleList()) == null || (subscriptionArticle = articleList.get(0)) == null || (title = subscriptionArticle.getTitle()) == null) {
                        title = "";
                    }
                    if (nickName == null) {
                        nickName = "";
                    }
                    String content = C959700ayL.LIZ(nickName, title);
                    Intrinsics.checkNotNullParameter(content, "content");
                    subscriptionBoxSessionInteract.n = content;
                    subscriptionBoxSessionInteract.LJIIZILJ();
                }
            }
        }
        this.f = null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        MutableLiveData<C0FTE> mutableLiveData;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cm__res_0x7f0a15a5);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = StatusBarUtils.getStatusBarHeight(activity);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back), new ACListenerS40S0100000_2(this, 2821));
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(activity);
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.LJFF("暂时没有新消息");
            builder.LIZJ("");
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
            this.c = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(activity);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2822));
            DmtStatusView dmtStatusView = this.c;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            DmtStatusView dmtStatusView2 = this.c;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showLoading();
            }
            this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.opv);
            this.e = (SubscriptionRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpx);
            getActivity();
            C1497605mt c1497605mt = new C1497605mt(new ALambdaS939S0100000_2(this, 49));
            this.f = c1497605mt;
            SubscriptionRecyclerView subscriptionRecyclerView = this.e;
            if (subscriptionRecyclerView != null) {
                subscriptionRecyclerView.setAdapter(c1497605mt);
                subscriptionRecyclerView.setLayoutManager(new LinearLayoutManager(activity, 1, false));
                subscriptionRecyclerView.addOnScrollListener(new C1363380lTR(getActivity()));
            }
            C1497605mt c1497605mt2 = this.f;
            if (c1497605mt2 != null) {
                c1497605mt2.o = this;
                c1497605mt2.setShowFooter(true);
                c1497605mt2.LLLLLLLLLL();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nf__res_0x7f0a5a76), new ACListenerS40S0100000_2(this, 2823));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(activity);
            int iLIZ = C1738730vEq.LIZ();
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                if (iLIZ > 0) {
                    dmtTextView.setText(BadgeTextView.getBadgeNumber(iLIZ));
                    dmtTextView.setVisibility(0);
                } else {
                    dmtTextView.setVisibility(8);
                }
            }
        }
        C0FTD c0ftdLIZ = C0FTC.LIZ(getContext());
        if (c0ftdLIZ != null && (mutableLiveData = c0ftdLIZ.a) != null) {
            mutableLiveData.observe(this, new AObjectS178S0100000_41(this, 4));
        }
        initData();
        ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cm__res_0x7f0a15a5).getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = 0;
        }
        ((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cm__res_0x7f0a15a5)).requestLayout();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d184b, viewGroup, false);
    }
}
