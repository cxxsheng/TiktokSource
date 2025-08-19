package com.bytedance.android.shopping.yata.ability;

import X.C357790Dte;
import X.C357980Dtx;
import X.C358010Du0;
import X.C358020Du1;
import X.C358040Du3;
import X.InterfaceC356540Drd;
import X.InterfaceC363160E5n;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.yata.common.biz.ability.YataHeader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class YataNetworkAbility implements InterfaceC363160E5n {
    public final String LIZ;
    public final InterfaceC356540Drd LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;

    public static List LIZLLL(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YataHeader yataHeader = (YataHeader) it.next();
            arrayList.add(new Header(yataHeader.getName(), yataHeader.getValue()));
        }
        return arrayList;
    }

    public static Map LIZJ(SsResponse ssResponse) {
        Object obj;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        Map mapEmptyMap;
        try {
            C358040Du3 c358040Du3LIZ = C357980Dtx.LIZ(Long.valueOf(System.currentTimeMillis()), ECHybridGsonUtilKt.toJSONString(ssResponse.raw().getExtraInfo()));
            if (c358040Du3LIZ == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            } else {
                C358020Du1 c358020Du1 = c358040Du3LIZ.LIZIZ;
                C358010Du0 c358010Du0 = c358040Du3LIZ.LIZJ;
                Pair[] pairArr = new Pair[14];
                pairArr[0] = TuplesKt.to("net_pre_request_timing_start", c358020Du1.LJI);
                pairArr[1] = TuplesKt.to("net_pre_request_timing_end", c358020Du1.LIZ);
                Long l = c358020Du1.LIZ;
                long jLongValue8 = 0;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l2 = c358020Du1.LJI;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                pairArr[2] = TuplesKt.to("net_pre_request_duration", Long.valueOf(jLongValue - jLongValue2));
                pairArr[3] = TuplesKt.to("net_create_stream_timing_start", c358020Du1.LIZIZ);
                pairArr[4] = TuplesKt.to("net_create_stream_timing_end", c358020Du1.LIZJ);
                Long l3 = c358020Du1.LIZJ;
                if (l3 != null) {
                    jLongValue3 = l3.longValue();
                } else {
                    jLongValue3 = 0;
                }
                Long l4 = c358020Du1.LIZIZ;
                if (l4 != null) {
                    jLongValue4 = l4.longValue();
                } else {
                    jLongValue4 = 0;
                }
                pairArr[5] = TuplesKt.to("net_create_stream_timing_duration", Long.valueOf(jLongValue3 - jLongValue4));
                pairArr[6] = TuplesKt.to("net_request_response_timing_start", c358020Du1.LIZLLL);
                pairArr[7] = TuplesKt.to("net_request_response_timing_end", c358020Du1.LJ);
                Long l5 = c358020Du1.LJ;
                if (l5 != null) {
                    jLongValue5 = l5.longValue();
                } else {
                    jLongValue5 = 0;
                }
                Long l6 = c358020Du1.LIZLLL;
                if (l6 != null) {
                    jLongValue6 = l6.longValue();
                } else {
                    jLongValue6 = 0;
                }
                pairArr[8] = TuplesKt.to("net_request_response_timing_duration", Long.valueOf(jLongValue5 - jLongValue6));
                pairArr[9] = TuplesKt.to("net_after_request_timing_start", c358020Du1.LJFF);
                pairArr[10] = TuplesKt.to("net_after_request_timing_end", c358020Du1.LJII);
                Long l7 = c358020Du1.LJII;
                if (l7 != null) {
                    jLongValue7 = l7.longValue();
                } else {
                    jLongValue7 = 0;
                }
                Long l8 = c358020Du1.LJFF;
                if (l8 != null) {
                    jLongValue8 = l8.longValue();
                }
                pairArr[11] = TuplesKt.to("net_after_request_timing_duration", Long.valueOf(jLongValue7 - jLongValue8));
                pairArr[12] = TuplesKt.to("net_received_bytes", c358010Du0.LIZLLL);
                pairArr[13] = TuplesKt.to("net_sent_bytes", c358010Du0.LJ);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("received_bytes", c358010Du0.LIZLLL);
                jSONObject.put("sent_bytes", c358010Du0.LJ);
                jSONObject.put("socket_reused", c358010Du0.LJFF);
                jSONObject.put("net_thread_priority", c358010Du0.LJII);
                jSONObject.put("priority_level", c358010Du0.LJIIIZ);
                jSONObject.put("app_level_request_start", c358020Du1.LJIIIIZZ);
                jSONObject.put("before_all_interceptors", c358020Du1.LJIIIZ);
                mapMutableMapOf.put("net_info", jSONObject);
                mapEmptyMap = mapMutableMapOf;
            }
            Result.m1866constructorimpl(mapEmptyMap);
            obj = mapEmptyMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.y.abi.yat", "gnet1moi", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        Map map = (Map) obj2;
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public /* synthetic */ YataNetworkAbility(String str, boolean z, int i) {
        this(str, (InterfaceC356540Drd) null, (i & 4) != 0 ? false : z);
    }

    public YataNetworkAbility(String host, InterfaceC356540Drd interfaceC356540Drd, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = interfaceC356540Drd;
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1037));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC363160E5n
    public final C357790Dte LIZ(String url, List headers, Map map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        IYataNetworkAbilityApi iYataNetworkAbilityApi = (IYataNetworkAbilityApi) this.LIZLLL.getValue();
        List listLIZLLL = LIZLLL(headers);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        SsResponse<String> ssResponseExecute = iYataNetworkAbilityApi.get(url, listLIZLLL, map, UserPublishActiveness.INVALID_VALUE).execute();
        List<Header> listHeaders = ssResponseExecute.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10));
        for (Header header : listHeaders) {
            String name = header.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String value = header.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            arrayList.add(new YataHeader(name, value));
        }
        Intrinsics.checkNotNull(ssResponseExecute);
        Map mapLIZJ = LIZJ(ssResponseExecute);
        Intrinsics.checkNotNullExpressionValue(ssResponseExecute.raw().getUrl(), "getUrl(...)");
        int status = ssResponseExecute.raw().getStatus();
        String strBody = ssResponseExecute.body();
        Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
        C357790Dte c357790Dte = new C357790Dte(status, arrayList, strBody, mapLIZJ);
        InterfaceC356540Drd interfaceC356540Drd = this.LIZIZ;
        if (interfaceC356540Drd != null) {
            interfaceC356540Drd.LIZ(ssResponseExecute, url);
        }
        return c357790Dte;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [com.bytedance.android.shopping.yata.ability.IYataNetworkAbilityApi] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.bytedance.retrofit2.mime.TypedByteArray] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.bytedance.retrofit2.mime.TypedOutput] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.bytedance.retrofit2.mime.TypedByteArray] */
    @Override // X.InterfaceC363160E5n
    public final C357790Dte LIZIZ(String url, String contentType, List headers, Map map) {
        RequestBody requestBodyCreate;
        SsResponse<String> ssResponseExecute;
        Object objCreateFailure;
        String str;
        ?? formUrlEncodedTypedOutput;
        Object objCreateFailure2;
        String str2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(headers, "headers");
        boolean z = true;
        if (this.LIZJ) {
            if (map != null && !map.isEmpty()) {
                z = false;
            }
            if (z) {
                byte[] bytes = "".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                formUrlEncodedTypedOutput = new TypedByteArray("application/x-www-form-urlencoded; charset=utf-8", bytes, new String[0]);
            } else if (Intrinsics.areEqual(contentType, "json")) {
                String json = GsonUtil.toJson(map);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                byte[] bytes2 = json.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                formUrlEncodedTypedOutput = new TypedByteArray("application/json; charset=UTF-8", bytes2, new String[0]);
            } else {
                formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
                for (Map.Entry entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if ((value instanceof String) && (str2 = (String) value) != null) {
                        formUrlEncodedTypedOutput.addField((String) entry.getKey(), str2);
                    } else {
                        try {
                            formUrlEncodedTypedOutput.addField((String) entry.getKey(), String.valueOf(entry.getValue()));
                            objCreateFailure2 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.y.abi.yat", "bupobotyp1bytou", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Result.m1865boximpl(objCreateFailure2);
                    }
                }
            }
            ssResponseExecute = ((IYataNetworkAbilityApi) this.LIZLLL.getValue()).postTypedByteOutput(url, LIZLLL(headers), formUrlEncodedTypedOutput, UserPublishActiveness.INVALID_VALUE).execute();
        } else {
            if (map != null && !map.isEmpty()) {
                if (Intrinsics.areEqual(contentType, "json")) {
                    requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), GsonUtil.toJson(map));
                    Intrinsics.checkNotNull(requestBodyCreate);
                } else {
                    FormBody.Builder builder = new FormBody.Builder();
                    for (Map.Entry entry2 : map.entrySet()) {
                        Object value2 = entry2.getValue();
                        if ((value2 instanceof String) && (str = (String) value2) != null) {
                            builder.add((String) entry2.getKey(), str);
                        } else {
                            try {
                                builder.add((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                                objCreateFailure = builder;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.sh.y.abi.yat", "bupobo", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1865boximpl(objCreateFailure);
                        }
                    }
                    requestBodyCreate = builder.build();
                    Intrinsics.checkNotNull(requestBodyCreate);
                }
            } else {
                requestBodyCreate = RequestBody.create(MediaType.parse("application/x-www-form-urlencoded; charset=utf-8"), "");
                Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
            }
            ssResponseExecute = ((IYataNetworkAbilityApi) this.LIZLLL.getValue()).post(url, LIZLLL(headers), requestBodyCreate, UserPublishActiveness.INVALID_VALUE).execute();
        }
        List<Header> listHeaders = ssResponseExecute.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10));
        for (Header header : listHeaders) {
            String name = header.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String value3 = header.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            arrayList.add(new YataHeader(name, value3));
        }
        Intrinsics.checkNotNull(ssResponseExecute);
        Map mapLIZJ = LIZJ(ssResponseExecute);
        Intrinsics.checkNotNullExpressionValue(ssResponseExecute.raw().getUrl(), "getUrl(...)");
        int status = ssResponseExecute.raw().getStatus();
        String strBody = ssResponseExecute.body();
        Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
        C357790Dte c357790Dte = new C357790Dte(status, arrayList, strBody, mapLIZJ);
        InterfaceC356540Drd interfaceC356540Drd = this.LIZIZ;
        if (interfaceC356540Drd != null) {
            interfaceC356540Drd.LIZ(ssResponseExecute, url);
        }
        return c357790Dte;
    }
}
