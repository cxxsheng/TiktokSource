package com.ss.android.ugc.aweme.localize.service.storage.read.query;

import X.C377280Ejz;
import X.C377380Ek9;
import X.C377860Ekv;
import X.C378090ElI;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.model.LocalizeColumns;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.read.query.NetDataQueryTask$getRowsFromNetExt$2", f = "NetDataQueryTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NetDataQueryTask$getRowsFromNetExt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C378090ElI<C377380Ek9<Object>>>, Object> {
    public final /* synthetic */ C377280Ejz<Object> $condition;
    public final /* synthetic */ C377860Ekv $readParam;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetDataQueryTask$getRowsFromNetExt$2(C377280Ejz<Object> c377280Ejz, C377860Ekv c377860Ekv, Continuation<? super NetDataQueryTask$getRowsFromNetExt$2> continuation) {
        super(2, continuation);
        this.$condition = c377280Ejz;
        this.$readParam = c377860Ekv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetDataQueryTask$getRowsFromNetExt$2(this.$condition, this.$readParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C378090ElI<C377380Ek9<Object>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.0Ejx] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object c378090ElI;
        String message;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C377280Ejz<Object> c377280Ejz = this.$condition;
            try {
                objCreateFailure = new Object(c377280Ejz) { // from class: X.0Ejx
                    public final C377280Ejz<?> LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c377280Ejz, "queryParam");
                        this.LIZ = c377280Ejz;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:74:0x0210 A[EDGE_INSN: B:74:0x0210->B:112:0x0212 BREAK  A[LOOP:2: B:33:0x010f->B:85:0x0245], PHI: r11
                      0x0210: PHI (r11v10 boolean) = (r11v6 boolean), (r11v7 boolean) binds: [B:59:0x01d3, B:72:0x020c] A[DONT_GENERATE, DONT_INLINE]] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C378090ElI LIZ(X.C377860Ekv r14, java.util.List r15) {
                        /*
                            Method dump skipped, instructions count: 693
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C377260Ejx.LIZ(X.0Ekv, java.util.List):X.0ElI");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final C377270Ejy LIZIZ(String str, boolean z, List tables, List list) {
                        String str2;
                        int asInt;
                        String asString;
                        Class<? extends InterfaceC377530EkO> cls;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (z) {
                            linkedHashMap.put("sec_uids", list);
                        } else {
                            linkedHashMap.put("ids", list);
                        }
                        linkedHashMap.put("table_names", tables);
                        linkedHashMap.put("need_mem_data", Boolean.valueOf(this.LIZ.LIZLLL));
                        List<C377300Ek1> list2 = this.LIZ.LJI;
                        if (!list2.isEmpty()) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            for (C377300Ek1 c377300Ek1 : list2) {
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("row_id", c377300Ek1.LIZ);
                                jsonObject.addProperty("db_scene", c377300Ek1.LIZJ);
                                Iterator<T> it = c377300Ek1.LIZIZ.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    JsonObject jsonObject2 = (JsonObject) entry.getValue();
                                    for (String str3 : (List) LocalizeColumns.LIZ.getValue()) {
                                        if (jsonObject2.has(str3)) {
                                            jsonObject2.remove(str3);
                                        }
                                    }
                                    jsonObject.add((String) entry.getKey(), (JsonElement) entry.getValue());
                                }
                                arrayList.add(jsonObject);
                            }
                            linkedHashMap.put("reported_row_datas", arrayList);
                        }
                        LocalizeNetRepo localizeNetRepo = LocalizeNetRepo.LIZ;
                        Map<String, Object> extraQueryParam = this.LIZ.LJII;
                        Intrinsics.checkNotNullParameter(tables, "tables");
                        Intrinsics.checkNotNullParameter(extraQueryParam, "extraQueryParam");
                        C377200Ejr c377200Ejr = new C377200Ejr();
                        c377200Ejr.LIZJ(tables, LocalizeNetRequestType.Get);
                        Iterator<T> it2 = extraQueryParam.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            c377200Ejr.LIZ(entry2.getValue(), (String) entry2.getKey());
                        }
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(c377200Ejr.LIZLLL());
                        mutableMap.putAll(linkedHashMap);
                        C377310Ek2 c377310Ek2LJFF = OutAbilityKt.LIZ().LJFF(mutableMap);
                        if (c377310Ek2LJFF.LIZIZ == null) {
                            String str4 = (String) c377310Ek2LJFF.LIZ;
                            if (str4 == null) {
                                str2 = "";
                            } else {
                                str2 = str4;
                            }
                            C377140Ejl c377140Ejl = (C377140Ejl) C377160Ejn.LIZ(str2, C377140Ejl.class);
                            c377140Ejl.checkError();
                            if (str4 == null) {
                                str4 = "";
                            }
                            C377240Ejv c377240Ejv = new C377240Ejv(c377140Ejl, (JsonObject) C377160Ejn.LIZ(str4, JsonObject.class));
                            C377100Ejh.LIZ(c377240Ejv.LIZ, new C377080Ejf(FetchV3Method.METHOD_GET, str));
                            JsonObject jsonObject3 = c377240Ejv.LIZIZ;
                            Class<?> cls2 = this.LIZ.LJFF;
                            ArrayList arrayList2 = new ArrayList();
                            if (cls2 != null) {
                                C377280Ejz<?> c377280Ejz2 = this.LIZ;
                                if ((c377280Ejz2.LIZLLL || c377280Ejz2.LJ) && jsonObject3.has("mem_data_list")) {
                                    JsonElement jsonElement = jsonObject3.get("mem_data_list");
                                    if (jsonElement.isJsonArray()) {
                                        JsonArray asJsonArray = jsonElement.getAsJsonArray();
                                        Intrinsics.checkNotNull(asJsonArray);
                                        Iterator<JsonElement> it3 = asJsonArray.iterator();
                                        while (it3.hasNext()) {
                                            JsonElement next = it3.next();
                                            Intrinsics.checkNotNull(next);
                                            Object objLIZ = C377160Ejn.LIZ(C377160Ejn.LIZIZ(next), cls2);
                                            if (objLIZ != null) {
                                                arrayList2.add(objLIZ);
                                            }
                                        }
                                    }
                                }
                            }
                            if (!jsonObject3.has("row_data_list")) {
                                return new C377270Ejy(MapsKt__MapsKt.emptyMap(), arrayList2);
                            }
                            JsonElement jsonElement2 = jsonObject3.get("row_data_list");
                            if (jsonElement2 != null && jsonElement2.isJsonArray()) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                JsonArray asJsonArray2 = jsonElement2.getAsJsonArray();
                                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                                Iterator<JsonElement> it4 = asJsonArray2.iterator();
                                while (it4.hasNext()) {
                                    JsonObject asJsonObject = it4.next().getAsJsonObject();
                                    Iterator it5 = tables.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            String key = (String) it5.next();
                                            Intrinsics.checkNotNull(asJsonObject);
                                            Intrinsics.checkNotNullParameter(asJsonObject, "<this>");
                                            Intrinsics.checkNotNullParameter(key, "key");
                                            if (asJsonObject.has(key)) {
                                                JsonElement jsonElement3 = asJsonObject.get(key);
                                                if (jsonElement3.isJsonObject()) {
                                                    try {
                                                        JsonObject asJsonObject2 = jsonElement3.getAsJsonObject();
                                                        if (asJsonObject2 != null) {
                                                            Object c377290Ek0 = linkedHashMap2.get(key);
                                                            if (c377290Ek0 == null) {
                                                                c377290Ek0 = new C377290Ek0(null);
                                                                linkedHashMap2.put(key, c377290Ek0);
                                                            }
                                                            C377290Ek0 c377290Ek02 = (C377290Ek0) c377290Ek0;
                                                            JsonElement jsonElement4 = asJsonObject.get("op_type");
                                                            if (jsonElement4 != null) {
                                                                asInt = jsonElement4.getAsInt();
                                                            } else {
                                                                asInt = 0;
                                                            }
                                                            JsonElement jsonElement5 = asJsonObject.get("row_id");
                                                            if (jsonElement5 == null || (asString = jsonElement5.getAsString()) == null) {
                                                                asString = "";
                                                            }
                                                            if (asInt != 1) {
                                                                if (asInt == 2) {
                                                                    c377290Ek02.LIZ.add(asString);
                                                                }
                                                            } else {
                                                                C376760Ej9 c376760Ej9LJ = TableConfigHelper.LJ(key);
                                                                if (c376760Ej9LJ != null && (cls = c376760Ej9LJ.LIZIZ) != null) {
                                                                    c377290Ek02.LIZIZ.add(C377160Ejn.LIZ(C377160Ejn.LIZIZ(asJsonObject2), cls));
                                                                } else {
                                                                    c377290Ek02.LIZJ.add(asJsonObject2);
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.com.ut.LocalizeJsonUtilsKt", "getObjectPropertySafely", "java/lang/Throwable", ProfileManager.VERSION);
                                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                                return new C377270Ejy(linkedHashMap2, arrayList2);
                            }
                            return new C377270Ejy(MapsKt__MapsKt.emptyMap(), arrayList2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("http failed, ");
                        sb.append(c377310Ek2LJFF.LIZIZ);
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                }.LIZ(this.$readParam, c377280Ejz.LIZ).LIZJ(AFLambdaS360S0000000_8.get$arr$(259));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.se.sto1.rea4.que1.NetDataQueryTask$getRowsFromNetExt$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                c378090ElI = null;
            } else {
                c378090ElI = objCreateFailure;
            }
            if (c378090ElI == null) {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) {
                    message = "error";
                }
                c378090ElI = new C378090ElI(null, new LocalizeException(message, -1));
            }
            return c378090ElI;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
