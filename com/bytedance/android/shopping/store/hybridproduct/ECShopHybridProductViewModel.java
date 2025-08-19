package com.bytedance.android.shopping.store.hybridproduct;

import X.C0NR2;
import X.C0NR3;
import X.C0NR5;
import X.C0NU4;
import X.C0NVU;
import X.C337620D5h;
import X.C596990NMw;
import X.C598000NQt;
import X.C598020NQv;
import X.C599500NWn;
import X.C602430NdG;
import X.C605700NiX;
import X.C613820Nvd;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS363S0200000_14;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.RxCompatKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.store.product.ProductTabFirstScreenOpt;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.utils.playable.controller.playcontrol.PlayControlStrategy;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.datasource.ECShopDataStorageForRemote;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopProductListBffResponseDTO;
import com.bytedance.android.shopping.store.slicecard.dto.SliceConfig;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopHybridProductViewModel extends C613820Nvd {
    public final C602430NdG<C598020NQv> A;
    public List<C0NR2> B;
    public boolean C;
    public final List<Runnable> D;
    public final C602430NdG<Integer> E;
    public final C602430NdG<Integer> F;
    public final C602430NdG<Integer> G;
    public StoreTabConfig H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final ECStoreDataSource f7255J;
    public final C602430NdG<ECShopProductListBffResponseDTO> K;
    public final C602430NdG<Boolean> L;
    public final C602430NdG<SliceConfig> M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f7256O;
    public ECHybridListVO P;
    public boolean Q;
    public final String R;
    public WeakReference<Context> S;
    public Disposable T;
    public Disposable U;
    public ECStoreParam f;
    public final ECShopHybridProductReqParams g;
    public StoreV2ProductListResponseVO h;
    public final QLiveData<LoadStatus> i;
    public final C602430NdG<Boolean> j;
    public final C602430NdG<LayoutTypes> k;
    public final HashSet<String> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7257m;
    public final C602430NdG<Boolean> n;
    public Integer o;
    public final C602430NdG<C596990NMw> p;
    public final HashSet<String> q;
    public String r;
    public final HashSet<String> s;

    /* renamed from: t, reason: collision with root package name */
    public String f7258t;
    public WeakReference<LottieAnimationViewWithPlayCount> u;
    public final C602430NdG<PlayControlStrategy> v;
    public final C602430NdG<Integer> w;
    public final C605700NiX x;
    public final C602430NdG<C598000NQt> y;
    public final C602430NdG<List<C0NR5>> z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType FIRST_LOAD;
        public static final RequestType INSERT;
        public static final RequestType LOAD_MORE;
        public final String type;

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        static {
            RequestType requestType = new RequestType("FIRST_LOAD", 0, "refresh");
            FIRST_LOAD = requestType;
            RequestType requestType2 = new RequestType("LOAD_MORE", 1, "loadmore");
            LOAD_MORE = requestType2;
            RequestType requestType3 = new RequestType("INSERT", 2, "insert");
            INSERT = requestType3;
            RequestType[] requestTypeArr = {requestType, requestType2, requestType3};
            $VALUES = requestTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public RequestType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public final boolean bl1() {
        if (!this.B.isEmpty()) {
            List<C0NR2> list = this.B;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C0NR2) it.next()).LJ(), Boolean.TRUE)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void el1() {
        ECShopHybridProductReqParams eCShopHybridProductReqParams = this.g;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(new JSONObjectEnvPair[0]));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eCShopHybridProductReqParams.setFilterParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        ml1(true, false);
        this.g.setPaginationParams(null);
        this.N = true;
        this.j.setValue(Boolean.FALSE);
        this.L.setValue(Boolean.TRUE);
        this.A.setValue(null);
        Zk1();
    }

    public final void il1() throws JSONException {
        ECShopHybridProductReqParams eCShopHybridProductReqParams = this.g;
        JSONObject jSONObject = StringExtensionsKt.toJSONObject(eCShopHybridProductReqParams.getPassThroughApi());
        ECShopDataStorageForRemote eCShopDataStorageForRemote = ECShopDataStorageForRemote.LIZ;
        jSONObject.put("sql_data_from_client", ECShopDataStorageForRemote.LIZIZ(this.f.getSecShopId(), ECUserService.INSTANCE.getCurrentUserId()));
        eCShopHybridProductReqParams.setPassThroughApi(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public final void jl1() {
        JSONObject jSONObjectLJIJI;
        JSONObject jSONObject = null;
        this.g.setUnexposedIds(null);
        ECShopHybridProductReqParams eCShopHybridProductReqParams = this.g;
        String clientState = eCShopHybridProductReqParams.getClientState();
        if (clientState != null && (jSONObjectLJIJI = C337620D5h.LJIJI(clientState)) != null) {
            jSONObjectLJIJI.remove("interactive_product_id");
            jSONObject = jSONObjectLJIJI;
        }
        eCShopHybridProductReqParams.setClientState(String.valueOf(jSONObject));
    }

    public ECShopHybridProductViewModel() {
        super(0);
        this.f = new ECStoreParam("");
        this.g = new ECShopHybridProductReqParams();
        this.i = new QLiveData<>();
        this.j = new C602430NdG<>(6, false);
        this.k = new C602430NdG<>(7, false);
        Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
        this.l = new HashSet<>();
        this.n = new C602430NdG<>(7, false);
        this.p = new C602430NdG<>(7, false);
        this.q = new HashSet<>();
        this.r = "";
        this.s = new HashSet<>();
        this.f7258t = "";
        this.v = new C602430NdG<>(7, false);
        this.w = new C602430NdG<>(7, false);
        this.x = new C605700NiX();
        C602430NdG<C598000NQt> c602430NdG = new C602430NdG<>(7, false);
        c602430NdG.setValue(null);
        this.y = c602430NdG;
        this.z = new C602430NdG<>(7, false);
        C602430NdG<C598020NQv> c602430NdG2 = new C602430NdG<>(7, false);
        c602430NdG2.setValue(null);
        this.A = c602430NdG2;
        this.B = new ArrayList();
        this.D = new ArrayList();
        this.E = new C602430NdG<>(7, false);
        this.F = new C602430NdG<>(7, false);
        this.G = new C602430NdG<>(7, false);
        this.f7255J = new ECStoreDataSource();
        this.K = new C602430NdG<>(7, false);
        this.L = new C602430NdG<>(6, false);
        this.M = new C602430NdG<>(7, false);
        this.Q = true;
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        Intrinsics.checkNotNullExpressionValue(new BigInteger(1, bArr).toString(16), "toString(...)");
        this.R = "ecom_store_rerank";
    }

    public final void Zk1() {
        if (this.f7256O) {
            return;
        }
        this.f7256O = true;
        if (this.g.getPaginationParams() == null) {
            this.s.clear();
            this.E.setValue(0);
            this.F.setValue(0);
            this.G.setValue(0);
            this.i.setValue(LoadStatus.Initialize);
            this.g.setLocalTemplateVersions(this.f.getLocalVersionWithoutContent());
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(al1(RequestType.FIRST_LOAD)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 309), 64), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 310), 64));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.T = DisposableScopeKt.addTo(disposableSubscribe, this);
            return;
        }
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(this.f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJJIIJ(this.H);
        }
        this.i.setValue(LoadStatus.LoadMoreIn);
        Disposable disposableSubscribe2 = SchedulerUtilKt.io2main(al1(RequestType.LOAD_MORE)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 311), 64), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 312), 64));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.U = DisposableScopeKt.addTo(disposableSubscribe2, this);
    }

    public final Observable<ECShopProductListBffResponseDTO> al1(RequestType requestType) {
        Observable observableCreate = Observable.create(new AOSubscribeS363S0200000_14(this, requestType, 6));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return RxCompatKt.concatMapCompat(observableCreate, new ALambdaS898S0100000_14(this, 313));
    }

    public final void ll1(ECShopProductListBffResponseDTO eCShopProductListBffResponseDTO) {
        this.g.setPaginationParams(eCShopProductListBffResponseDTO.getPaginationParams());
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.g.getFilterParams());
        if (jSONObjectLJIJI != null) {
            jSONObjectLJIJI.remove("custom_ids");
            jSONObjectLJIJI.remove("custom_id_type");
        }
    }

    public final void dl1(String currentProductId) throws JSONException {
        JSONObject jSONObjectLJIJI;
        Intrinsics.checkNotNullParameter(currentProductId, "currentProductId");
        this.r = currentProductId;
        ECShopHybridProductReqParams eCShopHybridProductReqParams = this.g;
        String clientState = eCShopHybridProductReqParams.getClientState();
        if (clientState != null && (jSONObjectLJIJI = C337620D5h.LJIJI(clientState)) != null) {
            jSONObjectLJIJI.put("interactive_product_id", currentProductId);
        } else {
            jSONObjectLJIJI = null;
        }
        eCShopHybridProductReqParams.setClientState(String.valueOf(jSONObjectLJIJI));
        ECShopHybridProductReqParams eCShopHybridProductReqParams2 = this.g;
        HashSet<String> hashSet = this.q;
        hashSet.removeAll(this.l);
        eCShopHybridProductReqParams2.setUnexposedIds(CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(al1(RequestType.INSERT)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 314), 64), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 315), 64));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public final void fl1(String str, String str2) {
        JSONObject jSONObjectJsonObj;
        ml1(false, false);
        if (C337620D5h.LIZJ(this.g.getFilterParams())) {
            jSONObjectJsonObj = JsonUtilKt.toJsonObject(this.g.getFilterParams());
        } else {
            jSONObjectJsonObj = JsonDslUtilKt.jsonObj(new JSONObjectEnvPair[0]);
        }
        if (C337620D5h.LIZJ(str)) {
            jSONObjectJsonObj.putOpt("select_params", str);
        } else {
            jSONObjectJsonObj.remove("select_params");
        }
        if (this.f7257m) {
            jSONObjectJsonObj.putOpt("show_select_panel_button", 1);
        } else {
            jSONObjectJsonObj.remove("show_select_panel_button");
        }
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(this.f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJIIL(this.H, jSONObjectJsonObj, str2);
        }
        this.g.setFilterRequest(true);
        ECShopHybridProductReqParams eCShopHybridProductReqParams = this.g;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eCShopHybridProductReqParams.setFilterParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.g.setFilterEventParams(str2);
        this.g.setPaginationParams(null);
        this.L.setValue(Boolean.TRUE);
        Zk1();
    }

    public final void hl1(Integer num, Long l) throws JSONException {
        JSONObject jSONObjectJsonObj;
        long jLongValue;
        int iIntValue = 0;
        if (C337620D5h.LIZJ(this.g.getFilterParams())) {
            jSONObjectJsonObj = JsonUtilKt.toJsonObject(this.g.getFilterParams());
        } else {
            jSONObjectJsonObj = JsonDslUtilKt.jsonObj(new JSONObjectEnvPair[0]);
        }
        if (num != null) {
            iIntValue = num.intValue();
        }
        jSONObjectJsonObj.putOpt("order", Integer.valueOf(iIntValue));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObjectJsonObj.putOpt("sort_type", Long.valueOf(jLongValue));
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(this.f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJIIL(this.H, jSONObjectJsonObj, this.g.getFilterEventParams());
        }
        this.g.setFilterRequest(true);
        ECShopHybridProductReqParams eCShopHybridProductReqParams = this.g;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eCShopHybridProductReqParams.setFilterParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.g.setPaginationParams(null);
        this.L.setValue(Boolean.TRUE);
        Zk1();
    }

    public final void ml1(boolean z, boolean z2) throws JSONException {
        LinkedHashMap linkedHashMap;
        List<C0NR2> list;
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.g.getClientState());
        if (jSONObjectLJIJI == null) {
            jSONObjectLJIJI = new JSONObject();
        }
        jSONObjectLJIJI.remove("select_buttons");
        if (!z && (list = this.B) != null && !list.isEmpty()) {
            jSONObjectLJIJI.put("select_buttons", ECHybridGsonUtilKt.toJSONString(this.B));
        }
        if (z2) {
            jSONObjectLJIJI.put("update_buttons", 1);
        } else {
            jSONObjectLJIJI.remove("update_buttons");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        this.g.setClientState(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (z) {
            ECShopHybridProductReqParams eCShopHybridProductReqParams = this.g;
            Map<String, Object> clientStateFromLynx = eCShopHybridProductReqParams.getClientStateFromLynx();
            if (clientStateFromLynx != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : clientStateFromLynx.entrySet()) {
                    if (!Intrinsics.areEqual(entry.getKey(), "select_buttons")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                linkedHashMap = null;
            }
            eCShopHybridProductReqParams.setClientStateFromLynx(linkedHashMap);
            this.g.setFilterParamsFromLynx(null);
        }
    }

    public final void kl1(Integer num, Integer num2, boolean z, Map<String, C0NR3> map) {
        Context context;
        LayoutTypes value = this.k.getValue();
        LayoutTypes layoutTypes = LayoutTypes.RECYCLER_VIEW_ITEM_CLOTHES_PREVIEW;
        if (value == layoutTypes) {
            return;
        }
        if (map != null && map.containsKey("clothes_preview_button")) {
            C0NR3 c0nr3 = map.get("clothes_preview_button");
            if (c0nr3 != null && c0nr3.LIZIZ()) {
                this.k.setValue(layoutTypes);
                return;
            } else {
                this.k.setValue(LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE);
                return;
            }
        }
        if (num != null || num2 != null || z) {
            LayoutTypes layoutTypesLIZJ = C0NU4.LIZJ(num, num2);
            this.k.setValue(layoutTypesLIZJ);
            WeakReference<Context> weakReference = this.S;
            if (weakReference != null && (context = weakReference.get()) != null) {
                InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(context, true)).asyncInflate();
                if (layoutTypesLIZJ == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
                    inflateTransactionAsyncInflate.addTarget(ProductTabFirstScreenOpt.LIZJ, 4, "shopping_layout_store_product_card_single_row_biger_v3");
                } else {
                    inflateTransactionAsyncInflate.addTarget(ProductTabFirstScreenOpt.LIZIZ, 4, "shopping_layout_store_product_card_double_row_radius_v3");
                }
                inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d3468, 1, "shopping_layout_ec_store_tab_footer");
                inflateTransactionAsyncInflate.commit();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(com.bytedance.android.shopping.store.home.api.ECStoreParam r13, com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO r14, com.bytedance.android.shopping.store.hybrid.StoreTabConfig r15, java.lang.String r16, java.lang.String r17, android.content.Context r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel.cl1(com.bytedance.android.shopping.store.home.api.ECStoreParam, com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO, com.bytedance.android.shopping.store.hybrid.StoreTabConfig, java.lang.String, java.lang.String, android.content.Context):void");
    }
}
