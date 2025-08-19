package com.ss.android.ugc.aweme.tools.mvtemplate.net;

import android.text.TextUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public final class AfrIntercept implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strValueOf2 = String.valueOf(Math.abs(Random.Default.nextInt()));
        if (httpUrl != null) {
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
            builderNewBuilder.addQueryParameter("app_key", "6dda9061e59c11eca4dcfa163ec184c6");
            builderNewBuilder.addQueryParameter("timestamp", strValueOf);
            builderNewBuilder.addQueryParameter("nonce", strValueOf2);
            String[] strArr = {strValueOf2, strValueOf, "6dda907de59c11eca4dcfa163ec184c6"};
            Arrays.sort(strArr);
            String strJoin = TextUtils.join("", strArr);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(strJoin.getBytes("UTF-8"), 0, strJoin.length());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            builderNewBuilder.addQueryParameter("sign", sb.toString());
            String string = builderNewBuilder.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request.Builder builderNewBuilder2 = request.newBuilder();
            builderNewBuilder2.url(string);
            request = builderNewBuilder2.build();
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
