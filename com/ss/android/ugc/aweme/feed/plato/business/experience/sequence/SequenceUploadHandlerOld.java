package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence;

import X.C02FP;
import X.C03SA;
import X.C1292410jcy;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SequenceUploadHandlerOld implements InterfaceC1291470jbS {
    public static final SequenceUploadHandlerOld LIZ = new SequenceUploadHandlerOld();
    public static final Map<String, Integer> LIZIZ = new ConcurrentHashMap();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        int iIntValue;
        String strLIZJ;
        String str;
        ByteArrayOutputStream byteArrayOutputStream;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!Cbof.LJI) {
            return;
        }
        String strLIZ = request.LIZIZ.LJFF.LIZ();
        List<C03SA> list = (List) ((Map) SingleFeatureUploadConfig.LIZIZ.getValue()).get(strLIZ);
        if (list == null || list.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Integer num = (Integer) concurrentHashMap.get(strLIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        concurrentHashMap.put(strLIZ, Integer.valueOf(iIntValue + 1));
        for (C03SA c03sa : list) {
            LIZ.getClass();
            if (c03sa.LIZLLL().length != 0 && c03sa.LIZIZ().length != 0) {
                SingleFeatureCenter singleFeatureCenter = SingleFeatureCenter.LIZ;
                JSONObject jSONObjectLIZJ = SingleFeatureCenter.LIZJ(ArraysKt___ArraysKt.toSet(c03sa.LIZIZ()), new C02FP((Integer) ((ConcurrentHashMap) LIZIZ).get(strLIZ)));
                if (jSONObjectLIZJ != null && jSONObjectLIZJ.length() > 0) {
                    String str2 = request.LIZLLL.LIZ;
                    if (Intrinsics.areEqual(str2, "GET")) {
                        request.LIZIZ.LJI.LIZLLL(c03sa.LIZLLL()[0], LJIIJ(ArraysKt___ArraysKt.toList(c03sa.LIZLLL()).subList(1, c03sa.LIZLLL().length), request.LIZIZ.LJI.LIZJ(c03sa.LIZLLL()[0]), jSONObjectLIZJ, c03sa.LJFF(), c03sa.LIZ()).toString());
                    } else if (Intrinsics.areEqual(str2, "POST")) {
                        C1292410jcy c1292410jcy = request.LIZLLL;
                        String str3 = c1292410jcy.LIZ;
                        TypedOutput typedOutputLIZ = c1292410jcy.LIZ();
                        if (typedOutputLIZ == null || (strLIZJ = typedOutputLIZ.mimeType()) == null) {
                            strLIZJ = c03sa.LIZJ();
                        }
                        MediaType mediaType = MediaType.parse(strLIZJ);
                        List list2 = ArraysKt___ArraysKt.toList(c03sa.LIZLLL());
                        TypedOutput typedOutputLIZ2 = request.LIZLLL.LIZ();
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.seq.seq2", "botstr", "java/io/IOException", ProfileManager.VERSION);
                        }
                        if (typedOutputLIZ2 != null) {
                            typedOutputLIZ2.writeTo(byteArrayOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            str = new String(byteArray, UTF_8);
                        } else {
                            str = "";
                        }
                        c1292410jcy.LIZIZ(Utils.convert(RequestBody.create(mediaType, LJIIJ(list2, str, jSONObjectLIZJ, c03sa.LJFF(), c03sa.LIZ()).toString())), str3);
                    }
                }
            }
        }
    }

    public static Object LJIIJ(List list, String str, JSONObject jSONObject, String str2, Map map) throws JSONException {
        boolean z;
        if (list.isEmpty()) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                JSONObject jSONObject2 = (JSONObject) GifImageSpanUtilsKt.tryCatch(new ALambdaS102S1000000_1(str, 9), AFLambdaS353S0000000_1.get$arr$(280));
                if (jSONObject2 != null && jSONObject2.length() > 0) {
                    SingleFeatureUploadHandlerKt.putAll(jSONObject2, jSONObject);
                    return jSONObject2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                sb.append(jSONObject);
                return StringBuilderCache.release(sb);
            }
            return jSONObject;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            JSONObject jSONObject3 = new JSONObject();
            for (String str3 : CollectionsKt___CollectionsKt.reversed(list)) {
                jSONObject3 = new JSONObject();
                jSONObject3.put(str3, jSONObject);
                jSONObject = jSONObject3;
            }
            if (Intrinsics.areEqual(map.get(list.get(0)), "string")) {
                return jSONObject3.toString();
            }
            return jSONObject3;
        }
        JSONObject jSONObject4 = (JSONObject) GifImageSpanUtilsKt.tryCatch(new ALambdaS102S1000000_1(str, 10), AFLambdaS353S0000000_1.get$arr$(280));
        String str4 = (String) list.get(0);
        if (jSONObject4 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(str2);
            sb2.append(str4);
            sb2.append('=');
            sb2.append(LJIIJ(list.subList(1, list.size()), "", jSONObject, str2, map));
            return StringBuilderCache.release(sb2);
        }
        jSONObject4.put(str4, LJIIJ(list.subList(1, list.size()), jSONObject4.optString(str4), jSONObject, str2, map));
        if (Intrinsics.areEqual(map.get(str4), "string")) {
            return jSONObject4.toString();
        }
        return jSONObject4;
    }
}
