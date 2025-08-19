package com.ss.android.ugc.aweme.rank.impl.search.handler;

import X.C13FC;
import X.C13GW;
import X.C13GX;
import X.C13GY;
import X.C13H0;
import X.C20025413Gv;
import X.C890590Ypy;
import X.C890640Yq3;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.SmartClientPackageBuffer;
import com.bytedance.aweme.smart_client_api.SmartClientPackageExtraParam;
import com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.commercialize.ISearchRankService;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PitayaRequestHandler extends C13GX<C13H0> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(816));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13GX
    public final void LIZ(final C13GY c13gy, final C13GW chain) throws JSONException {
        List<C890590Ypy> listFilterNotNull;
        Pair pair;
        int size;
        int size2;
        Integer numValueOf;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(chain, "chain");
        List<C890590Ypy> list = ((C13H0) chain.LIZ).LJFF;
        if (list == null) {
            listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
            if (listFilterNotNull.size() != list.size()) {
                listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        if (listFilterNotNull.isEmpty() && c13gy != null) {
            c13gy.LIZ(chain, new Exception("List has some null items."));
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (C890590Ypy c890590Ypy : listFilterNotNull) {
            arrayList.add(TuplesKt.to(Integer.valueOf(c890590Ypy.LIZ), c890590Ypy));
        }
        Map map = MapsKt__MapsKt.toMap(arrayList);
        List<C890590Ypy> list2 = null;
        if (AdSearchPitayaReRankClientAB.LIZIZ().LIZLLL()) {
            List<C890590Ypy> listLIZJ = ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchAsyncFetchAdDepend().LIZJ(System.currentTimeMillis() - (((C13H0) chain.LIZ).LIZLLL.LIZJ() * 1000), ((C13H0) chain.LIZ).LIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PitayaRequestHandler: async items size: ");
            if (listLIZJ != null) {
                numValueOf = Integer.valueOf(listLIZJ.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            if (listLIZJ != null) {
                linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10)), 16));
                for (C890590Ypy c890590Ypy2 : listLIZJ) {
                    Pair pair2 = TuplesKt.to(Integer.valueOf(c890590Ypy2.LIZ), c890590Ypy2);
                    linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                }
            } else {
                linkedHashMap = null;
            }
            pair = new Pair(listLIZJ, linkedHashMap);
        } else {
            pair = null;
        }
        C13H0 c13h0 = (C13H0) chain.LIZ;
        int i = c13h0.LIZ;
        boolean z = c13h0.LIZIZ;
        if (pair != null) {
            list2 = (List) pair.getFirst();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PitayaRequestHandler: createParamsString itemList: ");
        sb2.append(listFilterNotNull.size());
        sb2.append(", async ItemList: ");
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        sb2.append(size);
        StringBuilderCache.release(sb2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("function_name", "adjust_aweme_list");
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (C890590Ypy c890590Ypy3 : listFilterNotNull) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PitayaRequestHandler: aweme status: ");
            sb3.append(c890590Ypy3.LIZJ);
            sb3.append("; ui_info: ");
            sb3.append(c890590Ypy3.LIZLLL.optBoolean("is_single_range"));
            sb3.append("; create item: ");
            String str = c890590Ypy3.LJI;
            if (str == null) {
                str = "empty desc";
            }
            sb3.append(str);
            StringBuilderCache.release(sb3);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("aweme_status", c890590Ypy3.LIZJ);
            jSONObject3.put("aweme_data", c890590Ypy3.LIZLLL);
            jSONObject3.put("aweme_action_data", c890590Ypy3.LJ);
            jSONObject3.put("aweme_desc", c890590Ypy3.LJI);
            jSONArray.put(jSONObject3);
        }
        if (AdSearchPitayaReRankClientAB.LIZIZ().LIZLLL()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("PitayaRequestHandler: try create async aweme item: async size: ");
            if (list2 != null) {
                size2 = list2.size();
            } else {
                size2 = 0;
            }
            sb4.append(size2);
            StringBuilderCache.release(sb4);
            if (list2 != null) {
                for (C890590Ypy c890590Ypy4 : list2) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("aweme_status", c890590Ypy4.LIZJ);
                    jSONObject4.put("aweme_candidate_data", c890590Ypy4.LJFF);
                    jSONObject4.put("aweme_action_data", c890590Ypy4.LJ);
                    jSONObject4.put("aweme_desc", c890590Ypy4.LJI);
                    jSONArray.put(jSONObject4);
                }
            }
        }
        jSONObject2.put("recent_aweme_list", jSONArray);
        jSONObject2.put("ab_params", ((C13FC) this.LIZ.getValue()).LJFF());
        jSONObject2.put("trigger_source", i);
        jSONObject2.put("trigger_scene", z ? 1 : 0);
        Object obj = C890640Yq3.LIZ;
        if (obj == null) {
            obj = "";
        }
        jSONObject2.put("server_side_params", obj);
        jSONObject2.put("sa_history_info", C20025413Gv.LIZ);
        jSONObject.put("param_json", jSONObject2);
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Pair pair3 = pair;
        Observable.create(new ObservableOnSubscribe() { // from class: X.13Gt
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<JsonObject> it) {
                Map mapMapOf;
                String string;
                List<C890590Ypy> first;
                Intrinsics.checkNotNullParameter(it, "it");
                if (AdSearchPitayaReRankClientAB.LIZIZ().LIZLLL()) {
                    Pair<List<C890590Ypy>, Map<Integer, C890590Ypy>> pair4 = pair3;
                    if (pair4 == null || (first = pair4.getFirst()) == null || (string = Integer.valueOf(first.size()).toString()) == null) {
                        string = "0";
                    }
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("async_ad_cache_count", string));
                } else {
                    mapMapOf = null;
                }
                Lazy lazy = SearchTraceUtils.LIZ;
                SearchTraceUtils.LIZ("start_request", chain.LIZ, "start_request", mapMapOf);
                SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                String strLIZIZ = ((C13FC) this.LIZ.getValue()).LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "sa_ad_rerank";
                }
                SmartClientPackageExtraParam smartClientPackageExtraParam = new SmartClientPackageExtraParam(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null);
                final C13GW<C13H0> c13gw = chain;
                final C13GY<C13GW<C13H0>> c13gy2 = c13gy;
                smartClientManager.runPackageByBusinessName(strLIZIZ, "", smartClientPackageExtraParam, new SmartClientTaskResultCallback() { // from class: X.13Gu
                    @Override // com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback
                    public final void onTaskResult(String str2, int i2, String str3, List<SmartClientPackageBuffer> list3, JSONObject jSONObject5) {
                        JsonObject asJsonObject;
                        String str4 = "request_failed";
                        if (i2 == 0 && !TextUtils.isEmpty(str3)) {
                            JsonObject asJsonObject2 = GsonProtectorUtils.parse(new JsonParser(), str3).getAsJsonObject();
                            if (asJsonObject2 != null && (asJsonObject = asJsonObject2.getAsJsonObject("rst")) != null) {
                                if (asJsonObject.has(PushMessageHelper.ERROR_MESSAGE)) {
                                    Lazy lazy2 = SearchTraceUtils.LIZ;
                                    C13H0 c13h02 = c13gw.LIZ;
                                    if (str3 != null) {
                                        str4 = str3;
                                    }
                                    SearchTraceUtils.LJFF(c13h02, str4);
                                    C13GY<C13GW<C13H0>> c13gy3 = c13gy2;
                                    if (c13gy3 != null) {
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        c13gy3.LIZ(c13gw, new Exception(str3));
                                        return;
                                    }
                                    return;
                                }
                                it.onNext(asJsonObject);
                                return;
                            }
                            return;
                        }
                        Lazy lazy3 = SearchTraceUtils.LIZ;
                        C13H0 c13h03 = c13gw.LIZ;
                        if (str3 != null) {
                            str4 = str3;
                        }
                        SearchTraceUtils.LJFF(c13h03, str4);
                        C13GY<C13GW<C13H0>> c13gy4 = c13gy2;
                        if (c13gy4 == null) {
                            return;
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        c13gy4.LIZ(c13gw, new Exception(str3));
                    }
                });
            }
        }).map(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(chain, (C13GW<C13H0>) 210), 16)).map(new AFunctionS472S0100000_40((PitayaRequestHandler$handle$3) new Function1<JsonArray, List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.rank.impl.search.handler.PitayaRequestHandler$handle$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends Integer> invoke(JsonArray jsonArray) {
                Integer numValueOf2;
                JsonArray jsonArray2 = jsonArray;
                Intrinsics.checkNotNullParameter(jsonArray2, "jsonArray");
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(jsonArray2, 10));
                Iterator<JsonElement> it = jsonArray2.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    if (next.isJsonObject() && next.getAsJsonObject().get("aweme_id") != null) {
                        numValueOf2 = Integer.valueOf(next.getAsJsonObject().get("aweme_id").getAsInt());
                    } else {
                        numValueOf2 = null;
                    }
                    arrayList2.add(numValueOf2);
                }
                return arrayList2;
            }
        }, 16)).map(new AFunctionS472S0100000_40((PitayaRequestHandler$handle$4) new Function1<List<? extends Integer>, Set<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.rank.impl.search.handler.PitayaRequestHandler$handle$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Set<? extends Integer> invoke(List<? extends Integer> list3) {
                List<? extends Integer> it = list3;
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt___CollectionsKt.toSet(it);
            }
        }, 16)).map(new AFunctionS472S0100000_40((Function1) new ALambdaS263S0300000_40(map, (Map<Integer, C890590Ypy>) pair, (Pair<? extends List<C890590Ypy>, ? extends Map<Integer, C890590Ypy>>) chain, (C13GW<C13H0>) 22), 16)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.computation()).doOnError(new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(c13gy, (C13GY<C13GW<C13H0>>) chain, (C13GW<C13H0>) 45), 71)).subscribe(new AConsumerS127S0100000_40((Function1) new Function1<List<? extends C890590Ypy>, Unit>() { // from class: com.ss.android.ugc.aweme.rank.impl.search.handler.PitayaRequestHandler$handle$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.List<? extends X.C890590Ypy> r10) {
                /*
                    r9 = this;
                    java.util.List r10 = (java.util.List) r10
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
                    java.util.List r2 = kotlin.collections.CollectionsKt.filterNotNull(r10)
                    r5 = 0
                    r8 = 1
                    if (r2 == 0) goto Lb1
                    boolean r0 = r2.isEmpty()
                    if (r0 != 0) goto Lb1
                    r0 = 0
                L14:
                    java.lang.String r7 = "duration"
                    if (r0 == 0) goto L51
                    X.13GW<X.13H0> r0 = r2
                    V r4 = r0.LIZ
                    X.13H0 r4 = (X.C13H0) r4
                    boolean r0 = r4.LJIIJJI
                    if (r0 != 0) goto L51
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils.LIZ
                    long r2 = java.lang.System.currentTimeMillis()
                    long r0 = r3
                    long r2 = r2 - r0
                    java.lang.String r0 = java.lang.String.valueOf(r2)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
                    java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
                    java.lang.String r1 = "request_success_no_diff"
                    java.lang.String r0 = "request_no_diff"
                    com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils.LIZ(r1, r4, r0, r2)
                    X.13GY<X.13GW<X.13H0>> r2 = r5
                    if (r2 == 0) goto L4e
                    java.lang.Exception r1 = new java.lang.Exception
                    java.lang.String r0 = "reuqest_no_diff"
                    r1.<init>(r0)
                    X.13GW<X.13H0> r0 = r2
                    r2.LIZ(r0, r1)
                L4e:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L51:
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils.LIZ
                    X.13GW<X.13H0> r0 = r2
                    V r3 = r0.LIZ
                    X.13H0 r3 = (X.C13H0) r3
                    r0 = 3
                    kotlin.Pair[] r4 = new kotlin.Pair[r0]
                    java.lang.String r1 = com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils.LIZIZ(r2)
                    java.lang.String r0 = "return_item_list"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r4[r5] = r0
                    long r5 = java.lang.System.currentTimeMillis()
                    long r0 = r3
                    long r5 = r5 - r0
                    java.lang.String r0 = java.lang.String.valueOf(r5)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
                    r4[r8] = r0
                    X.13GW<X.13H0> r0 = r2
                    V r0 = r0.LIZ
                    X.13H0 r0 = (X.C13H0) r0
                    X.0Ud5 r0 = r0.LJIIIZ
                    if (r0 == 0) goto Laf
                    int r0 = r0.LIZ()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                L8b:
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "operate_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 2
                    r4[r0] = r1
                    java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r4)
                    java.lang.String r0 = "request_success"
                    com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils.LIZ(r0, r3, r0, r1)
                    X.13GW<X.13H0> r1 = r2
                    V r0 = r1.LIZ
                    X.13H0 r0 = (X.C13H0) r0
                    r0.LJI = r2
                    X.13GY<X.13GW<X.13H0>> r0 = r5
                    r1.LIZ(r0)
                    goto L4e
                Laf:
                    r0 = 0
                    goto L8b
                Lb1:
                    r0 = 1
                    goto L14
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.search.handler.PitayaRequestHandler$handle$7.invoke(java.lang.Object):java.lang.Object");
            }
        }, 71));
    }
}
