package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.AbstractC1198160hAx;
import X.C0YDX;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1184050goC;
import X.C1185620gqj;
import X.C1193780h3t;
import X.C1193800h3v;
import X.C1195050h5w;
import X.C1197710hAE;
import X.C1197730hAG;
import X.C1197790hAM;
import X.C1197800hAN;
import X.C1198550hBa;
import X.C1198830hC2;
import X.C1199820hDd;
import X.C1972707hK;
import X.C877770YOu;
import X.C882420Ycn;
import X.InterfaceC1193810h3w;
import X.InterfaceC1197880hAV;
import X.InterfaceC1198660hBl;
import X.InterfaceC1198730hBs;
import Y.AConsumerS113S0100000_26;
import Y.AOSubscribeS369S0200000_26;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BannerData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BasicInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.EmptyConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ExtraInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.LoadMoreConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.OuterCardLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SuspensionLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.VideoQueryData;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeelGoodInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.util.ReCreateCache;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchHistoryExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchReCreateExperiment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PhotoSearchModelV1 extends AbstractC1198160hAx implements InterfaceC1193810h3w {
    public static final /* synthetic */ int V = 0;
    public final MutableLiveData<Integer> A;
    public String B;
    public final Lazy C;
    public String D;
    public final ItemMobParam E;
    public boolean F;
    public boolean G;
    public String H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<SearchAggregateCommodity> f12181J;
    public final MutableLiveData K;
    public List<ResultSectionConfig> L;
    public final Lazy M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public String f12182O;
    public String P;
    public FeelGoodInfo Q;
    public List<VideoQueryData> R;
    public final MutableLiveData<Pair<List<SearchAggregateCommodity>, SearchAggregateCommodity>> S;
    public final MutableLiveData<Pair<List<SearchAggregateCommodity>, Integer>> T;
    public final MutableLiveData<SearchAggregateCommodity> U;
    public PhotoEnterModel e;
    public C1183050gma f;
    public ECSearchCommodityResponse h;
    public String k;
    public C1197790hAM o;
    public ECSearchCommodityResponse q;
    public CommodityResultParam r;
    public ECSearchCommodityResponse s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<SearchAggregateCommodity> f12184t;
    public final MutableLiveData u;
    public final MutableLiveData<SearchAggregateCommodity> v;
    public final MutableLiveData w;
    public final MutableLiveData<String> x;
    public final MutableSharedFlow<Unit> y;
    public final SharedFlow<Unit> z;
    public final String d = "PhotoSearchModelV1";
    public final SearchResultParam g = new SearchResultParam();
    public SearchPhotoRequest i = new SearchPhotoRequest();
    public final C1197730hAG j = new C1197730hAG();
    public final MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<ImageInfo> f12183m = new MutableLiveData<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public long p = -1;

    @Override // X.InterfaceC1195610h6q
    public final MutableLiveData<C1195050h5w> HM0() {
        return null;
    }

    @Override // X.InterfaceC1193810h3w
    public final PhotoEnterModel BD0() {
        return this.e;
    }

    @Override // X.InterfaceC1195610h6q
    public final SearchPhotoRequest Du0() {
        return this.i;
    }

    @Override // X.InterfaceC1193810h3w
    public final String getBtm() {
        return this.H;
    }

    @Override // X.InterfaceC1193810h3w
    public final String dK() {
        return this.i.LIZLLL;
    }

    @Override // X.InterfaceC1195610h6q
    public final MutableLiveData<C1197710hAE<?>> qx() {
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData = this.l;
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.search.vision.model.data.Resources<*>>");
        return mutableLiveData;
    }

    public final InterfaceC1197880hAV gl1() {
        return (InterfaceC1197880hAV) this.M.getValue();
    }

    public final boolean hl1() {
        List<ResultSectionConfig> list = this.L;
        if (list == null || list.size() <= 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1195610h6q
    public final boolean isHasMore() {
        if (hl1()) {
            InterfaceC1197880hAV interfaceC1197880hAVGl1 = gl1();
            if (interfaceC1197880hAVGl1 == null) {
                return false;
            }
            return interfaceC1197880hAVGl1.LIZ();
        }
        ECSearchCommodityResponse eCSearchCommodityResponse = this.h;
        if (eCSearchCommodityResponse == null) {
            return false;
        }
        Intrinsics.checkNotNull(eCSearchCommodityResponse);
        if (!eCSearchCommodityResponse.hasMore()) {
            return false;
        }
        return true;
    }

    public PhotoSearchModelV1() {
        new LinkedList();
        MutableLiveData<SearchAggregateCommodity> mutableLiveData = new MutableLiveData<>();
        this.f12184t = mutableLiveData;
        this.u = mutableLiveData;
        MutableLiveData<SearchAggregateCommodity> mutableLiveData2 = new MutableLiveData<>();
        this.v = mutableLiveData2;
        this.w = mutableLiveData2;
        this.x = new MutableLiveData<>();
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.y = mutableSharedFlowMutableSharedFlow$default;
        this.z = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.A = new MutableLiveData<>();
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(867));
        this.D = UGCMonitor.TYPE_PHOTO;
        ItemMobParam.LJLIL.getClass();
        this.E = new ItemMobParam();
        this.H = "";
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1007));
        MutableLiveData<SearchAggregateCommodity> mutableLiveData3 = new MutableLiveData<>();
        this.f12181J = mutableLiveData3;
        this.K = mutableLiveData3;
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(868));
        this.S = new MutableLiveData<>();
        this.T = new MutableLiveData<>();
        this.U = new MutableLiveData<>();
    }

    @Override // X.InterfaceC1195610h6q
    public final void bS(String str) {
        this.k = str;
    }

    @Override // X.InterfaceC1193810h3w
    public final void cS0(SearchAggregateCommodity searchAggregateCommodity) {
        this.U.setValue(searchAggregateCommodity);
    }

    @Override // X.InterfaceC1195610h6q
    public final void N4(PhotoEnterModel photoEnterModel) {
        Intrinsics.checkNotNullParameter(photoEnterModel, "photoEnterModel");
        rl1(photoEnterModel);
    }

    public final void rl1(PhotoEnterModel photoEnterModel) {
        this.e = photoEnterModel;
        ((PhotoSearchRepoV1) this.C.getValue()).LIZIZ = photoEnterModel;
    }

    @Override // X.InterfaceC1195610h6q
    public final void Ca0(int i) {
        C1183050gma c1183050gma = new C1183050gma(i);
        this.f = c1183050gma;
        ((PhotoSearchRepoV1) this.C.getValue()).LIZJ = c1183050gma;
        this.g.fragmentCode = i;
    }

    public final List<SearchAggregateCommodity> fl1(ECSearchCommodityResponse data) {
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        FeedSection feedSection;
        Intrinsics.checkNotNullParameter(data, "data");
        if (hl1()) {
            PageData pageDataLJJLIIIJLLLLLLLZ = data.LJJLIIIJLLLLLLLZ();
            if (pageDataLJJLIIIJLLLLLLLZ != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null && (feedSection = (FeedSection) CollectionsKt___CollectionsKt.getOrNull(feedSections, 0)) != null) {
                return feedSection.getItems();
            }
            return null;
        }
        return C1185620gqj.LIZIZ(data);
    }

    public final void ql1(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_type", "photo_search");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("pull_type", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_trigger", jSONObject, "com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1", "com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1", "sendLogPhotoSearchNetworkStart", "(Z)V", "0");
    }

    @Override // X.InterfaceC1195610h6q
    public final void cj(String str) throws JSONException {
        Integer numValueOf;
        int iIntValue;
        C1197800hAN c1197800hANYk1;
        String sortParams;
        String str2;
        Integer num;
        BizData bizDataLJJLIIIJLJLI;
        LoadMoreConfig loadMoreConfig;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ql1(true);
        String str3 = null;
        this.l.setValue(new C1197710hAE<>(null, null, Status.LoadMoreLoading, null));
        if (hl1()) {
            gl1().loadMore();
            return;
        }
        ECSearchCommodityResponse eCSearchCommodityResponse = this.h;
        if (eCSearchCommodityResponse != null && (bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI()) != null && (loadMoreConfig = bizDataLJJLIIIJLJLI.getLoadMoreConfig()) != null) {
            numValueOf = Integer.valueOf(loadMoreConfig.getCursor());
        } else {
            numValueOf = null;
        }
        SearchPhotoRequest searchPhotoRequest = this.i;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        searchPhotoRequest.LJII = iIntValue;
        searchPhotoRequest.LIZIZ = this.k;
        C1197790hAM c1197790hAM = this.o;
        if (c1197790hAM != null) {
            c1197800hANYk1 = c1197790hAM.Yk1();
        } else {
            c1197800hANYk1 = null;
        }
        if (searchPhotoRequest.LJ == null) {
            if (c1197800hANYk1 != null) {
                num = c1197800hANYk1.LIZIZ;
            } else {
                num = null;
            }
            searchPhotoRequest.LJ = num;
        }
        if (searchPhotoRequest.LIZLLL == null) {
            if (c1197800hANYk1 != null) {
                str2 = c1197800hANYk1.LIZ;
            } else {
                str2 = null;
            }
            searchPhotoRequest.LIZLLL = str2;
        }
        searchPhotoRequest.LJIIIIZZ = str;
        Yk1(searchPhotoRequest);
        searchPhotoRequest.setFormat(this.P);
        CommodityResultParam commodityResultParam = this.r;
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        } else {
            sortParams = null;
        }
        if (!hl1()) {
            str3 = sortParams;
        }
        ((PhotoSearchRepoV1) this.C.getValue()).LIZIZ(searchPhotoRequest, str3, new InterfaceC1198660hBl<ECSearchCommodityResponse>() { // from class: X.0h9v
            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) throws JSONException {
                this.LIZ.jl1(th, true, jCurrentTimeMillis, null);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(ECSearchCommodityResponse eCSearchCommodityResponse2) {
                ECSearchCommodityResponse result = eCSearchCommodityResponse2;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.kl1(result, true, null);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onComplete(ECSearchCommodityResponse eCSearchCommodityResponse2) throws JSONException {
                ECSearchCommodityResponse finalResult = eCSearchCommodityResponse2;
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
                PhotoSearchModelV1 photoSearchModelV1 = this.LIZ;
                long j = jCurrentTimeMillis;
                photoSearchModelV1.q = finalResult;
                photoSearchModelV1.ol1(Integer.valueOf((int) (System.currentTimeMillis() - j)), Integer.valueOf(C1185620gqj.LIZ(finalResult)), C1185620gqj.LIZJ(finalResult), true, true);
                photoSearchModelV1.ll1(finalResult);
                PhotoEnterModel photoEnterModel = photoSearchModelV1.e;
                String str4 = photoSearchModelV1.H;
                SearchPhotoRequest searchPhotoRequest2 = photoSearchModelV1.i;
                C1193800h3v.LIZ(finalResult, photoEnterModel, str4, searchPhotoRequest2.LJFF, searchPhotoRequest2.LIZLLL);
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    iCommodityBusinessServiceLIZ.LJIIL(photoSearchModelV1.g, finalResult);
                }
                photoSearchModelV1.l.setValue(new C1197710hAE<>(finalResult, null, Status.LoadMoreComplete, null));
            }
        }, new InterfaceC1198730hBs() { // from class: X.0hA7
            @Override // X.InterfaceC1198730hBs
            public final void LIZ(SearchPhotoRequest request) {
                String searchId;
                int cursor;
                BizData bizDataLJJLIIIJLJLI2;
                LoadMoreConfig loadMoreConfig2;
                ResultSectionConfig resultSectionConfig;
                ResultSectionConfig resultSectionConfig2;
                Intrinsics.checkNotNullParameter(request, "request");
                if (this.LIZ.hl1()) {
                    PhotoSearchModelV1 photoSearchModelV1 = this.LIZ;
                    List<ResultSectionConfig> list = photoSearchModelV1.L;
                    String channel = null;
                    if (list != null && (resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
                        searchId = resultSectionConfig2.getSearchId();
                    } else {
                        searchId = null;
                    }
                    request.LJFF = searchId;
                    List<ResultSectionConfig> list2 = photoSearchModelV1.L;
                    if (list2 != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list2)) != null) {
                        channel = resultSectionConfig.getChannel();
                    }
                    request.setSearchChannel(channel);
                    ECSearchCommodityResponse eCSearchCommodityResponse2 = photoSearchModelV1.q;
                    if (eCSearchCommodityResponse2 != null && (bizDataLJJLIIIJLJLI2 = eCSearchCommodityResponse2.LJJLIIIJLJLI()) != null && (loadMoreConfig2 = bizDataLJJLIIIJLJLI2.getLoadMoreConfig()) != null) {
                        cursor = loadMoreConfig2.getCursor();
                    } else {
                        cursor = 0;
                    }
                    request.LJII = cursor;
                }
            }
        });
    }

    public final void ll1(ECSearchCommodityResponse eCSearchCommodityResponse) {
        OuterCardLayer outerCardLayer;
        BannerData bannerData;
        SearchAggregateCommodity originCommodity;
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LogPbBean logPb = eCSearchCommodityResponse.getLogPb();
        String imprId = null;
        if (logPb != null) {
            imprId = logPb.getImprId();
        }
        c882420Ycn.LJII(eCSearchCommodityResponse.getLogPb(), imprId);
        PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
            Iterator<T> it = feedSections.iterator();
            while (it.hasNext()) {
                List<SearchAggregateCommodity> items = ((FeedSection) it.next()).getItems();
                if (items != null) {
                    for (SearchAggregateCommodity searchAggregateCommodity : items) {
                        Commodity commodity = searchAggregateCommodity.getCommodity();
                        if (commodity != null) {
                            commodity.setLogPb(eCSearchCommodityResponse.getLogPb());
                        }
                        String str = this.D;
                        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
                            searchAggregateCommodity.setRawPic(this.k);
                            searchAggregateCommodity.setSearchCoord(this.i.LIZLLL);
                        } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                            searchAggregateCommodity.setRawPic(this.j.LIZLLL);
                            searchAggregateCommodity.setSearchCoord(this.j.LJ);
                            searchAggregateCommodity.setGroupId(this.j.LIZ);
                            searchAggregateCommodity.setKeyId(this.j.LIZIZ);
                        }
                        searchAggregateCommodity.setLogPbBean(eCSearchCommodityResponse.getLogPb());
                    }
                }
            }
        }
        PageData pageDataLJJLIIIJLLLLLLLZ2 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ2 != null && (outerCardLayer = pageDataLJJLIIIJLLLLLLLZ2.getOuterCardLayer()) != null && (bannerData = outerCardLayer.getBannerData()) != null && (originCommodity = bannerData.getOriginCommodity()) != null) {
            Commodity commodity2 = originCommodity.getCommodity();
            if (commodity2 != null) {
                commodity2.setLogPb(eCSearchCommodityResponse.getLogPb());
            }
            if (Intrinsics.areEqual(this.D, UGCMonitor.TYPE_PHOTO)) {
                originCommodity.setRawPic(this.k);
                originCommodity.setSearchCoord(this.i.LIZLLL);
            }
            originCommodity.setLogPbBean(eCSearchCommodityResponse.getLogPb());
        }
    }

    @Override // X.InterfaceC1193810h3w
    public final void Ch1(List<SearchAggregateCommodity> list, SearchAggregateCommodity searchAggregateCommodity) {
        this.S.setValue(new Pair<>(list, searchAggregateCommodity));
    }

    @Override // X.InterfaceC1193810h3w
    public final void XE(int i, List list) {
        this.T.setValue(new Pair<>(list, Integer.valueOf(i)));
    }

    @Override // X.InterfaceC1195610h6q
    public final void nV0(SearchPhotoRequest request, CommodityResultParam commodityResultParam) {
        Intrinsics.checkNotNullParameter(request, "request");
        nl1(this, request, commodityResultParam, 0, 4);
    }

    public final Observable el1(Context context, Uri uri) {
        Observable observableObserveOn = Observable.create(new AOSubscribeS369S0200000_26(uri, context, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public final void ml1(SearchPhotoRequest searchPhotoRequest, final CommodityResultParam commodityResultParam) {
        String sortParams;
        this.N = false;
        PhotoSearchRepoV1 photoSearchRepoV1 = (PhotoSearchRepoV1) this.C.getValue();
        searchPhotoRequest.LIZIZ = this.k;
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        } else {
            sortParams = null;
        }
        photoSearchRepoV1.LIZIZ(searchPhotoRequest, sortParams, new InterfaceC1198660hBl<ECSearchCommodityResponse>() { // from class: X.0hA3
            @Override // X.InterfaceC1198660hBl
            public final void onComplete(ECSearchCommodityResponse eCSearchCommodityResponse) {
                ECSearchCommodityResponse finalResult = eCSearchCommodityResponse;
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
                this.LIZ.il1(finalResult, commodityResultParam);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(ECSearchCommodityResponse eCSearchCommodityResponse) {
                ECSearchCommodityResponse result = eCSearchCommodityResponse;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.kl1(result, false, commodityResultParam);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.d);
                sb.append(": onException");
                C1184050goC.LIZ(StringBuilderCache.release(sb), th);
                C1199820hDd.LJIIIZ = System.currentTimeMillis();
                C1199820hDd.LIZIZ = -1;
                this.LIZ.jl1(th, false, C1199820hDd.LJIIIZ, commodityResultParam);
            }
        }, null);
    }

    public final void il1(ECSearchCommodityResponse eCSearchCommodityResponse, CommodityResultParam commodityResultParam) {
        boolean z;
        final ECSearchCommodityResponse eCSearchCommodityResponse2;
        String imprId;
        String imprId2;
        long jCurrentTimeMillis;
        SearchAggregateCommodity searchAggregateCommodity;
        String format;
        SearchAggregateCommodity originCommodity;
        String searchChannel;
        String searchEntrance;
        FeelGoodInfo feelgoodInfo;
        SuspensionLayer suspensionLayer;
        OuterCardLayer outerCardLayer;
        BannerData bannerData;
        BasicInfo basicInfo;
        OuterCardLayer outerCardLayer2;
        List<FeedSection> feedSections;
        List<SearchAggregateCommodity> items;
        Integer resultType;
        Integer resultType2;
        SearchAggregateCommodity searchAggregateCommodity2;
        FeedLayer feedLayer;
        List<FeedSection> feedSections2;
        String str;
        String imprId3;
        ExtraInfo extraInfo;
        C1183050gma c1183050gma;
        BizData bizDataLJJLIIIJLJLI;
        PhotoEnterModel photoEnterModel;
        EmptyConfig emptyConfig;
        SearchNilInfo searchNilInfo;
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            eCSearchHybridServiceLIZ.LJJI();
            ECSearchImageOptHelper.LIZ.LJI("photo_search", fl1(eCSearchCommodityResponse));
        }
        Lazy lazy = PhotoSearchHistoryExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z && ((bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI()) == null || (emptyConfig = bizDataLJJLIIIJLJLI.getEmptyConfig()) == null || (searchNilInfo = emptyConfig.getSearchNilInfo()) == null || !searchNilInfo.isHitObsceneReactionImage())) {
            SearchPhotoRequest searchPhotoRequest = this.i;
            if ((searchPhotoRequest.LIZ != null || searchPhotoRequest.LIZJ != null) && (photoEnterModel = this.e) != null) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PhotoSearchModelV1$onRequestComplete$1$1(photoEnterModel, this, null), 2, null);
            }
        }
        this.q = eCSearchCommodityResponse;
        if (hl1()) {
            eCSearchCommodityResponse2 = this.s;
            if (eCSearchCommodityResponse2 == null) {
                eCSearchCommodityResponse2 = eCSearchCommodityResponse;
            }
            cl1(eCSearchCommodityResponse);
            al1(eCSearchCommodityResponse);
        } else {
            eCSearchCommodityResponse2 = eCSearchCommodityResponse;
        }
        if (commodityResultParam == null && (c1183050gma = this.f) != null) {
            final int i = c1183050gma.LIZ;
            Lazy lazy2 = ReCreateCache.LIZ;
            if (((Number) PhotoSearchReCreateExperiment.LIZ.getValue()).intValue() == 1 && i != 0 && eCSearchCommodityResponse2 != null) {
                Task.callInBackground(new Callable() { // from class: X.024X
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Object objCreateFailure;
                        ECSearchCommodityResponse eCSearchCommodityResponse3 = eCSearchCommodityResponse2;
                        int i2 = i;
                        try {
                            BaseHttpRequestInfo<?> baseHttpRequestInfo = eCSearchCommodityResponse3.f;
                            if (baseHttpRequestInfo != null) {
                                baseHttpRequestInfo.reqContext = null;
                            }
                            String json = GsonUtil.getGson().toJson(eCSearchCommodityResponse3);
                            Keva keva = (Keva) ReCreateCache.LIZ.getValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i2);
                            sb.append("_response");
                            keva.storeString(StringBuilderCache.release(sb), json);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.v1.uti.ReCreateCache$saveData$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        return Result.m1865boximpl(objCreateFailure);
                    }
                });
            }
        }
        int iLIZ = C1185620gqj.LIZ(eCSearchCommodityResponse2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append(": onRequestComplete, feedCount: ");
        sb.append(iLIZ);
        C1184050goC.LIZIZ(StringBuilderCache.release(sb));
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.f);
        searchResultShowEventLJIIIZ.LJJJI();
        searchResultShowEventLJIIIZ.LJIILL(eCSearchCommodityResponse2);
        searchResultShowEventLJIIIZ.LJJIJIL(eCSearchCommodityResponse2);
        searchResultShowEventLJIIIZ.LIZLLL(iLIZ);
        searchResultShowEventLJIIIZ.LJIIJJI(eCSearchCommodityResponse2.e);
        searchResultShowEventLJIIIZ.LIZJ(eCSearchCommodityResponse2.d);
        if (searchResultShowEventLJIIIZ.LJJLIIIJJI == -1) {
            searchResultShowEventLJIIIZ.LJJJ();
        }
        BizData bizDataLJJLIIIJLJLI2 = eCSearchCommodityResponse2.LJJLIIIJLJLI();
        if (bizDataLJJLIIIJLJLI2 != null && (extraInfo = bizDataLJJLIIIJLJLI2.getExtraInfo()) != null) {
            try {
                JsonObject asJsonObject = new JsonParser().parse(new Gson().toJson(extraInfo.getServerTimeCost())).getAsJsonObject();
                if (asJsonObject != null) {
                    searchResultShowEventLJIIIZ.LJJLIIIJ = asJsonObject;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.v1.uti.UtilsKt", "serverTimeCost", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            iCommodityBusinessServiceLIZ.LJIIL(this.g, eCSearchCommodityResponse2);
        }
        C1199820hDd.LJIIIZ = System.currentTimeMillis();
        C1199820hDd.LIZIZ = Integer.valueOf(iLIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.d);
        sb2.append(": onRequestComplete, imageQueryUri: ");
        sb2.append(this.B);
        C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
        String strLIZJ = C1185620gqj.LIZJ(eCSearchCommodityResponse2);
        ol1(Integer.valueOf((int) (System.currentTimeMillis() - this.p)), Integer.valueOf(iLIZ), strLIZJ, true, false);
        if (!hl1()) {
            cl1(eCSearchCommodityResponse2);
            al1(eCSearchCommodityResponse2);
        }
        if (this.r == null) {
            LogPbBean logPb = eCSearchCommodityResponse2.getLogPb();
            if (logPb != null) {
                imprId3 = logPb.getImprId();
            } else {
                imprId3 = null;
            }
            this.f12182O = imprId3;
        }
        SearchPhotoRequest searchPhotoRequest2 = this.i;
        LogPbBean logPb2 = eCSearchCommodityResponse2.getLogPb();
        if (logPb2 != null) {
            imprId = logPb2.getImprId();
        } else {
            imprId = null;
        }
        searchPhotoRequest2.LJFF = imprId;
        this.x.setValue(imprId);
        ItemMobParam itemMobParam = this.E;
        LogPbBean logPb3 = eCSearchCommodityResponse2.getLogPb();
        String str2 = "";
        if (logPb3 == null || (imprId2 = logPb3.getImprId()) == null) {
            imprId2 = "";
        }
        itemMobParam.getClass();
        itemMobParam.LJIIL = imprId2;
        ItemMobParam itemMobParam2 = this.E;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("image_search_");
        if (strLIZJ != null) {
            str2 = strLIZJ;
        }
        sb3.append(str2);
        itemMobParam2.LJIJ(StringBuilderCache.release(sb3));
        if (!TextUtils.isEmpty(strLIZJ)) {
            this.k = strLIZJ;
        }
        List<String> list = this.c;
        if (list != null && !list.isEmpty() && searchPhotoRequest2.LIZLLL == null) {
            List<String> list2 = this.c;
            if (list2 != null) {
                str = list2.get(0);
            } else {
                str = null;
            }
            searchPhotoRequest2.LIZLLL = str;
        }
        ll1(eCSearchCommodityResponse2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.d);
        sb4.append(": onRequestComplete, buildLynxCardLogData");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb4));
        PhotoEnterModel photoEnterModel2 = this.e;
        String str3 = this.H;
        SearchPhotoRequest searchPhotoRequest3 = this.i;
        C1193800h3v.LIZ(eCSearchCommodityResponse2, photoEnterModel2, str3, searchPhotoRequest3.LJFF, searchPhotoRequest3.LIZLLL);
        if (commodityResultParam == null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse2.LJJLIIIJLLLLLLLZ();
            if (pageDataLJJLIIIJLLLLLLLZ != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections2 = feedLayer.getFeedSections()) != null) {
                Iterator<T> it = feedSections2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    FeedSection feedSection = (FeedSection) it.next();
                    if (Intrinsics.areEqual(feedSection.getSectionId(), "sort_and_filter_section")) {
                        List<SearchAggregateCommodity> items2 = feedSection.getItems();
                        if (items2 != null) {
                            searchAggregateCommodity2 = items2.get(0);
                        }
                    }
                }
                searchAggregateCommodity2 = null;
                this.f12184t.setValue(searchAggregateCommodity2);
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                searchAggregateCommodity2 = null;
                this.f12184t.setValue(searchAggregateCommodity2);
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            }
        } else {
            jCurrentTimeMillis = 0;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        PageData pageDataLJJLIIIJLLLLLLLZ2 = eCSearchCommodityResponse2.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ2 != null && (outerCardLayer2 = pageDataLJJLIIIJLLLLLLLZ2.getOuterCardLayer()) != null && (feedSections = outerCardLayer2.getFeedSections()) != null) {
            for (FeedSection feedSection2 : feedSections) {
                if (Intrinsics.areEqual(feedSection2.getSectionId(), "top_section_image") && (items = feedSection2.getItems()) != null && (searchAggregateCommodity = items.get(0)) != null && (((resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 36) || ((resultType2 = searchAggregateCommodity.getResultType()) != null && resultType2.intValue() == 11))) {
                    break;
                }
            }
            searchAggregateCommodity = null;
        } else {
            searchAggregateCommodity = null;
        }
        this.f12181J.setValue(searchAggregateCommodity);
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        BizData bizDataLJJLIIIJLJLI3 = eCSearchCommodityResponse2.LJJLIIIJLJLI();
        if (bizDataLJJLIIIJLJLI3 != null && (basicInfo = bizDataLJJLIIIJLJLI3.getBasicInfo()) != null) {
            format = basicInfo.getFormat();
        } else {
            format = null;
        }
        this.P = format;
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        PageData pageDataLJJLIIIJLLLLLLLZ3 = eCSearchCommodityResponse2.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ3 != null && (outerCardLayer = pageDataLJJLIIIJLLLLLLLZ3.getOuterCardLayer()) != null && (bannerData = outerCardLayer.getBannerData()) != null) {
            originCommodity = bannerData.getOriginCommodity();
        } else {
            originCommodity = null;
        }
        PhotoEnterModel photoEnterModel3 = this.e;
        if (photoEnterModel3 != null) {
            searchChannel = photoEnterModel3.getSearchChannel();
        } else {
            searchChannel = null;
        }
        PhotoEnterModel photoEnterModel4 = this.e;
        if (photoEnterModel4 != null) {
            searchEntrance = photoEnterModel4.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        if (C1198550hBa.LIZ(searchChannel, searchEntrance) || this.v.getValue() == null) {
            this.v.setValue(originCommodity);
        }
        PageData pageDataLJJLIIIJLLLLLLLZ4 = eCSearchCommodityResponse2.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ4 == null || (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ4.getSuspensionLayer()) == null || (feelgoodInfo = suspensionLayer.getFeelgoodInfo()) == null) {
            feelgoodInfo = null;
        }
        this.Q = feelgoodInfo;
        C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(this.f).LJJIFFI(MapsKt__MapsKt.mapOf(TuplesKt.to("origin_card_na_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis5)), TuplesKt.to("live_card_cost", Long.valueOf(jCurrentTimeMillis4)), TuplesKt.to("filter_card_cost", Long.valueOf(jCurrentTimeMillis))));
        C1182980gmT.LJIIIZ(this.f).LJ();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.d);
        sb5.append(": onRequestComplete, networkRequestLiveData");
        C1184050goC.LIZIZ(StringBuilderCache.release(sb5));
        this.l.setValue(new C1197710hAE<>(eCSearchCommodityResponse2, null, Status.Complete, commodityResultParam));
    }

    public final void kl1(ECSearchCommodityResponse eCSearchCommodityResponse, boolean z, CommodityResultParam commodityResultParam) {
        String imprId;
        Status status;
        boolean z2;
        String strLIZJ;
        PageData pageDataLJJLIIIJLLLLLLLZ;
        OuterCardLayer outerCardLayer;
        List<VideoQueryData> videoQueryData;
        PageData pageDataLJJLIIIJLLLLLLLZ2;
        OuterCardLayer outerCardLayer2;
        List<String> boxDetection;
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        List<ResultSectionConfig> tabInfo;
        OuterCardLayer outerCardLayer3;
        List<String> boxDetection2;
        OuterCardLayer outerCardLayer4;
        OuterCardLayer outerCardLayer5;
        List<ResultSectionConfig> tabInfo2;
        this.h = eCSearchCommodityResponse;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.d);
            sb.append(": onRequestSuccess");
            C1184050goC.LIZIZ(StringBuilderCache.release(sb));
            PageData pageDataLJJLIIIJLLLLLLLZ3 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
            if (pageDataLJJLIIIJLLLLLLLZ3 != null && (outerCardLayer5 = pageDataLJJLIIIJLLLLLLLZ3.getOuterCardLayer()) != null && (tabInfo2 = outerCardLayer5.getTabInfo()) != null && !tabInfo2.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && this.L == null) {
                PageData pageDataLJJLIIIJLLLLLLLZ4 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
                if (pageDataLJJLIIIJLLLLLLLZ4 != null && (outerCardLayer4 = pageDataLJJLIIIJLLLLLLLZ4.getOuterCardLayer()) != null) {
                    tabInfo = outerCardLayer4.getTabInfo();
                } else {
                    tabInfo = null;
                }
                this.L = tabInfo;
                this.B = C1185620gqj.LIZJ(eCSearchCommodityResponse);
                PageData pageDataLJJLIIIJLLLLLLLZ5 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
                if (pageDataLJJLIIIJLLLLLLLZ5 != null && (outerCardLayer3 = pageDataLJJLIIIJLLLLLLLZ5.getOuterCardLayer()) != null && (boxDetection2 = outerCardLayer3.getBoxDetection()) != null) {
                    this.c = boxDetection2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.d);
                sb2.append(": onRequestSuccess !LoadMore return");
                C1184050goC.LIZIZ(StringBuilderCache.release(sb2));
                this.l.setValue(new C1197710hAE<>(eCSearchCommodityResponse, null, Status.Success, commodityResultParam));
                return;
            }
            if (hl1()) {
                PageData pageDataLJJLIIIJLLLLLLLZ6 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
                if (pageDataLJJLIIIJLLLLLLLZ6 != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ6.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
                    Iterator<T> it = feedSections.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((FeedSection) it.next()).getSectionId(), "feed_section")) {
                            this.s = eCSearchCommodityResponse;
                        }
                    }
                }
                ll1(eCSearchCommodityResponse);
                gl1().LIZLLL(this, eCSearchCommodityResponse, this.L);
                this.l.setValue(new C1197710hAE<>(eCSearchCommodityResponse, null, Status.Success, commodityResultParam));
                return;
            }
            this.s = eCSearchCommodityResponse;
            ECSearchCommodityResponse eCSearchCommodityResponse2 = this.h;
            if (eCSearchCommodityResponse2 != null) {
                strLIZJ = C1185620gqj.LIZJ(eCSearchCommodityResponse2);
            } else {
                strLIZJ = null;
            }
            this.B = strLIZJ;
            ECSearchCommodityResponse eCSearchCommodityResponse3 = this.h;
            if (eCSearchCommodityResponse3 != null && (pageDataLJJLIIIJLLLLLLLZ2 = eCSearchCommodityResponse3.LJJLIIIJLLLLLLLZ()) != null && (outerCardLayer2 = pageDataLJJLIIIJLLLLLLLZ2.getOuterCardLayer()) != null && (boxDetection = outerCardLayer2.getBoxDetection()) != null) {
                this.c = boxDetection;
            }
            ECSearchCommodityResponse eCSearchCommodityResponse4 = this.h;
            if (eCSearchCommodityResponse4 != null && (pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse4.LJJLIIIJLLLLLLLZ()) != null && (outerCardLayer = pageDataLJJLIIIJLLLLLLLZ.getOuterCardLayer()) != null && (videoQueryData = outerCardLayer.getVideoQueryData()) != null) {
                this.R = videoQueryData;
            }
        }
        cl1(eCSearchCommodityResponse);
        al1(eCSearchCommodityResponse);
        PhotoEnterModel photoEnterModel = this.e;
        String str = this.H;
        if (z) {
            imprId = this.i.LJFF;
        } else {
            LogPbBean logPb = eCSearchCommodityResponse.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
        }
        C1193800h3v.LIZ(eCSearchCommodityResponse, photoEnterModel, str, imprId, this.i.LIZLLL);
        if (z) {
            status = Status.LoadMoreSuccess;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.d);
            sb3.append(": onRequestSuccess !LoadMore Success");
            C1184050goC.LIZIZ(StringBuilderCache.release(sb3));
            status = Status.Success;
        }
        this.l.setValue(new C1197710hAE<>(eCSearchCommodityResponse, null, status, commodityResultParam));
    }

    public final void jl1(Throwable th, boolean z, long j, CommodityResultParam commodityResultParam) throws JSONException {
        Status status;
        Exception exc;
        ol1(Integer.valueOf((int) (System.currentTimeMillis() - j)), null, null, false, z);
        if (z) {
            status = Status.LoadMoreFailed;
        } else {
            status = Status.Failed;
        }
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData = this.l;
        if (th instanceof Exception) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        mutableLiveData.setValue(new C1197710hAE<>(null, exc, status, commodityResultParam));
    }

    public final void ol1(Integer num, Integer num2, String str, boolean z, boolean z2) throws JSONException {
        Object obj;
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_type", "photo_search");
        String str2 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("pull_type", obj);
        if (str == null) {
            str = "";
        }
        jSONObject.put("impr_id", str);
        jSONObject.put("netCost", num);
        if (z) {
            str2 = "0";
        }
        jSONObject.put("status", str2);
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("itemCount", iIntValue);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_finish", jSONObject, "com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1", "com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1", "sendLogPhotoSearchNetworkEnd", "(ZLjava/lang/Integer;ZLjava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static MutableLiveData nl1(PhotoSearchModelV1 photoSearchModelV1, SearchPhotoRequest request, CommodityResultParam commodityResultParam, final int i, int i2) {
        int iHashCode;
        if ((i2 & 2) != 0) {
            commodityResultParam = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        photoSearchModelV1.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        photoSearchModelV1.a = null;
        photoSearchModelV1.Yk1(request);
        if (commodityResultParam == null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoSearchModelV1), null, null, new PhotoSearchModelV1$setSortParams$1(photoSearchModelV1, null), 3, null);
        }
        photoSearchModelV1.r = commodityResultParam;
        photoSearchModelV1.D = UGCMonitor.TYPE_PHOTO;
        photoSearchModelV1.p = System.currentTimeMillis();
        photoSearchModelV1.ql1(false);
        photoSearchModelV1.h = null;
        photoSearchModelV1.s = null;
        photoSearchModelV1.B = null;
        new LinkedList();
        if (commodityResultParam == null) {
            photoSearchModelV1.q = null;
        }
        if (photoSearchModelV1.r != null) {
            request.LJJ = photoSearchModelV1.f12182O;
        }
        request.LJII = 0;
        photoSearchModelV1.i = request;
        photoSearchModelV1.l.setValue(new C1197710hAE<>(null, null, Status.Loading, null));
        C1199820hDd.LJFF = System.currentTimeMillis();
        C1199820hDd.LIZ = true;
        PhotoEnterModel photoEnterModel = photoSearchModelV1.e;
        if (photoEnterModel != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJJIJ++;
        }
        if (i > 0) {
            Lazy lazy = ReCreateCache.LIZ;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.024W
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<ECSearchCommodityResponse> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Keva keva = (Keva) ReCreateCache.LIZ.getValue();
                    int i3 = i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i3);
                    sb.append("_response");
                    String string = keva.getString(StringBuilderCache.release(sb), "");
                    if (i != 0 && string != null && string.length() != 0) {
                        try {
                            ECSearchCommodityResponse eCSearchCommodityResponse = (ECSearchCommodityResponse) GsonUtil.getGson().fromJson(string, ECSearchCommodityResponse.class);
                            if (eCSearchCommodityResponse != null) {
                                it.onNext(eCSearchCommodityResponse);
                            } else {
                                it.onError(new RuntimeException("json parse error"));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.uti.ReCreateCache$getData$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            it.onError(e);
                        }
                    } else {
                        it.onError(new RuntimeException("hashcode 0 or cache response json null"));
                    }
                    it.onComplete();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            RxExtKt.LIZ(observableCreate).subscribe(new AConsumerS113S0100000_26(new ALambdaS249S0300000_26(photoSearchModelV1, commodityResultParam, request, 23), 47), new AConsumerS113S0100000_26(new ALambdaS249S0300000_26(photoSearchModelV1, request, commodityResultParam, 24), 47));
        } else {
            photoSearchModelV1.ml1(request, commodityResultParam);
        }
        request.setPrefetch(false);
        return photoSearchModelV1.l;
    }

    @Override // X.InterfaceC1193810h3w
    public final void lC0(final ResultSectionConfig resultSectionConfig, Integer num, Integer num2, final C1193780h3t c1193780h3t, Map map) throws JSONException {
        String searchId;
        String channel;
        int iIntValue;
        C1197800hAN c1197800hANYk1;
        Object obj;
        Object obj2;
        String sortParams;
        String str;
        Integer num3;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ql1(true);
        SearchPhotoRequest searchPhotoRequest = this.i;
        if (resultSectionConfig != null) {
            searchId = resultSectionConfig.getSearchId();
        } else {
            searchId = null;
        }
        searchPhotoRequest.LJFF = searchId;
        if (resultSectionConfig != null) {
            channel = resultSectionConfig.getChannel();
        } else {
            channel = null;
        }
        searchPhotoRequest.setSearchChannel(channel);
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        searchPhotoRequest.LJII = iIntValue;
        searchPhotoRequest.LIZIZ = this.k;
        C1197790hAM c1197790hAM = this.o;
        if (c1197790hAM != null) {
            c1197800hANYk1 = c1197790hAM.Yk1();
        } else {
            c1197800hANYk1 = null;
        }
        if (searchPhotoRequest.LJ == null) {
            if (c1197800hANYk1 != null) {
                num3 = c1197800hANYk1.LIZIZ;
            } else {
                num3 = null;
            }
            searchPhotoRequest.LJ = num3;
        }
        if (searchPhotoRequest.LIZLLL == null) {
            if (c1197800hANYk1 != null) {
                str = c1197800hANYk1.LIZ;
            } else {
                str = null;
            }
            searchPhotoRequest.LIZLLL = str;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        searchPhotoRequest.setShownCount(iIntValue2);
        if (map != null) {
            obj = map.get("ecomSearchPassThrough");
        } else {
            obj = null;
        }
        searchPhotoRequest.setEcomSearchPassThrough(String.valueOf(obj));
        if (map != null) {
            obj2 = map.get("ecomSearchAllPassThrough");
        } else {
            obj2 = null;
        }
        searchPhotoRequest.setEcomSearchAllPassThrough(String.valueOf(obj2));
        CommodityResultParam commodityResultParam = this.r;
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        } else {
            sortParams = null;
        }
        List<ResultSectionConfig> list = this.L;
        if (list == null || CollectionsKt___CollectionsKt.indexOf((List<? extends ResultSectionConfig>) list, resultSectionConfig) != 0) {
            sortParams = null;
        }
        ((PhotoSearchRepoV1) this.I.getValue()).LIZIZ(searchPhotoRequest, sortParams, new InterfaceC1198660hBl<ECSearchCommodityResponse>() { // from class: X.0h9w
            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(ECSearchCommodityResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl = c1193780h3t;
                if (interfaceC1198660hBl != null) {
                    interfaceC1198660hBl.onSuccess(result);
                }
            }

            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) throws JSONException {
                String sectionId;
                PhotoSearchModelV1 photoSearchModelV1 = this;
                ResultSectionConfig resultSectionConfig2 = resultSectionConfig;
                if (resultSectionConfig2 != null) {
                    sectionId = resultSectionConfig2.getSectionId();
                } else {
                    sectionId = null;
                }
                if (photoSearchModelV1.gl1().LJ(sectionId)) {
                    this.jl1(th, true, jCurrentTimeMillis, null);
                } else {
                    this.ol1(Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis)), null, null, false, true);
                }
                InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl = c1193780h3t;
                if (interfaceC1198660hBl != null) {
                    interfaceC1198660hBl.onException(th);
                }
            }

            @Override // X.InterfaceC1198660hBl
            public final void onComplete(ECSearchCommodityResponse eCSearchCommodityResponse) throws JSONException {
                String sectionId;
                ECSearchCommodityResponse finalResult = eCSearchCommodityResponse;
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
                this.ol1(Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis)), Integer.valueOf(C1185620gqj.LIZ(finalResult)), C1185620gqj.LIZJ(finalResult), true, true);
                this.ll1(finalResult);
                PhotoSearchModelV1 photoSearchModelV1 = this;
                PhotoEnterModel photoEnterModel = photoSearchModelV1.e;
                String str2 = photoSearchModelV1.H;
                SearchPhotoRequest searchPhotoRequest2 = photoSearchModelV1.i;
                C1193800h3v.LIZ(finalResult, photoEnterModel, str2, searchPhotoRequest2.LJFF, searchPhotoRequest2.LIZLLL);
                InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl = c1193780h3t;
                if (interfaceC1198660hBl != null) {
                    interfaceC1198660hBl.onComplete(finalResult);
                }
                PhotoSearchModelV1 photoSearchModelV12 = this;
                ResultSectionConfig resultSectionConfig2 = resultSectionConfig;
                if (resultSectionConfig2 != null) {
                    sectionId = resultSectionConfig2.getSectionId();
                } else {
                    sectionId = null;
                }
                if (photoSearchModelV12.gl1().LJ(sectionId)) {
                    this.l.setValue(new C1197710hAE<>(finalResult, null, Status.LoadMoreSuccess, null));
                }
            }
        }, null);
    }
}
