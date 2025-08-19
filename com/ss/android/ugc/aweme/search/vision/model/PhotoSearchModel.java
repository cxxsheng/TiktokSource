package com.ss.android.ugc.aweme.search.vision.model;

import X.AbstractC1198160hAx;
import X.C1183050gma;
import X.C1193800h3v;
import X.C1193820h3x;
import X.C1195050h5w;
import X.C1197430h9m;
import X.C1197550h9y;
import X.C1197710hAE;
import X.C1197730hAG;
import X.C1197790hAM;
import X.C1197800hAN;
import X.C1198830hC2;
import X.C1199820hDd;
import X.C1972707hK;
import X.C882420Ycn;
import X.InterfaceC1198660hBl;
import X.InterfaceC1198730hBs;
import Y.AOSubscribeS369S0200000_26;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BannerData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.VideoQueryData;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.BusinessExtra;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.GoodsBusinessConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.CardItemList;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PhotoSearchModel extends AbstractC1198160hAx {
    public static final /* synthetic */ int U = 0;
    public final MutableLiveData A;
    public final MutableLiveData<SearchAggregateCommodity> B;
    public final MutableLiveData C;
    public final MutableLiveData<String> D;
    public final MutableLiveData E;
    public final MutableSharedFlow<Unit> F;
    public final SharedFlow<Unit> G;
    public final MutableLiveData<Integer> H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12163J;
    public final Lazy K;
    public String L;
    public final ItemMobParam M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12164O;
    public String P;
    public final MutableLiveData<C1195050h5w> Q;
    public final MutableLiveData<SearchAggregateCommodity> R;
    public final MutableLiveData S;
    public String T;
    public PhotoEnterModel d;
    public C1183050gma e;
    public C1197550h9y g;
    public String j;
    public C1197790hAM n;
    public List<ResultSectionConfig> r;
    public C1197550h9y s;

    /* renamed from: t, reason: collision with root package name */
    public int f12166t;
    public CommodityResultParam x;
    public PhotoSearchBusinessConfig y;
    public final MutableLiveData<SearchAggregateCommodity> z;
    public final SearchResultParam f = new SearchResultParam();
    public SearchPhotoRequest h = new SearchPhotoRequest();
    public C1197730hAG i = new C1197730hAG();
    public final MutableLiveData<C1197710hAE<C1197550h9y>> k = new MutableLiveData<>();
    public final MutableLiveData<ImageInfo> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12165m = new MutableLiveData<>();
    public long o = -1;
    public int p = -1;
    public int q = 20;
    public Queue<FeedStructModel> u = new LinkedList();
    public final MutableLiveData<C1197710hAE<C1197550h9y>> v = new MutableLiveData<>();
    public boolean w = true;

    @Override // X.InterfaceC1195610h6q
    public final SearchPhotoRequest Du0() {
        return this.h;
    }

    @Override // X.InterfaceC1195610h6q
    public final MutableLiveData<C1195050h5w> HM0() {
        return this.Q;
    }

    @Override // X.InterfaceC1195610h6q
    public final MutableLiveData<C1197710hAE<?>> qx() {
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData = this.k;
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.search.vision.model.data.Resources<*>>");
        return mutableLiveData;
    }

    public final boolean gl1() {
        List<ResultSectionConfig> list = this.r;
        if (list == null || list.size() <= 1 || !this.w) {
            return false;
        }
        return true;
    }

    public final boolean hl1() {
        C1197550h9y c1197550h9y = this.g;
        if (c1197550h9y != null) {
            Intrinsics.checkNotNull(c1197550h9y);
            if (c1197550h9y.hasMore()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1195610h6q
    public final boolean isHasMore() {
        if (gl1()) {
            C1197550h9y c1197550h9y = this.s;
            if (c1197550h9y != null) {
                Intrinsics.checkNotNull(c1197550h9y);
                if (c1197550h9y.hasMore()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        C1197550h9y c1197550h9y2 = this.g;
        if (c1197550h9y2 != null) {
            Intrinsics.checkNotNull(c1197550h9y2);
            if (c1197550h9y2.hasMore()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public PhotoSearchModel() {
        MutableLiveData<SearchAggregateCommodity> mutableLiveData = new MutableLiveData<>();
        this.z = mutableLiveData;
        this.A = mutableLiveData;
        MutableLiveData<SearchAggregateCommodity> mutableLiveData2 = new MutableLiveData<>();
        this.B = mutableLiveData2;
        this.C = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this.D = mutableLiveData3;
        this.E = mutableLiveData3;
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.F = mutableSharedFlowMutableSharedFlow$default;
        this.G = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.H = new MutableLiveData<>();
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(847));
        this.f12163J = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 981));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(848));
        this.L = UGCMonitor.TYPE_PHOTO;
        ItemMobParam.LJLIL.getClass();
        this.M = new ItemMobParam();
        this.P = "";
        this.Q = new MutableLiveData<>();
        MutableLiveData<SearchAggregateCommodity> mutableLiveData4 = new MutableLiveData<>();
        this.R = mutableLiveData4;
        this.S = mutableLiveData4;
    }

    public final void il1() throws JSONException {
        String searchId;
        String channel;
        int i;
        C1197800hAN c1197800hANYk1;
        String str;
        Integer num;
        ResultSectionConfig resultSectionConfig;
        ResultSectionConfig resultSectionConfig2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        rl1(true);
        SearchPhotoRequest searchPhotoRequest = this.h;
        List<ResultSectionConfig> list = this.r;
        String sortParams = null;
        if (list != null && (resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            searchId = resultSectionConfig2.getSearchId();
        } else {
            searchId = null;
        }
        searchPhotoRequest.LJFF = searchId;
        List<ResultSectionConfig> list2 = this.r;
        if (list2 != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            channel = resultSectionConfig.getChannel();
        } else {
            channel = null;
        }
        searchPhotoRequest.setSearchChannel(channel);
        C1197550h9y c1197550h9y = this.g;
        if (c1197550h9y != null) {
            i = c1197550h9y.v;
        } else {
            i = 0;
        }
        searchPhotoRequest.LJII = i;
        searchPhotoRequest.LIZIZ = this.j;
        C1197790hAM c1197790hAM = this.n;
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
                str = c1197800hANYk1.LIZ;
            } else {
                str = null;
            }
            searchPhotoRequest.LIZLLL = str;
        }
        Yk1(searchPhotoRequest);
        CommodityResultParam commodityResultParam = this.x;
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        }
        ((PhotoSearchRepo) this.f12163J.getValue()).LIZIZ(searchPhotoRequest, sortParams, new InterfaceC1198660hBl<C1197550h9y>() { // from class: X.0h9r
            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) throws JSONException {
                this.LIZ.jl1(th, true, jCurrentTimeMillis, null);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(C1197550h9y c1197550h9y2) {
                C1197550h9y result = c1197550h9y2;
                Intrinsics.checkNotNullParameter(result, "result");
                PhotoSearchModel photoSearchModel = this.LIZ;
                photoSearchModel.g = result;
                photoSearchModel.dl1(result);
                photoSearchModel.bl1(result);
                Queue<FeedStructModel> queue = photoSearchModel.u;
                if (queue != null) {
                    ((LinkedList) queue).addAll(FlatFeedModelToListHelperKt.LJIIIIZZ(result).LJI());
                }
                photoSearchModel.v.setValue(new C1197710hAE<>(result, null, Status.LoadMoreSuccess, null));
            }

            @Override // X.InterfaceC1198660hBl
            public final void onComplete(C1197550h9y c1197550h9y2) throws JSONException {
                String imageQueryUri;
                C1197550h9y finalResult = c1197550h9y2;
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
                PhotoSearchModel photoSearchModel = this.LIZ;
                long j = jCurrentTimeMillis;
                photoSearchModel.getClass();
                Integer numValueOf = Integer.valueOf((int) (System.currentTimeMillis() - j));
                PhotoSearchBusinessConfig photoSearchBusinessConfig = finalResult.D;
                Integer numValueOf2 = null;
                if (photoSearchBusinessConfig != null) {
                    imageQueryUri = photoSearchBusinessConfig.getImageQueryUri();
                } else {
                    imageQueryUri = null;
                }
                CopyOnWriteArrayList<BusinessDataItem> businessData = finalResult.getBusinessData();
                if (businessData != null) {
                    numValueOf2 = Integer.valueOf(businessData.size());
                }
                photoSearchModel.ql1(numValueOf, numValueOf2, imageQueryUri, true, true);
                photoSearchModel.ll1(finalResult);
                PhotoEnterModel photoEnterModel = photoSearchModel.d;
                String str2 = photoSearchModel.P;
                SearchPhotoRequest searchPhotoRequest2 = photoSearchModel.h;
                C1193800h3v.LIZIZ(finalResult, photoEnterModel, str2, searchPhotoRequest2.LJFF, searchPhotoRequest2.LIZLLL);
                photoSearchModel.ml1(finalResult);
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    iCommodityBusinessServiceLIZ.LJIIIIZZ(finalResult, photoSearchModel.f);
                }
            }
        }, new InterfaceC1198730hBs() { // from class: X.0hA2
            @Override // X.InterfaceC1198730hBs
            public final void LIZ(SearchPhotoRequest request) {
                String searchId2;
                String channel2;
                int i2;
                C1197800hAN c1197800hANYk12;
                Integer num2;
                ResultSectionConfig resultSectionConfig3;
                ResultSectionConfig resultSectionConfig4;
                Intrinsics.checkNotNullParameter(request, "request");
                PhotoSearchModel photoSearchModel = this.LIZ;
                List<ResultSectionConfig> list3 = photoSearchModel.r;
                String str2 = null;
                if (list3 != null && (resultSectionConfig4 = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                    searchId2 = resultSectionConfig4.getSearchId();
                } else {
                    searchId2 = null;
                }
                request.LJFF = searchId2;
                List<ResultSectionConfig> list4 = photoSearchModel.r;
                if (list4 != null && (resultSectionConfig3 = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null) {
                    channel2 = resultSectionConfig3.getChannel();
                } else {
                    channel2 = null;
                }
                request.setSearchChannel(channel2);
                C1197550h9y c1197550h9y2 = photoSearchModel.g;
                if (c1197550h9y2 != null) {
                    i2 = c1197550h9y2.v;
                } else {
                    i2 = 0;
                }
                request.LJII = i2;
                request.LIZIZ = photoSearchModel.j;
                C1197790hAM c1197790hAM2 = photoSearchModel.n;
                if (c1197790hAM2 != null) {
                    c1197800hANYk12 = c1197790hAM2.Yk1();
                } else {
                    c1197800hANYk12 = null;
                }
                if (request.LJ == null) {
                    if (c1197800hANYk12 != null) {
                        num2 = c1197800hANYk12.LIZIZ;
                    } else {
                        num2 = null;
                    }
                    request.LJ = num2;
                }
                if (request.LIZLLL == null) {
                    if (c1197800hANYk12 != null) {
                        str2 = c1197800hANYk12.LIZ;
                    }
                    request.LIZLLL = str2;
                }
                photoSearchModel.Yk1(request);
            }
        });
    }

    @Override // X.InterfaceC1195610h6q
    public final void bS(String str) {
        this.j = str;
    }

    @Override // X.InterfaceC1195610h6q
    public final void N4(PhotoEnterModel photoEnterModel) {
        Intrinsics.checkNotNullParameter(photoEnterModel, "photoEnterModel");
        sl1(photoEnterModel);
    }

    public final void sl1(PhotoEnterModel photoEnterModel) {
        this.d = photoEnterModel;
        ((PhotoSearchRepo) this.I.getValue()).LIZIZ = photoEnterModel;
    }

    @Override // X.InterfaceC1195610h6q
    public final void Ca0(int i) {
        C1183050gma c1183050gma = new C1183050gma(i);
        this.e = c1183050gma;
        ((PhotoSearchRepo) this.I.getValue()).LIZJ = c1183050gma;
        this.f.fragmentCode = i;
    }

    public final void rl1(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_type", "photo_search");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("pull_type", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_trigger", jSONObject, "com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel", "com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel", "sendLogPhotoSearchNetworkStart", "(Z)V", "0");
    }

    public final void ml1(C1197550h9y c1197550h9y) {
        Map<String, Object> extraInfoMap;
        if (this.p == -1) {
            return;
        }
        for (SearchAggregateCommodity searchAggregateCommodity : ExtensionKt.LIZIZ(c1197550h9y)) {
            Commodity commodity = searchAggregateCommodity.getCommodity();
            Map<String, Object> extraInfoMap2 = null;
            if (commodity != null) {
                extraInfoMap = commodity.getExtraInfoMap();
            } else {
                extraInfoMap = null;
            }
            if (extraInfoMap == null) {
                Commodity commodity2 = searchAggregateCommodity.getCommodity();
                if (commodity2 != null) {
                    int i = this.p;
                    this.p = i + 1;
                    commodity2.setExtraInfoMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("product_rank", Integer.valueOf(i))));
                }
            } else {
                Commodity commodity3 = searchAggregateCommodity.getCommodity();
                if (commodity3 != null) {
                    extraInfoMap2 = commodity3.getExtraInfoMap();
                }
                Intrinsics.checkNotNull(extraInfoMap2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                Map mapAsMutableMap = TypeIntrinsics.asMutableMap(extraInfoMap2);
                int i2 = this.p;
                this.p = i2 + 1;
                mapAsMutableMap.put("product_rank", Integer.valueOf(i2));
            }
        }
    }

    @Override // X.InterfaceC1195610h6q
    public final void cj(String str) throws JSONException {
        int i;
        C1197800hAN c1197800hANYk1;
        String sortParams;
        String searchId;
        String channel;
        ResultSectionConfig resultSectionConfig;
        ResultSectionConfig resultSectionConfig2;
        String str2;
        Integer num;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        rl1(true);
        String str3 = null;
        this.k.setValue(new C1197710hAE<>(null, null, Status.LoadMoreLoading, null));
        SearchPhotoRequest searchPhotoRequest = this.h;
        C1197550h9y c1197550h9y = this.g;
        int i2 = 0;
        if (c1197550h9y != null) {
            i = c1197550h9y.v;
        } else {
            i = 0;
        }
        searchPhotoRequest.LJII = i;
        searchPhotoRequest.LIZIZ = this.j;
        C1197790hAM c1197790hAM = this.n;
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
        searchPhotoRequest.setFormat(this.T);
        CommodityResultParam commodityResultParam = this.x;
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        } else {
            sortParams = null;
        }
        if (gl1()) {
            List<ResultSectionConfig> list = this.r;
            if (list != null && (resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
                searchId = resultSectionConfig2.getSearchId();
            } else {
                searchId = null;
            }
            searchPhotoRequest.LJFF = searchId;
            List<ResultSectionConfig> list2 = this.r;
            if (list2 != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list2)) != null) {
                channel = resultSectionConfig.getChannel();
            } else {
                channel = null;
            }
            searchPhotoRequest.setSearchChannel(channel);
            C1197550h9y c1197550h9y2 = this.s;
            if (c1197550h9y2 != null) {
                i2 = c1197550h9y2.v;
            }
            searchPhotoRequest.LJII = i2;
        } else {
            str3 = sortParams;
        }
        ((PhotoSearchRepo) this.I.getValue()).LIZIZ(searchPhotoRequest, str3, new InterfaceC1198660hBl<C1197550h9y>() { // from class: X.0h9u
            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) throws JSONException {
                this.LIZ.jl1(th, true, jCurrentTimeMillis, null);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(C1197550h9y c1197550h9y3) {
                C1197550h9y result = c1197550h9y3;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.kl1(result, true, null);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onComplete(C1197550h9y c1197550h9y3) throws JSONException {
                String imageQueryUri;
                Integer numValueOf;
                C1197550h9y finalResult = c1197550h9y3;
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
                PhotoSearchModel photoSearchModel = this.LIZ;
                long j = jCurrentTimeMillis;
                photoSearchModel.getClass();
                Integer numValueOf2 = Integer.valueOf((int) (System.currentTimeMillis() - j));
                PhotoSearchBusinessConfig photoSearchBusinessConfig = finalResult.D;
                if (photoSearchBusinessConfig != null) {
                    imageQueryUri = photoSearchBusinessConfig.getImageQueryUri();
                } else {
                    imageQueryUri = null;
                }
                CopyOnWriteArrayList<BusinessDataItem> businessData = finalResult.getBusinessData();
                if (businessData != null) {
                    numValueOf = Integer.valueOf(businessData.size());
                } else {
                    numValueOf = null;
                }
                photoSearchModel.ql1(numValueOf2, numValueOf, imageQueryUri, true, true);
                photoSearchModel.ll1(finalResult);
                if (photoSearchModel.gl1()) {
                    photoSearchModel.el1(finalResult);
                } else {
                    PhotoEnterModel photoEnterModel = photoSearchModel.d;
                    String str4 = photoSearchModel.P;
                    SearchPhotoRequest searchPhotoRequest2 = photoSearchModel.h;
                    C1193800h3v.LIZIZ(finalResult, photoEnterModel, str4, searchPhotoRequest2.LJFF, searchPhotoRequest2.LIZLLL);
                }
                photoSearchModel.ml1(finalResult);
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    iCommodityBusinessServiceLIZ.LJIIIIZZ(finalResult, photoSearchModel.f);
                }
                photoSearchModel.k.setValue(new C1197710hAE<>(finalResult, null, Status.LoadMoreComplete, null));
            }
        }, new InterfaceC1198730hBs() { // from class: X.0hAC
            @Override // X.InterfaceC1198730hBs
            public final void LIZ(SearchPhotoRequest request) {
                String searchId2;
                int i3;
                ResultSectionConfig resultSectionConfig3;
                ResultSectionConfig resultSectionConfig4;
                Intrinsics.checkNotNullParameter(request, "request");
                if (this.LIZ.gl1()) {
                    PhotoSearchModel photoSearchModel = this.LIZ;
                    List<ResultSectionConfig> list3 = photoSearchModel.r;
                    String channel2 = null;
                    if (list3 != null && (resultSectionConfig4 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list3)) != null) {
                        searchId2 = resultSectionConfig4.getSearchId();
                    } else {
                        searchId2 = null;
                    }
                    request.LJFF = searchId2;
                    List<ResultSectionConfig> list4 = photoSearchModel.r;
                    if (list4 != null && (resultSectionConfig3 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list4)) != null) {
                        channel2 = resultSectionConfig3.getChannel();
                    }
                    request.setSearchChannel(channel2);
                    C1197550h9y c1197550h9y3 = photoSearchModel.s;
                    if (c1197550h9y3 != null) {
                        i3 = c1197550h9y3.v;
                    } else {
                        i3 = 0;
                    }
                    request.LJII = i3;
                }
            }
        });
    }

    public final void ll1(C1197550h9y c1197550h9y) {
        SearchAggregateCommodity originCommodity;
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LogPbBean logPb = c1197550h9y.getLogPb();
        String imprId = null;
        if (logPb != null) {
            imprId = logPb.getImprId();
        }
        c882420Ycn.LJII(c1197550h9y.getLogPb(), imprId);
        Iterator it = ((ArrayList) ExtensionKt.LIZIZ(c1197550h9y)).iterator();
        while (it.hasNext()) {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) it.next();
            Commodity commodity = searchAggregateCommodity.getCommodity();
            if (commodity != null) {
                commodity.setLogPb(c1197550h9y.getLogPb());
            }
            String str = this.L;
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
                searchAggregateCommodity.setRawPic(this.j);
                searchAggregateCommodity.setSearchCoord(this.h.LIZLLL);
            } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                searchAggregateCommodity.setRawPic(this.i.LIZLLL);
                searchAggregateCommodity.setSearchCoord(this.i.LJ);
                searchAggregateCommodity.setGroupId(this.i.LIZ);
                searchAggregateCommodity.setKeyId(this.i.LIZIZ);
            }
            searchAggregateCommodity.setLogPbBean(c1197550h9y.getLogPb());
        }
        BannerData bannerDataLJIILLIIL = c1197550h9y.LJIILLIIL();
        if (bannerDataLJIILLIIL != null && (originCommodity = bannerDataLJIILLIIL.getOriginCommodity()) != null) {
            Commodity commodity2 = originCommodity.getCommodity();
            if (commodity2 != null) {
                commodity2.setLogPb(c1197550h9y.getLogPb());
            }
            if (Intrinsics.areEqual(this.L, UGCMonitor.TYPE_PHOTO)) {
                originCommodity.setRawPic(this.j);
                originCommodity.setSearchCoord(this.h.LIZLLL);
            }
            originCommodity.setLogPbBean(c1197550h9y.getLogPb());
        }
    }

    public final void el1(C1197550h9y c1197550h9y) {
        String searchId;
        int iDoubleValue;
        JsonObject jsonObject;
        String enterFrom;
        ResultSectionConfig resultSectionConfig;
        ResultSectionConfig resultSectionConfig2;
        StringBuilder sb = StringBuilderCache.get();
        List<ResultSectionConfig> list = this.r;
        String searchId2 = null;
        if (list != null && (resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
            searchId = resultSectionConfig2.getSearchId();
        } else {
            searchId = null;
        }
        sb.append(searchId);
        sb.append('_');
        List<ResultSectionConfig> list2 = this.r;
        if (list2 != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            searchId2 = resultSectionConfig.getSearchId();
        }
        sb.append(searchId2);
        String strRelease = StringBuilderCache.release(sb);
        CopyOnWriteArrayList<BusinessDataItem> businessData = c1197550h9y.getBusinessData();
        if (businessData != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                BusinessDataItem next = it.next();
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(next.getDataId()));
                if (doubleOrNull != null) {
                    iDoubleValue = (int) doubleOrNull.doubleValue();
                } else {
                    iDoubleValue = 1;
                }
                Intrinsics.checkNotNull(next);
                PhotoEnterModel photoEnterModel = this.d;
                String pageBtm = this.P;
                String str = this.h.LIZLLL;
                Integer numValueOf = Integer.valueOf(iDoubleValue - 1);
                Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
                if (C1193820h3x.LIZ()) {
                    JsonObject log = next.getLog();
                    if (log == null) {
                        log = new JsonObject();
                    }
                    next.setLog(log);
                    if (photoEnterModel != null && (enterFrom = photoEnterModel.getEnterFrom()) != null) {
                        log.addProperty("enter_from", enterFrom);
                    }
                    if (strRelease != null) {
                        log.addProperty("search_id", strRelease);
                    }
                    if (numValueOf != null) {
                        log.addProperty("rank_new", Integer.valueOf(numValueOf.intValue()));
                    }
                    if (c1197550h9y.getLogPb() != null) {
                        try {
                            jsonObject = (JsonObject) JsonParseUtils.LIZJ(JsonParseUtils.LIZLLL(c1197550h9y.getLogPb()), JsonObject.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.lyn47", "bulysim2carld", "java/lang/Exception", ProfileManager.VERSION);
                            jsonObject = new JsonObject();
                        }
                        log.add("log_pb", jsonObject);
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    if (photoEnterModel != null) {
                        String groupId = photoEnterModel.getGroupId();
                        if (groupId != null) {
                            jsonObject2.addProperty("group_id", groupId);
                        }
                        String productId = photoEnterModel.getProductId();
                        if (productId != null) {
                            jsonObject2.addProperty("current_product_id", productId);
                        }
                    }
                    if (str != null) {
                        jsonObject2.addProperty("search_coord", str);
                    }
                    if (!StringsKt__StringsKt.isBlank(pageBtm)) {
                        jsonObject2.addProperty("page_btm", pageBtm);
                    }
                    log.add("photo_search_data", jsonObject2);
                }
            }
        }
    }

    @Override // X.InterfaceC1195610h6q
    public final void nV0(SearchPhotoRequest request, CommodityResultParam commodityResultParam) {
        Intrinsics.checkNotNullParameter(request, "request");
        ol1(request, commodityResultParam);
    }

    public final Observable fl1(Context context, Uri uri) {
        Observable observableObserveOn = Observable.create(new AOSubscribeS369S0200000_26(uri, context, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public final void pl1(C1197730hAG request, final CommodityResultParam commodityResultParam) {
        Intrinsics.checkNotNullParameter(request, "request");
        ((C1197430h9m) this.K.getValue()).LIZJ = this.d;
        String sortParams = null;
        this.a = null;
        Zk1(request);
        if (commodityResultParam == null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PhotoSearchModel$setSortParams$1(this, null), 3, null);
        }
        this.x = commodityResultParam;
        this.L = UGCMonitor.TYPE_VIDEO;
        this.g = null;
        request.LJIIJ = 0;
        this.i = request;
        this.k.setValue(new C1197710hAE<>(null, null, Status.Loading, null));
        C1197430h9m c1197430h9m = (C1197430h9m) this.K.getValue();
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        }
        c1197430h9m.LIZ(request, sortParams, new InterfaceC1198660hBl<C1197550h9y>() { // from class: X.0h9q
            @Override // X.InterfaceC1198660hBl
            public final void onComplete(C1197550h9y finalResult) {
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
            }

            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) {
                Exception exc;
                MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData = this.LIZ.k;
                if (th instanceof Exception) {
                    exc = (Exception) th;
                } else {
                    exc = null;
                }
                mutableLiveData.setValue(new C1197710hAE<>(null, exc, Status.Failed, commodityResultParam));
            }

            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(C1197550h9y c1197550h9y) {
                String imprId;
                List<VideoQueryData> videoQueryDataList;
                C1197550h9y result = c1197550h9y;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.dl1(result);
                this.LIZ.bl1(result);
                PhotoSearchModel photoSearchModel = this.LIZ;
                photoSearchModel.g = result;
                C1197730hAG c1197730hAG = photoSearchModel.i;
                LogPbBean logPb = result.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                c1197730hAG.LJIIIIZZ = imprId;
                PhotoSearchBusinessConfig photoSearchBusinessConfig = result.D;
                if (photoSearchBusinessConfig != null && (videoQueryDataList = photoSearchBusinessConfig.getVideoQueryDataList()) != null && (!videoQueryDataList.isEmpty()) && c1197730hAG.LIZIZ == null) {
                    c1197730hAG.LJ = videoQueryDataList.get(0).getDetection();
                    c1197730hAG.LIZLLL = videoQueryDataList.get(0).getImageUri();
                    c1197730hAG.LIZIZ = videoQueryDataList.get(0).getQueryId();
                    c1197730hAG.LIZJ = videoQueryDataList.get(0).getTosId();
                }
                ItemMobParam itemMobParam = photoSearchModel.M;
                String str = c1197730hAG.LJIIIIZZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                itemMobParam.getClass();
                itemMobParam.LJIIL = str;
                ItemMobParam itemMobParam2 = photoSearchModel.M;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("image_search_");
                String str3 = c1197730hAG.LIZLLL;
                if (str3 != null) {
                    str2 = str3;
                }
                sb.append(str2);
                itemMobParam2.LJIJ(StringBuilderCache.release(sb));
                photoSearchModel.ll1(result);
                PhotoEnterModel photoEnterModel = photoSearchModel.d;
                String str4 = photoSearchModel.P;
                C1197730hAG c1197730hAG2 = photoSearchModel.i;
                C1193800h3v.LIZIZ(result, photoEnterModel, str4, c1197730hAG2.LJIIIIZZ, c1197730hAG2.LJ);
                if (commodityResultParam == null) {
                    this.LIZ.z.setValue(C1197810hAO.LIZ(result));
                }
                this.LIZ.k.setValue(new C1197710hAE<>(result, null, Status.Success, commodityResultParam));
            }
        });
    }

    public final void nl1(C1197550h9y c1197550h9y, int i) {
        String searchId;
        String searchId2;
        SearchAggregateCommodity searchAggregateCommodity;
        Map<String, Object> extraInfoMap;
        Map<String, Object> extraInfoMap2;
        ResultSectionConfig resultSectionConfig;
        ResultSectionConfig resultSectionConfig2;
        StringBuilder sb = StringBuilderCache.get();
        List<ResultSectionConfig> list = this.r;
        if (list != null && (resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
            searchId = resultSectionConfig2.getSearchId();
        } else {
            searchId = null;
        }
        sb.append(searchId);
        sb.append('_');
        List<ResultSectionConfig> list2 = this.r;
        if (list2 != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            searchId2 = resultSectionConfig.getSearchId();
        } else {
            searchId2 = null;
        }
        sb.append(searchId2);
        String strRelease = StringBuilderCache.release(sb);
        CopyOnWriteArrayList<BusinessDataItem> businessData = c1197550h9y.getBusinessData();
        if (businessData != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                Object data = it.next().getData();
                if ((data instanceof SearchAggregateCommodity) && (searchAggregateCommodity = (SearchAggregateCommodity) data) != null) {
                    Commodity commodity = searchAggregateCommodity.getCommodity();
                    if (commodity != null) {
                        extraInfoMap = commodity.getExtraInfoMap();
                    } else {
                        extraInfoMap = null;
                    }
                    if (extraInfoMap == null) {
                        Commodity commodity2 = searchAggregateCommodity.getCommodity();
                        if (commodity2 != null) {
                            commodity2.setExtraInfoMap(MapsKt__MapsKt.mapOf(TuplesKt.to("product_rank", Integer.valueOf(i)), TuplesKt.to("search_id", strRelease)));
                        }
                    } else {
                        Commodity commodity3 = searchAggregateCommodity.getCommodity();
                        if (commodity3 != null) {
                            extraInfoMap2 = commodity3.getExtraInfoMap();
                        } else {
                            extraInfoMap2 = null;
                        }
                        Intrinsics.checkNotNull(extraInfoMap2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(extraInfoMap2);
                        mapAsMutableMap.put("product_rank", Integer.valueOf(i));
                        mapAsMutableMap.put("search_id", strRelease);
                    }
                    i++;
                }
            }
        }
    }

    public final MutableLiveData ol1(SearchPhotoRequest request, final CommodityResultParam commodityResultParam) {
        int iHashCode;
        String sortParams;
        Intrinsics.checkNotNullParameter(request, "request");
        this.a = null;
        Yk1(request);
        if (commodityResultParam == null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PhotoSearchModel$setSortParams$1(this, null), 3, null);
        }
        this.x = commodityResultParam;
        this.L = UGCMonitor.TYPE_PHOTO;
        this.o = System.currentTimeMillis();
        rl1(false);
        this.g = null;
        this.y = null;
        this.f12166t = 0;
        this.u = new LinkedList();
        if (commodityResultParam == null) {
            this.s = null;
        }
        request.LJII = 0;
        this.h = request;
        this.k.setValue(new C1197710hAE<>(null, null, Status.Loading, null));
        C1199820hDd.LJFF = System.currentTimeMillis();
        C1199820hDd.LIZ = true;
        PhotoEnterModel photoEnterModel = this.d;
        if (photoEnterModel != null) {
            iHashCode = photoEnterModel.hashCode();
        } else {
            iHashCode = -1;
        }
        ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
        if (eCSearchPageActionEventLIZ != null) {
            eCSearchPageActionEventLIZ.LJJIJ++;
        }
        PhotoSearchRepo photoSearchRepo = (PhotoSearchRepo) this.I.getValue();
        request.LIZIZ = this.j;
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        } else {
            sortParams = null;
        }
        photoSearchRepo.LIZIZ(request, sortParams, new InterfaceC1198660hBl<C1197550h9y>() { // from class: X.0h9k
            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(C1197550h9y c1197550h9y) {
                C1197550h9y result = c1197550h9y;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.kl1(result, false, commodityResultParam);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) throws JSONException {
                C1199820hDd.LJIIIZ = System.currentTimeMillis();
                C1199820hDd.LIZIZ = -1;
                this.LIZ.jl1(th, false, C1199820hDd.LJIIIZ, commodityResultParam);
            }

            @Override // X.InterfaceC1198660hBl
            public final void onComplete(C1197550h9y c1197550h9y) throws JSONException {
                Integer numValueOf;
                String imageQueryUri;
                Integer numValueOf2;
                String ecomSameCntText;
                int ecomSameCnt;
                String imprId;
                String imprId2;
                String imageQueryUri2;
                Object obj;
                int iDoubleValue;
                long jCurrentTimeMillis;
                Object next;
                String format;
                SearchAggregateCommodity originCommodity;
                String searchChannel;
                String searchEntrance;
                C1197550h9y c1197550h9y2;
                List<FeedStructModel> flatList;
                FeedStructModel feedStructModel;
                SearchAggregateCommodity searchAggregateCommodityLIZ;
                Integer resultType;
                C1197550h9y c1197550h9y3;
                List<FeedStructModel> flatList2;
                BusinessExtra extra;
                List<SearchAggregateCommodity> cardItems;
                Integer resultType2;
                Commodity commodity;
                Map<String, Object> extraInfoMap;
                List<String> imageQueryDetections;
                String str;
                List<String> imageQueryDetections2;
                String imageQueryUri3;
                String imageQueryUri4;
                BusinessExtra extra2;
                BusinessExtra extra3;
                C1197550h9y c1197550h9y4;
                C1197550h9y finalResult = c1197550h9y;
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
                PhotoSearchModel photoSearchModel = this.LIZ;
                CommodityResultParam commodityResultParam2 = commodityResultParam;
                if (photoSearchModel.gl1() && (c1197550h9y4 = photoSearchModel.g) != null) {
                    finalResult = c1197550h9y4;
                }
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(photoSearchModel.e);
                searchResultShowEventLJIIIZ.LJJJ();
                searchResultShowEventLJIIIZ.LJJJI();
                searchResultShowEventLJIIIZ.LJIILL(finalResult);
                searchResultShowEventLJIIIZ.LJJIJIL(finalResult);
                searchResultShowEventLJIIIZ.LIZLLL(finalResult.size());
                searchResultShowEventLJIIIZ.LJIIJJI(finalResult.a);
                searchResultShowEventLJIIIZ.LIZJ(finalResult.E);
                JsonObject jsonObjectLIZJ = finalResult.LIZJ();
                if (jsonObjectLIZJ != null) {
                    searchResultShowEventLJIIIZ.LJJLIIIJ = jsonObjectLIZJ;
                }
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    iCommodityBusinessServiceLIZ.LJIIIIZZ(finalResult, photoSearchModel.f);
                }
                C1199820hDd.LJIIIZ = System.currentTimeMillis();
                CopyOnWriteArrayList<BusinessDataItem> businessData = finalResult.getBusinessData();
                if (businessData != null) {
                    numValueOf = Integer.valueOf(businessData.size());
                } else {
                    numValueOf = null;
                }
                C1199820hDd.LIZIZ = numValueOf;
                Integer numValueOf3 = Integer.valueOf((int) (System.currentTimeMillis() - photoSearchModel.o));
                PhotoSearchBusinessConfig photoSearchBusinessConfig = finalResult.D;
                if (photoSearchBusinessConfig != null) {
                    imageQueryUri = photoSearchBusinessConfig.getImageQueryUri();
                } else {
                    imageQueryUri = null;
                }
                CopyOnWriteArrayList<BusinessDataItem> businessData2 = finalResult.getBusinessData();
                if (businessData2 != null) {
                    numValueOf2 = Integer.valueOf(businessData2.size());
                } else {
                    numValueOf2 = null;
                }
                photoSearchModel.ql1(numValueOf3, numValueOf2, imageQueryUri, true, false);
                C1195050h5w c1195050h5w = new C1195050h5w();
                PhotoSearchBusinessConfig photoSearchBusinessConfig2 = finalResult.D;
                String str2 = "";
                if (photoSearchBusinessConfig2 == null || (extra3 = photoSearchBusinessConfig2.getExtra()) == null || (ecomSameCntText = extra3.getEcomSameCntText()) == null) {
                    ecomSameCntText = "";
                }
                c1195050h5w.LIZ = ecomSameCntText;
                PhotoSearchBusinessConfig photoSearchBusinessConfig3 = finalResult.D;
                if (photoSearchBusinessConfig3 != null && (extra2 = photoSearchBusinessConfig3.getExtra()) != null) {
                    ecomSameCnt = extra2.getEcomSameCnt();
                } else {
                    ecomSameCnt = 0;
                }
                c1195050h5w.LIZIZ = ecomSameCnt;
                photoSearchModel.Q.setValue(c1195050h5w);
                photoSearchModel.dl1(finalResult);
                photoSearchModel.bl1(finalResult);
                SearchPhotoRequest searchPhotoRequest = photoSearchModel.h;
                LogPbBean logPb = finalResult.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                searchPhotoRequest.LJFF = imprId;
                photoSearchModel.D.setValue(imprId);
                ItemMobParam itemMobParam = photoSearchModel.M;
                LogPbBean logPb2 = finalResult.getLogPb();
                if (logPb2 == null || (imprId2 = logPb2.getImprId()) == null) {
                    imprId2 = "";
                }
                itemMobParam.getClass();
                itemMobParam.LJIIL = imprId2;
                ItemMobParam itemMobParam2 = photoSearchModel.M;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("image_search_");
                PhotoSearchBusinessConfig photoSearchBusinessConfig4 = finalResult.D;
                if (photoSearchBusinessConfig4 != null && (imageQueryUri4 = photoSearchBusinessConfig4.getImageQueryUri()) != null) {
                    str2 = imageQueryUri4;
                }
                sb.append(str2);
                itemMobParam2.LJIJ(StringBuilderCache.release(sb));
                PhotoSearchBusinessConfig photoSearchBusinessConfig5 = finalResult.D;
                if (photoSearchBusinessConfig5 != null) {
                    imageQueryUri2 = photoSearchBusinessConfig5.getImageQueryUri();
                } else {
                    imageQueryUri2 = null;
                }
                if (!TextUtils.isEmpty(imageQueryUri2)) {
                    PhotoSearchBusinessConfig photoSearchBusinessConfig6 = finalResult.D;
                    if (photoSearchBusinessConfig6 != null) {
                        imageQueryUri3 = photoSearchBusinessConfig6.getImageQueryUri();
                    } else {
                        imageQueryUri3 = null;
                    }
                    photoSearchModel.j = imageQueryUri3;
                }
                PhotoSearchBusinessConfig photoSearchBusinessConfig7 = finalResult.D;
                if (photoSearchBusinessConfig7 != null && (imageQueryDetections = photoSearchBusinessConfig7.getImageQueryDetections()) != null && !imageQueryDetections.isEmpty() && searchPhotoRequest.LIZLLL == null) {
                    PhotoSearchBusinessConfig photoSearchBusinessConfig8 = finalResult.D;
                    if (photoSearchBusinessConfig8 != null && (imageQueryDetections2 = photoSearchBusinessConfig8.getImageQueryDetections()) != null) {
                        str = imageQueryDetections2.get(0);
                    } else {
                        str = null;
                    }
                    searchPhotoRequest.LIZLLL = str;
                }
                photoSearchModel.ll1(finalResult);
                if (photoSearchModel.s != null && photoSearchModel.gl1()) {
                    C1197550h9y c1197550h9y5 = photoSearchModel.s;
                    Intrinsics.checkNotNull(c1197550h9y5);
                    photoSearchModel.ll1(c1197550h9y5);
                    C1197550h9y c1197550h9y6 = photoSearchModel.s;
                    Intrinsics.checkNotNull(c1197550h9y6);
                    photoSearchModel.el1(c1197550h9y6);
                }
                PhotoEnterModel photoEnterModel2 = photoSearchModel.d;
                String str3 = photoSearchModel.P;
                SearchPhotoRequest searchPhotoRequest2 = photoSearchModel.h;
                C1193800h3v.LIZIZ(finalResult, photoEnterModel2, str3, searchPhotoRequest2.LJFF, searchPhotoRequest2.LIZLLL);
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.lastOrNull((List) ExtensionKt.LIZIZ(finalResult));
                if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (extraInfoMap = commodity.getExtraInfoMap()) != null) {
                    obj = extraInfoMap.get("product_rank");
                } else {
                    obj = null;
                }
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(obj));
                if (doubleOrNull != null) {
                    iDoubleValue = (int) doubleOrNull.doubleValue();
                } else {
                    iDoubleValue = -1;
                }
                photoSearchModel.p = iDoubleValue;
                if (commodityResultParam2 == null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    photoSearchModel.z.setValue(C1197810hAO.LIZ(finalResult));
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    jCurrentTimeMillis = 0;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                CardItemList cardItemListLJIJJ = finalResult.LJIJJ();
                if (cardItemListLJIJJ != null && (cardItems = cardItemListLJIJJ.getCardItems()) != null) {
                    Iterator<T> it = cardItems.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) next;
                            Integer resultType3 = searchAggregateCommodity2.getResultType();
                            if ((resultType3 != null && resultType3.intValue() == 36) || ((resultType2 = searchAggregateCommodity2.getResultType()) != null && resultType2.intValue() == 11)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                } else {
                    next = null;
                }
                photoSearchModel.R.setValue(next);
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                GoodsBusinessConfig goodsBusinessConfig = finalResult.x;
                if (goodsBusinessConfig != null && (extra = goodsBusinessConfig.getExtra()) != null) {
                    format = extra.getFormat();
                } else {
                    format = null;
                }
                photoSearchModel.T = format;
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                BannerData bannerDataLJIILLIIL = finalResult.LJIILLIIL();
                if (bannerDataLJIILLIIL != null) {
                    originCommodity = bannerDataLJIILLIIL.getOriginCommodity();
                } else {
                    originCommodity = null;
                }
                PhotoEnterModel photoEnterModel3 = photoSearchModel.d;
                if (photoEnterModel3 != null) {
                    searchChannel = photoEnterModel3.getSearchChannel();
                } else {
                    searchChannel = null;
                }
                PhotoEnterModel photoEnterModel4 = photoSearchModel.d;
                if (photoEnterModel4 != null) {
                    searchEntrance = photoEnterModel4.getSearchEntrance();
                } else {
                    searchEntrance = null;
                }
                if (C1198550hBa.LIZ(searchChannel, searchEntrance) || photoSearchModel.B.getValue() == null) {
                    photoSearchModel.B.setValue(originCommodity);
                }
                C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                C1182980gmT.LJIIIZ(photoSearchModel.e).LJJIFFI(MapsKt__MapsKt.mapOf(TuplesKt.to("origin_card_na_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis5)), TuplesKt.to("live_card_cost", Long.valueOf(jCurrentTimeMillis4)), TuplesKt.to("filter_card_cost", Long.valueOf(jCurrentTimeMillis))));
                C1182980gmT.LJIIIZ(photoSearchModel.e).LJ();
                if (photoSearchModel.gl1() && !photoSearchModel.isHasMore() && (c1197550h9y2 = photoSearchModel.g) != null && (flatList = c1197550h9y2.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList)) != null && (searchAggregateCommodityLIZ = ExtensionKt.LIZ(feedStructModel)) != null && (resultType = searchAggregateCommodityLIZ.getResultType()) != null && resultType.intValue() == 11 && (c1197550h9y3 = photoSearchModel.s) != null && (flatList2 = c1197550h9y3.getFlatList()) != null && flatList2.isEmpty()) {
                    photoSearchModel.k.setValue(new C1197710hAE<>(new C1197550h9y(), null, Status.Complete, commodityResultParam2));
                } else {
                    photoSearchModel.k.setValue(new C1197710hAE<>(finalResult, null, Status.Complete, commodityResultParam2));
                }
            }
        }, null);
        request.setPrefetch(false);
        return this.k;
    }

    public final void kl1(C1197550h9y c1197550h9y, boolean z, CommodityResultParam commodityResultParam) {
        Status status;
        ResultSectionConfig resultSectionConfig;
        ResultSectionConfig resultSectionConfig2;
        String str;
        String searchChannel;
        String channel;
        String searchChannel2;
        String channel2;
        Status status2;
        List<FeedStructModel> flatList;
        String searchId;
        int iIntValue;
        Integer loadMoreProductIndex;
        String searchId2;
        Map<String, String> nextPage;
        if (c1197550h9y.LJIJ() != null) {
            this.r = c1197550h9y.LJIJ();
            this.w = true;
        }
        if (gl1()) {
            List<ResultSectionConfig> list = this.r;
            if (list != null) {
                resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            } else {
                resultSectionConfig = null;
            }
            List<ResultSectionConfig> list2 = this.r;
            if (list2 != null) {
                resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list2);
            } else {
                resultSectionConfig2 = null;
            }
            c1197550h9y.LJIIL();
            PhotoSearchBusinessConfig photoSearchBusinessConfig = c1197550h9y.D;
            if (photoSearchBusinessConfig == null || (nextPage = photoSearchBusinessConfig.getNextPage()) == null || (str = nextPage.get("search_id")) == null) {
                str = "";
            }
            if (c1197550h9y.LJIIZILJ() != null) {
                this.g = c1197550h9y;
            }
            PhotoSearchBusinessConfig photoSearchBusinessConfig2 = c1197550h9y.D;
            if (photoSearchBusinessConfig2 != null) {
                searchChannel = photoSearchBusinessConfig2.getSearchChannel();
            } else {
                searchChannel = null;
            }
            if (resultSectionConfig != null) {
                channel = resultSectionConfig.getChannel();
            } else {
                channel = null;
            }
            if (Intrinsics.areEqual(searchChannel, channel)) {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    if (resultSectionConfig != null) {
                        searchId2 = resultSectionConfig.getSearchId();
                    } else {
                        searchId2 = null;
                    }
                    if (!Intrinsics.areEqual(str, searchId2) && resultSectionConfig != null) {
                        resultSectionConfig.setSearchId(str);
                    }
                }
                this.g = c1197550h9y;
                PhotoSearchBusinessConfig photoSearchBusinessConfig3 = c1197550h9y.D;
                if (photoSearchBusinessConfig3 != null && (loadMoreProductIndex = photoSearchBusinessConfig3.getLoadMoreProductIndex()) != null) {
                    iIntValue = loadMoreProductIndex.intValue();
                } else {
                    iIntValue = 20;
                }
                this.q = iIntValue;
                dl1(c1197550h9y);
                bl1(c1197550h9y);
            }
            PhotoSearchBusinessConfig photoSearchBusinessConfig4 = c1197550h9y.D;
            if (photoSearchBusinessConfig4 != null) {
                searchChannel2 = photoSearchBusinessConfig4.getSearchChannel();
            } else {
                searchChannel2 = null;
            }
            if (resultSectionConfig2 != null) {
                channel2 = resultSectionConfig2.getChannel();
            } else {
                channel2 = null;
            }
            if (Intrinsics.areEqual(searchChannel2, channel2)) {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    if (resultSectionConfig2 != null) {
                        searchId = resultSectionConfig2.getSearchId();
                    } else {
                        searchId = null;
                    }
                    if (!Intrinsics.areEqual(str, searchId) && resultSectionConfig2 != null) {
                        resultSectionConfig2.setSearchId(str);
                    }
                }
                int size = 0;
                if (z) {
                    C1197550h9y c1197550h9y2 = this.s;
                    if (c1197550h9y2 != null && (flatList = c1197550h9y2.getFlatList()) != null) {
                        size = flatList.size();
                    }
                    nl1(c1197550h9y, size);
                    C1197550h9y c1197550h9y3 = this.s;
                    if (c1197550h9y3 != null) {
                        c1197550h9y3.merge(c1197550h9y);
                    }
                    C1197550h9y c1197550h9y4 = this.s;
                    if (c1197550h9y4 != null) {
                        c1197550h9y4.LJIIL();
                    }
                    status2 = Status.LoadMoreSuccess;
                } else {
                    CopyOnWriteArrayList<BusinessDataItem> businessData = c1197550h9y.getBusinessData();
                    if (businessData != null && businessData.isEmpty()) {
                        this.w = false;
                    } else {
                        this.w = true;
                        nl1(c1197550h9y, 0);
                        this.s = c1197550h9y;
                    }
                    status2 = Status.Success;
                }
            } else if (z) {
                status2 = Status.LoadMoreSuccess;
            } else {
                status2 = Status.Success;
            }
            MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData = this.k;
            if (!z) {
                c1197550h9y = this.g;
            }
            mutableLiveData.setValue(new C1197710hAE<>(c1197550h9y, null, status2, commodityResultParam));
            return;
        }
        if (!z) {
            this.y = c1197550h9y.D;
        }
        this.g = c1197550h9y;
        dl1(c1197550h9y);
        bl1(c1197550h9y);
        PhotoEnterModel photoEnterModel = this.d;
        String str2 = this.P;
        SearchPhotoRequest searchPhotoRequest = this.h;
        C1193800h3v.LIZIZ(c1197550h9y, photoEnterModel, str2, searchPhotoRequest.LJFF, searchPhotoRequest.LIZLLL);
        if (z) {
            status = Status.LoadMoreSuccess;
        } else {
            status = Status.Success;
        }
        this.k.setValue(new C1197710hAE<>(c1197550h9y, null, status, commodityResultParam));
    }

    public final void jl1(Throwable th, boolean z, long j, CommodityResultParam commodityResultParam) throws JSONException {
        Status status;
        Exception exc;
        ql1(Integer.valueOf((int) (System.currentTimeMillis() - j)), null, null, false, z);
        if (z) {
            status = Status.LoadMoreFailed;
        } else {
            status = Status.Failed;
        }
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData = this.k;
        if (th instanceof Exception) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        mutableLiveData.setValue(new C1197710hAE<>(null, exc, status, commodityResultParam));
    }

    public final void ql1(Integer num, Integer num2, String str, boolean z, boolean z2) throws JSONException {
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
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_finish", jSONObject, "com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel", "com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel", "sendLogPhotoSearchNetworkEnd", "(ZLjava/lang/Integer;ZLjava/lang/String;Ljava/lang/Integer;)V", "0");
    }
}
