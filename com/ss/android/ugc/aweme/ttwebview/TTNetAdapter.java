package com.ss.android.ugc.aweme.ttwebview;

import X.C19837912co;
import X.C19838112cq;
import X.InterfaceC19838212cr;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HTTP;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Method;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.ttwebview.TTNetAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;

/* loaded from: classes35.dex */
public final class TTNetAdapter implements InterfaceC19838212cr {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(766));

    public interface TTNetAdapterApi {
        @GET
        Call<TypedInput> doGet(@Url String str, @AddCommonParam boolean z, @QueryMap(encode = true) Map<String, String> map, @ExtraInfo Object obj, @HeaderList List<Header> list);

        @HTTP(method = "{CUSTOM}")
        Call<TypedInput> send(@Method("CUSTOM") String str, @Url String str2, @AddCommonParam boolean z, @QueryMap(encode = true) Map<String, String> map, @ExtraInfo Object obj, @Body TypedOutput typedOutput, @HeaderList List<Header> list);
    }

    public static Map LIZJ(List list) {
        if (list != null && !list.isEmpty()) {
            HashMap map = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (header != null) {
                    if (map.get(header.getName()) == null) {
                        map.put(header.getName(), new ArrayList());
                    }
                    List list2 = (List) map.get(header.getName());
                    if (TypeIntrinsics.isMutableList(list2)) {
                        String value = header.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        list2.add(value);
                    }
                }
            }
            return map;
        }
        return null;
    }

    @Override // X.InterfaceC19838212cr
    public final void LIZ(C19838112cq request, C19837912co c19837912co) {
        Intrinsics.checkNotNullParameter(request, "request");
        LIZIZ(request, c19837912co, false);
    }

    @Override // X.InterfaceC19838212cr
    public final void LIZIZ(final C19838112cq request, final C19837912co c19837912co, final boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ExecutorService) value).execute(new Runnable() { // from class: X.12cl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ArrayList arrayList;
                Call<TypedInput> callSend;
                SsResponse<TypedInput> ssResponseExecute;
                boolean z2;
                InputStream inputStreamIn;
                InputStream inputStreamIn2;
                Map<String, String> linkedHashMap = new LinkedHashMap<>();
                TTNetAdapter tTNetAdapter = this.a;
                Map<String, String> map = request.LIZ;
                tTNetAdapter.getClass();
                String string = null;
                byteArray = null;
                byte[] byteArray = null;
                string = null;
                if (map != null && !map.isEmpty()) {
                    arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        arrayList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                } else {
                    arrayList = null;
                }
                C19838012cp c19838012cp = new C19838012cp();
                try {
                    Pair<String, String> url = UrlUtils.parseUrl(request.LIZIZ, linkedHashMap);
                    String str = (String) url.first;
                    String str2 = (String) url.second;
                    Object objCreateSsService = RetrofitUtils.createSsService(str, TTNetAdapter.TTNetAdapterApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreateSsService, "createSsService(...)");
                    TTNetAdapter.TTNetAdapterApi tTNetAdapterApi = (TTNetAdapter.TTNetAdapterApi) objCreateSsService;
                    RequestContext requestContext = new RequestContext();
                    C19838112cq c19838112cq = request;
                    long j = c19838112cq.LJ;
                    requestContext.timeout_connect = j;
                    requestContext.timeout_read = j;
                    if (TextUtils.isEmpty(c19838112cq.LIZJ)) {
                        callSend = tTNetAdapterApi.doGet(str2, z, linkedHashMap, requestContext, arrayList);
                    } else {
                        C19838112cq c19838112cq2 = request;
                        if (c19838112cq2.LIZLLL != null) {
                            String str3 = c19838112cq2.LIZJ;
                            boolean z3 = z;
                            this.a.getClass();
                            String body = request.LIZLLL;
                            Intrinsics.checkNotNullExpressionValue(body, "body");
                            byte[] bytes = body.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            callSend = tTNetAdapterApi.send(str3, str2, z3, linkedHashMap, requestContext, new TypedByteArray("application/x-www-form-urlencoded; charset=UTF-8", bytes, new String[0]), arrayList);
                        } else {
                            callSend = tTNetAdapterApi.send(c19838112cq2.LIZJ, str2, z, linkedHashMap, requestContext, null, arrayList);
                        }
                    }
                    if (callSend != null && (ssResponseExecute = callSend.execute()) != null) {
                        TTNetAdapter tTNetAdapter2 = this.a;
                        InterfaceC19838412ct interfaceC19838412ct = c19837912co;
                        List<Header> listHeaders = ssResponseExecute.headers();
                        tTNetAdapter2.getClass();
                        Map<String, List<String>> mapLIZJ = TTNetAdapter.LIZJ(listHeaders);
                        if (interfaceC19838412ct != null) {
                            ssResponseExecute.code();
                            ((C19837912co) interfaceC19838412ct).LIZIZ = mapLIZJ;
                        }
                        c19838012cp.LIZ = String.valueOf(ssResponseExecute.code());
                        int iCode = ssResponseExecute.code();
                        if (200 > iCode || iCode >= 300) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            TypedInput typedInputBody = ssResponseExecute.body();
                            if (typedInputBody != null && (inputStreamIn2 = typedInputBody.in()) != null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i = inputStreamIn2.read(bArr, 0, 2048);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                }
                                byteArrayOutputStream.flush();
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                            c19838012cp.LIZIZ = byteArray;
                        } else {
                            TypedInput typedInputBody2 = ssResponseExecute.body();
                            if (typedInputBody2 != null && (inputStreamIn = typedInputBody2.in()) != null) {
                                StringBuilder sb = new StringBuilder();
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamIn));
                                char[] cArr = new char[2048];
                                while (true) {
                                    int i2 = bufferedReader.read(cArr);
                                    if (i2 == -1) {
                                        break;
                                    }
                                    sb.append(cArr, 0, i2);
                                    if (interfaceC19838412ct != null) {
                                        sb.length();
                                    }
                                }
                                bufferedReader.close();
                                string = sb.toString();
                            }
                            c19838012cp.LIZLLL = string;
                        }
                    }
                    InterfaceC19838412ct interfaceC19838412ct2 = c19837912co;
                    if (interfaceC19838412ct2 != null) {
                        ((C19837912co) interfaceC19838412ct2).LIZ(c19838012cp);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ttw.TTNetAdapter$sendRequest$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C21704119q8.LIZIZ(Log.getStackTraceString(e));
                    c19838012cp.LIZ = GeckoXAdapter.INVALID_BUCKET_ID;
                    c19838012cp.LIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
                    c19838012cp.LIZLLL = e.getMessage();
                    InterfaceC19838412ct interfaceC19838412ct3 = c19837912co;
                    if (interfaceC19838412ct3 != null) {
                        ((C19837912co) interfaceC19838412ct3).LIZ(c19838012cp);
                    }
                }
            }
        });
    }
}
