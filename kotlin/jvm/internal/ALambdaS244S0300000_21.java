package kotlin.jvm.internal;

import X.C03QN;
import X.C0Y11;
import X.C0Y3W;
import X.C0Y3X;
import X.C0Y9L;
import X.C0YDM;
import X.C0YDN;
import X.C0YDQ;
import X.C0Z0P;
import X.C0Z19;
import X.C0Z2H;
import X.C0ZCZ;
import X.C0ZHL;
import X.C1172390gVO;
import X.C1183890gnw;
import X.C874120YAt;
import X.C875420YFt;
import X.C880410YYy;
import X.C880420YYz;
import X.C883850Yf6;
import X.C889670YoU;
import X.C893960YvP;
import X.C895480Yxr;
import X.C896080Yyp;
import X.C897600Z3b;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC537170KvI;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC883840Yf5;
import X.InterfaceC883870Yf8;
import X.InterfaceC887880Ylb;
import X.InterfaceC898080Z4x;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchCommodityLiveViewHolder;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotApiNetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.playet.SearchPlayletRecommendModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.pop.MixPopModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardInsertManagerModule;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenSearchVideoDetailMethod;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalLoadModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiChatFeedViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiStatusViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchMediaItemPlayHelper;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseVideoViewHolder;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS244S0300000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(C875420YFt c875420YFt, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, int i) {
        super(1);
        this.$t = i;
        this.l2 = c875420YFt;
        this.l1 = interfaceC872300Y3t;
        this.l0 = c0y11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(C1183890gnw c1183890gnw, C0Z0P c0z0p, CachalotApiNetworkModule cachalotApiNetworkModule, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1183890gnw;
        this.l0 = c0z0p;
        this.l2 = cachalotApiNetworkModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(C1183890gnw c1183890gnw, C0Z0P c0z0p, SseBaseApiNetworkModule sseBaseApiNetworkModule, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1183890gnw;
        this.l0 = c0z0p;
        this.l2 = sseBaseApiNetworkModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(BaseSearchCommodityLiveViewHolder baseSearchCommodityLiveViewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, int i) {
        super(1);
        this.$t = i;
        this.l2 = baseSearchCommodityLiveViewHolder;
        this.l1 = interfaceC872300Y3t;
        this.l0 = c0y11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(TopOneCardInsertManagerModule topOneCardInsertManagerModule, FeedStructModel feedStructModel, FeedStructModel feedStructModel2, int i) {
        super(1);
        this.$t = i;
        this.l2 = topOneCardInsertManagerModule;
        this.l1 = feedStructModel;
        this.l0 = feedStructModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(TopOneCardInsertManagerModule topOneCardInsertManagerModule, FeedStructModel feedStructModel, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = topOneCardInsertManagerModule;
        this.l1 = feedStructModel;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS244S0300000_21(SearchAiChatFeedViewModule searchAiChatFeedViewModule, SearchAiChatFeedViewModule searchAiChatFeedViewModule2, Function1<? super FeedStructModel, Boolean> function1, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l2 = searchAiChatFeedViewModule;
        this.l1 = searchAiChatFeedViewModule2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(SearchBaseLiveViewHolder searchBaseLiveViewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchBaseLiveViewHolder;
        this.l1 = interfaceC872300Y3t;
        this.l0 = c0y11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(SearchBaseVideoViewHolder searchBaseVideoViewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchBaseVideoViewHolder;
        this.l1 = interfaceC872300Y3t;
        this.l0 = c0y11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS244S0300000_21(List list, List<String> list2, C896080Yyp c896080Yyp, List<String> list3) {
        super(1);
        this.$t = list3;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = c896080Yyp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS244S0300000_21(List list, List<String> list2, C898510Z6o c898510Z6o, NodeEditTransaction nodeEditTransaction) {
        super(1);
        this.$t = nodeEditTransaction;
        this.l0 = list;
        this.l1 = list2;
        this.l2 = c898510Z6o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(Ref.IntRef intRef, C897600Z3b c897600Z3b, SearchAiOriginalLoadModule searchAiOriginalLoadModule, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = c897600Z3b;
        this.l2 = searchAiOriginalLoadModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(JSONObject jSONObject, OpenSearchVideoDetailMethod openSearchVideoDetailMethod, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = openSearchVideoDetailMethod;
        this.l0 = interfaceC537170KvI;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        FlatFeedModelToListHelperKt.LJIIIIZZ(((SearchAiChatFeedViewModule) aLambdaS244S0300000_21.l2).F).i = true;
        FlatFeedModelToListHelperKt.LJIIIIZZ(((SearchAiChatFeedViewModule) aLambdaS244S0300000_21.l2).F).LIZLLL((Function1) aLambdaS244S0300000_21.l1).update();
        ((Ref.BooleanRef) aLambdaS244S0300000_21.l0).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        List<FeedStructModel> flatList;
        C898510Z6o c898510Z6oJ0 = ((SearchAiStatusViewModule) aLambdaS244S0300000_21.l2).J0();
        if (c898510Z6oJ0 != null && (flatList = c898510Z6oJ0.getFlatList()) != null) {
            Function1 function1 = (Function1) aLambdaS244S0300000_21.l0;
            Function1 function12 = (Function1) aLambdaS244S0300000_21.l1;
            Iterator<T> it = flatList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                    function12.invoke(Boolean.TRUE);
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        String str;
        PageConfig pageConfig;
        Map requestParamsMap = (Map) obj;
        Intrinsics.checkNotNullParameter(requestParamsMap, "requestParamsMap");
        ((C1183890gnw) aLambdaS244S0300000_21.l1).LIZIZ = System.currentTimeMillis();
        if (((C0Z0P) aLambdaS244S0300000_21.l0) != null) {
            C0ZHL c0zhlB0 = ((SseBaseApiNetworkModule) aLambdaS244S0300000_21.l2).B0();
            if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
                str = "";
            }
            if (C0ZCZ.LIZ(str)) {
                C1172390gVO.LIZ(requestParamsMap, (C0Z0P) aLambdaS244S0300000_21.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        String str;
        PageConfig pageConfig;
        Map requestParamsMap = (Map) obj;
        Intrinsics.checkNotNullParameter(requestParamsMap, "requestParamsMap");
        ((C1183890gnw) aLambdaS244S0300000_21.l1).LIZIZ = System.currentTimeMillis();
        if (((C0Z0P) aLambdaS244S0300000_21.l0) != null) {
            C0ZHL c0zhlB0 = ((CachalotApiNetworkModule) aLambdaS244S0300000_21.l2).B0();
            if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
                str = "";
            }
            if (C0ZCZ.LIZ(str)) {
                C1172390gVO.LIZ(requestParamsMap, (C0Z0P) aLambdaS244S0300000_21.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        String str;
        PageConfig pageConfig;
        Map requestParamsMap = (Map) obj;
        Intrinsics.checkNotNullParameter(requestParamsMap, "requestParamsMap");
        ((C1183890gnw) aLambdaS244S0300000_21.l1).LIZIZ = System.currentTimeMillis();
        if (((C0Z0P) aLambdaS244S0300000_21.l0) != null) {
            C0ZHL c0zhlB0 = ((CachalotApiNetworkModule) aLambdaS244S0300000_21.l2).B0();
            if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
                str = "";
            }
            if (C0ZCZ.LIZ(str)) {
                C1172390gVO.LIZ(requestParamsMap, (C0Z0P) aLambdaS244S0300000_21.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C898510Z6o c898510Z6oJ0 = ((TopOneCardInsertManagerModule) aLambdaS244S0300000_21.l2).J0();
        if (c898510Z6oJ0 != null) {
            ((TopOneCardInsertManagerModule) aLambdaS244S0300000_21.l2).getClass();
            FlatFeedModelToListHelper flatFeedModelToListHelperI0 = TopOneCardInsertManagerModule.I0(c898510Z6oJ0);
            if (flatFeedModelToListHelperI0 != null) {
                NodeEditTransaction nodeEditTransactionLJIILJJIL = flatFeedModelToListHelperI0.LJIILJJIL((FeedStructModel) aLambdaS244S0300000_21.l1);
                FeedStructModel feedStructModel = (FeedStructModel) aLambdaS244S0300000_21.l0;
                Intrinsics.checkNotNull(feedStructModel);
                nodeEditTransactionLJIILJJIL.LJ(feedStructModel);
                nodeEditTransactionLJIILJJIL.commit();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C0Y9L searchLiveVideoPlayHelper = (C0Y9L) obj;
        Intrinsics.checkNotNullParameter(searchLiveVideoPlayHelper, "$this$searchLiveVideoPlayHelper");
        searchLiveVideoPlayHelper.LIZJ(new ALambdaS852S0100000_21((C875420YFt) aLambdaS244S0300000_21.l2, 212));
        ((C875420YFt) aLambdaS244S0300000_21.l2).w2().setOutCorner(true);
        a0 a0Var = ((C875420YFt) aLambdaS244S0300000_21.l2).j;
        if (a0Var != null) {
            searchLiveVideoPlayHelper.LIZLLL(new ALambdaS852S0100000_21(a0Var, 213));
        }
        searchLiveVideoPlayHelper.LIZ(new ALambdaS852S0100000_21((InterfaceC872300Y3t) aLambdaS244S0300000_21.l1, 214));
        searchLiveVideoPlayHelper.LIZIZ(new ALambdaS852S0100000_21((C0Y11) aLambdaS244S0300000_21.l0, 215));
        searchLiveVideoPlayHelper.LJ(new ALambdaS546S0200000_21((C875420YFt) aLambdaS244S0300000_21.l2, searchLiveVideoPlayHelper, 24));
        ((C875420YFt) aLambdaS244S0300000_21.l2).w2().getLiveCore().LIZ(new ALambdaS852S0100000_21((C875420YFt) aLambdaS244S0300000_21.l2, 220));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C0Y9L searchLiveVideoPlayHelper = (C0Y9L) obj;
        Intrinsics.checkNotNullParameter(searchLiveVideoPlayHelper, "$this$searchLiveVideoPlayHelper");
        searchLiveVideoPlayHelper.LIZJ(new ALambdaS852S0100000_21((BaseSearchCommodityLiveViewHolder) aLambdaS244S0300000_21.l2, 233));
        ((BaseSearchCommodityLiveViewHolder) aLambdaS244S0300000_21.l2).w2().setOutCorner(true);
        a0 a0Var = ((BaseSearchCommodityLiveViewHolder) aLambdaS244S0300000_21.l2).f9374m;
        if (a0Var != null) {
            searchLiveVideoPlayHelper.LIZLLL(new ALambdaS852S0100000_21(a0Var, 234));
        }
        searchLiveVideoPlayHelper.LIZ(new ALambdaS852S0100000_21((InterfaceC872300Y3t) aLambdaS244S0300000_21.l1, 235));
        searchLiveVideoPlayHelper.LIZIZ(new ALambdaS852S0100000_21((C0Y11) aLambdaS244S0300000_21.l0, 236));
        searchLiveVideoPlayHelper.LJ(new ALambdaS546S0200000_21((BaseSearchCommodityLiveViewHolder) aLambdaS244S0300000_21.l2, searchLiveVideoPlayHelper, 29));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C874120YAt c874120YAt;
        Object obj2;
        Object next;
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        C0ZHL c0zhlB0 = ((SearchAiDynamicModule) aLambdaS244S0300000_21.l2).B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C895480Yxr) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C895480Yxr) {
                obj2 = next;
            }
            C895480Yxr c895480Yxr = (C895480Yxr) obj2;
            if (c895480Yxr != null) {
                c895480Yxr.I0(CollectionsKt__CollectionsJVMKt.listOf(struct));
            }
        }
        C03QN.LIZ(((AiCardClientDataHolder) aLambdaS244S0300000_21.l0).LJI(), new ALambdaS910S0100000_26((AiStreamCommand) aLambdaS244S0300000_21.l1, 342));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver = (SearchAutoPlayScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(searchAutoPlayScrollStateObserver, "$this$searchAutoPlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((InterfaceC872040Y2t) aLambdaS244S0300000_21.l0, 904);
        searchAutoPlayScrollStateObserver.getClass();
        searchAutoPlayScrollStateObserver.k = aLambdaS852S0100000_21;
        searchAutoPlayScrollStateObserver.p = new ALambdaS852S0100000_21((C0Y3X) aLambdaS244S0300000_21.l2, 905);
        searchAutoPlayScrollStateObserver.f12091m = new ALambdaS852S0100000_21((C0Y3X) aLambdaS244S0300000_21.l2, 906);
        searchAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21((C0Y3W) aLambdaS244S0300000_21.l1, 907);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C0Y9L searchLiveVideoPlayHelper = (C0Y9L) obj;
        Intrinsics.checkNotNullParameter(searchLiveVideoPlayHelper, "$this$searchLiveVideoPlayHelper");
        searchLiveVideoPlayHelper.LIZJ(new ALambdaS852S0100000_21((SearchBaseLiveViewHolder) aLambdaS244S0300000_21.l2, 1001));
        ((SearchBaseLiveViewHolder) aLambdaS244S0300000_21.l2).w2().setOutCorner(true);
        a0 a0VarL2 = ((SearchBaseLiveViewHolder) aLambdaS244S0300000_21.l2).l2();
        if (a0VarL2 != null) {
            searchLiveVideoPlayHelper.LIZLLL(new ALambdaS852S0100000_21(a0VarL2, 1002));
        }
        searchLiveVideoPlayHelper.LIZ(new ALambdaS852S0100000_21((InterfaceC872300Y3t) aLambdaS244S0300000_21.l1, 1003));
        searchLiveVideoPlayHelper.LIZIZ(new ALambdaS852S0100000_21((C0Y11) aLambdaS244S0300000_21.l0, 1004));
        searchLiveVideoPlayHelper.LJ(new ALambdaS546S0200000_21((SearchBaseLiveViewHolder) aLambdaS244S0300000_21.l2, searchLiveVideoPlayHelper, 90));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver = (SearchAutoPlayScrollStateObserver) obj;
        Intrinsics.checkNotNullParameter(searchAutoPlayScrollStateObserver, "$this$searchAutoPlayScrollStateObserver");
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21((InterfaceC872040Y2t) aLambdaS244S0300000_21.l0, 1010);
        searchAutoPlayScrollStateObserver.getClass();
        searchAutoPlayScrollStateObserver.k = aLambdaS852S0100000_21;
        searchAutoPlayScrollStateObserver.p = new ALambdaS852S0100000_21((SearchBaseVideoViewHolder) aLambdaS244S0300000_21.l2, 1011);
        searchAutoPlayScrollStateObserver.f12091m = new ALambdaS852S0100000_21((SearchBaseVideoViewHolder) aLambdaS244S0300000_21.l2, 1012);
        searchAutoPlayScrollStateObserver.l = new ALambdaS852S0100000_21((C0Y3W) aLambdaS244S0300000_21.l1, 1013);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        SearchVideoDataProvider dataProvider;
        SearchVideoDataProvider dataProvider2;
        SearchVideoDataProvider dataProvider3;
        InterfaceC872040Y2t interfaceC872040Y2t;
        SearchVideoDataProvider dataProvider4;
        C0Y3W searchVideoPlayHelper = (C0Y3W) obj;
        Intrinsics.checkNotNullParameter(searchVideoPlayHelper, "$this$searchVideoPlayHelper");
        InterfaceC872040Y2t core = ((SearchBaseVideoViewHolder) aLambdaS244S0300000_21.l2).u2().getCore();
        if (core != null) {
            SearchBaseVideoViewHolder searchBaseVideoViewHolder = (SearchBaseVideoViewHolder) aLambdaS244S0300000_21.l2;
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) aLambdaS244S0300000_21.l1;
            C0Y11 c0y11 = (C0Y11) aLambdaS244S0300000_21.l0;
            searchVideoPlayHelper.a = core;
            SearchMediaItemPlayHelper searchMediaItemPlayHelper = new SearchMediaItemPlayHelper(core, core.getDataProvider());
            searchVideoPlayHelper.b = searchMediaItemPlayHelper;
            core.getDataProvider().o = searchMediaItemPlayHelper;
            a0 a0Var = searchBaseVideoViewHolder.j;
            if (a0Var != null && (interfaceC872040Y2t = searchVideoPlayHelper.a) != null && (dataProvider4 = interfaceC872040Y2t.getDataProvider()) != null) {
                dataProvider4.f12094m = a0Var;
            }
            InterfaceC872040Y2t interfaceC872040Y2t2 = searchVideoPlayHelper.a;
            if (interfaceC872040Y2t2 != null && (dataProvider3 = interfaceC872040Y2t2.getDataProvider()) != null) {
                dataProvider3.LJ(interfaceC872300Y3t);
            }
            InterfaceC872040Y2t interfaceC872040Y2t3 = searchVideoPlayHelper.a;
            if (interfaceC872040Y2t3 != null && (dataProvider2 = interfaceC872040Y2t3.getDataProvider()) != null) {
                dataProvider2.k = c0y11;
            }
            ALambdaS295S0300000_21 aLambdaS295S0300000_21 = new ALambdaS295S0300000_21(searchBaseVideoViewHolder, core, searchVideoPlayHelper, 17);
            InterfaceC872040Y2t interfaceC872040Y2t4 = searchVideoPlayHelper.a;
            if (interfaceC872040Y2t4 != null && (dataProvider = interfaceC872040Y2t4.getDataProvider()) != null) {
                dataProvider.n = (ScrollStateObserver) aLambdaS295S0300000_21.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0YZ6] */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.0Yex] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C0ZHL c0zhlB0;
        Fragment fragment;
        String str;
        String str2;
        C0Z2H c0z2h;
        String popName = (String) obj;
        Intrinsics.checkNotNullParameter(popName, "popName");
        final MixPopModule mixPopModule = (MixPopModule) aLambdaS244S0300000_21.l2;
        final Map map = (Map) aLambdaS244S0300000_21.l0;
        final C0Z0P c0z0p = (C0Z0P) aLambdaS244S0300000_21.l1;
        mixPopModule.getClass();
        PageConfig pageConfig = null;
        if (!Intrinsics.areEqual(popName, "location_pop") || (c0zhlB0 = mixPopModule.B0()) == null || (fragment = c0zhlB0.LIZIZ) == null) {
            return null;
        }
        C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
        if (c880420YYzLIZ != null) {
            str = c880420YYzLIZ.a;
        } else {
            str = null;
        }
        C0ZHL c0zhlB02 = mixPopModule.B0();
        if (c0zhlB02 != null) {
            pageConfig = c0zhlB02.LJ;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str2 = c0z2h.LIZLLL) == null) {
            str2 = "default";
        }
        return new C883850Yf6(str, str2, new C0Z19() { // from class: X.0YZ6
            @Override // X.C0Z19
            public final void LIZIZ() {
                InterfaceC894620YwT interfaceC894620YwT = mixPopModule.d;
                if (interfaceC894620YwT != null) {
                    interfaceC894620YwT.reset();
                }
            }

            @Override // X.C0Z19
            public final void showLoading() {
                InterfaceC894620YwT interfaceC894620YwT = mixPopModule.d;
                if (interfaceC894620YwT != null) {
                    interfaceC894620YwT.showLoading();
                }
            }
        }, new InterfaceC883870Yf8() { // from class: X.0Yex
            @Override // X.InterfaceC883870Yf8
            public final void LIZ(C1172020gUn requestEnv, Map requestParams) {
                C1172020gUn c1172020gUn;
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    map2.putAll(requestParams);
                }
                C0Z0P c0z0p2 = c0z0p;
                if (c0z0p2 != null && (c1172020gUn = c0z0p2.LIZ) != null) {
                    C1172030gUo c1172030gUoLIZIZ = requestEnv.LIZIZ(SearchRequestTrigger.MIX_POP_REQUEST_LOCATION_REFETCH);
                    c1172030gUoLIZIZ.LIZ(c1172020gUn);
                    requestEnv = c1172030gUoLIZIZ.LIZIZ();
                }
                C0Z4H<C898510Z6o> c0z4h = mixPopModule.e;
                if (c0z4h != null) {
                    Map map3 = map;
                    if (map3 == null) {
                        map3 = new HashMap();
                    }
                    c0z4h.LJJLIIIJL(requestEnv, map3);
                }
            }
        }, (InterfaceC883840Yf5) mixPopModule.j.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C898510Z6o c898510Z6oJ0 = ((TopOneCardInsertManagerModule) aLambdaS244S0300000_21.l2).J0();
        if (c898510Z6oJ0 != null) {
            ((TopOneCardInsertManagerModule) aLambdaS244S0300000_21.l2).getClass();
            FlatFeedModelToListHelper flatFeedModelToListHelperI0 = TopOneCardInsertManagerModule.I0(c898510Z6oJ0);
            if (flatFeedModelToListHelperI0 != null) {
                NodeEditTransaction nodeEditTransactionLJIILJJIL = flatFeedModelToListHelperI0.LJIILJJIL((FeedStructModel) aLambdaS244S0300000_21.l1);
                Ref.IntRef intRef = (Ref.IntRef) aLambdaS244S0300000_21.l0;
                TopOneCardInsertManagerModule topOneCardInsertManagerModule = (TopOneCardInsertManagerModule) aLambdaS244S0300000_21.l2;
                int i = intRef.element;
                for (int i2 = 0; i2 < i; i2++) {
                    FeedStructModel feedStructModelPoll = topOneCardInsertManagerModule.i.poll();
                    if (feedStructModelPoll != null) {
                        nodeEditTransactionLJIILJJIL.LIZ();
                        nodeEditTransactionLJIILJJIL.LJ(feedStructModelPoll);
                    }
                }
                nodeEditTransactionLJIILJJIL.commit();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        boolean z;
        UiInfo uiInfoLIZLLL;
        UiInfo uiInfoLIZLLL2;
        int iLJIIIIZZ;
        int iLJII;
        int iLJIIJ;
        boolean zLJIIL;
        boolean zLJ;
        FeedStructModel subModel = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(subModel, "subModel");
        if (((Ref.IntRef) aLambdaS244S0300000_21.l1).element == 0) {
            C897600Z3b c897600Z3b = (C897600Z3b) aLambdaS244S0300000_21.l0;
            if (c897600Z3b != null && c897600Z3b.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            SearchAiOriginalLoadModule searchAiOriginalLoadModule = (SearchAiOriginalLoadModule) aLambdaS244S0300000_21.l2;
            RenderInfoItem renderInfoItem = subModel.getRenderInfoItem();
            searchAiOriginalLoadModule.getClass();
            RenderInfoItem renderInfoItem2 = null;
            Integer numLIZLLL = null;
            if (renderInfoItem != null) {
                RenderInfoItem renderInfoItem3 = new RenderInfoItem();
                renderInfoItem3.LJFF(renderInfoItem.LIZIZ());
                renderInfoItem3.LJI(renderInfoItem.LIZJ());
                renderInfoItem3.LJ(renderInfoItem.LIZ());
                renderInfoItem3.LJII(renderInfoItem.LIZLLL());
                UiInfo uiInfo = new UiInfo();
                UiInfo uiInfoLIZLLL3 = renderInfoItem.LIZLLL();
                if (uiInfoLIZLLL3 != null) {
                    numLIZLLL = uiInfoLIZLLL3.LIZLLL();
                }
                uiInfo.LJIILJJIL(numLIZLLL);
                UiInfo uiInfoLIZLLL4 = renderInfoItem.LIZLLL();
                if (uiInfoLIZLLL4 == null || (iLJIIIIZZ = uiInfoLIZLLL4.LJIIIIZZ()) == null) {
                    iLJIIIIZZ = 8;
                }
                uiInfo.LJIJ(iLJIIIIZZ);
                UiInfo uiInfoLIZLLL5 = renderInfoItem.LIZLLL();
                if (uiInfoLIZLLL5 == null || (iLJII = uiInfoLIZLLL5.LJII()) == null) {
                    iLJII = 8;
                }
                uiInfo.LJIIZILJ(iLJII);
                UiInfo uiInfoLIZLLL6 = renderInfoItem.LIZLLL();
                if (uiInfoLIZLLL6 == null || (iLJIIJ = uiInfoLIZLLL6.LJIIJ()) == null) {
                    iLJIIJ = 12;
                }
                uiInfo.LJIJI(iLJIIJ);
                UiInfo uiInfoLIZLLL7 = renderInfoItem.LIZLLL();
                if (uiInfoLIZLLL7 != null) {
                    zLJIIL = uiInfoLIZLLL7.LJIIL();
                } else {
                    zLJIIL = true;
                }
                uiInfo.LJIJJLI(zLJIIL);
                UiInfo uiInfoLIZLLL8 = renderInfoItem.LIZLLL();
                if (uiInfoLIZLLL8 != null) {
                    zLJ = uiInfoLIZLLL8.LJ();
                } else {
                    zLJ = true;
                }
                uiInfo.LJIILL(zLJ);
                renderInfoItem3.LJII(uiInfo);
                renderInfoItem2 = renderInfoItem3;
            }
            subModel.setRenderInfoItem(renderInfoItem2);
            RenderInfoItem renderInfoItem4 = subModel.getRenderInfoItem();
            if (renderInfoItem4 != null && (uiInfoLIZLLL2 = renderInfoItem4.LIZLLL()) != null) {
                uiInfoLIZLLL2.LJIJJLI(z2);
            }
            RenderInfoItem renderInfoItem5 = subModel.getRenderInfoItem();
            if (renderInfoItem5 != null && (uiInfoLIZLLL = renderInfoItem5.LIZLLL()) != null) {
                uiInfoLIZLLL.LJIILL(false);
            }
        }
        ((Ref.IntRef) aLambdaS244S0300000_21.l1).element++;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS244S0300000_21 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r8 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.search.utils.SearchDynamicTools r0 = com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LIZ
            boolean r0 = r8.getIsSSR()
            if (r0 != 0) goto L48
            java.lang.String r0 = r8.getSchema()
            r6 = 1
            if (r0 == 0) goto Ld2
            int r0 = r0.length()
            if (r0 == 0) goto Ld2
            r0 = 0
        L1d:
            java.lang.String r2 = "channel"
            if (r0 != 0) goto L52
            java.lang.String r0 = r8.getSchema()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r1 = r0.getQueryParameter(r2)
            if (r1 == 0) goto L52
            int r0 = r1.length()
            if (r0 == 0) goto L52
            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L4b
            int r1 = r0.intValue()
        L43:
            r0 = 4
            if (r1 == r0) goto L48
            if (r1 != 0) goto L52
        L48:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4b:
            X.1IUN r0 = X.C1IUN.LIZJ
            int r1 = r0.LJ(r8)
            goto L43
        L52:
            boolean r0 = X.C1193230h30.LIZ(r8)
            java.lang.String r5 = ""
            if (r0 != 0) goto L69
            java.lang.Object r1 = r7.l1
            java.util.List r1 = (java.util.List) r1
            java.lang.String r0 = r8.getSchema()
            if (r0 == 0) goto L65
            r5 = r0
        L65:
            r1.add(r5)
            goto L48
        L69:
            java.lang.Object r0 = r7.l2
            X.0Yyp r0 = (X.C896080Yyp) r0
            if (r0 == 0) goto Lc2
            java.lang.Integer r0 = r0.LIZJ()
            if (r0 == 0) goto Lc2
            int r0 = r0.intValue()
            if (r0 != r6) goto Lc2
            java.lang.String r0 = r8.getSchema()
            if (r0 != 0) goto L82
            r0 = r5
        L82:
            android.net.Uri r1 = android.net.Uri.parse(r0)
            java.lang.String r4 = r1.getQueryParameter(r2)
            java.lang.String r0 = "bundle"
            java.lang.String r3 = r1.getQueryParameter(r0)
            java.lang.Object r0 = r7.l2
            X.0Yyp r0 = (X.C896080Yyp) r0
            java.util.List r2 = r0.LIZ()
            if (r2 == 0) goto L48
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r0 = 47
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.contains(r0)
            if (r0 != r6) goto L48
            java.lang.Object r1 = r7.l0
            java.util.List r1 = (java.util.List) r1
            java.lang.String r0 = r8.getSchema()
            if (r0 == 0) goto Lbe
            r5 = r0
        Lbe:
            r1.add(r5)
            goto L48
        Lc2:
            java.lang.Object r1 = r7.l0
            java.util.List r1 = (java.util.List) r1
            java.lang.String r0 = r8.getSchema()
            if (r0 == 0) goto Lcd
            r5 = r0
        Lcd:
            r1.add(r5)
            goto L48
        Ld2:
            r0 = 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS244S0300000_21.invoke$18(kotlin.jvm.internal.ALambdaS244S0300000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) throws JSONException {
        C898510Z6o c898510Z6oH;
        SearchResultParam searchResultParamLIZLLL;
        JSONObject jSONObject;
        Comment comment = (Comment) obj;
        if (comment != null) {
            AbstractCommentBottomBarModule abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) aLambdaS244S0300000_21.l2;
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) aLambdaS244S0300000_21.l0;
            if (interfaceC887880Ylb != null) {
                c898510Z6oH = interfaceC887880Ylb.h();
            } else {
                c898510Z6oH = null;
            }
            int iI0 = abstractCommentBottomBarModule.I0(c898510Z6oH, comment, ((AbstractCommentBottomBarModule) aLambdaS244S0300000_21.l2).j);
            if (iI0 >= 0) {
                ((AbstractCommentBottomBarModule) aLambdaS244S0300000_21.l2).Q0(iI0);
                ((AbstractCommentBottomBarModule) aLambdaS244S0300000_21.l2).P0();
                AbstractCommentBottomBarModule abstractCommentBottomBarModule2 = (AbstractCommentBottomBarModule) aLambdaS244S0300000_21.l2;
                View view = (View) aLambdaS244S0300000_21.l1;
                abstractCommentBottomBarModule2.getClass();
                String cid = comment.getCid();
                if (cid != null && (searchResultParamLIZLLL = CommentJumpUtils.LIZLLL(view)) != null) {
                    String clientEngineExtra = searchResultParamLIZLLL.getClientEngineExtra();
                    if (clientEngineExtra != null && clientEngineExtra.length() != 0) {
                        jSONObject = new JSONObject(clientEngineExtra);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    String strOptString = jSONObject.optString("insert_comment_ids");
                    if (IMExtensionsKt.isNonNullOrEmpty(clientEngineExtra)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(cid);
                        sb.append(',');
                        sb.append(strOptString);
                        cid = StringBuilderCache.release(sb);
                    }
                    jSONObject.put("insert_comment_ids", cid);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    searchResultParamLIZLLL.setClientEngineExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS244S0300000_21 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS244S0300000_21.invoke$16(kotlin.jvm.internal.ALambdaS244S0300000_21, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS244S0300000_21 aLambdaS244S0300000_21, Object obj) {
        C898510Z6o c898510Z6oH;
        TreeEditApi treeEditApi;
        Object data;
        DynamicCardData dynamicCardData;
        DynamicCardData dynamicCardData2;
        boolean z;
        String imprId;
        String strLJIIIIZZ;
        Map mutableMap;
        ChannelLogData entranceChannelLogData;
        SearchResultParam searchResultParamLJIIIZ;
        SearchEnterParam searchEnterParam;
        SearchResultParam searchResultParamLJIIIZ2;
        String keyword;
        C898510Z6o it = (C898510Z6o) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchPlayletRecommendModule searchPlayletRecommendModule = (SearchPlayletRecommendModule) aLambdaS244S0300000_21.l2;
        FeedStructModel feedStructModel = (FeedStructModel) aLambdaS244S0300000_21.l0;
        DynamicCardContext dynamicCardContext = (DynamicCardContext) aLambdaS244S0300000_21.l1;
        InterfaceC887880Ylb<Object, FeedModel> interfaceC887880YlbJ0 = searchPlayletRecommendModule.J0();
        if (interfaceC887880YlbJ0 != null && (c898510Z6oH = interfaceC887880YlbJ0.h()) != null) {
            InterfaceC898080Z4x flatListHelper = c898510Z6oH.getFlatListHelper();
            if ((flatListHelper instanceof TreeEditApi) && (treeEditApi = (TreeEditApi) flatListHelper) != null) {
                FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApi.LIZ(feedStructModel);
                List<FeedStructModel> flatList = it.getFlatList();
                Iterator<T> it2 = flatList.iterator();
                while (it2.hasNext()) {
                    BusinessDataItem businessDataItem = ((FeedStructModel) it2.next()).getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    if ((data instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data) != null) {
                        Intrinsics.checkNotNullParameter(dynamicCardContext, "<this>");
                        C893960YvP c893960YvP = (C893960YvP) dynamicCardContext.LIZ("extra_dynamic_data");
                        if (c893960YvP != null && (dynamicCardData2 = (DynamicCardData) C889670YoU.LIZ(c893960YvP)) != null) {
                            Map<String, String> serverLogData = dynamicCardData.getServerLogData();
                            if (serverLogData != null && !serverLogData.isEmpty()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String str = "";
                            if (z) {
                                Pair[] pairArr = new Pair[2];
                                String cardTypeName = dynamicCardData.getCardTypeName();
                                if (cardTypeName == null) {
                                    cardTypeName = "";
                                }
                                pairArr[0] = TuplesKt.to("token_type", cardTypeName);
                                String providerDocIdStr = dynamicCardData.getProviderDocIdStr();
                                if (providerDocIdStr == null) {
                                    providerDocIdStr = "";
                                }
                                pairArr[1] = TuplesKt.to("search_result_id", providerDocIdStr);
                                dynamicCardData.setServerLogData(MapsKt__MapsKt.mutableMapOf(pairArr));
                            }
                            Pair[] pairArr2 = new Pair[6];
                            LogPbBean logPb = it.getLogPb();
                            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                                imprId = "";
                            }
                            pairArr2[0] = TuplesKt.to("impr_id", imprId);
                            C0ZHL c0zhlB0 = searchPlayletRecommendModule.B0();
                            if (c0zhlB0 == null || (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0)) == null) {
                                strLJIIIIZZ = "";
                            }
                            pairArr2[1] = TuplesKt.to("search_id", strLJIIIIZZ);
                            C0ZHL c0zhlB02 = searchPlayletRecommendModule.B0();
                            if (c0zhlB02 != null && (searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB02)) != null && (keyword = searchResultParamLJIIIZ2.getKeyword()) != null) {
                                str = keyword;
                            }
                            pairArr2[2] = TuplesKt.to("search_keyword", str);
                            pairArr2[3] = TuplesKt.to("rank", String.valueOf(dynamicCardData2.getRank() + 1));
                            pairArr2[4] = TuplesKt.to("enter_from", "general_search");
                            pairArr2[5] = TuplesKt.to("search_type", "general");
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                            Map<String, String> serverLogData2 = dynamicCardData.getServerLogData();
                            if (serverLogData2 != null) {
                                mutableMap = MapsKt__MapsKt.toMutableMap(serverLogData2);
                            } else {
                                mutableMap = null;
                            }
                            C0ZHL c0zhlB03 = searchPlayletRecommendModule.B0();
                            if (c0zhlB03 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB03)) != null && (searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam()) != null) {
                                entranceChannelLogData = searchEnterParam.getEntranceChannelLogData();
                            } else {
                                entranceChannelLogData = null;
                            }
                            dynamicCardData.setChannelLogData(new ChannelLogData(mutableMap, mapMutableMapOf, entranceChannelLogData));
                        }
                        dynamicCardData.setLogPbBean(it.getLogPb());
                    }
                }
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZLLL(flatList);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS244S0300000_21 r4, java.lang.Object r5) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS244S0300000_21.invoke$9(kotlin.jvm.internal.ALambdaS244S0300000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS244S0300000_21 r38, java.lang.Object r39) {
        /*
            Method dump skipped, instructions count: 1384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS244S0300000_21.invoke$10(kotlin.jvm.internal.ALambdaS244S0300000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(SearchPlayletRecommendModule searchPlayletRecommendModule, FeedStructModel feedStructModel, DynamicCardContext dynamicCardContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchPlayletRecommendModule;
        this.l0 = feedStructModel;
        this.l1 = dynamicCardContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS244S0300000_21(AbstractCommentBottomBarModule abstractCommentBottomBarModule, AbstractCommentBottomBarModule abstractCommentBottomBarModule2, InterfaceC887880Ylb<Object, FeedModel> interfaceC887880Ylb, View view) {
        super(1);
        this.$t = view;
        this.l2 = abstractCommentBottomBarModule;
        this.l0 = abstractCommentBottomBarModule2;
        this.l1 = interfaceC887880Ylb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS244S0300000_21(MixPopModule mixPopModule, MixPopModule mixPopModule2, Map<String, Object> map, C0Z0P c0z0p) {
        super(1);
        this.$t = c0z0p;
        this.l2 = mixPopModule;
        this.l0 = mixPopModule2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS244S0300000_21(C0YDQ c0ydq, C0YDQ c0ydq2, CompletionBlock<C0YDN> completionBlock, C0YDM c0ydm) {
        super(1);
        this.$t = c0ydm;
        this.l2 = c0ydq;
        this.l0 = c0ydq2;
        this.l1 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS244S0300000_21(SearchAiStatusViewModule searchAiStatusViewModule, SearchAiStatusViewModule searchAiStatusViewModule2, Function1<? super FeedStructModel, Boolean> function1, Function1<? super Boolean, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = searchAiStatusViewModule;
        this.l0 = searchAiStatusViewModule2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(SearchAiDynamicModule searchAiDynamicModule, AiCardClientDataHolder aiCardClientDataHolder, AiStreamCommand aiStreamCommand, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchAiDynamicModule;
        this.l0 = aiCardClientDataHolder;
        this.l1 = aiStreamCommand;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(InterfaceC872040Y2t interfaceC872040Y2t, C0Y3X c0y3x, C0Y3W c0y3w, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC872040Y2t;
        this.l2 = c0y3x;
        this.l1 = c0y3w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS244S0300000_21(InterfaceC872040Y2t interfaceC872040Y2t, SearchBaseVideoViewHolder searchBaseVideoViewHolder, C0Y3W c0y3w, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC872040Y2t;
        this.l2 = searchBaseVideoViewHolder;
        this.l1 = c0y3w;
    }
}
