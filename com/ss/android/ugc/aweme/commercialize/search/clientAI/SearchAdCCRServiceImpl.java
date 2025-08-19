package com.ss.android.ugc.aweme.commercialize.search.clientAI;

import X.C01LJ;
import X.C19BU;
import X.C19BV;
import X.C19BX;
import X.InterfaceC890820YqL;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrRefineExperiment;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SearchAdCCRServiceImpl implements ISearchAdCCRService {
    public static volatile SearchAdCCRServiceImpl LJI;
    public C19BV LIZ;
    public InterfaceC890820YqL LIZIZ;
    public String LIZJ;
    public Aweme LIZLLL;
    public volatile boolean LJ;
    public final C19BX LJFF = new JsEventSubscriber() { // from class: X.19BX
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Object objCreateFailure;
            String string;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            SearchAdCCRServiceImpl searchAdCCRServiceImpl = this.a;
            try {
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("cid");
                } else {
                    string = null;
                }
                searchAdCCRServiceImpl.LIZJ = new BigDecimal(string).toPlainString();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.cli6.SearchAdCCRServiceImpl$subscriber$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            SearchAdCCRServiceImpl searchAdCCRServiceImpl2 = this.a;
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                searchAdCCRServiceImpl2.LIZJ = null;
            }
        }
    };

    public static SearchAdCCRServiceImpl LIZIZ() {
        if (LJI == null) {
            synchronized (SearchAdCCRServiceImpl.class) {
                if (LJI == null) {
                    LJI = new SearchAdCCRServiceImpl();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService
    public final void registerReportEvent() {
        if (!this.LJ) {
            EventCenter.registerJsEventSubscriber("report_submit", this.LJFF);
            this.LJ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService
    public final void unRegisterReportEvent() {
        this.LJ = false;
        EventCenter.unregisterJsEventSubscriber("report_submit", this.LJFF);
    }

    public static ISearchAdCCRService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdCCRService.class, false);
        if (serviceFromMap != null) {
            return (ISearchAdCCRService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService
    public final void setListFetch(C19BV c19bv) {
        this.LIZ = c19bv;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService
    public final void setReRankInnerListFetch(InterfaceC890820YqL interfaceC890820YqL) {
        this.LIZIZ = interfaceC890820YqL;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[EDGE_INSN: B:99:0x00aa->B:38:0x00aa BREAK  A[LOOP:0: B:11:0x0036->B:102:0x0036]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016b A[PHI: r2
      0x016b: PHI (r2v4 org.json.JSONObject) = (r2v6 org.json.JSONObject), (r2v7 org.json.JSONObject) binds: [B:41:0x00b1, B:39:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19BU LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r22) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):X.19BU");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService
    public final void onResume(boolean z) {
        List<FeedStructModel> listEmptyList;
        Aweme next;
        Object data;
        String creativeIdStr;
        String creativeIdStr2;
        BusinessDataItem businessDataItem;
        String str = this.LIZJ;
        if (str != null) {
            ArrayList arrayList = new ArrayList();
            try {
                AdFeedbackTag adFeedbackTag = new AdFeedbackTag();
                adFeedbackTag.setId("report");
                adFeedbackTag.setPositive(-1);
                adFeedbackTag.setName("举报");
                Result.m1866constructorimpl(Boolean.valueOf(arrayList.add(adFeedbackTag)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.cli6.sea57", "handleCCRFromReport", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (!arrayList.isEmpty()) {
                C19BV c19bv = this.LIZ;
                if (c19bv == null || (listEmptyList = c19bv.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator<FeedStructModel> it = listEmptyList.iterator();
                loop0: while (true) {
                    if (it.hasNext()) {
                        FeedStructModel next2 = it.next();
                        if (next2 != null && (businessDataItem = next2.getBusinessDataItem()) != null) {
                            data = businessDataItem.getData();
                        } else {
                            data = null;
                        }
                        if (data instanceof DynamicCardData) {
                            AdEventUtil.INSTANCE.getClass();
                            AwemeRawAd awemeRawAdLIZIZ = AdEventUtil.LIZIZ((DynamicPatch) data);
                            if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null && creativeIdStr.length() != 0 && Intrinsics.areEqual(str, creativeIdStr)) {
                                List<Aweme> awemeList = ((DynamicPatch) data).getAwemeList();
                                if (awemeList == null) {
                                    awemeList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                Iterator<Aweme> it2 = awemeList.iterator();
                                while (it2.hasNext()) {
                                    next = it2.next();
                                    if (next != null && next.isAd()) {
                                        break loop0;
                                    }
                                }
                            }
                        } else if ((data instanceof BaseFlowFeed) && (next = ((BaseFlowFeed) data).getAweme()) != null && next.isAd()) {
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(next);
                            if (awemeRawAdLIZIZ2 != null) {
                                creativeIdStr2 = awemeRawAdLIZIZ2.getCreativeIdStr();
                            } else {
                                creativeIdStr2 = null;
                            }
                            if (Intrinsics.areEqual(creativeIdStr2, str)) {
                                break;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZIL(next);
                handleAdCcrFromLongClick(next, arrayList);
                if (z) {
                    this.LIZLLL = next;
                }
            }
        }
        this.LIZJ = null;
        if (this.LIZLLL != null && !z) {
            ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZIL(this.LIZLLL);
            this.LIZLLL = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService
    public final void handleAdCcrFromButton(String str, Map<String, ? extends Object> map) {
        C19BV c19bv;
        List<FeedStructModel> listLIZ;
        Object data;
        String creativeIdStr;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr2;
        BusinessDataItem businessDataItem;
        String str2;
        String strOptString;
        if (str != null && map != null && SearchAdCCrRefineExperiment.LIZ()) {
            ArrayList arrayList = new ArrayList();
            Object obj = map.get("text_info");
            if ((obj instanceof String) && (str2 = (String) obj) != null) {
                try {
                    AdFeedbackTag adFeedbackTag = new AdFeedbackTag();
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("question_0");
                    if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("checkId")) == null) {
                        strOptString = "";
                    }
                    adFeedbackTag.setId(strOptString);
                    Result.m1866constructorimpl(Boolean.valueOf(arrayList.add(adFeedbackTag)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.cli6.sea57", "hadccfbut", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            if (!arrayList.isEmpty() && (c19bv = this.LIZ) != null && (listLIZ = c19bv.LIZ()) != null) {
                for (FeedStructModel feedStructModel : listLIZ) {
                    if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    if (data instanceof DynamicCardData) {
                        AdEventUtil.INSTANCE.getClass();
                        AwemeRawAd awemeRawAdLIZIZ2 = AdEventUtil.LIZIZ((DynamicPatch) data);
                        if (awemeRawAdLIZIZ2 != null) {
                            creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
                        } else {
                            creativeIdStr = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(creativeIdStr) && Intrinsics.areEqual(str, creativeIdStr)) {
                            List<Aweme> awemeList = ((DynamicPatch) data).getAwemeList();
                            if (awemeList != null) {
                                for (Aweme aweme2 : awemeList) {
                                    if (aweme2 != null && aweme2.isAd()) {
                                        handleAdCcrFromLongClick(aweme2, arrayList);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    } else if ((data instanceof BaseFlowFeed) && (aweme = ((BaseFlowFeed) data).getAweme()) != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeIdStr2 = awemeRawAdLIZIZ.getCreativeIdStr()) != null && creativeIdStr2.equals(str)) {
                        handleAdCcrFromLongClick(aweme, arrayList);
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdCCRService
    public final void handleAdCcrFromLongClick(Aweme aweme, final List<? extends AdFeedbackTag> list) {
        Object objCreateFailure;
        List<Aweme> listEmptyList;
        List<Aweme> listEmptyList2;
        AwemeRawAd awemeRawAd = CommonAdDataBaseUtils.getAwemeRawAd(aweme);
        if ((awemeRawAd == null || !Intrinsics.areEqual(awemeRawAd.getShowAdLabel(), Boolean.FALSE)) && SearchAdCCrRefineExperiment.LIZ()) {
            try {
                InterfaceC890820YqL interfaceC890820YqL = this.LIZIZ;
                if (interfaceC890820YqL == null || (listEmptyList = interfaceC890820YqL.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C19BV c19bv = this.LIZ;
                if (c19bv == null || (listEmptyList2 = c19bv.LIZIZ()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                objCreateFailure = CollectionsKt___CollectionsKt.plus((Collection) listEmptyList, (Iterable) listEmptyList2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.cli6.sea57", "hadccfloncl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            JSONObject jSONObjectAnyToJSONObject = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            final List list2 = (List) objCreateFailure;
            if (list2 != null && !list2.isEmpty() && !list2.isEmpty() && aweme != null && CommonAdDataBaseUtils.getAwemeRawAd(aweme) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    Aweme aweme2 = (Aweme) obj;
                    AwemeRawAd awemeRawAd2 = CommonAdDataBaseUtils.getAwemeRawAd(aweme2);
                    if (aweme2 != null && aweme2.isAd() && awemeRawAd2 != null && Intrinsics.areEqual(awemeRawAd2.getShowAdLabel(), Boolean.TRUE) && !CommonAdUtilsKt.LJIIJ(aweme2)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(LIZJ((Aweme) it.next()));
                    }
                    final C19BU c19buLIZJ = LIZJ(aweme);
                    try {
                        jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(new Gson(), new Object(arrayList2, c19buLIZJ, list) { // from class: X.0b8M

                            @SerializedName("extra_items")
                            public final List<C19BU> LIZ;

                            @SerializedName("current_item")
                            public final C19BU LIZIZ;

                            @SerializedName("ad_feedback_tags")
                            public final List<AdFeedbackTag> LIZJ;

                            public final boolean equals(Object obj2) {
                                if (this == obj2) {
                                    return true;
                                }
                                if (!(obj2 instanceof C965910b8M)) {
                                    return false;
                                }
                                C965910b8M c965910b8M = (C965910b8M) obj2;
                                return Intrinsics.areEqual(this.LIZ, c965910b8M.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965910b8M.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965910b8M.LIZJ);
                            }

                            public final int hashCode() {
                                int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                                List<AdFeedbackTag> list3 = this.LIZJ;
                                return iHashCode + (list3 == null ? 0 : list3.hashCode());
                            }

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("SearchAdCCRParams(extraList=");
                                sb.append(this.LIZ);
                                sb.append(", currentAdItem=");
                                sb.append(this.LIZIZ);
                                sb.append(", adFeedbackTags=");
                                sb.append(this.LIZJ);
                                sb.append(')');
                                return StringBuilderCache.release(sb);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                Intrinsics.checkNotNullParameter(arrayList2, "extraList");
                                Intrinsics.checkNotNullParameter(c19buLIZJ, "currentAdItem");
                                this.LIZ = arrayList2;
                                this.LIZIZ = c19buLIZJ;
                                this.LIZJ = list;
                            }
                        });
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.sea.cli6.sea57", "ruccpi", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (jSONObjectAnyToJSONObject != null) {
                        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).runTask("search_ad_ccr_opt", new PTYTaskData(jSONObjectAnyToJSONObject), new PTYTaskConfig(true, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl$runCcrPitaya$2
                            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                                List<String> listLIZ;
                                if (!z) {
                                    return;
                                }
                                List<Aweme> list3 = list2;
                                Unit unit = null;
                                if (pTYTaskData != null) {
                                    try {
                                        JSONObject params = pTYTaskData.getParams();
                                        if (params != null) {
                                            C01LJ c01lj = (C01LJ) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C01LJ.class);
                                            if (c01lj != null && c01lj.LIZ() != null) {
                                                List<String> listLIZ2 = c01lj.LIZ();
                                                if (listLIZ2 != null && listLIZ2.isEmpty()) {
                                                    return;
                                                }
                                                if (list3 != null) {
                                                    for (Aweme aweme3 : list3) {
                                                        if (aweme3 != null && aweme3.getAid() != null && (listLIZ = c01lj.LIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZ, aweme3.getAid())) {
                                                            ISearchService.Companion.LIZ(ISearchService.LIZ).LLLLZIL(aweme3);
                                                        }
                                                    }
                                                    unit = Unit.INSTANCE;
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.com1.sea.cli6.SearchAdCCRServiceImpl$runCcrPitaya$2", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                                        return;
                                    }
                                }
                                Result.m1866constructorimpl(unit);
                            }
                        });
                    }
                }
            }
        }
    }
}
