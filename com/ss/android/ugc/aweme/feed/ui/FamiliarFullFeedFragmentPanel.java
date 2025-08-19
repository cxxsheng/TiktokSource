package com.ss.android.ugc.aweme.feed.ui;

import X.AbstractC21647719h2;
import X.C03I7;
import X.C1008700cFN;
import X.C1023390cd4;
import X.C1023980ce1;
import X.C1024100ceD;
import X.C1024130ceG;
import X.C1024360ced;
import X.C1024420cej;
import X.C1024440cel;
import X.C1024480cep;
import X.C1024590cf0;
import X.C1024650cf6;
import X.C1024770cfI;
import X.C1024940cfZ;
import X.C1024980cfd;
import X.C1025020cfh;
import X.C1025180cfx;
import X.C1025190cfy;
import X.C1025200cfz;
import X.C1025210cg0;
import X.C1025230cg2;
import X.C1025260cg5;
import X.C1025390cgI;
import X.C1039703vE;
import X.C1044620dBJ;
import X.C112J;
import X.C112K;
import X.C118Y;
import X.C1214150hak;
import X.C1231970i3U;
import X.C1232390i4A;
import X.C1232430i4E;
import X.C1349370l6q;
import X.C1351460lAD;
import X.C14HE;
import X.C1679660thZ;
import X.C171700eW;
import X.C19353610gt;
import X.C2032507qy;
import X.C20637215iR;
import X.C20637615iV;
import X.C2138108Jc;
import X.C225600nD;
import X.C243800q9;
import X.C244400qF;
import X.C565630M0g;
import X.C700290RSe;
import X.C776280UQl;
import X.C788130Up6;
import X.C986103ma;
import X.InterfaceC1023420cd7;
import X.InterfaceC1024630cf4;
import X.InterfaceC1024860cfR;
import X.InterfaceC1102640egt;
import X.InterfaceC1964307fy;
import X.InterfaceC1968107ga;
import X.InterfaceC20123613hn;
import X.InterfaceC20637815iX;
import X.InterfaceC2254221D4v;
import X.InterfaceC928370a9o;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadDurationExp;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.UnreadHistoryTip;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager;
import com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFeedPageSelected;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.exp.DeleteAllItemsWhenBlockUserDowngrade;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationColdLaunchExp;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationScrollEnd;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationScrollSleepMillis;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationScrollStart;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import com.ss.android.ugc.aweme.feed.statistics.PageSelectStatistics;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class FamiliarFullFeedFragmentPanel extends C1231970i3U implements InterfaceC1023420cd7, InterfaceC1024630cf4, C118Y {
    public static volatile boolean C3 = true;
    public C1025230cg2 C2;
    public boolean G2;
    public boolean H2;
    public boolean P2;
    public boolean T2;
    public boolean V2;
    public View b2;
    public View g2;
    public final Lazy o3;
    public View p2;
    public C1024770cfI u2;
    public C1024590cf0 v2;
    public UnreadHistoryTip x2;
    public C1024650cf6 y2;

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void disposeCommentDialogParams(VideoCommentPageParam videoCommentPageParam, Aweme aweme) {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.InterfaceC1024630cf4
    public final void DG() {
        LLLFFI();
    }

    @Override // X.C1231970i3U
    public final boolean LLLIIIIL() {
        return this.H2;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        return super.checkIfShouldNotResumePlay();
    }

    @Override // X.InterfaceC1024630cf4, X.C118Y
    public final int getCurrentPos() {
        return getCurrentIndex();
    }

    @Override // X.C1231970i3U
    public final boolean LLLFF() {
        return FamiliarTabService.INSTANCE.baseService().LLJI(getActivity());
    }

    @Override // X.C1231970i3U
    public final void LLLLLLZZ() {
        super.LLLLLLZZ();
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            setFeedLoadingBackground(statusViewSafely, true);
        }
    }

    @Override // X.InterfaceC1023420cd7
    public final void fK0() {
        IFeedViewHolder curViewHolder = getCurViewHolder();
        if (curViewHolder != null) {
            curViewHolder.onViewHolderSelected(getCurIndex());
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleAfterDeletion() {
        if (this.mAdapter.getCount() == 0) {
            hideIvPlay();
        }
        super.handleAfterDeletion();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        return FamiliarTabService.INSTANCE.baseService().LLIIL(getActivity());
    }

    public FamiliarFullFeedFragmentPanel() {
        super("homepage_familiar", 22);
        this.H2 = true;
        this.T2 = true;
        this.o3 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 391));
    }

    @Override // X.C1231970i3U
    public final void LLLLJI() {
        DmtToast.makePositiveToast(getContext(), R.string.__res_0x7f11226e).show();
        C1025210cg0.LIZ(getEventType());
    }

    public final void LLLZZIL() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            currentAweme = new Aweme();
            currentAweme.setAuthor(new User());
        }
        EventBusWrapper.post(new C1232430i4E(currentAweme));
    }

    @Override // X.InterfaceC1024630cf4
    public final C1024770cfI vf0() {
        ViewStub viewStub;
        if (this.u2 == null) {
            View view = this.b2;
            if (view != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n7b);
            } else {
                viewStub = null;
            }
            this.u2 = new C1024770cfI(viewStub);
        }
        return this.u2;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        super.onAdapterFinish();
        if (C20637615iV.LIZ() && C14HE.LJIIJJI() > 0) {
            this.mTopSpace.setBackgroundColor(C1044620dBJ.LJJJJLL(R.color.__res_0x7f06011b));
            C1214150hak.LJIIIIZZ(this.p2, C14HE.LJIIJJI());
        }
    }

    @Override // X.InterfaceC1024630cf4
    public final UnreadHistoryTip p60() {
        ViewStub viewStub = null;
        if (!C1024420cej.LIZ()) {
            return null;
        }
        if (this.x2 == null) {
            View view = this.b2;
            if (view != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01w_res_0x7f0aafdc);
            }
            this.x2 = new UnreadHistoryTip(viewStub);
        }
        return this.x2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0cf0, X.0cg5] */
    @Override // X.InterfaceC1024630cf4
    public final C1024590cf0 Uz() {
        TextView textView;
        final ViewStub viewStub = null;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_show_tips_after_read_all_recommend_aweme", 31744, false)) {
            return null;
        }
        if (this.v2 == null) {
            View view = this.b2;
            if (view != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01x_res_0x7f0aafdd);
            }
            ?? r2 = new C1025260cg5(viewStub) { // from class: X.0cf0
                @Override // X.C1025260cg5
                public final boolean LJI() {
                    return true;
                }

                @Override // X.C1025260cg5
                public final int LIZJ() {
                    return UnitUtils.dp2px(6.0d);
                }

                @Override // X.C1025260cg5
                public final void LJFF() {
                    View view2 = this.LIZJ;
                    if (view2 != null) {
                        TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0cf1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1025260cg5.LIZLLL(this.a);
                            }
                        }, TimeUnit.SECONDS.toMillis(ABManager.getInstance().getIntValue(true, "familiar_tab_unread_toast_time", 31744, 4)));
                    }
                }

                @Override // X.C1025260cg5
                public final void LIZ(final View view2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    view2.animate().alpha(0.0f).setDuration(300L).setInterpolator(new C1383480lzr()).withEndAction(new Runnable() { // from class: X.0cf2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view2.setVisibility(8);
                        }
                    }).start();
                }
            };
            this.v2 = r2;
            View view2 = r2.LIZJ;
            if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3up_res_0x7f0ac1a1)) != null) {
                textView.setText(UnreadTipsManager.LIZIZ);
            }
        }
        return this.v2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0cf6, X.0cg5] */
    @Override // X.InterfaceC1024630cf4
    public final C1024650cf6 XT() {
        boolean z;
        TextView textView;
        if (C225600nD.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        final ViewStub viewStub = null;
        if (!z) {
            return null;
        }
        if (this.y2 == null) {
            View view = this.b2;
            if (view != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0z5_res_0x7f0aaf95);
            }
            ?? r3 = new C1025260cg5(viewStub) { // from class: X.0cf6
                @Override // X.C1025260cg5
                public final int LIZJ() {
                    return UnitUtils.dp2px(6.0d);
                }

                @Override // X.C1025260cg5
                public final void LJFF() {
                    View view2 = this.LIZJ;
                    if (view2 != null) {
                        Runnable runnable = new Runnable() { // from class: X.0cf7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1024650cf6 c1024650cf6 = this.a;
                                if (c1024650cf6.LIZIZ) {
                                    C1025260cg5.LIZLLL(c1024650cf6);
                                }
                            }
                        };
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        int i = C088100Eq.LIZ;
                        TimonTransmit.android_view_View_postDelayed(view2, runnable, timeUnit.toMillis(C088100Eq.LIZ));
                    }
                }

                @Override // X.C1025260cg5
                public final void LIZ(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    view2.setVisibility(8);
                }
            };
            View view2 = r3.LIZJ;
            if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uf6)) != null) {
                String str = C244400qF.LIZ;
                if (str == null || str.length() == 0) {
                    str = "已加载最新作品";
                }
                textView.setText(str);
            }
            this.y2 = r3;
        }
        return this.y2;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void checkLoadMore() {
        InterfaceC1968107ga interfaceC1968107ga;
        List listLJFF = FTPortraitBuildManager.LJFF();
        boolean z = false;
        if (!(listLJFF instanceof Collection) || !listLJFF.isEmpty()) {
            Iterator it = listLJFF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1024860cfR interfaceC1024860cfR = (InterfaceC1024860cfR) it.next();
                if ((interfaceC1024860cfR instanceof InterfaceC2254221D4v) && ((InterfaceC2254221D4v) interfaceC1024860cfR).LJIIJJI()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("feed load more downgrade: ");
                    sb.append(interfaceC1024860cfR.getTag());
                    C1024100ceD.LIZ(StringBuilderCache.release(sb));
                    z = true;
                    break;
                }
            }
        }
        C1024100ceD.LIZ("isFTFeedLoadMoreDowngrade = " + z);
        if (!z && this.mCurIndex >= this.mAdapter.getCount() - 3 && (interfaceC1968107ga = this.mCheckLoadMoreListener) != null) {
            interfaceC1968107ga.VE();
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadEmpty() {
        QArchLiveData<Boolean> qArchLiveData;
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIILIIL();
        hideIvPlay();
        super.showLoadEmpty();
        this.V2 = true;
        C1025020cfh c1025020cfh = (C1025020cfh) this.o3.getValue();
        if (c1025020cfh != null && (qArchLiveData = c1025020cfh.d) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
        IBootLandingService.LIZ.getClass();
        if (C1024480cep.LIZ() && C3) {
            EventBusWrapper.post(new C1025180cfx());
            LLLZZIL();
        }
        this.G2 = true;
        LLLLLLZZ();
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null) {
            if (abstractFeedAdapter.getCount() == 0) {
                this.mAdapter.notifyDataSetChanged();
            } else if (this.mAdapter.getCount() > 0) {
                if (getUserVisibleHint()) {
                    stopPlayer();
                }
                this.mAdapter.setData(CollectionsKt__CollectionsKt.emptyList());
                this.mAdapter.f9770t = false;
            }
        }
        LLLZZ("FamiliarFullFeedFragmentPanel#showLoadEmpty", false);
        C3 = false;
        C1024980cfd.LIZIZ();
        C19353610gt.LIZIZ("homepage_familiar");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1102640egt interfaceC1102640egt = (InterfaceC1102640egt) obj;
        if (interfaceC1102640egt != null) {
            interfaceC1102640egt.LJIIJ(new C1025390cgI("friend_moment"));
        }
        IFeedViewHolder selectedHolder = getSelectedHolder();
        if (selectedHolder != null) {
            selectedHolder.onViewHolderUnSelected();
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() throws InterruptedException {
        String aid;
        String aid2;
        if (((Boolean) FamiliarFeedDeteriorationScrollEnd.LIZ.getValue()).booleanValue()) {
            Thread.sleep(((Number) FamiliarFeedDeteriorationScrollSleepMillis.LIZ.getValue()).longValue());
        }
        super.onPageSelected();
        if (FamiliarTabService.INSTANCE.baseService().LLIILZL()) {
            this.mLoadMoreLayout.setEnableMoveViewPager(true);
        }
        Aweme currentAweme = getCurrentAweme();
        Lazy lazy = PageSelectStatistics.LIZ;
        if (currentAweme != null && (aid2 = currentAweme.getAid()) != null && C1023980ce1.LIZIZ(Integer.valueOf(currentAweme.getSourceForTrack()))) {
            currentAweme.setSourceForTrack(1);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long createTime = currentAweme.getCreateTime();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            eventMapBuilderNewBuilder.appendParam("author_id", currentAweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("relation_tag", String.valueOf(currentAweme.getFollowStatus()));
            eventMapBuilderNewBuilder.appendParam("local_time_sec", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("create_time_sec", createTime);
            eventMapBuilderNewBuilder.appendParam("view_create_interval", jCurrentTimeMillis - createTime);
            long j = ((Keva) PageSelectStatistics.LIZ.getValue()).getLong("familiar_last_show_last_read_view_time", -1L);
            if (j != -1) {
                eventMapBuilderNewBuilder.appendParam("view_finish_interval", jCurrentTimeMillis - j);
                eventMapBuilderNewBuilder.appendParam("create_finish_interval", createTime - j);
            } else {
                eventMapBuilderNewBuilder.appendParam("view_finish_interval", "");
                eventMapBuilderNewBuilder.appendParam("create_finish_interval", "");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("item_distribution_interval", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.PageSelectStatistics", "com.ss.android.ugc.aweme.feed.statistics.PageSelectStatistics", "mobPageSelected", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
        FamiliarPitayaSnackBar familiarPitayaSnackBar = FamiliarPitayaSnackBar.LIZ;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        familiarPitayaSnackBar.getClass();
        if (aid != null) {
            FamiliarPitayaSnackBar.LJII = aid;
            if (FamiliarPitayaSnackBar.LIZ()) {
                EventBusWrapper.postSticky(new C776280UQl(false));
            }
        }
        if (getActivity() != null) {
            FamiliarFeedPageSelected trigger = FamiliarFeedPageSelected.LIZ;
            if (PopViewManager.LJI(trigger).isEmpty()) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                if (!PopViewManagerDelegate.LJIIJ(trigger)) {
                    C112K c112k = C112J.LIZJ;
                    Activity activity = getActivity();
                    Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                    PopViewManager.LJIIJJI(C112K.LIZ(c112k, activity, getFragment()), trigger);
                }
            }
        }
        if (getCurrentIndex() > 0) {
            this.P2 = false;
        }
    }

    @Override // X.C118Y
    public final void iM(Aweme aweme) {
        tryResumePlay(aweme);
    }

    @Override // X.InterfaceC1024630cf4
    public final int Sm0(String str) {
        return getIndexByAid(str);
    }

    @Subscribe
    public final void onFamiliarMomentHeaderStatusChangeEvent(C1025190cfy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.C118Y
    public final Aweme yv(int i) {
        return getAwemeByIndex(i);
    }

    @Override // X.C118Y
    public final boolean GG(Aweme aweme) {
        getFeedContext();
        return feedPlayerContext().LJIJJLI(aweme);
    }

    @Override // X.InterfaceC1024630cf4
    public final void Uw0(C1232390i4A event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LLLILZLLLI(event);
    }

    @Override // X.C118Y
    public final void Xm(Aweme aweme) {
        getFeedContext();
        feedPlayerContext().LJJIJIL(aweme, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsExitEvent(C1025200cfz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.setSeekBar(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void setSeekBar(Boolean bool) {
        super.setSeekBar(Boolean.valueOf(bool.booleanValue()));
    }

    @Override // X.InterfaceC1024630cf4
    public final void WK(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (RelationService.INSTANCE.isRecUserBigCard(LLLZLZ(uid))) {
            return;
        }
        LLLLLJLJLL(uid);
    }

    @Override // X.InterfaceC1024630cf4
    public final void sA0(boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        EventBusWrapper.post(new C1679660thZ(i, getCurrentAweme(), this));
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void setUserVisibleHint(boolean z) {
        boolean z2;
        super.setUserVisibleHint(z);
        if (z) {
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            if (abstractFeedAdapter != null) {
                if (abstractFeedAdapter.getCount() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LLLZZ("FamiliarFullFeedFragmentPanel#updatePagingEnable", z2);
            }
            this.mPageResumed = true;
        }
    }

    public final void zJ(String str) {
        if (str != null && str.length() != 0) {
            DmtToast.makeNeutralToast(getContext(), str).show();
        }
    }

    @Override // X.C1231970i3U
    public final void LLLILZ(String str) {
        InterfaceC1964307fy interfaceC1964307fy;
        Lazy lazy = DeleteAllItemsWhenBlockUserDowngrade.LIZ;
        if (((Boolean) DeleteAllItemsWhenBlockUserDowngrade.LIZ.getValue()).booleanValue()) {
            super.LLLILZ(str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleBlockUser, blockUid: ");
        sb.append(str);
        C986103ma.LIZ("FamiliarFullFeedFragmentPanel", StringBuilderCache.release(sb));
        if (str == null || str.length() == 0 || (interfaceC1964307fy = this.mDeleteItemListener) == null) {
            return;
        }
        interfaceC1964307fy.N6(str);
    }

    public final Aweme LLLZLZ(String str) {
        List<Aweme> items;
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        Object obj = null;
        if (abstractFeedAdapter == null || (items = abstractFeedAdapter.getItems()) == null) {
            return null;
        }
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(str, ((Aweme) next).getAuthorUid())) {
                obj = next;
                break;
            }
        }
        return (Aweme) obj;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) throws JSONException {
        super.onItemDeleted(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemDeleted : ");
        sb.append(i);
        sb.append(" current: ");
        sb.append(getCurrentIndex());
        C03I7.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.C1231970i3U
    @Subscribe
    public void onMaskLayerCancelFollowEvent(C2032507qy event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(event.LIZJ, getEventType()) || (aweme = event.LIZ) == null) {
            return;
        }
        onCancelFollow(aweme, event.LIZIZ, event.LIZLLL, event.LJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageScrollStateChanged(int i) throws InterruptedException {
        if (((Boolean) FamiliarFeedDeteriorationScrollStart.LIZ.getValue()).booleanValue() && i == 1) {
            Thread.sleep(((Number) FamiliarFeedDeteriorationScrollSleepMillis.LIZ.getValue()).longValue());
        }
        super.onPageScrollStateChanged(i);
    }

    @Subscribe
    public final void onPitayaShowSnackBarEvent(C776280UQl event) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C1025230cg2 c1025230cg2 = this.C2;
            if (c1025230cg2 != null && !c1025230cg2.LIZIZ) {
                if (c1025230cg2 == null) {
                    View view = this.b2;
                    if (view != null) {
                        viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ynr);
                    } else {
                        viewStub = null;
                    }
                    this.C2 = new C1025230cg2(viewStub);
                }
                C1025230cg2 c1025230cg22 = this.C2;
                if (c1025230cg22 != null) {
                    c1025230cg22.LJII(null);
                    return;
                }
                return;
            }
            return;
        }
        C1025230cg2 c1025230cg23 = this.C2;
        if (c1025230cg23 == null || !c1025230cg23.LIZIZ) {
            return;
        }
        C1025260cg5.LIZLLL(c1025230cg23);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onReceiveDislikeAwemeEvent(C1351460lAD event) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onReceiveDislikeAwemeEvent(event);
        if (event.LIZIZ == 1) {
            boolean z = event.LIZ;
            if ((!z && FeedPinchService.INSTANCE.isPinchStableView(getActivity(), getEventType())) || (view = this.b2) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_r)) == null) {
                return;
            }
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onTabChangeEvent(C1008700cFN c1008700cFN) {
        C1025230cg2 c1025230cg2;
        super.onTabChangeEvent(c1008700cFN);
        if (c1008700cFN != null && Intrinsics.areEqual("FAMILIAR", c1008700cFN.LIZ) && !Intrinsics.areEqual("FAMILIAR", c1008700cFN.LIZIZ) && (c1025230cg2 = this.C2) != null && c1025230cg2.LIZIZ) {
            C1025260cg5.LIZLLL(c1025230cg2);
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.showLoadMoreError(e);
        if (C1023390cd4.LIZ && !(e instanceof NetworkNotAvailabeException)) {
            zJ(C243800q9.LIZ);
        } else {
            DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f11853d).show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onVideoPlayerEvent(X.C871930Y2i r6) {
        /*
            r5 = this;
            super.onVideoPlayerEvent(r6)
            boolean r0 = r5.isFirstPosition()
            r2 = 5
            r4 = 0
            r3 = 0
            if (r0 == 0) goto L7c
            if (r6 == 0) goto L44
            int r0 = r6.LIZJ
            if (r0 != r2) goto L42
            java.lang.String r1 = r6.LJ
            java.lang.String r0 = r5.getEventType()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics r1 = com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics.LIZ
            int r0 = r6.LJIIIIZZ
            r1.LJIIL(r0)
            int r0 = r6.LJIIIIZZ
            if (r0 != 0) goto L42
            long r0 = android.os.SystemClock.elapsedRealtime()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            boolean r0 = X.C1024980cfd.LIZIZ
            if (r0 != 0) goto L3d
            boolean r0 = X.C1024980cfd.LIZ
            if (r0 != 0) goto L3f
            java.lang.Long r0 = X.C1024980cfd.LJI
            if (r0 != 0) goto L3f
        L3d:
            X.C1024980cfd.LJI = r1
        L3f:
            X.C1024980cfd.LIZIZ()
        L42:
            java.lang.String r4 = r6.LJ
        L44:
            java.lang.String r0 = r5.getEventType()
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 == 0) goto L5f
            boolean r0 = r5.P2
            if (r0 == 0) goto L5f
            int r0 = r5.mCurrentPosition
            if (r0 != 0) goto L5f
            if (r6 == 0) goto L7b
            int r1 = r6.LIZJ
            r0 = 2
            if (r1 != r0) goto L61
            r5.P2 = r3
        L5f:
            if (r6 == 0) goto L7b
        L61:
            int r0 = r6.LIZJ
            if (r0 != r2) goto L7b
            X.1D4m r0 = X.C2254131D4m.LIZ
            r0.getClass()
            int r0 = X.C2254131D4m.LJIJI
            int r0 = r0 + 1
            X.C2254131D4m.LJIJI = r0
            com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar r0 = com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar.LIZ
            r0.getClass()
            int r0 = com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar.LJIIIIZZ
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar.LJIIIIZZ = r0
        L7b:
            return
        L7c:
            if (r6 == 0) goto L44
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel.onVideoPlayerEvent(X.0Y2i):void");
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadError(Exception exc) {
        QArchLiveData<Boolean> qArchLiveData;
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIILIIL();
        this.V2 = true;
        C1025020cfh c1025020cfh = (C1025020cfh) this.o3.getValue();
        if (c1025020cfh != null && (qArchLiveData = c1025020cfh.d) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
        IBootLandingService.LIZ.getClass();
        if (C1024480cep.LIZ() && C3) {
            LLLZZIL();
        }
        if (this.G2) {
            super.showLoadEmpty();
            DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f116154).show();
            if (C1024480cep.LIZ() && C3) {
                EventBusWrapper.post(new C1025180cfx());
            }
        } else {
            super.showLoadError(exc);
        }
        LLLZZ("FamiliarFullFeedFragmentPanel#showLoadError", false);
        C3 = false;
        C1024980cfd.LIZIZ();
        C19353610gt.LIZIZ("homepage_familiar");
    }

    @Override // X.InterfaceC1024630cf4
    public final void H81(int i, boolean z) {
        setCurrentItem(i, z);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        super.onLoadMoreResult(list, z);
    }

    public final void Eu(List<Aweme> list, boolean z) {
        if (list == null) {
            return;
        }
        this.H2 = false;
        super.onLoadMoreResult(list, z);
        this.H2 = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkCanPlay(Aweme aweme, int i) {
        if (super.checkCanPlay(aweme, i) && getUserVisibleHint()) {
            return true;
        }
        return false;
    }

    public final void LLLZZ(String str, boolean z) {
        FragmentActivity fragmentActivity;
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && abstractFeedAdapter.getCount() > 0 && !z) {
            return;
        }
        Activity activity = getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(fragmentActivity).Ol1(str, z);
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1023630cdS
    public final void onItemInserted(List<Aweme> list, int i) {
        if (list != null) {
            try {
                this.mAdapter.setData(list);
                this.mAdapter.notifyDataSetChanged();
                if (i == 0 && this.mAdapter.getCount() > 0) {
                    this.mViewPager.setCurrentItem(i);
                }
                super.onItemInserted(list, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fam7", "oitins20", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup layout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewStub viewStub;
        InterfaceC20637815iX interfaceC20637815iXLIZ;
        super.onViewCreated(view, bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Fragment fragment = getFragment();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1024630cf4.class, this, fragment);
        Fragment fragment2 = getFragment();
        c788130Up6.getClass();
        C788130Up6.LIZ(C118Y.class, this, fragment2);
        this.b2 = view;
        C3 = true;
        C1024440cel.LIZJ = false;
        ViewStub viewStub2 = null;
        if (!BaseMainPageExperimentHelper.LIZ() && (interfaceC20637815iXLIZ = C20637215iR.LIZ.LIZ()) != null) {
            layout = interfaceC20637815iXLIZ.getLayout();
        } else {
            layout = null;
        }
        this.g2 = layout;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_t);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n7b);
        } else {
            viewStub = null;
        }
        this.u2 = new C1024770cfI(viewStub);
        if (view != null) {
            viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ynr);
        }
        this.C2 = new C1025230cg2(viewStub2);
        this.mLoadMoreLayout.setLoadMoreWithEmptyStatusListener(new InterfaceC928370a9o() { // from class: X.0cfu
            @Override // X.InterfaceC928370a9o
            public final /* synthetic */ void Cc() {
            }

            @Override // X.InterfaceC928370a9o
            public final void onLoadMore() {
                C1025210cg0.LIZ(this.a.getEventType());
            }
        });
        LLLZZ("FamiliarFullFeedFragmentPanel#onViewCreated", false);
        this.mViewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel$viewPagerAddPageChangeListener$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FamiliarFullFeedFragmentPanel$viewPagerAddPageChangeListener$1$onPageSelected$1(i, null), 3, null);
            }
        });
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) throws InterruptedException {
        Integer numValueOf;
        int size;
        String aid;
        Aweme aweme;
        QArchLiveData<Boolean> qArchLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme count = ");
        Object obj = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C700290RSe.LIZ(StringBuilderCache.release(sb), "FamiliarFragmentPanel-onRefreshResult: ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRefreshResult refresh done: ");
        sb2.append(this.V2);
        C03I7.LIZ(StringBuilderCache.release(sb2));
        if (this.T2 && ((Boolean) FamiliarFeedDeteriorationColdLaunchExp.LIZ.getValue()).booleanValue()) {
            this.T2 = false;
            Thread.sleep(C171700eW.LIZ);
        }
        super.onRefreshResult(list, z);
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Aweme) it.next()).isFromFamiliarCache() == 0) {
                    this.V2 = true;
                    C1025020cfh c1025020cfh = (C1025020cfh) this.o3.getValue();
                    if (c1025020cfh != null && (qArchLiveData = c1025020cfh.d) != null) {
                        qArchLiveData.setValue(Boolean.TRUE);
                    }
                    if (list != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(aid) && Intrinsics.areEqual(aid, C1024940cfZ.LIZJ)) {
                        feedMobContext().LJIIJ(System.currentTimeMillis(), aid);
                        C1024940cfZ.LIZJ = null;
                    }
                }
            }
        }
        this.G2 = false;
        if (this.V2) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_familiar");
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            interfaceC20123613hnLIZJ.LJII(size);
            FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
            FeedDrawStatistics.LJII(0, false);
        }
        C2138108Jc.LIZ.clear();
        LLLZZ("FamiliarFullFeedFragmentPanel#onRefreshResult", true);
        this.mRefreshLayout.setCanTouch(true);
        this.mViewPager.setDisableScroll(false);
        IBootLandingService.LIZ.getClass();
        if (C1024480cep.LIZ() && C3) {
            LLLZZIL();
        }
        if (this.V2) {
            this.P2 = true;
            C3 = false;
        }
        C1349370l6q.onFeedVideoEvent(4, null);
        if (list != null && list.size() != 0) {
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            if (!(obj2 instanceof InterfaceC1102640egt)) {
                obj2 = null;
            }
            InterfaceC1102640egt interfaceC1102640egt = (InterfaceC1102640egt) obj2;
            if (interfaceC1102640egt != null && true == interfaceC1102640egt.LJI()) {
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                if (obj3 == null) {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("inject not found: ");
                    sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                    campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                }
                if (obj3 instanceof InterfaceC1102640egt) {
                    obj = obj3;
                }
                InterfaceC1102640egt interfaceC1102640egt2 = (InterfaceC1102640egt) obj;
                if (interfaceC1102640egt2 != null) {
                    interfaceC1102640egt2.LJIIJJI(new C1025390cgI("friend_moment"));
                }
            }
        }
        IMProxy.get().getFeedService().Z("FAMILIAR");
    }

    @Override // X.C1231970i3U
    public final void LLLLLILLIL(final AbstractFeedAdapter abstractFeedAdapter, Handler handler, int i) {
        if (ElseTabPreloadExp.LIZ()) {
            if (C1024130ceG.h.LJIJJLI()) {
                Trace.beginSection("preloadViewHolder:Familiar");
                if (handler != null) {
                    handler.postDelayed(new Runnable() { // from class: X.0cfs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractFeedAdapter abstractFeedAdapter2;
                            if (!this.a.b1 && (abstractFeedAdapter2 = abstractFeedAdapter) != null) {
                                abstractFeedAdapter2.LJJLIIIJLJLI(0);
                            }
                        }
                    }, ((Number) ElseTabPreloadDurationExp.LIZ.getValue()).longValue());
                }
            } else {
                Trace.beginSection("preloadViewHolder:Familiar cache");
                if (handler != null) {
                    handler.post(new Runnable() { // from class: X.0cft
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractFeedAdapter abstractFeedAdapter2;
                            if (!this.a.b1 && (abstractFeedAdapter2 = abstractFeedAdapter) != null) {
                                abstractFeedAdapter2.LJJLIIIJLJLI(0);
                            }
                        }
                    });
                }
            }
            Trace.endSection();
            return;
        }
        super.LLLLLILLIL(abstractFeedAdapter, handler, i);
    }
}
