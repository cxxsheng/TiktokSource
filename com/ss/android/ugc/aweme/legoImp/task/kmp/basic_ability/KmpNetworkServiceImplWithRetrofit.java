package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import X.AbstractC395670FWo;
import X.C0GH9;
import X.C1GFP;
import X.C2321721Fnb;
import X.C2321751Fne;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.kmp.network.IKmpNetworkService;
import com.bytedance.kmp.network.Protocol;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.http.RequestContext;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes47.dex */
public final class KmpNetworkServiceImplWithRetrofit implements IKmpNetworkService {
    public static volatile KmpNetworkServiceImplWithRetrofit LIZJ;
    public final KmpNetworkService LIZ = (KmpNetworkService) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://www.douyin.com/").build().create(KmpNetworkService.class);
    public final Map<C2321721Fnb, Call<TypedInput>> LIZIZ = Collections.synchronizedMap(new LinkedHashMap());

    public static KmpNetworkServiceImplWithRetrofit LJJLIIJ() {
        if (LIZJ == null) {
            synchronized (KmpNetworkServiceImplWithRetrofit.class) {
                if (LIZJ == null) {
                    LIZJ = new KmpNetworkServiceImplWithRetrofit();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.kmp.network.IKmpNetworkService
    public final void LJJJJJL(C2321721Fnb request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Call<TypedInput> call = this.LIZIZ.get(request);
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bytedance.kmp.network.IKmpNetworkService
    public final C2321751Fne LJIILLIIL(C2321721Fnb c2321721Fnb) {
        TypedOutput typedOutput;
        RequestContext requestContext = new RequestContext();
        requestContext.force_handle_response = true;
        C0GH9 c0gh9 = c2321721Fnb.LJ;
        requestContext.timeout_connect = c0gh9.LIZLLL;
        requestContext.timeout_read = c0gh9.LJ;
        requestContext.timeout_write = c0gh9.LJFF;
        requestContext.bypassCookie = false;
        requestContext.followRedirectInternal = c0gh9.LJIIIZ;
        requestContext.protect_timeout = c0gh9.LIZJ;
        requestContext.socket_connect_timeout = c0gh9.LJI;
        requestContext.socket_read_timeout = c0gh9.LJII;
        requestContext.socket_write_timeout = c0gh9.LJIIIIZZ;
        if (StringsKt__StringsJVMKt.equals(c2321721Fnb.LIZIZ, FetchV3Method.METHOD_GET, true)) {
            return LJJLIL(this.LIZ.get(c2321721Fnb.LIZ, MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), c2321721Fnb.LIZJ, c2321721Fnb.LJ.LIZIZ, requestContext), c2321721Fnb);
        }
        if (StringsKt__StringsJVMKt.equals(c2321721Fnb.LIZIZ, "post", true)) {
            final AbstractC395670FWo abstractC395670FWo = c2321721Fnb.LIZLLL;
            if (abstractC395670FWo != null) {
                typedOutput = new TypedOutput() { // from class: X.1Fnt
                    @Override // com.bytedance.retrofit2.mime.TypedOutput
                    public final String fileName() {
                        return "";
                    }

                    @Override // com.bytedance.retrofit2.mime.TypedOutput
                    public final String md5Stub() {
                        return "";
                    }

                    @Override // com.bytedance.retrofit2.mime.TypedOutput
                    public final long length() {
                        return abstractC395670FWo.LIZ();
                    }

                    @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
                    public final String mimeType() {
                        String strLIZIZ = abstractC395670FWo.LIZIZ();
                        if (strLIZIZ == null) {
                            return "";
                        }
                        return strLIZIZ;
                    }

                    @Override // com.bytedance.retrofit2.mime.TypedOutput
                    public final void writeTo(OutputStream outputStream) {
                        BufferedSink bufferedSinkBuffer;
                        Sink sink;
                        if (outputStream != null && (sink = Okio.sink(outputStream)) != null) {
                            bufferedSinkBuffer = Okio.buffer(sink);
                        } else {
                            bufferedSinkBuffer = null;
                        }
                        abstractC395670FWo.LIZJ(bufferedSinkBuffer);
                        if (bufferedSinkBuffer != null) {
                            bufferedSinkBuffer.flush();
                        }
                    }
                };
            } else {
                typedOutput = null;
            }
            return LJJLIL(this.LIZ.post(c2321721Fnb.LIZ, MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), c2321721Fnb.LIZJ, typedOutput, c2321721Fnb.LJ.LIZIZ, requestContext), c2321721Fnb);
        }
        return LJJLIL(this.LIZ.get(c2321721Fnb.LIZ, MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), c2321721Fnb.LIZJ, c2321721Fnb.LJ.LIZIZ, requestContext), c2321721Fnb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2321751Fne LJJLIL(Call<TypedInput> call, C2321721Fnb c2321721Fnb) {
        C2321751Fne c2321751Fne;
        Map<C2321721Fnb, Call<TypedInput>> requestCallMap = this.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(requestCallMap, "requestCallMap");
        requestCallMap.put(c2321721Fnb, call);
        try {
            final SsResponse<TypedInput> ssResponseExecute = call.execute();
            Protocol protocol = Protocol.HTTP_1_1;
            int iCode = ssResponseExecute.code();
            List<Header> listHeaders = ssResponseExecute.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10));
            for (Header header : listHeaders) {
                com.bytedance.kmp.network.Header header2 = new com.bytedance.kmp.network.Header();
                String value = header.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                header2.LIZIZ = value;
                String name = header.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                header2.LIZ = name;
                arrayList.add(header2);
            }
            c2321751Fne = new C2321751Fne(c2321721Fnb, protocol, "", iCode, arrayList, new C1GFP() { // from class: X.1Fnp
                @Override // X.C1GFP
                public final BufferedSource LIZ() {
                    InputStream inputStreamIn;
                    Source source;
                    TypedInput typedInputBody = ssResponseExecute.body();
                    if (typedInputBody != null && (inputStreamIn = typedInputBody.in()) != null && (source = Okio.source(inputStreamIn)) != null) {
                        return Okio.buffer(source);
                    }
                    return null;
                }

                @Override // X.C1GFP
                public final long LIZIZ() {
                    TypedInput typedInputBody = ssResponseExecute.body();
                    if (typedInputBody != null) {
                        return typedInputBody.length();
                    }
                    return -1L;
                }
            }, null, null);
        } finally {
            try {
                return c2321751Fne;
            } finally {
            }
        }
        return c2321751Fne;
    }
}
