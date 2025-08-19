package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import X.C0YQR;
import X.C0ZHL;
import X.C1109510ery;
import X.C1176270gbe;
import X.C1212780hYX;
import X.C1212880hYh;
import X.C1212970hYq;
import X.C1212980hYr;
import X.C1213000hYt;
import X.C1213010hYu;
import X.C1213020hYv;
import X.C1213080hZ1;
import X.C1213180hZB;
import X.C2038707ry;
import X.C874120YAt;
import X.C884870Ygk;
import X.C888630Ymo;
import X.C898510Z6o;
import X.C898940Z8f;
import X.InterfaceC1212950hYo;
import X.InterfaceC1213200hZD;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.InterfaceC897950Z4k;
import android.content.Context;
import android.content.DialogInterface;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.rank.api.search.model.SearchAdOutFeedRankStatusEnum;
import com.ss.android.ugc.aweme.rank.api.search.model.SearchAdOutFeedRankStatusLiveData;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.CardProtocalStruct;
import com.ss.android.ugc.aweme.search.model.CardRenderExtra;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.model.PitayaDocFeature;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralSearchCommonRerankClientExp;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchGeneralOutFeedRerankDepend implements InterfaceC1213200hZD, Observer<SearchAdOutFeedRankStatusEnum> {
    public final InterfaceC1212950hYo a;
    public Map<String, PitayaDocFeature> b;
    public long[] c;
    public String d;
    public String e;
    public int f;
    public C884870Ygk g;
    public long h;
    public final C1213020hYv i;

    @Override // X.InterfaceC1213200hZD
    public final void LIZ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final void onError(int i, String str) {
    }

    @Override // X.InterfaceC1213200hZD
    public final void onSuccess() {
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213020hYv LIZLLL() {
        return this.i;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType ADD;
        public static final ActionType DELETE;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("DELETE", 0);
            DELETE = actionType;
            ActionType actionType2 = new ActionType("ADD", 1);
            ADD = actionType2;
            ActionType[] actionTypeArr = {actionType, actionType2};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i) {
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final LifecycleOwner getLifeCycleOwner() {
        C0ZHL moduleContext = this.a.getModuleContext();
        if (moduleContext != null) {
            return moduleContext.LIZIZ;
        }
        return null;
    }

    public final List<Pair<Integer, Object>> LJIILIIL() {
        List<FeedStructModel> flatList;
        Object data;
        C898510Z6o c898510Z6oLIZ = this.a.LIZ();
        if (c898510Z6oLIZ == null || (flatList = c898510Z6oLIZ.getFlatList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(flatList, 10));
        int i = 0;
        for (Object obj : flatList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer numValueOf = Integer.valueOf(i);
            BusinessDataItem businessDataItem = ((FeedStructModel) obj).getBusinessDataItem();
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            arrayList.add(TuplesKt.to(numValueOf, data));
            i = i2;
        }
        return arrayList;
    }

    public final String LJIILJJIL() {
        ActivityResultCaller activityResultCaller;
        InterfaceC897950Z4k interfaceC897950Z4k;
        SearchResultParam searchResultParamUT;
        ActivityResultCaller activityResultCaller2;
        String searchFrom;
        InterfaceC897950Z4k interfaceC897950Z4k2;
        C0ZHL moduleContext = this.a.getModuleContext();
        Integer numValueOf = null;
        if (moduleContext != null) {
            activityResultCaller = moduleContext.LIZIZ;
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof InterfaceC897950Z4k) {
            interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller;
        } else {
            interfaceC897950Z4k = null;
        }
        if (interfaceC897950Z4k != null && (searchResultParamUT = interfaceC897950Z4k.UT()) != null) {
            C0ZHL moduleContext2 = this.a.getModuleContext();
            if (moduleContext2 != null) {
                activityResultCaller2 = moduleContext2.LIZIZ;
            } else {
                activityResultCaller2 = null;
            }
            if ((activityResultCaller2 instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k2 = (InterfaceC897950Z4k) activityResultCaller2) != null) {
                numValueOf = Integer.valueOf(interfaceC897950Z4k2.getPageIndex());
            }
            if (C1176270gbe.LIZJ) {
                searchResultParamUT.isDirectJump();
            } else if (C1176270gbe.LJIIJ) {
                int i = C1176270gbe.LJIIL;
                if ((numValueOf == null || i != numValueOf.intValue()) && !searchResultParamUT.isDirectJump()) {
                    return "switch_tab";
                }
            }
            String enterMethod = searchResultParamUT.getEnterMethod();
            if (enterMethod != null && enterMethod.length() != 0) {
                searchFrom = searchResultParamUT.getEnterMethod();
                if (searchFrom == null) {
                }
            } else {
                searchFrom = searchResultParamUT.getSearchFrom();
                if (searchFrom == null) {
                    return "";
                }
            }
            return searchFrom;
        }
        return "";
    }

    public static boolean LJIIIIZZ(FeedStructModel feedStructModel) {
        FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
        if (feedStructModelM1036getParent != null && C888630Ymo.LIZ(feedStructModelM1036getParent)) {
            return true;
        }
        return false;
    }

    public static FeedStructModel LJIIL(FeedStructModel feedStructModel) {
        FeedStructModel feedStructModelM1036getParent;
        if (LJIIIIZZ(feedStructModel) && (feedStructModelM1036getParent = feedStructModel.m1036getParent()) != null) {
            return feedStructModelM1036getParent;
        }
        return feedStructModel;
    }

    public static List LJIIIZ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            FeedStructModel feedStructModelM1036getParent = null;
            while (it.hasNext()) {
                FeedStructModel feedStructModel = (FeedStructModel) it.next();
                if (LJIIIIZZ(feedStructModel)) {
                    if (!Intrinsics.areEqual(feedStructModel.m1036getParent(), feedStructModelM1036getParent) && (feedStructModelM1036getParent = feedStructModel.m1036getParent()) != null) {
                        arrayList.add(LJIIJJI(feedStructModelM1036getParent));
                    }
                } else {
                    arrayList.add(LJIIJJI(feedStructModel));
                }
            }
        }
        return arrayList;
    }

    public static String LJIIJJI(FeedStructModel feedStructModel) {
        Object data;
        Map<String, String> serverLogData;
        String str;
        String str2;
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof DynamicCardData) {
            Map<String, String> serverLogData2 = ((DynamicCardData) data).getServerLogData();
            if (serverLogData2 != null && (str2 = serverLogData2.get("search_result_id")) != null) {
                return str2;
            }
        } else if ((data instanceof SearchMixFeed) && (serverLogData = ((SearchMixFeed) data).getServerLogData()) != null && (str = serverLogData.get("search_result_id")) != null) {
            return str;
        }
        return "";
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213000hYt LIZIZ(String triggerSource) {
        Intrinsics.checkNotNullParameter(triggerSource, "triggerSource");
        C1212880hYh c1212880hYhLIZJ = this.a.LIZJ();
        String str = c1212880hYhLIZJ.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1213000hYt c1213000hYt = new C1213000hYt(str, triggerSource, jCurrentTimeMillis, c1212880hYhLIZJ, string);
        c1213000hYt.LJI = "general_search";
        String strLJIIJ = LJIIJ(triggerSource);
        Intrinsics.checkNotNullParameter(strLJIIJ, "<set-?>");
        c1213000hYt.LJFF = strLJIIJ;
        c1213000hYt.LJII = getLifeCycleOwner();
        return c1213000hYt;
    }

    public final List<C1212970hYq> LJIJJ(List<? extends Pair<Integer, ? extends Object>> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(LJIJI(((Number) pair.getFirst()).intValue(), pair.getSecond()));
            }
            return arrayList;
        }
        return null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (obj == SearchAdOutFeedRankStatusEnum.RUNNING) {
            C1213020hYv c1213020hYv = this.i;
            CheckStatus value = CheckStatus.WAITE_ALLOW;
            c1213020hYv.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            C1213010hYu c1213010hYu = c1213020hYv.LIZ;
            if (c1213010hYu != null) {
                c1213010hYu.onChanged(value);
                return;
            }
            return;
        }
        if (obj == SearchAdOutFeedRankStatusEnum.SUCCESS) {
            C1213020hYv c1213020hYv2 = this.i;
            CheckStatus value2 = CheckStatus.FORBIDDEN_BY_OTHER_BUSINESS;
            c1213020hYv2.getClass();
            Intrinsics.checkNotNullParameter(value2, "value");
            C1213010hYu c1213010hYu2 = c1213020hYv2.LIZ;
            if (c1213010hYu2 == null) {
                return;
            }
            c1213010hYu2.onChanged(value2);
            return;
        }
        C1213020hYv c1213020hYv3 = this.i;
        CheckStatus value3 = CheckStatus.INTERMEDIATE_ALLOW;
        c1213020hYv3.getClass();
        Intrinsics.checkNotNullParameter(value3, "value");
        C1213010hYu c1213010hYu3 = c1213020hYv3.LIZ;
        if (c1213010hYu3 == null) {
            return;
        }
        c1213010hYu3.onChanged(value3);
    }

    public SearchGeneralOutFeedRerankDepend(C1212780hYX originDataCenter) {
        Intrinsics.checkNotNullParameter(originDataCenter, "originDataCenter");
        this.a = originDataCenter;
        this.b = new LinkedHashMap();
        this.h = System.currentTimeMillis();
        this.i = new C1213020hYv();
        C0ZHL moduleContext = originDataCenter.getModuleContext();
        if (moduleContext != null) {
            SearchAdOutFeedRankStatusLiveData searchAdOutFeedRankStatusLiveData = SearchAdOutFeedRankStatusLiveData.INSTANCE;
            Fragment lifecycleOwner = moduleContext.LIZIZ;
            searchAdOutFeedRankStatusLiveData.getClass();
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            SearchAdOutFeedRankStatusLiveData.LIZ.add(new C1109510ery(lifecycleOwner, this));
            SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum = SearchAdOutFeedRankStatusLiveData.LIZIZ;
            if (searchAdOutFeedRankStatusEnum != null) {
                onChanged(searchAdOutFeedRankStatusEnum);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String LJIIJ(String str) {
        if (((!Intrinsics.areEqual(str, "slide_end") && !Intrinsics.areEqual(str, "load_more")) || GeneralSearchCommonRerankClientExp.LIZ().isDummyRerank() != 1) && str != null) {
            switch (str.hashCode()) {
                case -906336856:
                    if (!str.equals("search")) {
                        return "dummy_rerank";
                    }
                    return "cache_data";
                case -796150451:
                    if (!str.equals("slide_end")) {
                        return "dummy_rerank";
                    }
                    return "rerank";
                case -749022495:
                    if (!str.equals("pull_refresh")) {
                        return "dummy_rerank";
                    }
                    return "cache_data";
                case 1389383438:
                    if (!str.equals("load_more")) {
                        return "dummy_rerank";
                    }
                    return "rerank";
            }
        }
        return "dummy_rerank";
    }

    public static String LJIILLIIL(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1212970hYq c1212970hYq = (C1212970hYq) it.next();
                String strLIZIZ = c1212970hYq.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\t type:");
                sb.append(c1212970hYq.LJ());
                sb.append(" desc:");
                sb.append(strLIZIZ);
                sb.append(" \n");
                stringBuffer.append(StringBuilderCache.release(sb));
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJII(List<? extends C1212970hYq> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            for (C1212970hYq c1212970hYq : list) {
                Map<String, PitayaDocFeature> map = this.b;
                JsonObject jsonObject = null;
                if (map != null) {
                    PitayaDocFeature pitayaDocFeature = (PitayaDocFeature) ((LinkedHashMap) map).get(c1212970hYq.LIZJ());
                    if (pitayaDocFeature != null) {
                        String data = pitayaDocFeature.getData();
                        if (data != null) {
                            JsonElement jsonElement = new JsonParser().parse(data);
                            Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type com.google.gson.JsonObject");
                            jsonObject = (JsonObject) jsonElement;
                        }
                        c1212970hYq.LJIIJ(jsonObject);
                    }
                }
                c1212970hYq.LJIILIIL = true;
                c1212970hYq.LJIILJJIL.add("pitaya_doc_feature");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.sea48", "apdocfea", "java/lang/Exception", ProfileManager.VERSION);
            SearchSmartTools.LIZIZ("pitayaDocFeature 转化异常", false, false);
        }
    }

    public final void LJIIZILJ(FeedStructModel feedStructModel) {
        Object data;
        String desc;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete ");
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        Object obj = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof SearchMixFeed) && (baseFlowFeed = (BaseFlowFeed) data) != null && (aweme = baseFlowFeed.getAweme()) != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        CachalotALog.LJ("SearchRank-HL", StringBuilderCache.release(sb));
        C0ZHL moduleContext = this.a.getModuleContext();
        if (moduleContext != null && (c874120YAt = moduleContext.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
            }
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final CheckStatus LJFF(C1213000hYt searchSmartContext) {
        String str;
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        C1212880hYh c1212880hYh = searchSmartContext.LIZLLL;
        if (c1212880hYh != null) {
            str = c1212880hYh.LIZLLL;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, this.e)) {
            this.f = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1213080hZ1 c1213080hZ1 = C898940Z8f.LIZ;
        if (c1213080hZ1.LIZIZ()) {
            if (Intrinsics.areEqual(LJIIJ(searchSmartContext.LIZIZ), "rerank") && c1213080hZ1.LIZJ() > 0 && jCurrentTimeMillis - this.h < c1213080hZ1.LIZJ()) {
                return CheckStatus.FORBIDDEN_BY_INTERVAL;
            }
            if (Intrinsics.areEqual(LJIIJ(searchSmartContext.LIZIZ), "cache_data") && c1213080hZ1.LIZ() > 0 && jCurrentTimeMillis - this.h < c1213080hZ1.LIZ()) {
                return CheckStatus.FORBIDDEN_BY_INTERVAL;
            }
            if (Intrinsics.areEqual(searchSmartContext.LIZIZ, "slide_end") && c1213080hZ1.LIZLLL() > 0 && this.f >= c1213080hZ1.LIZLLL()) {
                return CheckStatus.FORBIDDEN_BY_INTERVAL;
            }
        }
        if (SearchAdOutFeedRankStatusLiveData.INSTANCE.getValue() == SearchAdOutFeedRankStatusEnum.RUNNING) {
            return CheckStatus.WAITE_ALLOW;
        }
        this.h = System.currentTimeMillis();
        return CheckStatus.INTERMEDIATE_ALLOW;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c5  */
    @Override // X.InterfaceC1213200hZD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJI(X.C1213000hYt r22) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedRerankDepend.LJI(X.0hYt):org.json.JSONObject");
    }

    public final void LJIILL(FeedStructModel feedStructModel, FeedStructModel feedStructModel2) {
        Object data;
        String desc;
        Object data2;
        String desc2;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        BaseFlowFeed baseFlowFeed2;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add frontItem: ");
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        Object obj = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof SearchMixFeed) && (baseFlowFeed2 = (BaseFlowFeed) data) != null && (aweme2 = baseFlowFeed2.getAweme()) != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" item: ");
        BusinessDataItem businessDataItem2 = feedStructModel2.getBusinessDataItem();
        if (businessDataItem2 != null) {
            data2 = businessDataItem2.getData();
        } else {
            data2 = null;
        }
        if ((data2 instanceof SearchMixFeed) && (baseFlowFeed = (BaseFlowFeed) data2) != null && (aweme = baseFlowFeed.getAweme()) != null) {
            desc2 = aweme.getDesc();
        } else {
            desc2 = null;
        }
        sb.append(desc2);
        CachalotALog.LJ("SearchRank-HL", StringBuilderCache.release(sb));
        C0ZHL moduleContext = this.a.getModuleContext();
        if (moduleContext != null && (c874120YAt = moduleContext.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ(feedStructModel2);
            }
        }
    }

    public final C1212970hYq LJIJI(int i, Object obj) {
        String str;
        String cardTypeName;
        String strLJFF;
        CardRenderExtra renderExtra;
        String str2;
        String str3;
        String cardTypeName2;
        String str4;
        CardRenderExtra renderExtra2;
        String str5;
        String str6 = null;
        String str7 = "";
        if (obj instanceof DynamicCardData) {
            DynamicCardData dynamicCardData = (DynamicCardData) obj;
            MultiColumnViewModel multiColumnViewModelLIZLLL = this.a.LIZLLL();
            Intrinsics.checkNotNullParameter(dynamicCardData, "<this>");
            Map<String, String> serverLogData = dynamicCardData.getServerLogData();
            if (serverLogData != null && (str5 = serverLogData.get("search_result_id")) != null) {
                str7 = str5;
            }
            Map<String, String> serverLogData2 = dynamicCardData.getServerLogData();
            if (serverLogData2 != null) {
                str3 = serverLogData2.get("list_item_id");
            } else {
                str3 = null;
            }
            String strValueOf = String.valueOf(dynamicCardData.getDocType());
            int page = dynamicCardData.getPage();
            String alaSrc = dynamicCardData.getAlaSrc();
            int i2 = !C0YQR.LIZIZ(dynamicCardData.getUiInfo(), multiColumnViewModelLIZLLL) ? 1 : 0;
            CardProtocalStruct mCardProtocalStruct = dynamicCardData.getMCardProtocalStruct();
            if (mCardProtocalStruct != null && (renderExtra2 = mCardProtocalStruct.getRenderExtra()) != null) {
                cardTypeName2 = renderExtra2.getCardTypeName();
            } else {
                cardTypeName2 = null;
            }
            if (str3 != null) {
                str4 = str7;
            } else {
                str4 = null;
            }
            C1212970hYq c1212970hYq = new C1212970hYq(str7, Integer.valueOf(i), null, strValueOf, Integer.valueOf(page), alaSrc, Integer.valueOf(i2), str3, cardTypeName2, str4);
            c1212970hYq.LJIIIZ(-1);
            String strLJFF2 = c1212970hYq.LJFF();
            if (strLJFF2.length() > 10) {
                strLJFF2 = strLJFF2.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strLJFF2, "substring(...)");
            }
            c1212970hYq.LJIIIIZZ(strLJFF2);
            return c1212970hYq;
        }
        if (obj instanceof SearchMixFeed) {
            SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
            MultiColumnViewModel multiColumnViewModelLIZLLL2 = this.a.LIZLLL();
            Intrinsics.checkNotNullParameter(searchMixFeed, "<this>");
            Map<String, String> serverLogData3 = searchMixFeed.getServerLogData();
            if (serverLogData3 != null && (str2 = serverLogData3.get("search_result_id")) != null) {
                str7 = str2;
            }
            Map<String, String> serverLogData4 = searchMixFeed.getServerLogData();
            if (serverLogData4 != null) {
                str = serverLogData4.get("list_item_id");
            } else {
                str = null;
            }
            String strValueOf2 = String.valueOf(searchMixFeed.getDocType());
            int i3 = searchMixFeed.page;
            String alaSrc2 = searchMixFeed.getAlaSrc();
            int i4 = !C0YQR.LIZIZ(searchMixFeed.uiInfo, multiColumnViewModelLIZLLL2) ? 1 : 0;
            CardProtocalStruct cardProtocalStruct = searchMixFeed.getCardProtocalStruct();
            if (cardProtocalStruct != null && (renderExtra = cardProtocalStruct.getRenderExtra()) != null) {
                cardTypeName = renderExtra.getCardTypeName();
            } else {
                cardTypeName = null;
            }
            if (str != null) {
                str6 = str7;
            }
            C1212970hYq c1212970hYq2 = new C1212970hYq(str7, Integer.valueOf(i), null, strValueOf2, Integer.valueOf(i3), alaSrc2, Integer.valueOf(i4), str, cardTypeName, str6);
            c1212970hYq2.LJIIIZ(-1);
            Aweme aweme = searchMixFeed.getAweme();
            if (aweme == null || (strLJFF = aweme.getDesc()) == null) {
                strLJFF = c1212970hYq2.LJFF();
            }
            if (strLJFF.length() > 10) {
                strLJFF = strLJFF.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "substring(...)");
            }
            c1212970hYq2.LJIIIIZZ(strLJFF);
            return c1212970hYq2;
        }
        return new C1212970hYq(null, Integer.valueOf(i), null, null, null, null, null, null, null, null);
    }

    @Override // X.InterfaceC1213200hZD
    public final void LJ(JSONObject result, final C1213000hYt searchSmartContext, final C1213180hZB callback) {
        Object objCreateFailure;
        C1212980hYr c1212980hYr;
        C884870Ygk c884870Ygk;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SearchSmartPitayaTrace searchSmartPitayaTrace = searchSmartContext.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJIIZILJ = System.currentTimeMillis();
        try {
            c1212980hYr = (C1212980hYr) GsonUtil.getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(result), C1212980hYr.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.sea48", "ores", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (c1212980hYr == null) {
            searchSmartContext.LJIIL.LJ(false);
            callback.onFailed(SearchSmartPitayaTrace.ErrorCode.REQUEST_NO_DIFF.getErrorId(), "output data empty");
            return;
        }
        List<String> listLIZIZ = c1212980hYr.LIZIZ();
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            List<String> listLIZIZ2 = c1212980hYr.LIZIZ();
            if (this.g == null) {
                C0ZHL moduleContext = this.a.getModuleContext();
                if (moduleContext != null) {
                    fragment = moduleContext.LIZIZ;
                } else {
                    fragment = null;
                }
                this.g = C2038707ry.LIZ(fragment);
            }
            String strLIZLLL = c1212980hYr.LIZLLL();
            if (strLIZLLL != null && (c884870Ygk = this.g) != null) {
                c884870Ygk.Yk1(searchSmartContext.LJI, strLIZLLL, listLIZIZ2);
            }
        }
        if (Intrinsics.areEqual(c1212980hYr.LIZ(), "cache_data")) {
            Integer numLIZJ = c1212980hYr.LIZJ();
            if (numLIZJ != null && numLIZJ.intValue() == 0) {
                SearchSmartPitayaTrace searchSmartPitayaTrace2 = searchSmartContext.LJIIL;
                searchSmartPitayaTrace2.getClass();
                searchSmartPitayaTrace2.LJJ = System.currentTimeMillis();
                searchSmartPitayaTrace2.LIZIZ = "cache_data_success";
                SearchSmartTools.LIZIZ("cache_data_success", true, false);
                callback.onSuccess();
                return;
            }
            SearchSmartPitayaTrace searchSmartPitayaTrace3 = searchSmartContext.LJIIL;
            searchSmartPitayaTrace3.getClass();
            searchSmartPitayaTrace3.LJJ = System.currentTimeMillis();
            searchSmartPitayaTrace3.LIZIZ = "cache_data_failed";
            SearchSmartTools.LIZIZ("cache_data_failed", true, false);
            callback.onFailed(SearchSmartPitayaTrace.ErrorCode.CACHE_DATA_ERROR.getErrorId(), "cache data error");
            return;
        }
        if (c1212980hYr.LJFF()) {
            SearchSmartPitayaTrace searchSmartPitayaTrace4 = searchSmartContext.LJIIL;
            searchSmartPitayaTrace4.getClass();
            searchSmartPitayaTrace4.LJIJ = System.currentTimeMillis();
            searchSmartPitayaTrace4.LIZIZ = "fake_rerank_success";
            SearchSmartTools.LIZIZ("fake_rerank_success", true, false);
            callback.onFailed(SearchSmartPitayaTrace.ErrorCode.FAKE_RERANK.getErrorId(), "fake rerank");
            return;
        }
        final C1212970hYq c1212970hYqLJI = c1212980hYr.LJI();
        final C1212970hYq c1212970hYqLJII = c1212980hYr.LJII();
        final List<C1212970hYq> listLJIIJ = c1212980hYr.LJIIJ();
        if (c1212970hYqLJI != null && c1212970hYqLJII != null && listLJIIJ != null && !listLJIIJ.isEmpty()) {
            final String strLJ = c1212980hYr.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            final boolean zLJIIIIZZ = c1212980hYr.LJIIIIZZ();
            final int iLJIIJJI = c1212980hYr.LJIIJJI();
            final List<C1212970hYq> listLJIIIZ = c1212980hYr.LJIIIZ();
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hYp
                public CallbackRunnable _d_p;

                /* JADX WARN: Code restructure failed: missing block: B:124:0x027c, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(r26, r1.LJI()) == false) goto L125;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:130:0x02e5, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(r26, r1.LJI()) == false) goto L131;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:238:0x0536, code lost:
                
                    r11 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r30.get(r12.LJFF());
                 */
                /* JADX WARN: Code restructure failed: missing block: B:239:0x0546, code lost:
                
                    if (r14.hasPrevious() == false) goto L257;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:240:0x0548, code lost:
                
                    r12 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r30.get(r0.get(r14.previousIndex()).LJFF());
                 */
                /* JADX WARN: Code restructure failed: missing block: B:241:0x0560, code lost:
                
                    if (r11 == null) goto L255;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:242:0x0562, code lost:
                
                    if (r12 == null) goto L255;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:244:0x0568, code lost:
                
                    if (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedRerankDepend.LJIIIIZZ(r11) == false) goto L256;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:246:0x0572, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(r11.m1036getParent(), r9) == false) goto L249;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:248:0x0578, code lost:
                
                    if (r8.size() != 0) goto L254;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:249:0x057a, code lost:
                
                    r9 = r11.m1036getParent();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:250:0x057e, code lost:
                
                    if (r9 == null) goto L254;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:251:0x0580, code lost:
                
                    r10.add(new X.C1213040hYx(r9, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedRerankDepend.LJIIL(r12)));
                    r0 = r9.getChildren();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:252:0x0590, code lost:
                
                    if (r0 == null) goto L254;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:253:0x0592, code lost:
                
                    r8.addAll(r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:254:0x0595, code lost:
                
                    r8.remove(r11);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:255:0x0598, code lost:
                
                    r14.remove();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:256:0x059d, code lost:
                
                    r10.add(new X.C1213040hYx(r11, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedRerankDepend.LJIIL(r12)));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:257:0x05aa, code lost:
                
                    r12 = r0;
                 */
                /* JADX WARN: Removed duplicated region for block: B:346:0x07bc  */
                /* JADX WARN: Removed duplicated region for block: B:82:0x01aa  */
                /* JADX WARN: Removed duplicated region for block: B:85:0x01b6  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x01f0  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x01f2  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 2557
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1212960hYp.run():void");
                }
            });
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_FAILED.getErrorId(), "onResult failed: " + Result.m1869exceptionOrNullimpl(objCreateFailure));
                return;
            }
            return;
        }
        searchSmartContext.LJIIL.LJ(false);
        callback.onFailed(SearchSmartPitayaTrace.ErrorCode.REQUEST_NO_DIFF.getErrorId(), "rank card info empty");
    }

    public final void LJIJ(int i, List list, int i2, List list2, boolean z) {
        StringBuffer stringBuffer;
        Fragment fragment;
        Context context;
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C1212970hYq c1212970hYq = (C1212970hYq) it.next();
                if (!Intrinsics.areEqual(c1212970hYq.LIZ(), "delete")) {
                    arrayList.add(c1212970hYq);
                }
            }
            String strLJIILLIIL = LJIILLIIL(list);
            String strLJIILLIIL2 = LJIILLIIL(arrayList);
            if (z) {
                stringBuffer = new StringBuffer("全部重排生效\n");
            } else {
                stringBuffer = new StringBuffer("部分重排生效\n");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("重排起始位置: ");
            sb.append(i);
            sb.append(", 重排结束位置: ");
            sb.append(i2);
            sb.append(" \n");
            stringBuffer.append(StringBuilderCache.release(sb));
            stringBuffer.append("=====原始列表====\n");
            stringBuffer.append(strLJIILLIIL);
            stringBuffer.append("===算法包返回列表===\n");
            stringBuffer.append(strLJIILLIIL2);
            C0ZHL moduleContext = this.a.getModuleContext();
            if (moduleContext != null && (fragment = moduleContext.LIZIZ) != null && (context = fragment.getContext()) != null) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.message(stringBuffer.toString());
                duxAlertDialogBuilder.title("重排信息");
                duxAlertDialogBuilder.horizontalButton();
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.cancelable(true);
                duxAlertDialogBuilder.show();
            }
        }
    }
}
