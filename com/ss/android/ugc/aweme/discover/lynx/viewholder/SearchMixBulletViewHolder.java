package com.ss.android.ugc.aweme.discover.lynx.viewholder;

import X.AbstractC1023460cdB;
import X.AbstractC881080Yad;
import X.AbstractC881410YbA;
import X.C012A;
import X.C013S;
import X.C09CR;
import X.C0VSS;
import X.C0Y9X;
import X.C0YE9;
import X.C0YN2;
import X.C0YN4;
import X.C0YQD;
import X.C1053310dPK;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1340520ksZ;
import X.C16EO;
import X.C1EIE;
import X.C867320XtX;
import X.C867370Xtc;
import X.C867490Xto;
import X.C877220YMr;
import X.C878160YQh;
import X.C881540YbN;
import X.C882290Yca;
import X.C889100YnZ;
import X.C889140Ynd;
import X.C889150Yne;
import X.C889190Yni;
import X.C889280Ynr;
import X.C889320Ynv;
import X.C889330Ynw;
import X.C889360Ynz;
import X.C889680YoV;
import X.C890080Yp9;
import X.C890450Ypk;
import X.C895330Yxc;
import X.C899260Z9l;
import X.InterfaceC1178520gfH;
import X.InterfaceC1341470ku6;
import X.InterfaceC2295661Emf;
import X.InterfaceC537170KvI;
import X.InterfaceC861170Xjc;
import X.InterfaceC867350Xta;
import X.InterfaceC868510XvS;
import X.InterfaceC873680Y9b;
import X.InterfaceC886080Yih;
import X.InterfaceC886170Yiq;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC888830Yn8;
import X.InterfaceC889030YnS;
import X.InterfaceC889160Ynf;
import X.InterfaceC889180Ynh;
import X.InterfaceC889340Ynx;
import X.InterfaceC889500YoD;
import X.InterfaceC892700YtN;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.discover.absettings.SearchLynxActiveEventFixExperiment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchUseSyncFlush;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardRecommendForUnQuickCardModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDeprecateAutoPlayWhiteListExperiment;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.bytesync.BytesyncStreamDataManager;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public final class SearchMixBulletViewHolder extends AbsSearchViewHolder implements InterfaceC892700YtN, InterfaceC887450Yku, InterfaceC886080Yih, InterfaceC2295661Emf, InterfaceC888830Yn8, IPatchSupportedViewHolder, InterfaceC889030YnS {
    public static long S;
    public static final /* synthetic */ int T = 0;
    public SearchRecomWordModel A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final Lazy F;
    public final NextLiveData<Integer> G;
    public final AObjectS159S0100000_21 H;
    public final C889150Yne I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Integer> f9413J;
    public final AObjectS159S0100000_21 K;
    public StaggerRecommendWordsBlock L;
    public QUIManager M;
    public C867320XtX N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9414O;
    public final Lazy P;
    public final C889140Ynd Q;
    public final Lazy R;
    public final RecyclerView h;
    public final InterfaceC889500YoD i;
    public final View j;
    public final AbstractC1023460cdB<?, ?> k;
    public InterfaceC861170Xjc l;

    /* renamed from: m, reason: collision with root package name */
    public SearchBackgroundConfig f9415m;
    public final Fragment n;
    public InterfaceC868510XvS o;
    public DynamicCardData p;
    public int q;
    public final IAwemeService r;
    public CollectActionPresenter s;

    /* renamed from: t, reason: collision with root package name */
    public final IAwemeCollectEventDispatcher f9416t;
    public Function0<Unit> u;
    public final Lazy v;
    public final Lazy w;
    public boolean x;
    public BulletContainerView y;
    public SearchResultParam z;

    public SearchMixBulletViewHolder() {
        throw null;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLL() {
    }

    @Override // X.InterfaceC886250Yiy
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLIL() {
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLJLJLL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLLLLLLZIL(BaseFlowFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPositionChanged(int i, DynamicPatch dynamicPatch) {
        IPatchSupportedViewHolder.CC.$default$onPositionChanged(this, i, dynamicPatch);
    }

    @Override // X.InterfaceC2295661Emf
    public final void z0(Trigger trigger) {
    }

    @Override // X.InterfaceC888890YnE
    public final InterfaceC861170Xjc E0() {
        return this.l;
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        return this.z;
    }

    @Override // X.InterfaceC892700YtN
    public final AbstractC1023460cdB<?, ?> getModel() {
        return this.k;
    }

    @Override // X.InterfaceC892700YtN
    public final SearchBackgroundConfig getSearchBgConfig() {
        return this.f9415m;
    }

    @Override // X.InterfaceC886250Yiy
    public final boolean isAttached() {
        return this.E;
    }

    @Override // X.InterfaceC886250Yiy
    public final int LJIIZILJ() {
        return getLayoutPosition();
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.InterfaceC892700YtN
    public final ItemMobParam a() {
        return LJJJIL();
    }

    @Override // X.InterfaceC889030YnS
    public final View o() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.w.getValue();
    }

    @Override // X.InterfaceC886080Yih
    public final int LLLLLL() {
        if (getLayoutPosition() != -1) {
            return getLayoutPosition();
        }
        return this.B;
    }

    @Override // X.InterfaceC888830Yn8
    public final void P1() {
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            searchBulletDelegateW2.onDestroy();
        }
    }

    @Override // X.InterfaceC886080Yih
    public final String getAlaSrc() {
        DynamicCardData dynamicCardData = this.p;
        if (dynamicCardData != null) {
            return dynamicCardData.getAlaSrc();
        }
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final String getCardIdInOut() {
        DynamicCardData dynamicCardData = this.p;
        if (dynamicCardData != null) {
            return dynamicCardData.getCardIdInOut();
        }
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final Integer getDocType() {
        DynamicCardData dynamicCardData = this.p;
        if (dynamicCardData != null) {
            return Integer.valueOf(dynamicCardData.getDocType());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void resumePlayAfterPatch() {
        a0 a0Var = this.e;
        if (a0Var != null) {
            a0Var.LJI(true);
        }
    }

    public final SearchDynamicPatch v2() {
        DynamicCardData dynamicCardData = this.p;
        if (dynamicCardData != null) {
            return dynamicCardData.getDynamicPatch();
        }
        return null;
    }

    public final SearchBulletDelegate w2() {
        return (SearchBulletDelegate) this.v.getValue();
    }

    public final Integer z2() {
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            return Integer.valueOf(searchBulletDelegateW2.b);
        }
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final PopularRecommendConfig LJJJJZ() {
        SearchDynamicPatch dynamicPatch;
        Data data;
        DynamicCardData dynamicCardData = this.p;
        if (dynamicCardData != null && (dynamicPatch = dynamicCardData.getDynamicPatch()) != null && (data = dynamicPatch.getData()) != null) {
            return data.getPopularRecommendConfig();
        }
        return null;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLI() {
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            searchBulletDelegateW2.LJLILLLLZI();
        }
        SearchBulletDelegate searchBulletDelegateW22 = w2();
        if (searchBulletDelegateW22 != null) {
            searchBulletDelegateW22.LJLJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final Boolean hasLynxLoaded() {
        boolean zLJJIJIIJIL;
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            zLJJIJIIJIL = searchBulletDelegateW2.LJJIJIIJIL();
        } else {
            zLJJIJIIJIL = false;
        }
        return Boolean.valueOf(zLJJIJIIJIL);
    }

    @Override // X.InterfaceC887500Ykz
    public final void onViewRecycled() throws JSONException {
        QUIManager qUIManager;
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            searchBulletDelegateW2.onViewRecycled();
        }
        if (SearchStaggerRecommendQuickExp.LIZ() && (qUIManager = this.M) != null) {
            qUIManager.unbind(StaggerCardRecommendForUnQuickCardModule.class);
        }
    }

    @Override // X.InterfaceC886080Yih
    public final Aweme getAweme() {
        List<Aweme> awemeList;
        int size;
        SearchDynamicPatch searchDynamicPatchV2 = v2();
        if (searchDynamicPatchV2 != null) {
            awemeList = searchDynamicPatchV2.getAwemeList();
        } else {
            awemeList = null;
        }
        int i = this.q;
        if (awemeList != null) {
            size = awemeList.size();
        } else {
            size = 0;
        }
        if (i >= size || awemeList == null) {
            return null;
        }
        return awemeList.get(this.q);
    }

    public final InterfaceC889180Ynh x2() {
        String simpleName;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        InterfaceC889180Ynh interfaceC889180Ynh = (InterfaceC889180Ynh) C0YN2.LIZIZ(itemView, InterfaceC889180Ynh.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchComponent: ");
        if (interfaceC889180Ynh != null) {
            simpleName = interfaceC889180Ynh.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append(" rank: ");
        sb.append(j2());
        sb.append(' ');
        StringBuilderCache.release(sb);
        return interfaceC889180Ynh;
    }

    public final void H2() {
        a0 a0Var;
        SearchResultActivity searchResultActivity;
        SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(i2());
        InterfaceC873680Y9b interfaceC873680Y9bLl1 = null;
        if (searchImmersiveHelperLIZ != null) {
            interfaceC873680Y9bLl1 = searchImmersiveHelperLIZ.ll1();
        }
        if (j2() == 0 && interfaceC873680Y9bLl1 != null) {
            interfaceC873680Y9bLl1.releaseMedia();
        }
        InterfaceC889180Ynh interfaceC889180YnhX2 = x2();
        if ((interfaceC889180YnhX2 == null || interfaceC889180YnhX2.n2() == null) && (a0Var = this.e) != null) {
            a0Var.LJIJJ((ScrollStateObserver) this.F.getValue());
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.LLLII(this.I);
        }
        this.f9413J.removeObserver(this.K);
        SearchMediaCenter.LIZ.LJIJ(this.Q);
    }

    @Override // X.InterfaceC886080Yih
    public final C877220YMr LJJJLZIJ() {
        Aweme aweme = getAweme();
        if (aweme == null) {
            return null;
        }
        Lazy<Double> lazy = SearchBaseVideoStaggerViewHolder.S;
        Triple tripleLIZ = C867490Xto.LIZ(aweme);
        return new C877220YMr(Integer.valueOf(((Number) tripleLIZ.getFirst()).intValue()), Integer.valueOf(((Number) tripleLIZ.getSecond()).intValue()), Float.valueOf(DualColumnCoverStyleUi.LIZLLL(((Number) tripleLIZ.getThird()).floatValue())));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // X.InterfaceC886080Yih
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIIJ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r5 = r6.v2()
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            r4 = 0
            if (r0 == 0) goto L5b
            r3 = r5
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r3 = (com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData) r3
            if (r3 == 0) goto L5c
            int r0 = r3.getDoubleColumnLayoutType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L16:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[doubleColumnLayoutType] type:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " dynamicPatch:"
            r1.append(r0)
            if (r5 == 0) goto L59
            int r0 = r5.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L31:
            r1.append(r0)
            java.lang.String r0 = " dynamicCardData:"
            r1.append(r0)
            if (r3 == 0) goto L43
            int r0 = r3.hashCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L43:
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto L5e
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L5e
            r0 = 1
            return r0
        L59:
            r0 = r4
            goto L31
        L5b:
            r3 = r4
        L5c:
            r2 = r4
            goto L16
        L5e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder.LJJLIIJ():boolean");
    }

    public final void D2() {
        ScrollStateObserver scrollStateObserverN2;
        InterfaceC873680Y9b interfaceC873680Y9bLJIIJ;
        SearchResultActivity searchResultActivity;
        InterfaceC889180Ynh interfaceC889180YnhX2 = x2();
        String simpleName = null;
        if (interfaceC889180YnhX2 != null) {
            scrollStateObserverN2 = interfaceC889180YnhX2.n2();
        } else {
            scrollStateObserverN2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchElementScrollStateObserver ");
        if (scrollStateObserverN2 != null) {
            simpleName = scrollStateObserverN2.getClass().getSimpleName();
        }
        sb.append(simpleName);
        sb.append(" rank:");
        sb.append(j2());
        StringBuilderCache.release(sb);
        if (scrollStateObserverN2 != null && SearchDeprecateAutoPlayWhiteListExperiment.LIZ()) {
            boolean z = scrollStateObserverN2 instanceof C0Y9X;
            scrollStateObserverN2.d = (ScrollStateObserver) this.F.getValue();
        } else {
            a0 a0Var = this.e;
            if (a0Var != null) {
                a0Var.LJIJI((ScrollStateObserver) this.F.getValue());
            }
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.e(this.I);
        }
        this.f9413J.observe(i2(), this.K);
        InterfaceC889180Ynh interfaceC889180YnhX22 = x2();
        if (interfaceC889180YnhX22 != null && (interfaceC873680Y9bLJIIJ = interfaceC889180YnhX22.LJIIJ()) != null) {
            this.Q.a = new WeakReference<>(interfaceC873680Y9bLJIIJ);
        }
        SearchMediaCenter.LIZ.LJIILJJIL(this.Q);
    }

    @Override // X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        this.l = interfaceC861170Xjc;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void onSSRPatchUpdate(Map<String, Object> data) {
        IKitViewService iKitViewService;
        Intrinsics.checkNotNullParameter(data, "data");
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null && (iKitViewService = searchBulletDelegateW2.q) != null) {
            iKitViewService.updateData(data);
        }
    }

    public final Aweme u2(int i) {
        List<Aweme> awemeList;
        SearchDynamicPatch searchDynamicPatchV2 = v2();
        if (searchDynamicPatchV2 != null && (awemeList = searchDynamicPatchV2.getAwemeList()) != null) {
            return (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
        SearchDynamicPatch searchDynamicPatchV2 = v2();
        if (searchDynamicPatchV2 != null && t2(searchDynamicPatchV2)) {
            H2();
        }
        this.G.removeObserver(this.H);
        Function0<Unit> function0 = this.u;
        if (function0 != null) {
            function0.invoke();
        }
        this.C = 1;
        this.E = false;
    }

    public final boolean t2(SearchDynamicPatch searchDynamicPatch) {
        if (C013S.LIZ) {
            if ((C882290Yca.LIZIZ(searchDynamicPatch) || SearchDeprecateAutoPlayWhiteListExperiment.LIZ()) && this.D) {
                return true;
            }
            return false;
        }
        if (C882290Yca.LIZIZ(searchDynamicPatch)) {
            return true;
        }
        if (SearchDeprecateAutoPlayWhiteListExperiment.LIZ() && this.D) {
            return true;
        }
        return false;
    }

    @Subscribe
    public final void updatePlayObserverPros(C889280Ynr event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        Integer numZ2 = z2();
        if (numZ2 != null && i == numZ2.intValue() && !(z = event.LIZIZ)) {
            this.D = z;
            a0 a0Var = this.e;
            if (a0Var != null) {
                a0Var.LJIJJ((ScrollStateObserver) this.F.getValue());
            }
            a0 a0Var2 = this.e;
            if (a0Var2 != null) {
                a0Var2.LJIILL();
            }
        }
    }

    public final void A2(C889360Ynz c889360Ynz) {
        String strOptString;
        final Aweme awemeU2 = u2(c889360Ynz.LIZIZ);
        String str = "";
        if (awemeU2 != null) {
            String aid = awemeU2.getAid();
            if (aid == null) {
                aid = "";
                if (awemeU2 == null) {
                    return;
                }
            }
            if (Intrinsics.areEqual(aid, c889360Ynz.LIZ)) {
                CollectHelper collectHelper = new CollectHelper(getContext(), c889360Ynz.LJ);
                collectHelper.LIZJ = awemeU2;
                CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
                this.s = collectActionPresenter;
                Intrinsics.checkNotNull(collectActionPresenter);
                JSONObject jSONObject = c889360Ynz.LJFF;
                if (jSONObject != null && (strOptString = jSONObject.optString("enter_from")) != null) {
                    str = strOptString;
                }
                collectActionPresenter.setEnterFrom(str);
                CollectActionPresenter collectActionPresenter2 = this.s;
                Intrinsics.checkNotNull(collectActionPresenter2);
                collectActionPresenter2.setShowCollectToast(false);
                CollectActionPresenter collectActionPresenter3 = this.s;
                Intrinsics.checkNotNull(collectActionPresenter3);
                collectActionPresenter3.setShowUnCollectToast(false);
                collectHelper.LIZ(awemeU2, new ALambdaS546S0200000_21(awemeU2, this, 39));
                CollectActionPresenter collectActionPresenter4 = this.s;
                if (collectActionPresenter4 != null) {
                    collectActionPresenter4.LJJ(new InterfaceC1341470ku6() { // from class: X.0YcF
                        @Override // X.InterfaceC1341470ku6
                        public final void onCollectSuccess(BaseResponse response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                        }

                        @Override // X.InterfaceC1341470ku6
                        public final void onCollectFailed(Exception e) {
                            IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
                            Intrinsics.checkNotNullParameter(e, "e");
                            IAwemeService iAwemeService = this.r;
                            Aweme aweme = awemeU2;
                            int i = !aweme.isCollected() ? 1 : 0;
                            if (awemeU2.isCollected()) {
                                collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
                            } else {
                                collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
                            }
                            iAwemeService.LJIILL(aweme, i, collectEventReason);
                        }
                    });
                }
            }
        }
    }

    @Subscribe
    public final void onSearchCardStatusEvent(C889680YoV event) throws JSONException {
        List<Aweme> awemeList;
        List<Aweme> awemeList2;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchDynamicPatch searchDynamicPatchV2 = v2();
        String alaSrc = null;
        if (searchDynamicPatchV2 != null && (awemeList = searchDynamicPatchV2.getAwemeList()) != null && !awemeList.isEmpty()) {
            if (searchDynamicPatchV2 != null && (awemeList2 = searchDynamicPatchV2.getAwemeList()) != null) {
                for (Aweme aweme : awemeList2) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, event.LIZ)) {
                        G2(event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL);
                    }
                }
                return;
            }
            return;
        }
        C890450Ypk c890450Ypk = C890450Ypk.LIZ;
        DynamicCardData dynamicCardData = this.p;
        if (dynamicCardData != null) {
            alaSrc = dynamicCardData.getAlaSrc();
        }
        c890450Ypk.onSearchCardStatusEvent(alaSrc, event, w2());
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.L;
        if (staggerRecommendWordsBlock != null) {
            staggerRecommendWordsBlock.LJII();
        }
        EventBusWrapper.register(this);
        SearchDynamicPatch searchDynamicPatchV2 = v2();
        if (searchDynamicPatchV2 != null && t2(searchDynamicPatchV2)) {
            D2();
        }
        this.G.observe(i2(), this.H);
        Aweme awemeU2 = u2(this.q);
        if (awemeU2 != null) {
            FragmentActivity fragmentActivityI2 = i2();
            String aid = awemeU2.getAid();
            if (aid != null) {
                this.u = this.f9416t.LIZIZ(aid, new C1EIE() { // from class: X.0YnX
                    @Override // X.C1EIE
                    public final void K(String awemeId, boolean z) throws JSONException {
                        String str;
                        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                        Aweme awemeById = this.a.r.getAwemeById(awemeId);
                        if (awemeById != null) {
                            if (z) {
                                str = "video_collect";
                            } else {
                                str = "video_collect_cancel";
                            }
                            SearchMixBulletViewHolder searchMixBulletViewHolder = this.a;
                            String aid2 = awemeById.getAid();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("is_collected", z ? 1 : 0);
                            jSONObject.put("album_id", C1695730u7U.LJIIZILJ(awemeById));
                            searchMixBulletViewHolder.G2(aid2, str, "general", jSONObject);
                        }
                    }
                }, fragmentActivityI2);
            }
        }
        this.E = true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C0YE9 event) {
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        SearchDynamicPatch searchDynamicPatchV2 = v2();
        Object obj = null;
        if (searchDynamicPatchV2 != null && (awemeList = searchDynamicPatchV2.getAwemeList()) != null) {
            Iterator<T> it = awemeList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                    obj = next;
                    break;
                }
            }
            Aweme aweme = (Aweme) obj;
            if (aweme != null) {
                int i = event.LIZIZ;
                Integer numZ2 = z2();
                if (numZ2 != null && i == numZ2.intValue() && TextUtils.equals(event.LIZ, aweme.getAid())) {
                    C1340520ksZ.LIZ(getContext(), aweme);
                }
            }
        }
    }

    @Subscribe
    public final void onOpenSearchSharePanelEvent(C889330Ynw event) {
        InterfaceC889160Ynf interfaceC889160Ynf;
        InterfaceC889160Ynf interfaceC889160Ynf2;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        this.q = i;
        Aweme awemeU2 = u2(i);
        if (awemeU2 != null && Intrinsics.areEqual(awemeU2.getAid(), event.LIZ)) {
            LJJJIL().LJIL(AFLambdaS353S0000000_1.get$arr$(135));
            JSONObject jSONObject = event.LIZLLL;
            if (jSONObject != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(next, string);
                }
                LJJJIL().LJJIIJZLJL = linkedHashMap;
            }
            C878160YQh.LIZ.LIZ(LJJJIL());
            if (Intrinsics.areEqual(event.LJ, "social")) {
                InterfaceC868510XvS interfaceC868510XvS = this.o;
                if ((interfaceC868510XvS instanceof InterfaceC889160Ynf) && (interfaceC889160Ynf2 = (InterfaceC889160Ynf) interfaceC868510XvS) != null) {
                    interfaceC889160Ynf2.LJFF(event.LIZLLL, awemeU2);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(event.LJ, "") && !Intrinsics.areEqual(event.LJ, LiveAudienceAvatarConfig.DEFAULT)) {
                return;
            }
            InterfaceC868510XvS interfaceC868510XvS2 = this.o;
            if (!(interfaceC868510XvS2 instanceof InterfaceC889160Ynf) || (interfaceC889160Ynf = (InterfaceC889160Ynf) interfaceC868510XvS2) == null) {
                return;
            }
            interfaceC889160Ynf.LJII(event.LIZLLL, awemeU2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081 A[Catch: JSONException -> 0x008c, TryCatch #0 {JSONException -> 0x008c, blocks: (B:13:0x002d, B:14:0x0033, B:16:0x0037, B:38:0x0075, B:40:0x0081, B:41:0x0085, B:19:0x0040, B:28:0x005b, B:22:0x0049, B:33:0x0068, B:25:0x0052, B:30:0x005f, B:35:0x006c), top: B:55:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSearchCardStatusChanged(X.C889360Ynz r12) {
        /*
            r11 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r1 = r12.LJ
            java.lang.String r0 = "general"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L10
            return
        L10:
            int r0 = r12.LIZIZ
            r11.q = r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.u2(r0)
            java.lang.String r7 = ""
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.getAid()
            if (r1 != 0) goto L25
            r1 = r7
            if (r0 == 0) goto Lb6
        L25:
            java.lang.String r0 = r12.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r12.LIZLLL     // Catch: org.json.JSONException -> L8c
            int r0 = r1.hashCode()     // Catch: org.json.JSONException -> L8c
            switch(r0) {
                case -1618328215: goto L37;
                case -1318817434: goto L40;
                case -1254239756: goto L49;
                case -829654157: goto L52;
                case 795146757: goto L5f;
                case 1301523984: goto L6c;
                default: goto L36;
            }     // Catch: org.json.JSONException -> L8c
        L36:
            return
        L37:
            java.lang.String r0 = "video_digg"
            boolean r0 = r1.equals(r0)     // Catch: org.json.JSONException -> L8c
            if (r0 != 0) goto L75
            return
        L40:
            java.lang.String r0 = "video_collect"
            boolean r0 = r1.equals(r0)     // Catch: org.json.JSONException -> L8c
            if (r0 != 0) goto L5b
            return
        L49:
            java.lang.String r0 = "comment_digg_cancel"
            boolean r0 = r1.equals(r0)     // Catch: org.json.JSONException -> L8c
            if (r0 != 0) goto L68
            return
        L52:
            java.lang.String r0 = "video_collect_cancel"
            boolean r0 = r1.equals(r0)     // Catch: org.json.JSONException -> L8c
            if (r0 != 0) goto L5b
            return
        L5b:
            r11.A2(r12)     // Catch: org.json.JSONException -> L8c
            return
        L5f:
            java.lang.String r0 = "comment_digg"
            boolean r0 = r1.equals(r0)     // Catch: org.json.JSONException -> L8c
            if (r0 != 0) goto L68
            return
        L68:
            r11.C2(r12)     // Catch: org.json.JSONException -> L8c
            return
        L6c:
            java.lang.String r0 = "video_digg_cancel"
            boolean r0 = r1.equals(r0)     // Catch: org.json.JSONException -> L8c
            if (r0 != 0) goto L75
            return
        L75:
            X.0YAL r2 = r11.k2()     // Catch: org.json.JSONException -> L8c
            com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate r1 = r11.w2()     // Catch: org.json.JSONException -> L8c
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r0 = r11.p     // Catch: org.json.JSONException -> L8c
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r0 = r0.getDynamicPatch()     // Catch: org.json.JSONException -> L8c
        L85:
            r2.LIZ(r1, r0, r12)     // Catch: org.json.JSONException -> L8c
            goto L8b
        L89:
            r0 = 0
            goto L85
        L8b:
            return
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ly.vie.sea195"
            java.lang.String r2 = "oseacarstacha1"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0KvI r2 = r12.LJI
            if (r2 == 0) goto La4
            r1 = 0
            java.lang.String r0 = r4.getMessage()
            r2.onFailed(r1, r0)
        La4:
            com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.0Ynx> r5 = r12.LJII
            if (r5 == 0) goto Lb6
            r6 = 0
            java.lang.String r0 = r4.getMessage()
            if (r0 == 0) goto Lb0
            r7 = r0
        Lb0:
            r8 = 0
            r9 = 4
            r10 = r8
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.viewholder.SearchMixBulletViewHolder.onSearchCardStatusChanged(X.0Ynz):void");
    }

    public final void C2(C889360Ynz c889360Ynz) throws JSONException {
        String aid;
        JSONObject jSONObject;
        InterfaceC889160Ynf interfaceC889160Ynf;
        Aweme awemeU2 = u2(c889360Ynz.LIZIZ);
        if (awemeU2 == null || (aid = awemeU2.getAid()) == null) {
            aid = "";
            if (awemeU2 == null) {
                return;
            }
        }
        if (Intrinsics.areEqual(aid, c889360Ynz.LIZ)) {
            JSONObject jSONObject2 = new JSONObject();
            if (DiggNotCheckLoginExperiment.LJ()) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                String str = c889360Ynz.LJ;
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", aid);
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
                AccountProxyService.showLogin(currentActivity, str, "click_like", c0vss.LIZ);
                jSONObject2.put("is_digged", awemeU2.getUserDigg());
                InterfaceC537170KvI interfaceC537170KvI = c889360Ynz.LJI;
                if (interfaceC537170KvI != null) {
                    interfaceC537170KvI.onSuccess(jSONObject2);
                }
                CompletionBlock<InterfaceC889340Ynx> completionBlock = c889360Ynz.LJII;
                if (completionBlock != null) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC889340Ynx.class));
                    ((InterfaceC889340Ynx) xBaseModelCreateXModel).set_digg(Integer.valueOf(awemeU2.getUserDigg()));
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
                G2(aid, c889360Ynz.LIZLLL, c889360Ynz.LJ, jSONObject2);
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(getContext())) {
                DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            } else if (this.o != null && (jSONObject = c889360Ynz.LJFF) != null) {
                String strOptString = jSONObject.optString("cid");
                Comment comment = new Comment();
                comment.setCid(strOptString);
                comment.setAwemeId(aid);
                boolean z = false;
                if (TextUtils.equals(c889360Ynz.LIZLLL, "comment_digg")) {
                    comment.setUserDigged(0);
                } else {
                    comment.setUserDigged(1);
                }
                int iOptInt = jSONObject.optInt("block_digg_event", 0);
                InterfaceC868510XvS interfaceC868510XvS = this.o;
                if ((interfaceC868510XvS instanceof InterfaceC889160Ynf) && (interfaceC889160Ynf = (InterfaceC889160Ynf) interfaceC868510XvS) != null) {
                    int adapterPosition = getAdapterPosition();
                    if (iOptInt == 1) {
                        z = true;
                    }
                    interfaceC889160Ynf.LJIIIIZZ(awemeU2, comment, adapterPosition, z);
                }
                jSONObject2.put("is_digged", 1);
                InterfaceC537170KvI interfaceC537170KvI2 = c889360Ynz.LJI;
                if (interfaceC537170KvI2 != null) {
                    interfaceC537170KvI2.onSuccess(jSONObject2);
                }
                CompletionBlock<InterfaceC889340Ynx> completionBlock2 = c889360Ynz.LJII;
                if (completionBlock2 != null) {
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC889340Ynx.class));
                    ((InterfaceC889340Ynx) xBaseModelCreateXModel2).set_digg(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    return;
                }
                return;
            }
            jSONObject2.put("is_digged", awemeU2.getUserDigg());
            InterfaceC537170KvI interfaceC537170KvI3 = c889360Ynz.LJI;
            if (interfaceC537170KvI3 != null) {
                interfaceC537170KvI3.onSuccess(jSONObject2);
            }
            CompletionBlock<InterfaceC889340Ynx> completionBlock3 = c889360Ynz.LJII;
            if (completionBlock3 != null) {
                XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC889340Ynx.class));
                ((InterfaceC889340Ynx) xBaseModelCreateXModel3).set_digg(Integer.valueOf(awemeU2.getUserDigg()));
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
            }
            G2(aid, c889360Ynz.LIZLLL, c889360Ynz.LJ, jSONObject2);
        }
    }

    @Subscribe
    public final void onOpenSearchCommentPanelEvent(C889320Ynv event) throws NumberFormatException {
        Aweme awemeU2;
        List<User> likeList;
        long j;
        String strOptString;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        this.q = event.LIZJ;
        if (TextUtils.equals(String.valueOf(z2()), event.LIZIZ) && (awemeU2 = u2(event.LIZJ)) != null && Intrinsics.areEqual(awemeU2.getAid(), event.LIZ)) {
            LJJJIL().LJIL(AFLambdaS353S0000000_1.get$arr$(134));
            JSONObject jSONObject = event.LJFF;
            if (jSONObject != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(next, string);
                }
                LJJJIL().LJJIIJZLJL = linkedHashMap;
            }
            C878160YQh.LIZ.LIZ(LJJJIL());
            DynamicCardData dynamicCardData = this.p;
            String strOptString2 = null;
            if (dynamicCardData != null) {
                likeList = dynamicCardData.getLikeList();
            } else {
                likeList = null;
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLIILII();
            try {
                JSONObject jSONObject2 = event.LJFF;
                if (jSONObject2 == null || (strOptString = jSONObject2.optString("comment_show_time")) == null) {
                    strOptString = "0";
                }
                j = Long.parseLong(strOptString);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.vie.sea195", "oopseacom1pane", "java/lang/NumberFormatException", ProfileManager.VERSION);
                j = 0;
            }
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("aweme_first_frame_time", Long.valueOf(j)));
            if (TextUtils.isEmpty(event.LIZLLL)) {
                InterfaceC868510XvS interfaceC868510XvS = this.o;
                if (interfaceC868510XvS != null) {
                    View view = this.itemView;
                    JSONObject jSONObject3 = event.LJFF;
                    if (jSONObject3 != null) {
                        strOptString2 = jSONObject3.optString("enter_method");
                    }
                    interfaceC868510XvS.LJJIIJ(view, awemeU2, false, strOptString2, mapMutableMapOf);
                    return;
                }
                return;
            }
            Comment comment = new Comment();
            C1053310dPK c1053310dPK = new C1053310dPK();
            c1053310dPK.LIZ = "click_outer_comment";
            comment.setCid(event.LIZLLL);
            mapMutableMapOf.put("comment_mob_by_out", new CommentMobParameters(c1053310dPK));
            InterfaceC868510XvS interfaceC868510XvS2 = this.o;
            if (interfaceC868510XvS2 == null) {
                return;
            }
            JSONObject jSONObject4 = event.LJFF;
            if (jSONObject4 != null) {
                strOptString2 = jSONObject4.optString("enter_method");
            }
            interfaceC868510XvS2.LIZLLL(awemeU2, likeList, comment, strOptString2, mapMutableMapOf);
        }
    }

    public final void F2(int i, boolean z) {
        final InterfaceC873680Y9b interfaceC873680Y9bLl1;
        final boolean z2;
        SearchBulletDelegate searchBulletDelegateW2;
        SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(i2());
        if (searchImmersiveHelperLIZ != null) {
            interfaceC873680Y9bLl1 = searchImmersiveHelperLIZ.ll1();
        } else {
            interfaceC873680Y9bLl1 = null;
        }
        if (j2() == 0 && interfaceC873680Y9bLl1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.C == i && ((!z && z2) || SearchLynxActiveEventFixExperiment.LIZ())) {
            return;
        }
        this.C = i;
        if (i != 0) {
            if (i == 1 && (searchBulletDelegateW2 = w2()) != null) {
                searchBulletDelegateW2.LJJZZI("didResignActive", new JSONObject());
                return;
            }
            return;
        }
        SearchBulletDelegate searchBulletDelegateW22 = w2();
        if (searchBulletDelegateW22 != null) {
            searchBulletDelegateW22.LJJZZI("didBecomeActive", new JSONObject());
        }
        Runnable runnable = new Runnable() { // from class: X.0Ynb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z2) {
                    SearchMixBulletViewHolder searchMixBulletViewHolder = this;
                    InterfaceC873680Y9b interfaceC873680Y9b = interfaceC873680Y9bLl1;
                    searchMixBulletViewHolder.getClass();
                    SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                    SearchMediaCenter.LIZLLL(searchMixBulletViewHolder.Q);
                    InterfaceC889500YoD interfaceC889500YoD = searchMixBulletViewHolder.i;
                    if (interfaceC889500YoD != null) {
                        interfaceC889500YoD.LJII(interfaceC873680Y9b);
                        return;
                    }
                    return;
                }
                SearchMixBulletViewHolder searchMixBulletViewHolder2 = this;
                int i2 = SearchMixBulletViewHolder.T;
                searchMixBulletViewHolder2.getClass();
                SearchMediaCenter searchMediaCenter2 = SearchMediaCenter.LIZ;
                SearchMediaCenter.LIZLLL(searchMixBulletViewHolder2.Q);
                InterfaceC889500YoD interfaceC889500YoD2 = searchMixBulletViewHolder2.i;
                if (interfaceC889500YoD2 == null) {
                    return;
                }
                interfaceC889500YoD2.LJII(null);
            }
        };
        if (C012A.LIZ) {
            Lazy lazy = SearchTools.LIZ;
            SearchTools.LJIIJJI().post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0YnZ] */
    @Override // X.InterfaceC889030YnS
    public final void V0(View view, boolean z) {
        SearchRecomWordModel searchRecomWordModel;
        Intrinsics.checkNotNullParameter(view, "view");
        final View viewLIZIZ = C0YN4.LIZIZ(view);
        if (viewLIZIZ instanceof BulletWrapperView) {
            BulletWrapperView bulletWrapperView = (BulletWrapperView) viewLIZIZ;
            View view2 = bulletWrapperView.c;
            if (view2 != null && view2.getVisibility() == 0) {
                return;
            }
            BulletContainerView bulletContainerView = this.y;
            if (bulletContainerView != null) {
                bulletWrapperView.LIZJ(bulletContainerView);
                Context context = bulletWrapperView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                bulletWrapperView.LIZIZ(bulletContainerView, context);
            }
            if (SearchStaggerRecommendQuickExp.LIZ()) {
                if (this.M == null && this.A != null) {
                    QUIManager qUIManager = new QUIManager();
                    this.M = qUIManager;
                    this.N = (C867320XtX) C09CR.LIZ(qUIManager, C867320XtX.class);
                    QUIManager qUIManager2 = this.M;
                    if (qUIManager2 != null) {
                        StaggerCardRecommendForUnQuickCardModule staggerCardRecommendForUnQuickCardModule = new StaggerCardRecommendForUnQuickCardModule(viewLIZIZ);
                        Context context2 = viewLIZIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        qUIManager2.init((QUIModule) staggerCardRecommendForUnQuickCardModule, context2, true);
                    }
                }
                s2(this.p, new InterfaceC886170Yiq() { // from class: X.0YnZ
                    @Override // X.InterfaceC886170Yiq
                    public final void LIZ(int i, boolean z2) {
                        SearchMixBulletViewHolder searchMixBulletViewHolder = this.LIZ;
                        BulletContainerView bulletContainerView2 = searchMixBulletViewHolder.y;
                        if (bulletContainerView2 != null) {
                            View view3 = viewLIZIZ;
                            if (z2 && searchMixBulletViewHolder.getAdapterPosition() == i) {
                                BulletWrapperView bulletWrapperView2 = (BulletWrapperView) view3;
                                View view4 = bulletWrapperView2.c;
                                if (view4 == null || view4.getParent() == null) {
                                    Context context3 = bulletWrapperView2.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    bulletWrapperView2.LIZIZ(bulletContainerView2, context3);
                                    return;
                                }
                                return;
                            }
                            ((BulletWrapperView) view3).LIZJ(bulletContainerView2);
                        }
                    }
                }, false);
                return;
            }
            if (this.L == null && (searchRecomWordModel = this.A) != null) {
                this.L = new StaggerRecommendWordsBlock(viewLIZIZ, searchRecomWordModel, this);
            }
            StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.L;
            if (staggerRecommendWordsBlock != null) {
                staggerRecommendWordsBlock.LJI(null);
            }
            StaggerRecommendWordsBlock staggerRecommendWordsBlock2 = this.L;
            if (staggerRecommendWordsBlock2 == null) {
                return;
            }
            staggerRecommendWordsBlock2.LJFF = new InterfaceC886170Yiq() { // from class: X.0Yna
                @Override // X.InterfaceC886170Yiq
                public final void LIZ(int i, boolean z2) {
                    SearchMixBulletViewHolder searchMixBulletViewHolder = this.LIZ;
                    BulletContainerView bulletContainerView2 = searchMixBulletViewHolder.y;
                    if (bulletContainerView2 != null) {
                        View view3 = viewLIZIZ;
                        if (z2 && searchMixBulletViewHolder.getAdapterPosition() == i) {
                            BulletWrapperView bulletWrapperView2 = (BulletWrapperView) view3;
                            View view4 = bulletWrapperView2.c;
                            if (view4 == null || view4.getParent() == null) {
                                Context context3 = bulletWrapperView2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                bulletWrapperView2.LIZIZ(bulletContainerView2, context3);
                                return;
                            }
                            return;
                        }
                        ((BulletWrapperView) view3).LIZJ(bulletContainerView2);
                    }
                }
            };
        }
    }

    @Override // X.InterfaceC889030YnS
    public final void Z0(int i, Map<?, ?> map, Map<?, ?> map2) {
        QLiveData<C867370Xtc> qLiveData;
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            C867320XtX c867320XtX = this.N;
            if (c867320XtX != null && (qLiveData = c867320XtX.a) != null) {
                qLiveData.postValue(new C867370Xtc(i, map, map2, true));
                return;
            }
            return;
        }
        StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.L;
        if (staggerRecommendWordsBlock == null) {
            return;
        }
        staggerRecommendWordsBlock.LJIIJJI(i, map, map2, true);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void onPatchDataMerged(int i, DynamicPatch data, Map<Object, Set<String>> dirtyFields) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        DynamicCardData dynamicCardData = (DynamicCardData) data;
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            searchBulletDelegateW2.LJJLJ();
        }
        boolean fromChunk = dynamicCardData.getFromChunk();
        m0(dynamicCardData, i, fromChunk ? 1 : 0, true, this.f9415m, false);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLILL(int i, BaseFlowFeed data, Map<Object, Set<String>> dirtyFields) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        SearchMixFeed source = (SearchMixFeed) data;
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            searchBulletDelegateW2.LJJLJ();
        }
        Intrinsics.checkNotNullParameter(source, "source");
        DynamicCardData dynamicCardData = new DynamicCardData();
        dynamicCardData.setDynamicPatch(source.getDynamicPatch());
        dynamicCardData.setUiInfo(source.uiInfo);
        dynamicCardData.setData(source.getData());
        dynamicCardData.setServerLogData(source.getServerLogData());
        dynamicCardData.subcardCommonData = source.getSubcardCommonData();
        dynamicCardData.setLikeList(source.getLikeList());
        dynamicCardData.setLogPbBean(source.getLobPb());
        dynamicCardData.setChannelLogData(source.channelLogData);
        dynamicCardData.setRankInSubList(source.rankInSubList);
        dynamicCardData.setTotalCountInParent(source.totalCountInParent);
        dynamicCardData.setParentRank(source.parentRank);
        dynamicCardData.setRank(source.rank);
        dynamicCardData.setWithByteSync(source.withByteSync);
        dynamicCardData.setAlaSrc(source.getAlaSrc());
        boolean z = source.fromChunk;
        m0(dynamicCardData, i, z ? 1 : 0, true, this.f9415m, false);
    }

    public final void s2(DynamicCardData dynamicCardData, C889100YnZ c889100YnZ, boolean z) {
        AbstractC881080Yad cardStatusContext;
        SearchCardStaggerModel searchCardStaggerModel = (SearchCardStaggerModel) this.f9414O.getValue();
        if (searchCardStaggerModel != null) {
            searchCardStaggerModel.LJI(getAweme());
            searchCardStaggerModel.f9458X = this.z;
            searchCardStaggerModel.f9459Y = new ALambdaS852S0100000_21(this, 323);
            searchCardStaggerModel.P0 = this.A;
            searchCardStaggerModel.V0 = z;
        }
        if (c889100YnZ != null) {
            if (searchCardStaggerModel != null) {
                searchCardStaggerModel.v1 = c889100YnZ;
                searchCardStaggerModel.x1 = new InterfaceC867350Xta() { // from class: X.0Ync
                    @Override // X.InterfaceC867350Xta
                    public final PopularRecommendConfig LJJJJZ() {
                        return this.LIZ.LJJJJZ();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final C877220YMr LJJJLZIJ() {
                        return this.LIZ.LJJJLZIJ();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final boolean LJJLIIJ() {
                        return this.LIZ.LJJLIIJ();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final String getAlaSrc() {
                        return this.LIZ.getAlaSrc();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final String getCardIdInOut() {
                        return this.LIZ.getCardIdInOut();
                    }

                    @Override // X.InterfaceC867350Xta
                    public final Integer getDocType() {
                        return this.LIZ.getDocType();
                    }
                };
            }
        } else if (searchCardStaggerModel != null) {
            searchCardStaggerModel.x1 = new InterfaceC867350Xta() { // from class: X.0Ync
                @Override // X.InterfaceC867350Xta
                public final PopularRecommendConfig LJJJJZ() {
                    return this.LIZ.LJJJJZ();
                }

                @Override // X.InterfaceC867350Xta
                public final C877220YMr LJJJLZIJ() {
                    return this.LIZ.LJJJLZIJ();
                }

                @Override // X.InterfaceC867350Xta
                public final boolean LJJLIIJ() {
                    return this.LIZ.LJJLIIJ();
                }

                @Override // X.InterfaceC867350Xta
                public final String getAlaSrc() {
                    return this.LIZ.getAlaSrc();
                }

                @Override // X.InterfaceC867350Xta
                public final String getCardIdInOut() {
                    return this.LIZ.getCardIdInOut();
                }

                @Override // X.InterfaceC867350Xta
                public final Integer getDocType() {
                    return this.LIZ.getDocType();
                }
            };
        }
        if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
            if (dynamicCardData != null) {
                cardStatusContext = dynamicCardData.getCardStatusContext();
            } else {
                cardStatusContext = null;
            }
            C867320XtX c867320XtX = this.N;
            if (c867320XtX != null) {
                c867320XtX.Yk1(cardStatusContext, i2());
            }
        }
        QUIManager qUIManager = this.M;
        if (qUIManager != null) {
            qUIManager.bind(StaggerCardRecommendForUnQuickCardModule.class, searchCardStaggerModel);
        }
    }

    public final void G2(String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("aweme_id", str);
            jSONObject2.put("action", str2);
            jSONObject2.put("source", str3);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            searchBulletDelegateW2.LJJZZI("searchCardStatusChange", jSONObject2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Yne] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0Ynd] */
    public SearchMixBulletViewHolder(C881540YbN c881540YbN, BulletWrapperView itemContainerView, AbstractC1023460cdB abstractC1023460cdB, Fragment fragment) {
        super(C0YN4.LIZLLL(itemContainerView));
        Intrinsics.checkNotNullParameter(itemContainerView, "itemContainerView");
        this.h = null;
        this.i = c881540YbN;
        this.j = itemContainerView;
        this.k = abstractC1023460cdB;
        this.l = null;
        this.f9415m = null;
        this.n = fragment;
        this.r = AwemeService.LJIJI();
        this.f9416t = AwemeCollectEventDispatcherServiceImp.LIZJ();
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 329));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 326));
        this.B = -1;
        this.C = 1;
        this.D = true;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 328));
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity fragmentActivityI2 = i2();
        companion.getClass();
        this.G = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivityI2).tl1();
        this.H = new AObjectS159S0100000_21(this, 154);
        this.I = new InterfaceC1178520gfH() { // from class: X.0Yne
            @Override // X.InterfaceC1178520gfH
            public final void onWindowFocusChanged(boolean z) {
                InterfaceC889500YoD interfaceC889500YoD = this.LIZ.i;
                if (interfaceC889500YoD != null) {
                    interfaceC889500YoD.LIZLLL(z);
                }
                if (z) {
                    SearchMixBulletViewHolder searchMixBulletViewHolder = this.LIZ;
                    if (searchMixBulletViewHolder.x) {
                        searchMixBulletViewHolder.F2(0, false);
                        return;
                    }
                }
                this.LIZ.F2(1, false);
            }
        };
        this.f9413J = SearchStateViewModel.Yk1(i2()).searchState;
        this.K = new AObjectS159S0100000_21(this, 153);
        this.f9414O = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 330));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 325));
        this.Q = new AbstractC881410YbA() { // from class: X.0Ynd
            @Override // X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
                this.b.F2(1, false);
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJJLI() {
                SearchMixBulletViewHolder searchMixBulletViewHolder = this.b;
                if (searchMixBulletViewHolder.x) {
                    searchMixBulletViewHolder.F2(0, false);
                }
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJIIIZ() {
                SearchMixBulletViewHolder searchMixBulletViewHolder = this.b;
                if (searchMixBulletViewHolder.x) {
                    searchMixBulletViewHolder.F2(1, false);
                    ((ScrollStateObserver) searchMixBulletViewHolder.F.getValue()).LJIIIZ();
                }
            }
        };
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 324));
    }

    @Override // X.InterfaceC889030YnS
    public final void m0(final DynamicCardData cardData, int i, int i2, boolean z, SearchBackgroundConfig searchBackgroundConfig, boolean z2) throws Throwable {
        View view;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("SearchMixBulletViewHolder.bind");
        this.B = i;
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
                DynamicTool.LIZJ(new Runnable() { // from class: X.0YnI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        QLiveData<C886100Yij> qLiveData;
                        AbstractC881080Yad cardStatusContext = cardData.getCardStatusContext();
                        SearchMixBulletViewHolder searchMixBulletViewHolder = this;
                        Fragment fragment = searchMixBulletViewHolder.n;
                        if (fragment != null && cardStatusContext != null && (qLiveData = cardStatusContext.LIZ) != null) {
                            qLiveData.observe(fragment, (Observer) searchMixBulletViewHolder.P.getValue());
                        }
                    }
                });
            }
            s2(cardData, null, true);
        } else {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.L;
            if (staggerRecommendWordsBlock != null) {
                staggerRecommendWordsBlock.LJI(null);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.p = cardData;
        if (searchBackgroundConfig != null) {
            this.f9415m = searchBackgroundConfig;
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LIZLLL++;
        cardData.setRank(i);
        SearchBulletDelegate searchBulletDelegateW2 = w2();
        if (searchBulletDelegateW2 != null) {
            searchBulletDelegateW2.LJLLILLLL("general");
        }
        SearchBulletDelegate searchBulletDelegateW22 = w2();
        if (searchBulletDelegateW22 != null) {
            Integer numValueOf = Integer.valueOf(i);
            LogPbBean logPbBean = cardData.getLogPbBean();
            int iLIZ = C899260Z9l.LIZ(2, "general");
            boolean zLIZ = SearchUseSyncFlush.LIZ("general");
            FeedCardHost feedCardHost = this.a;
            if (feedCardHost == null || (view = feedCardHost.getView()) == null) {
                view = this.itemView;
            }
            searchBulletDelegateW22.LJLLLL(cardData, numValueOf, logPbBean, i2, z, iLIZ, new C890080Yp9(zLIZ, i, ((ConcurrentHashMap) C895330Yxc.LIZ).containsKey(Integer.valueOf(view.hashCode())), false, z2, true));
        }
        S = System.currentTimeMillis() - jCurrentTimeMillis;
        if (cardData.getWithByteSync()) {
            TransmitHandler transmitHandler = BytesyncStreamDataManager.LIZ;
            BytesyncStreamDataManager.LIZ((C889190Yni) this.R.getValue());
        } else {
            TransmitHandler transmitHandler2 = BytesyncStreamDataManager.LIZ;
            BytesyncStreamDataManager.LIZIZ((C889190Yni) this.R.getValue());
        }
        C1182980gmT.LJIIIZ(new C1183050gma(LJJJIL().LIZJ)).LJJIZ(S);
        SearchDynamicTools.LJIIL("SearchMixBulletViewHolder.bind");
    }
}
