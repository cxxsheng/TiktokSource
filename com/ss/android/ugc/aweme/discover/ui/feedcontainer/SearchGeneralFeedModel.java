package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC888670Yms;
import X.C0Z5W;
import X.C0Z5Z;
import X.C1020003s3;
import X.C1165780gKj;
import X.C1178580gfN;
import X.C1182980gmT;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C1972707hK;
import X.C888370YmO;
import X.C888730Ymy;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C899580ZAr;
import X.InterfaceC897260Z1t;
import Y.ACallableS47S0300000_9;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class SearchGeneralFeedModel extends AbstractC888670Yms {
    public final CachalotContext d;
    public SearchResultParam e;
    public InterfaceC897260Z1t f;
    public ISearchKeywordContract$IKeywordPresenter g;
    public String h;
    public String i;

    /* JADX WARN: Multi-variable type inference failed */
    public final QueryCorrectInfo LJIIZILJ() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        FeedModel feedModel = (FeedModel) t2;
        Gson gson = C898070Z4w.LIZ;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        GlobalDoodleConfig globalDoodleConfigLJIIIIZZ = C898070Z4w.LJIIIIZZ(feedModel);
        if (globalDoodleConfigLJIIIIZZ == null) {
            return null;
        }
        return globalDoodleConfigLJIIIIZZ.queryCorrectInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final SearchAdInfo LJIJJ() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        FeedModel feedModel = (FeedModel) t2;
        Gson gson = C898070Z4w.LIZ;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        GlobalDoodleConfig globalDoodleConfigLJIIIIZZ = C898070Z4w.LJIIIIZZ(feedModel);
        if (globalDoodleConfigLJIIIIZZ == null) {
            return null;
        }
        return globalDoodleConfigLJIIIIZZ.adInfo;
    }

    public final String LJIL() {
        String str;
        SearchCommonMobParam searchCommonMobParam = (SearchCommonMobParam) this.d.LIZLLL(SearchCommonMobParam.class);
        if (searchCommonMobParam == null || (str = searchCommonMobParam.LIZ) == null) {
            return "";
        }
        return str;
    }

    public final String LJIILL() {
        C899580ZAr keyword;
        String searchFrom;
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter = this.g;
        if (iSearchKeywordContract$IKeywordPresenter != null && (keyword = iSearchKeywordContract$IKeywordPresenter.getKeyword()) != null) {
            SearchResultParam searchResultParam = this.e;
            if (searchResultParam == null || (searchFrom = searchResultParam.getSearchFrom()) == null) {
                searchFrom = "null";
            }
            if (Intrinsics.areEqual(searchFrom, "guide_search") && !C1020003s3.LIZIZ(keyword.LIZJ)) {
                return keyword.LIZJ;
            }
            if (this.a != 1 && !C1020003s3.LIZIZ(keyword.LIZIZ)) {
                return keyword.LIZIZ;
            }
            return keyword.LIZ;
        }
        return "";
    }

    public SearchGeneralFeedModel(CachalotContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = context;
        this.i = "";
    }

    @Override // X.C0G80
    public boolean checkParams(Object... param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!C1020003s3.LIZIZ(LJIILIIL(param)) || param.length < 2) {
            return true;
        }
        return false;
    }

    public final String LJIILIIL(Object... params) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1020003s3.LIZIZ(LJIILL())) {
            return LJIILL();
        }
        loop0: while (true) {
            objArr = params;
            while (objArr.length == 1) {
                Object obj = objArr[0];
                if (!(obj instanceof Object[])) {
                    break loop0;
                }
                objArr = (Object[]) obj;
                if (objArr == null) {
                    break;
                }
            }
        }
        if (objArr.length > 1) {
            Object obj2 = objArr[1];
            if (obj2 instanceof String) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                return (String) obj2;
            }
            return "";
        }
        return "";
    }

    @Override // X.C0G80
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public void handleData(C898510Z6o c898510Z6o) {
        try {
            LJJII(c898510Z6o);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.sea453", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
            c0z5wLIZ.LJFF();
            c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0YyN
                @Override // X.C0Z5Y
                public final void LIZIZ(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LIZIZ.mData = null;
                }
            });
            c0z5wLIZ.LIZLLL(th);
        }
    }

    public void LJJI(FeedModel feedModel) {
        BusinessDataItem businessDataItem;
        if (feedModel != null) {
            feedModel.setBusinessName(this.d.LIZLLL);
            feedModel.setContainerName(this.d.LIZIZ);
            JsonObject log = feedModel.getLog();
            for (FeedStructModel feedStructModel : feedModel.getFlatList()) {
                if (log != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
                    JsonObject log2 = businessDataItem.getLog();
                    if (log2 == null) {
                        log2 = new JsonObject();
                    }
                    for (String str : log.keySet()) {
                        if (!log2.has(str)) {
                            log2.add(str, log.get(str));
                        }
                    }
                    LogPbBean logPb = feedModel.getLogPb();
                    if (logPb != null) {
                        log2.addProperty("log_pb", C1972707hK.LIZ.LJFF(logPb.getImprId()));
                    }
                    businessDataItem.setLog(log2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void LJJII(C898510Z6o c898510Z6o) throws JSONException {
        String str;
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        QueryCorrectInfo queryCorrectInfo;
        String imprId;
        JsonObject jsonObjectLIZJ;
        String strLJ;
        boolean z;
        String str2;
        GlobalDoodleConfig globalDoodleConfigLJIIIIZZ;
        String searchFrom;
        GlobalDoodleConfig globalDoodleConfigLJIIIIZZ2;
        if (c898510Z6o != 0) {
            c898510Z6o.LJIIL();
        }
        if (c898510Z6o != 0 && (globalDoodleConfigLJIIIIZZ2 = C898070Z4w.LJIIIIZZ(c898510Z6o)) != null) {
            str = globalDoodleConfigLJIIIIZZ2.requestKeyword;
        } else {
            str = null;
        }
        if (!C1020003s3.LIZ(str, LJIILL())) {
            JSONObject jSONObject = new JSONObject();
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            String str3 = "null";
            if (iSearchCommonMobParamProviderLIZ == null) {
                strLJ = "null";
            } else {
                strLJ = C1165780gKj.LJ(iSearchCommonMobParamProviderLIZ.LJJIJIIJIL());
                Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
            }
            jSONObject.put("search_type", strLJ);
            SearchResultParam searchResultParam = this.e;
            if (searchResultParam != null && (searchFrom = searchResultParam.getSearchFrom()) != null) {
                str3 = searchFrom;
            }
            jSONObject.put("search_from", str3);
            boolean z2 = false;
            if (LJIIZILJ() == null) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_correct", z);
            if (this.a == 1) {
                z2 = true;
            }
            jSONObject.put("is_refresh", z2);
            if (c898510Z6o != 0 && (globalDoodleConfigLJIIIIZZ = C898070Z4w.LJIIIIZZ(c898510Z6o)) != null) {
                str2 = globalDoodleConfigLJIIIIZZ.requestKeyword;
            } else {
                str2 = null;
            }
            jSONObject.put("is_server_keyword_null", C1020003s3.LIZIZ(str2));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_keyword_conflict", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel", "checkKeywordConflict", "(Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/SearchFeedModel;)V", "0");
        }
        SearchResultParam searchResultParam2 = this.e;
        if (searchResultParam2 != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(searchResultParam2);
            searchResultShowEventLJIIIIZZ.LJJJI();
            searchResultShowEventLJIIIIZZ.LJIILL(c898510Z6o);
            if (c898510Z6o != 0 && (jsonObjectLIZJ = c898510Z6o.LIZJ()) != null) {
                searchResultShowEventLJIIIIZZ.LJJLIIIJ = jsonObjectLIZJ;
            }
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(this.e);
            c1184960gpfLIZIZ.LIZLLL();
            c1184960gpfLIZIZ.LIZIZ(this.h);
        }
        if (c898510Z6o != 0) {
            this.d.LIZIZ(LogPbBean.class, new ALambdaS852S0100000_21(c898510Z6o.getLogPb(), 560));
            if (this.a == 1) {
                this.mData = c898510Z6o;
                if (C1020003s3.LIZIZ(c898510Z6o.a)) {
                    LogPbBean logPb = c898510Z6o.getLogPb();
                    if (logPb == null || (imprId = logPb.getImprId()) == null) {
                        imprId = "";
                    }
                    c898510Z6o.a = imprId;
                }
                C1972707hK.LIZ.LJII(c898510Z6o.getLogPb(), c898510Z6o.a);
                Gson gson = C898070Z4w.LIZ;
                GlobalDoodleConfig globalDoodleConfigLJIIIIZZ3 = C898070Z4w.LJIIIIZZ(c898510Z6o);
                if (globalDoodleConfigLJIIIIZZ3 != null && (queryCorrectInfo = globalDoodleConfigLJIIIIZZ3.queryCorrectInfo) != null) {
                    queryCorrectInfo.setRequestId(c898510Z6o.a);
                }
                this.h = c898510Z6o.a;
            } else {
                ((FeedModel) this.mData).setBusinessConfigJson(c898510Z6o.getBusinessConfigJson());
                ((C898510Z6o) this.mData).LJIIL();
                this.c = c898510Z6o;
            }
            LJJI(c898510Z6o);
        }
        this.f = null;
        if (c898510Z6o != 0 && (businessData = c898510Z6o.getBusinessData()) != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                BusinessDataItem next = it.next();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Object data = next.getData();
                if (data instanceof SearchDynamicPatch) {
                    Task.call(new ACallableS47S0300000_9(objectRef, data, c898510Z6o, 1), Task.BACKGROUND_EXECUTOR);
                }
            }
        }
    }
}
