package com.bytedance.ies.argus.strategy.provider.client;

import X.AbstractC1522550pcA;
import X.C1525030pgA;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;

/* loaded from: classes26.dex */
public final class FallbackWebMainFrameInterceptStrategyProvider extends AbstractC1522550pcA {

    public interface INetworkApi {
        @GET
        @Streaming
        Call<TypedInput> get(@Url String str, @HeaderList List<Header> list, @ExtraInfo Object obj);
    }

    @Override // X.AbstractC1522550pcA
    public final ArgusStrategyProviderType LIZIZ() {
        return ArgusStrategyProviderType.FallbackWebMainFrameIntercept;
    }

    public static C1525030pgA LIZJ(SsResponse ssResponse, InputStream inputStream) {
        String strRelease;
        String string;
        Charset charset;
        List<Header> listHeaders = ssResponse.headers();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (listHeaders != null) {
            for (Header header : listHeaders) {
                if (!linkedHashMap.containsKey(header.getName())) {
                    String name = header.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.name");
                    String value = header.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "it.value");
                    linkedHashMap.put(name, value);
                } else {
                    String name2 = header.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) linkedHashMap.get(header.getName()));
                    sb.append(", ");
                    sb.append(header.getValue());
                    linkedHashMap.put(name2, StringBuilderCache.release(sb));
                }
            }
        }
        String str = (String) linkedHashMap.get("Content-Type");
        if (str == null && (str = (String) linkedHashMap.get("content-type")) == null) {
            str = "text/html; charset=UTF-8";
        }
        MediaType mediaType = MediaType.parse(str);
        if (mediaType == null) {
            strRelease = "text/html";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(mediaType.type());
            sb2.append('/');
            sb2.append(mediaType.subtype());
            strRelease = StringBuilderCache.release(sb2);
        }
        if (mediaType == null || (charset = mediaType.charset()) == null || (string = charset.toString()) == null) {
            string = "utf-8";
        }
        int status = ssResponse.raw().getStatus();
        String reason = ssResponse.raw().getReason();
        if (reason.length() == 0) {
            reason = "OK";
        }
        return new C1525030pgA(strRelease, string, status, reason, linkedHashMap, inputStream);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f5, code lost:
    
        if (r22.LIZJ() == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015b A[LOOP:0: B:55:0x0155->B:57:0x015b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x028c  */
    @Override // X.AbstractC1522550pcA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1524080ped r32, X.C1523700pe1 r33, com.bytedance.ies.argus.bean.AspectContext<? extends com.bytedance.ies.argus.api.params.BaseAspectParams<?>, ? extends X.AbstractC1523690pe0>.a r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.argus.strategy.provider.client.FallbackWebMainFrameInterceptStrategyProvider.LIZ(X.0ped, X.0pe1, com.bytedance.ies.argus.bean.AspectContext$a):void");
    }
}
