package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.C0ZHL;
import X.C1074360dxH;
import X.C1074380dxJ;
import X.C1192970h2a;
import X.C868720Xvn;
import X.C868730Xvo;
import X.C869210Xwa;
import X.C874120YAt;
import X.C897930Z4i;
import X.InterfaceC868740Xvp;
import X.InterfaceC869940Xxl;
import X.InterfaceC869950Xxm;
import X.InterfaceC872300Y3t;
import X.InterfaceC887430Yks;
import X.InterfaceC897950Z4k;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import Y.ACallableS408S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.discover.absettings.FixBindCardNonPlayErrorExperiment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.commercialize.SearchStaggerAdAlbumViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.hubble.util.UgBehaviorPostbackHelper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowVideoMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.util.SearchMixFeedMobHelper;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated(message = "新卡片不应该用ViewHolder")
/* loaded from: classes15.dex */
public abstract class MixBaseViewHolderCard extends SearchCommonCard<SearchMixFeed> {
    public final String A;
    public final Lazy B;
    public final Lazy C;
    public SearchMixFeed D;
    public final ViewGroup z;

    public abstract void LJLJJL(SearchMixFeed searchMixFeed);

    public abstract RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 function0);

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return getHolder();
    }

    public final String LJJI() {
        String strLJI;
        C0ZHL c0zhlLJJLJ = LJJLJ();
        if (c0zhlLJJLJ == null || (strLJI = C897930Z4i.LJI(c0zhlLJJLJ)) == null) {
            return "general_search";
        }
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = getHolder().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final RecyclerView.ViewHolder getHolder() {
        return (RecyclerView.ViewHolder) this.C.getValue();
    }

    public final SearchResultParam LJLJL() {
        InterfaceC897950Z4k interfaceC897950Z4k;
        ActivityResultCaller activityResultCaller = LJJLJ().LIZIZ;
        if (!(activityResultCaller instanceof InterfaceC897950Z4k) || (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) == null) {
            return null;
        }
        return interfaceC897950Z4k.LJJ();
    }

    public RecyclerView.ViewHolder LJLJLLL() {
        C0ZHL c0zhlLJJLJ = LJJLJ();
        C1074360dxH c1074360dxH = new C1074360dxH(LJJI(), 9);
        c1074360dxH.bindModel(new C1074380dxJ());
        c1074360dxH.LJJ(new C869210Xwa(c0zhlLJJLJ));
        return LJLJJLL(this.i, this.j, c1074360dxH, (SearchRecomWordModel) ViewModelProviders.of(c0zhlLJJLJ.LIZIZ).get(SearchRecomWordModel.class), c0zhlLJJLJ, new ALambdaS852S0100000_21(this, 576));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onAttachedToWindow() {
        String str;
        InterfaceC869940Xxl interfaceC869940Xxl;
        Aweme aweme;
        super.onAttachedToWindow();
        Runnable runnable = new Runnable() { // from class: X.0Xt0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                JSONArray jSONArrayOptJSONArray;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                List<ImageUrlStruct> list;
                if (this.a.getHolder() instanceof ViewOnAttachStateChangeListenerC868360XvD) {
                    Task.callInBackground(new ACallableS408S0100000_21(this.a, 10));
                }
                if (this.a.getHolder() instanceof AbsSearchStaggerViewHolder) {
                    RecyclerView.ViewHolder holder = this.a.getHolder();
                    if (holder instanceof C866820Xsj) {
                        RecyclerView.ViewHolder holder2 = this.a.getHolder();
                        Intrinsics.checkNotNull(holder2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchXiGuaVideoStaggerViewHolder");
                        ((C866820Xsj) holder2).K2("search_result_show", "");
                        return;
                    }
                    if (holder instanceof C867050Xt6) {
                        RecyclerView.ViewHolder holder3 = this.a.getHolder();
                        Intrinsics.checkNotNull(holder3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchDouYinAlbumStaggerViewHolder");
                        ((C867130XtE) holder3).D2();
                        return;
                    }
                    if (holder instanceof C867130XtE) {
                        RecyclerView.ViewHolder holder4 = this.a.getHolder();
                        Intrinsics.checkNotNull(holder4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchVideoStaggerViewHolder");
                        ((C867130XtE) holder4).D2();
                        return;
                    }
                    if (holder instanceof C866850Xsm) {
                        RecyclerView.ViewHolder holder5 = this.a.getHolder();
                        Intrinsics.checkNotNull(holder5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerXiGuaStaggerQuickViewHolder");
                        ((C866850Xsm) holder5).m2("search_result_show", "");
                        return;
                    }
                    String strOptString = null;
                    Long l = null;
                    int size = 0;
                    if (holder instanceof C866940Xsv) {
                        RecyclerView.ViewHolder holder6 = this.a.getHolder();
                        Intrinsics.checkNotNull(holder6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerAlbumStaggerQuickViewHolder");
                        SearchStaggerBaseStaggerQuickViewHolder searchStaggerBaseStaggerQuickViewHolder = (SearchStaggerBaseStaggerQuickViewHolder) holder6;
                        ItemMobParam itemMobParamLJJJIL = searchStaggerBaseStaggerQuickViewHolder.LJJJIL();
                        String str2 = itemMobParamLJJJIL.LJIILLIIL;
                        String strLIZLLL = SearchCardMobHelper.LIZLLL(searchStaggerBaseStaggerQuickViewHolder.q);
                        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(searchStaggerBaseStaggerQuickViewHolder.LJJJIL());
                        searchResultShowMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
                        searchResultShowMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                        searchResultShowMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                        searchResultShowMobEvent.LJJLIIIJL(str2);
                        searchResultShowMobEvent.LJLLI("0");
                        searchResultShowMobEvent.LJJIJIL(C16EO.LIZIZ(searchStaggerBaseStaggerQuickViewHolder.q));
                        searchResultShowMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                        searchResultShowMobEvent.LJZ(strLIZLLL);
                        Aweme aweme2 = searchStaggerBaseStaggerQuickViewHolder.q;
                        if (aweme2 != null && (list = aweme2.images) != null) {
                            size = list.size();
                        }
                        searchResultShowMobEvent.LJJIZ(Integer.valueOf(size));
                        searchResultShowMobEvent.LJLI(SearchCardMobHelper.LIZJ(searchStaggerBaseStaggerQuickViewHolder.q));
                        searchResultShowMobEvent.LJJIIZI("dual");
                        searchResultShowMobEvent.appendExtraParams(C0YR2.LIZLLL(searchStaggerBaseStaggerQuickViewHolder.q, "search_result_show", "general_search"));
                        Aweme aweme3 = searchStaggerBaseStaggerQuickViewHolder.q;
                        if (aweme3 != null) {
                            l = aweme3.authorUserId;
                        }
                        String strValueOf = String.valueOf(l);
                        searchResultShowMobEvent.getClass();
                        searchResultShowMobEvent.LJ("author_id", strValueOf, InterfaceC1992507kW.LIZ);
                        Lazy lazy = UgBehaviorPostbackHelper.LIZ;
                        searchResultShowMobEvent.appendExtraParams(UgBehaviorPostbackHelper.LIZJ(itemMobParamLJJJIL.LJII, strLIZLLL, itemMobParamLJJJIL, "scene_search_result_video_and_pic_show"));
                        searchResultShowMobEvent.post();
                        return;
                    }
                    if (holder instanceof C866900Xsr) {
                        RecyclerView.ViewHolder holder7 = this.a.getHolder();
                        Intrinsics.checkNotNull(holder7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerVideoStaggerQuickViewHolder");
                        SearchStaggerBaseStaggerQuickViewHolder searchStaggerBaseStaggerQuickViewHolder2 = (SearchStaggerBaseStaggerQuickViewHolder) holder7;
                        ItemMobParam itemMobParamLJJJIL2 = searchStaggerBaseStaggerQuickViewHolder2.LJJJIL();
                        String str3 = itemMobParamLJJJIL2.LJIILLIIL;
                        SearchResultShowVideoMobEvent searchResultShowVideoMobEvent = new SearchResultShowVideoMobEvent(searchStaggerBaseStaggerQuickViewHolder2.q, itemMobParamLJJJIL2);
                        searchResultShowVideoMobEvent.LJLIL(SearchAdDataService.LJI().getAdExtraData(C16EO.LIZIZ(searchStaggerBaseStaggerQuickViewHolder2.q)));
                        searchResultShowVideoMobEvent.LJJIJIIJI(itemMobParamLJJJIL2.LJII);
                        searchResultShowVideoMobEvent.LJJLIIIJ(itemMobParamLJJJIL2.LJIILJJIL);
                        searchResultShowVideoMobEvent.LJJLL(itemMobParamLJJJIL2.LJIIL);
                        searchResultShowVideoMobEvent.LJJLIIIJL(str3);
                        searchResultShowVideoMobEvent.LJJIFFI(C16EO.LIZJ(searchStaggerBaseStaggerQuickViewHolder2.q));
                        searchResultShowVideoMobEvent.LJJIJIL(C16EO.LIZIZ(searchStaggerBaseStaggerQuickViewHolder2.q));
                        searchResultShowVideoMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL2.LJIIZILJ));
                        searchResultShowVideoMobEvent.LJJIIZI("dual");
                        String strLIZJ = C874000YAh.LIZJ(searchStaggerBaseStaggerQuickViewHolder2.q);
                        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                        searchResultShowVideoMobEvent.LJ("mix_pic_type", strLIZJ, c8398039t);
                        searchResultShowVideoMobEvent.LJ("is_jump", C405220Fnx.LIZJ(searchStaggerBaseStaggerQuickViewHolder2.q), c8398039t);
                        Aweme aweme4 = searchStaggerBaseStaggerQuickViewHolder2.q;
                        if (aweme4 != null) {
                            aid = aweme4.getAid();
                        } else {
                            aid = null;
                        }
                        searchResultShowVideoMobEvent.LJ("search_result_id", aid, c8398039t);
                        searchResultShowVideoMobEvent.LJ("aladdin_filter", (String) ((LinkedHashMap) itemMobParamLJJJIL2.LJJJIL).get("aladdin_filter"), c8398039t);
                        if (AppContextManager.INSTANCE.isHubble()) {
                            JSONObject jSONObject = itemMobParamLJJJIL2.LJJJJ;
                            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("sub_result")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                                searchResultShowVideoMobEvent.LIZLLL("list_item_id", jSONObjectOptJSONObject.optString("list_item_id"));
                                searchResultShowVideoMobEvent.LIZLLL("list_result_type", jSONObjectOptJSONObject.optString("list_result_type"));
                                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("second_sub_result");
                                if (jSONArrayOptJSONArray2 != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) != null) {
                                    searchResultShowVideoMobEvent.LIZLLL("search_third_item_id", jSONObjectOptJSONObject2.optString("search_third_item_id"));
                                    searchResultShowVideoMobEvent.LIZLLL("entity_type", jSONObjectOptJSONObject2.optString("entity_type"));
                                }
                            }
                            if (jSONObject != null) {
                                strOptString = jSONObject.optString("token_type");
                            }
                            searchResultShowVideoMobEvent.LIZLLL("token_type", strOptString);
                            searchResultShowVideoMobEvent.LIZLLL("is_aladdin", ProfileManager.VERSION);
                        }
                        Lazy lazy2 = UgBehaviorPostbackHelper.LIZ;
                        searchResultShowVideoMobEvent.appendExtraParams(UgBehaviorPostbackHelper.LIZIZ(itemMobParamLJJJIL2, itemMobParamLJJJIL2.LJII, "scene_search_result_video_and_pic_show"));
                        searchResultShowVideoMobEvent.post();
                        return;
                    }
                    if (!(holder instanceof SearchStaggerAdAlbumViewHolder)) {
                        return;
                    }
                    RecyclerView.ViewHolder holder8 = this.a.getHolder();
                    Intrinsics.checkNotNull(holder8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.commercialize.SearchStaggerAdAlbumViewHolder");
                    ((C867130XtE) holder8).D2();
                }
            }
        };
        View view = getHolder().itemView;
        BaseFlowFeed baseFlowFeed = (BaseFlowFeed) this.r;
        if (baseFlowFeed == null || (aweme = baseFlowFeed.getAweme()) == null || (str = aweme.fp) == null) {
            str = "";
        }
        C1192970h2a.LIZIZ(view, runnable, str, Boolean.TRUE);
        Object holder = getHolder();
        if ((holder instanceof InterfaceC869940Xxl) && (interfaceC869940Xxl = (InterfaceC869940Xxl) holder) != null) {
            interfaceC869940Xxl.LJFF(getHolder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /* renamed from: LJLL, reason: merged with bridge method [inline-methods] */
    public void onBindUi(SearchMixFeed searchMixFeed) throws IllegalAccessException, InstantiationException {
        InterfaceC868740Xvp interfaceC868740Xvp;
        C868720Xvn c868720XvnLJIJJ;
        super.onBindUi(searchMixFeed);
        if (((Boolean) CachalotCardRecomBlock.LIZ.getValue()).booleanValue()) {
            Object holder = getHolder();
            if ((holder instanceof InterfaceC868740Xvp) && (interfaceC868740Xvp = (InterfaceC868740Xvp) holder) != null && (c868720XvnLJIJJ = interfaceC868740Xvp.LJIJJ()) != null) {
                Object objNewInstance = c868720XvnLJIJJ.LIZ.get(SearchMixFeed.class);
                if (!(objNewInstance instanceof C868730Xvo) || objNewInstance == null) {
                    objNewInstance = C868730Xvo.class.newInstance();
                    c868720XvnLJIJJ.LIZ.put(SearchMixFeed.class, objNewInstance);
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.utils.SearchInfo<T of com.ss.android.ugc.aweme.search.utils.SearchInfo.Store.get>");
                }
                objNewInstance.getClass();
            }
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD;
        InterfaceC869950Xxm interfaceC869950Xxm;
        AbsSearchStaggerViewHolder absSearchStaggerViewHolder;
        AbsSearchViewHolder absSearchViewHolder;
        SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder;
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        if (searchMixFeed != null) {
            this.D = searchMixFeed;
            RecyclerView.ViewHolder holder = getHolder();
            if ((holder instanceof SearchMixCommonVideoViewHolder) && (searchMixCommonVideoViewHolder = (SearchMixCommonVideoViewHolder) holder) != null) {
                searchMixCommonVideoViewHolder.u5 = LJLJL();
            }
            RecyclerView.ViewHolder holder2 = getHolder();
            if ((holder2 instanceof AbsSearchViewHolder) && (absSearchViewHolder = (AbsSearchViewHolder) holder2) != null) {
                absSearchViewHolder.a = (FeedCardHost) this.B.getValue();
            }
            RecyclerView.ViewHolder holder3 = getHolder();
            if ((holder3 instanceof AbsSearchStaggerViewHolder) && (absSearchStaggerViewHolder = (AbsSearchStaggerViewHolder) holder3) != null) {
                absSearchStaggerViewHolder.a = (FeedCardHost) this.B.getValue();
            }
            this.q = SearchCommonCard.LJLJI(this, searchMixFeed, getBindPosition(), jSONObject, 8);
            Object holder4 = getHolder();
            if ((holder4 instanceof InterfaceC869950Xxm) && (interfaceC869950Xxm = (InterfaceC869950Xxm) holder4) != null) {
                ItemMobParam itemMobParam = this.q;
                Intrinsics.checkNotNull(itemMobParam);
                interfaceC869950Xxm.LJJII(itemMobParam);
                int iHashCode = LJJLJ().LIZJ.hashCode();
                int bindPosition = getBindPosition();
                ItemMobParam itemMobParam2 = this.q;
                Intrinsics.checkNotNull(itemMobParam2);
                SearchMixFeedMobHelper.LIZIZ(iHashCode, bindPosition, itemMobParam2);
            }
            RecyclerView.ViewHolder holder5 = getHolder();
            if ((holder5 instanceof ViewOnAttachStateChangeListenerC868360XvD) && (viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) holder5) != null) {
                viewOnAttachStateChangeListenerC868360XvD.u1 = 9;
                viewOnAttachStateChangeListenerC868360XvD.v1 = "list";
                viewOnAttachStateChangeListenerC868360XvD.p1 = "general_search";
                viewOnAttachStateChangeListenerC868360XvD.v2 = "";
                viewOnAttachStateChangeListenerC868360XvD.a = searchMixFeed;
                if (Intrinsics.areEqual(getContext().LIZIZ, "deconstruct")) {
                    Lazy lazy = SearchTools.LIZ;
                    GlobalDoodleConfig globalDoodleConfigLJIIJ = SearchTools.LJIIJ(LJJLJ().LIZJ, "deconstruct");
                    if (globalDoodleConfigLJIIJ != null) {
                        viewOnAttachStateChangeListenerC868360XvD.P2 = globalDoodleConfigLJIIJ;
                    }
                } else {
                    Lazy lazy2 = SearchTools.LIZ;
                    GlobalDoodleConfig globalDoodleConfigLIZLLL = SearchTools.LIZLLL(LJJLJ().LIZJ);
                    if (globalDoodleConfigLIZLLL != null) {
                        viewOnAttachStateChangeListenerC868360XvD.P2 = globalDoodleConfigLIZLLL;
                    }
                }
            }
            LJLJJL(searchMixFeed);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixBaseViewHolderCard(CachalotContext context, ViewGroup parent, String str) {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = parent;
        this.A = str;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, context, 55));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 575));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindStart(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
        Object next;
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!FixBindCardNonPlayErrorExperiment.LIZ() && (getHolder() instanceof AbsSearchViewHolder)) {
            C874120YAt c874120YAtLJJLL = LJJLL();
            a0 scrollStateManager = null;
            if (c874120YAtLJJLL != null) {
                Iterator<T> it = c874120YAtLJJLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC887430Yks) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC887430Yks)) {
                    next = null;
                }
                InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) next;
                if (interfaceC887430Yks != null) {
                    scrollStateManager = interfaceC887430Yks.getScrollStateManager();
                }
            }
            RecyclerView.ViewHolder holder = getHolder();
            Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder");
            ((AbsSearchViewHolder) holder).p2();
            RecyclerView.ViewHolder holder2 = getHolder();
            Intrinsics.checkNotNull(holder2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder");
            ((AbsSearchViewHolder) holder2).h2(scrollStateManager);
        }
        super.onBindStart(cachalotEvent, model, obj);
    }
}
