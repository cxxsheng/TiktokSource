package com.ss.android.ugc.aweme.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.search.op.standard.SearchVideoListRequest;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes20.dex */
public interface RVSearchOpenApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/openapi/aweme/v1/search/item/")
    ListenableFuture<SearchAwemeFeedList> getSearchVideoListFuture(@HeaderMap Map<String, String> map, @Query("search_scene") String str, @Query("cursor") int i, @Query("count") int i2, @Query("keyword") String str2);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<RVSearchOpenApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(440));

        public static Map LIZ() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = "".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String str = String.format("auth-v1/%s/%d/%d", Arrays.copyOf(new Object[]{"3823a37e75fa8e688a5832ea84979403", Long.valueOf(System.currentTimeMillis() / 1000), 1800}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            byte[] bytes2 = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, LIZJ(LIZJ("2b5b7f49825b447044a621352f5918dc", bytes2), bytes)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            linkedHashMap.put("Agw-Auth", str2);
            return linkedHashMap;
        }

        @JvmStatic
        public static SearchAwemeFeedList LIZIZ(SearchVideoListRequest searchRequest) {
            Intrinsics.checkNotNullParameter(searchRequest, "searchRequest");
            try {
                Map<String, String> mapLIZ = LIZ();
                RVSearchOpenApi value = LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
                int iIntValue = ((Number) searchRequest.LIZLLL.getValue(searchRequest, SearchVideoListRequest.LJIJ[0])).intValue();
                int iLJ = searchRequest.LJ();
                String strLJI = searchRequest.LJI();
                if (strLJI == null) {
                    strLJI = "";
                }
                return value.getSearchVideoListFuture(mapLIZ, "openapi", iIntValue, iLJ, strLJI).get();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.n.rvs", "seavili", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }

        public static String LIZJ(String str, byte[] bArr) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
            Mac mac = Mac.getInstance("HmacSHA256");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
            byte[] bArrDoFinal = mac.doFinal(bArr);
            byte[] bArr2 = new byte[bArrDoFinal.length * 2];
            int length = bArrDoFinal.length;
            for (int i = 0; i < length; i++) {
                String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDoFinal[i])}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                byte[] bytes2 = str2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                int i2 = i * 2;
                bArr2[i2] = bytes2[0];
                bArr2[i2 + 1] = bytes2[1];
            }
            return new String(bArr2, Charsets.UTF_8);
        }
    }
}
