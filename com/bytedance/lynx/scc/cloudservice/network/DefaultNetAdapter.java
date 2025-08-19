package com.bytedance.lynx.scc.cloudservice.network;

import X.C1220750hlO;
import X.C19828312bG;
import X.C19828412bH;
import X.InterfaceC19828512bI;
import X.InterfaceC400060Ffd;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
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
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes35.dex */
public final class DefaultNetAdapter implements InterfaceC19828512bI {
    public final InterfaceC400060Ffd LIZ;

    public interface TTNetAdapterApi {
        @GET
        Call<TypedInput> doGet(@Url String str, @AddCommonParam boolean z, @QueryMap(encode = true) Map<String, String> map, @ExtraInfo Object obj, @HeaderList List<Header> list);

        @HTTP(method = "{CUSTOM}")
        Call<TypedInput> send(@Method("CUSTOM") String str, @Url String str2, @AddCommonParam boolean z, @QueryMap(encode = true) Map<String, String> map, @ExtraInfo Object obj, @Body TypedOutput typedOutput, @HeaderList List<Header> list);
    }

    public DefaultNetAdapter(C1220750hlO c1220750hlO) {
        this.LIZ = c1220750hlO;
    }

    public static Map LIZIZ(List list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            String name = header.getName();
            String value = header.getValue();
            if (map.containsKey(name)) {
                Object obj = map.get(name);
                Objects.requireNonNull(obj);
                ((List) obj).add(value);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(value);
                map.put(name, arrayList);
            }
        }
        return map;
    }

    @Override // X.InterfaceC19828512bI
    public final C19828312bG LIZ(C19828412bH c19828412bH, boolean z) throws IOException {
        ArrayList arrayList;
        TTNetAdapterApi tTNetAdapterApi;
        Call<TypedInput> callSend;
        SsResponse<TypedInput> ssResponseExecute;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = c19828412bH.LIZ;
        TypedByteArray typedByteArray = null;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        C19828312bG c19828312bG = new C19828312bG();
        try {
            Pair<String, String> url = UrlUtils.parseUrl(c19828412bH.LIZIZ, linkedHashMap);
            String str = (String) url.first;
            String str2 = (String) url.second;
            InterfaceC400060Ffd interfaceC400060Ffd = this.LIZ;
            if (interfaceC400060Ffd != null) {
                tTNetAdapterApi = (TTNetAdapterApi) interfaceC400060Ffd.create(str, TTNetAdapterApi.class);
            } else {
                tTNetAdapterApi = (TTNetAdapterApi) RetrofitUtils.createSsService(str, TTNetAdapterApi.class);
            }
            RequestContext requestContext = new RequestContext();
            requestContext.protect_timeout = c19828412bH.LJ;
            if (TextUtils.isEmpty(c19828412bH.LIZJ)) {
                callSend = tTNetAdapterApi.doGet(str2, true, linkedHashMap, requestContext, arrayList);
            } else {
                String str3 = c19828412bH.LIZLLL;
                if (str3 != null) {
                    typedByteArray = new TypedByteArray("application/x-www-form-urlencoded; charset=UTF-8", str3.getBytes(), new String[0]);
                }
                callSend = tTNetAdapterApi.send(c19828412bH.LIZJ, str2, z, linkedHashMap, requestContext, typedByteArray, arrayList);
            }
            if (callSend != null && (ssResponseExecute = callSend.execute()) != null) {
                c19828312bG.LIZLLL = LIZIZ(ssResponseExecute.headers());
                c19828312bG.LIZ = ssResponseExecute.code();
                if (ssResponseExecute.isSuccessful()) {
                    InputStream inputStreamIn = ssResponseExecute.body().in();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStreamIn.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            c19828312bG.LIZIZ = byteArrayOutputStream.toByteArray();
                            return c19828312bG;
                        }
                    }
                } else {
                    InputStream inputStreamIn2 = ssResponseExecute.body().in();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[4096];
                    while (true) {
                        int i2 = inputStreamIn2.read(bArr2);
                        if (i2 != -1) {
                            byteArrayOutputStream2.write(bArr2, 0, i2);
                        } else {
                            c19828312bG.LIZJ = new String(byteArrayOutputStream2.toByteArray());
                            return c19828312bG;
                        }
                    }
                }
            } else {
                c19828312bG.LIZJ = "Empty response body!";
                return c19828312bG;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.scc.cloudservice.n.DefaultNetAdapter", "sensy", "java/lang/Exception", ProfileManager.VERSION);
            c19828312bG.LIZ = -1;
            c19828312bG.LIZJ = e.getMessage();
            return c19828312bG;
        }
    }
}
