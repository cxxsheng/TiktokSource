package com.ss.android.ugc.aweme.net.legacy;

import X.C1292900jdl;
import X.C1A6Q;
import X.C1A6S;
import X.C1A6U;
import X.C1A6W;
import X.C1A6X;
import X.C1A6Y;
import X.C2178111A6c;
import X.C2178131A6e;
import X.C2178161A6h;
import X.C2178181A6j;
import X.C2376851HuK;
import X.C2376871HuM;
import X.InterfaceC1277660jFB;
import X.InterfaceC1291920jcB;
import X.InterfaceC2178091A6a;
import X.InterfaceC2178121A6d;
import X.InterfaceC2178151A6g;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.app.CommandDispatcher;
import com.ss.android.ugc.aweme.net.IIESNetworkApi;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.apache.http.client.RedirectHandler;

/* loaded from: classes41.dex */
public class IESCronetClient implements C1A6Q {
    public static final Map<String, Retrofit> LIZLLL = new HashMap();
    public final List<Interceptor> LIZ = new ArrayList();
    public RequestContext LIZIZ;
    public InterfaceC1291920jcB LIZJ;

    public final IIESNetworkApi LJIIL(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        Map<String, Retrofit> map = LIZLLL;
        Retrofit retrofitCreateSsRetrofit = (Retrofit) ((HashMap) map).get(str);
        if (retrofitCreateSsRetrofit == null) {
            retrofitCreateSsRetrofit = RetrofitUtils.createSsRetrofit(str, this.LIZ, null);
            ((HashMap) map).put(str, retrofitCreateSsRetrofit);
        }
        return (IIESNetworkApi) RetrofitUtils.createService(retrofitCreateSsRetrofit, IIESNetworkApi.class);
    }

    public static void LJIILLIIL(String str, String[] strArr) {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(str)) {
            try {
                strArr[0] = str;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.leg.ies2", "grem1ip", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static String LJIILL(String str, List list) {
        if (list != null && !TextUtils.isEmpty(str)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (str.equalsIgnoreCase(header.getName())) {
                    return header.getValue();
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.C1A6Q
    public final byte[] LJ(int i, String str) throws NumberFormatException {
        TypedInput typedInputBody;
        long j;
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
        String str2 = (String) url.first;
        String str3 = (String) url.second;
        IIESNetworkApi iIESNetworkApiLJIIL = LJIIL(str2);
        if (iIESNetworkApiLJIIL != null) {
            SsResponse<TypedInput> ssResponseExecute = iIESNetworkApiLJIIL.downloadFile(true, i, str3, linkedHashMap).execute();
            if (ssResponseExecute.isSuccessful() && (typedInputBody = ssResponseExecute.body()) != null) {
                InputStream inputStreamIn = typedInputBody.in();
                String strLJIILL = LJIILL("Content-Length", ssResponseExecute.headers());
                if (strLJIILL != null) {
                    j = Long.parseLong(strLJIILL);
                } else {
                    j = -1;
                }
                return NetworkUtils.stream2ByteArray(i, inputStreamIn, j);
            }
        }
        return null;
    }

    @Override // X.C1A6Q
    public final String LJFF(int i, int i2, String str, List<C1A6Y> list) throws Exception {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                for (C1A6Y c1a6y : list) {
                    String name = c1a6y.getName();
                    String value = c1a6y.getValue();
                    if (name != null && name.length() > 0) {
                        arrayList.add(new Header(name, value));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.leg.ies2", "dodel", "java/lang/Exception", ProfileManager.VERSION);
                System.currentTimeMillis();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw e;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
        String str2 = (String) url.first;
        String str3 = (String) url.second;
        IIESNetworkApi iIESNetworkApiLJIIL = LJIIL(str2);
        if (iIESNetworkApiLJIIL == null) {
            return null;
        }
        InterfaceC1291920jcB interfaceC1291920jcB = this.LIZJ;
        if (interfaceC1291920jcB != null) {
            C2178111A6c c2178111A6c = (C2178111A6c) interfaceC1291920jcB;
            if (!c2178111A6c.LIZ) {
                C2178161A6h c2178161A6h = C2178181A6j.LIZ;
                if (c2178161A6h.LIZIZ.getAndIncrement() == 0) {
                    c2178161A6h.LIZJ.sendEmptyMessage(1);
                    c2178161A6h.LIZLLL = SystemClock.elapsedRealtime();
                }
                c2178111A6c.LIZIZ = str;
                c2178111A6c.LIZ = true;
            }
        }
        Call<String> callDoDetete = iIESNetworkApiLJIIL.doDetete(i2, str3, linkedHashMap, arrayList, this.LIZIZ);
        System.currentTimeMillis();
        SsResponse<String> ssResponseExecute = callDoDetete.execute();
        InterfaceC1291920jcB interfaceC1291920jcB2 = this.LIZJ;
        if (interfaceC1291920jcB2 != null) {
            ((C2178111A6c) interfaceC1291920jcB2).LIZ(str);
        }
        System.currentTimeMillis();
        if (NetworkUtils.getCommandListener() != null) {
            NetworkUtils.getCommandListener().getClass();
            if (!StringUtils.isEmpty("X-SS-Command")) {
                ArrayList arrayList2 = new ArrayList();
                for (Header header : ssResponseExecute.headers()) {
                    if ("X-SS-Command".equalsIgnoreCase(header.getName())) {
                        arrayList2.add(header.getValue());
                    }
                }
                ((CommandDispatcher) NetworkUtils.getCommandListener()).LIZIZ(arrayList2);
            }
        }
        if (ssResponseExecute.isSuccessful()) {
            String strBody = ssResponseExecute.body();
            NetworkUtils.handleTimeStampFromResponse(strBody);
            return strBody;
        }
        throw new HttpResponseException(ssResponseExecute.code(), LJIILL("Reason-Phrase", ssResponseExecute.headers()));
    }

    @Override // X.C1A6Q
    public final String LIZ(int i, String str, C1A6S c1a6s, long j, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        Iterator it = ((HashSet) c1a6s.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC2178121A6d interfaceC2178121A6d = (InterfaceC2178121A6d) it.next();
            if (interfaceC2178121A6d instanceof C1A6W) {
                multipartTypedOutput.addPart(interfaceC2178121A6d.getName(), new TypedString((String) interfaceC2178121A6d.getValue()));
            } else if (interfaceC2178121A6d instanceof C1A6X) {
                C1A6X c1a6x = (C1A6X) interfaceC2178121A6d;
                multipartTypedOutput.addPart(c1a6x.LIZ, new TypedByteArray(null, c1a6x.LIZIZ, c1a6x.LIZJ));
            } else if (interfaceC2178121A6d instanceof C1A6U) {
                multipartTypedOutput.addPart(interfaceC2178121A6d.getName(), new TypedFile(null, (File) interfaceC2178121A6d.getValue()));
            }
        }
        return LJIILJJIL(0, i, str, null, multipartTypedOutput, null, this.LIZIZ, interfaceC2178151A6gArr);
    }

    @Override // X.C1A6Q
    public final String LJIIJ(int i, int i2, String str, byte[] bArr, String str2, String str3) {
        return LJIIIZ(i, i2, str, bArr, str2, str3, null);
    }

    @Override // X.C1A6Q
    public final String LIZLLL(int i, int i2, String str, List list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List list2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2376871HuM c2376871HuM = (C2376871HuM) it.next();
            map.put(c2376871HuM.a, c2376871HuM.b);
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C1A6Y c1a6y = (C1A6Y) it2.next();
                arrayList.add(new Header(c1a6y.getName(), c1a6y.getValue()));
            }
        }
        return LJIILJJIL(i, i2, str, map, null, arrayList, this.LIZIZ, interfaceC2178151A6gArr);
    }

    @Override // X.C1A6Q
    public final String LJI(int i, String str, byte[] bArr, String str2, String str3, List list) {
        ArrayList arrayList = new ArrayList();
        if (str2 != null) {
            arrayList.add(new Header("Content-Encoding", str2));
        }
        if (str3 != null && str3.length() > 0) {
            arrayList.add(new Header("Content-Type", str3));
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1A6Y c1a6y = (C1A6Y) it.next();
                arrayList.add(new Header(c1a6y.getName(), c1a6y.getValue()));
            }
        }
        return LJIILIIL("put", i, str, null, new TypedByteArray(str3, bArr, new String[0]), arrayList, this.LIZIZ, null);
    }

    @Override // X.C1A6Q
    public final String LJIIIIZZ(int i, int i2, String str, List list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List list2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2376871HuM c2376871HuM = (C2376871HuM) it.next();
            map.put(c2376871HuM.a, c2376871HuM.b);
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C1A6Y c1a6y = (C1A6Y) it2.next();
                arrayList.add(new Header(c1a6y.getName(), c1a6y.getValue()));
            }
        }
        return LJIILIIL("put", i2, str, map, null, arrayList, this.LIZIZ, interfaceC2178151A6gArr);
    }

    @Override // X.C1A6Q
    public final String LJII(int i, int i2, String str, C1A6S c1a6s, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List list) {
        List arrayList = new ArrayList();
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2376871HuM c2376871HuM = (C2376871HuM) it.next();
            multipartTypedOutput.addPart(c2376871HuM.a, new TypedString(c2376871HuM.b));
        }
        Iterator it2 = ((HashSet) c1a6s.LIZ).iterator();
        while (it2.hasNext()) {
            InterfaceC2178121A6d interfaceC2178121A6d = (InterfaceC2178121A6d) it2.next();
            if (interfaceC2178121A6d instanceof C1A6W) {
                multipartTypedOutput.addPart(interfaceC2178121A6d.getName(), new TypedString((String) interfaceC2178121A6d.getValue()));
            } else if (interfaceC2178121A6d instanceof C1A6X) {
                C1A6X c1a6x = (C1A6X) interfaceC2178121A6d;
                multipartTypedOutput.addPart(c1a6x.LIZ, new TypedByteArray(null, c1a6x.LIZIZ, c1a6x.LIZJ));
            } else if (interfaceC2178121A6d instanceof C1A6U) {
                multipartTypedOutput.addPart(interfaceC2178121A6d.getName(), new TypedFile(null, (File) interfaceC2178121A6d.getValue()));
            }
        }
        return LJIILJJIL(i, i2, str, null, multipartTypedOutput, arrayList, this.LIZIZ, interfaceC2178151A6gArr);
    }

    @Override // X.C1A6Q
    public final String LJIIIZ(int i, int i2, String str, byte[] bArr, String str2, String str3, List<C1A6Y> list) {
        ArrayList arrayList = new ArrayList();
        if (str2 != null) {
            arrayList.add(new Header("Content-Encoding", str2));
        }
        if (str3 != null && str3.length() > 0) {
            arrayList.add(new Header("Content-Type", str3));
        }
        if (list != null) {
            for (C1A6Y c1a6y : list) {
                arrayList.add(new Header(c1a6y.getName(), c1a6y.getValue()));
            }
        }
        return LJIILJJIL(i, i2, str, null, new TypedByteArray(str3, bArr, new String[0]), arrayList, this.LIZIZ, null);
    }

    @Override // X.C1A6Q
    public final String LJIIJJI(int i, int i2, String str, boolean z, List list, C1292900jdl c1292900jdl, boolean z2) throws Exception {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C1A6Y c1a6y = (C1A6Y) it.next();
                    String name = c1a6y.getName();
                    String value = c1a6y.getValue();
                    if (name != null && name.length() > 0) {
                        arrayList.add(new Header(name, value));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.leg.ies2", "dog", "java/lang/Exception", ProfileManager.VERSION);
                NetworkUtils.monitorApiError(System.currentTimeMillis() - jCurrentTimeMillis, jCurrentTimeMillis, str, null, null, e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw e;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
        String str2 = (String) url.first;
        String str3 = (String) url.second;
        IIESNetworkApi iIESNetworkApiLJIIL = LJIIL(str2);
        if (iIESNetworkApiLJIIL == null) {
            return null;
        }
        InterfaceC1291920jcB interfaceC1291920jcB = this.LIZJ;
        if (interfaceC1291920jcB != null) {
            C2178111A6c c2178111A6c = (C2178111A6c) interfaceC1291920jcB;
            if (!c2178111A6c.LIZ) {
                C2178161A6h c2178161A6h = C2178181A6j.LIZ;
                if (c2178161A6h.LIZIZ.getAndIncrement() == 0) {
                    c2178161A6h.LIZJ.sendEmptyMessage(1);
                    c2178161A6h.LIZLLL = SystemClock.elapsedRealtime();
                }
                c2178111A6c.LIZIZ = str;
                c2178111A6c.LIZ = true;
            }
        }
        Call<String> callDoGet = iIESNetworkApiLJIIL.doGet(true, i2, str3, linkedHashMap, arrayList, this.LIZIZ);
        System.currentTimeMillis();
        SsResponse<String> ssResponseExecute = callDoGet.execute();
        InterfaceC1291920jcB interfaceC1291920jcB2 = this.LIZJ;
        if (interfaceC1291920jcB2 != null) {
            ((C2178111A6c) interfaceC1291920jcB2).LIZ(str);
        }
        System.currentTimeMillis();
        LJIILL("X-TT-LOGID", ssResponseExecute.headers());
        if (NetworkUtils.getCommandListener() != null) {
            NetworkUtils.getCommandListener().getClass();
            if (!StringUtils.isEmpty("X-SS-Command")) {
                ArrayList arrayList2 = new ArrayList();
                for (Header header : ssResponseExecute.headers()) {
                    if ("X-SS-Command".equalsIgnoreCase(header.getName())) {
                        arrayList2.add(header.getValue());
                    }
                }
                ((CommandDispatcher) NetworkUtils.getCommandListener()).LIZIZ(arrayList2);
            }
        }
        if (c1292900jdl != null) {
            for (Header header2 : ssResponseExecute.headers()) {
                String name2 = header2.getName();
                if ("ETag".equalsIgnoreCase(name2) || "Last-Modified".equalsIgnoreCase(name2) || "Cache-Control".equalsIgnoreCase(name2) || "X-SS-SIGN".equalsIgnoreCase(name2) || "X-TT-LOGID".equalsIgnoreCase(name2)) {
                    ((ArrayList) c1292900jdl.a).add(new C2376851HuK(name2, header2.getValue()));
                }
            }
        }
        if (ssResponseExecute.isSuccessful()) {
            String strBody = ssResponseExecute.body();
            NetworkUtils.handleTimeStampFromResponse(strBody);
            return strBody;
        }
        throw new HttpResponseException(ssResponseExecute.code(), LJIILL("Reason-Phrase", ssResponseExecute.headers()));
    }

    public final String LJIILJJIL(int i, int i2, String str, Map map, TypedOutput typedOutput, List list, RequestContext requestContext, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
        return LJIILIIL("post", i2, str, map, typedOutput, list, requestContext, interfaceC2178151A6gArr);
    }

    public final String LJIILIIL(String str, int i, String str2, Map map, TypedOutput typedOutput, List list, RequestContext requestContext, InterfaceC2178151A6g[] interfaceC2178151A6gArr) throws Exception {
        Call<String> callDoPost;
        Map map2 = map;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        if (!FetchV3Method.METHOD_GET.equals(str)) {
            if (!"delete".equals(str)) {
                System.currentTimeMillis();
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Pair<String, String> url = UrlUtils.parseUrl(str2, linkedHashMap);
                    String str3 = (String) url.first;
                    String str4 = (String) url.second;
                    IIESNetworkApi iIESNetworkApiLJIIL = LJIIL(str3);
                    if (iIESNetworkApiLJIIL == null) {
                        return null;
                    }
                    if (typedOutput != null) {
                        if ("put".equals(str)) {
                            callDoPost = iIESNetworkApiLJIIL.putBody(i, str4, linkedHashMap, typedOutput, list, requestContext);
                        } else {
                            callDoPost = iIESNetworkApiLJIIL.postBody(i, str4, linkedHashMap, typedOutput, list, requestContext);
                        }
                    } else {
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        if ("put".equals(str)) {
                            callDoPost = iIESNetworkApiLJIIL.doPut(i, str4, linkedHashMap, map2, list, requestContext);
                        } else {
                            callDoPost = iIESNetworkApiLJIIL.doPost(i, str4, linkedHashMap, map2, list, requestContext);
                        }
                    }
                    if (interfaceC2178151A6gArr != null && interfaceC2178151A6gArr.length > 0) {
                        interfaceC2178151A6gArr[0] = new C2178131A6e(callDoPost);
                    }
                    System.currentTimeMillis();
                    InterfaceC1291920jcB interfaceC1291920jcB = this.LIZJ;
                    if (interfaceC1291920jcB != null) {
                        C2178111A6c c2178111A6c = (C2178111A6c) interfaceC1291920jcB;
                        if (!c2178111A6c.LIZ) {
                            C2178161A6h c2178161A6h = C2178181A6j.LIZ;
                            if (c2178161A6h.LIZIZ.getAndIncrement() == 0) {
                                c2178161A6h.LIZJ.sendEmptyMessage(1);
                                c2178161A6h.LIZLLL = SystemClock.elapsedRealtime();
                            }
                            c2178111A6c.LIZIZ = str2;
                            c2178111A6c.LIZ = true;
                        }
                    }
                    SsResponse<String> ssResponseExecute = callDoPost.execute();
                    InterfaceC1291920jcB interfaceC1291920jcB2 = this.LIZJ;
                    if (interfaceC1291920jcB2 != null) {
                        ((C2178111A6c) interfaceC1291920jcB2).LIZ(str2);
                    }
                    System.currentTimeMillis();
                    LJIILL("X-TT-LOGID", ssResponseExecute.headers());
                    if (NetworkUtils.getCommandListener() != null) {
                        NetworkUtils.getCommandListener().getClass();
                        if (!StringUtils.isEmpty("X-SS-Command")) {
                            ArrayList arrayList = new ArrayList();
                            for (Header header : ssResponseExecute.headers()) {
                                if ("X-SS-Command".equalsIgnoreCase(header.getName())) {
                                    arrayList.add(header.getValue());
                                }
                            }
                            ((CommandDispatcher) NetworkUtils.getCommandListener()).LIZIZ(arrayList);
                        }
                    }
                    if (ssResponseExecute.isSuccessful()) {
                        String strBody = ssResponseExecute.body();
                        NetworkUtils.handleTimeStampFromResponse(strBody);
                        return strBody;
                    }
                    throw new HttpResponseException(ssResponseExecute.code(), LJIILL("Reason-Phrase", ssResponseExecute.headers()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.leg.ies2", "doint1", "java/lang/Exception", ProfileManager.VERSION);
                    System.currentTimeMillis();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    throw e;
                }
            }
            throw new RuntimeException("doInternal暂时不支持delete");
        }
        throw new RuntimeException("doInternal不支持get");
    }

    @Override // X.C1A6Q
    public final boolean LIZIZ(int i, final String str, String str2, String str3, String str4, InterfaceC1277660jFB interfaceC1277660jFB, String str5, List list, String[] strArr, int[] iArr) throws Throwable {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        String value = null;
        try {
            String userAgent = NetworkUtils.getUserAgent();
            if (TextUtils.isEmpty(userAgent)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(userAgent);
                sb.append(" cronet/1.0.3.2");
                userAgent = StringBuilderCache.release(sb);
            }
            arrayList.add(new Header("User-Agent", userAgent));
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C2376871HuM c2376871HuM = (C2376871HuM) it.next();
                    arrayList.add(new Header(c2376871HuM.a, c2376871HuM.b));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
            String str6 = (String) url.first;
            String str7 = (String) url.second;
            IIESNetworkApi iIESNetworkApiLJIIL = LJIIL(str6);
            if (iIESNetworkApiLJIIL != null) {
                final Call<TypedInput> callDownloadFile = iIESNetworkApiLJIIL.downloadFile(true, i, str7, linkedHashMap, arrayList, this.LIZIZ);
                SsResponse<TypedInput> ssResponseExecute = callDownloadFile.execute();
                if (ssResponseExecute.isSuccessful()) {
                    TypedInput typedInputBody = ssResponseExecute.body();
                    if (typedInputBody != null) {
                        InputStream inputStreamIn = typedInputBody.in();
                        List<Header> listHeaders = ssResponseExecute.headers();
                        long j = -1;
                        if (listHeaders != null && !listHeaders.isEmpty()) {
                            for (Header header : listHeaders) {
                                if ("Content-Length".equals(header.getName())) {
                                    String value2 = header.getValue();
                                    if (!TextUtils.isEmpty(value2)) {
                                        j = Long.parseLong(value2);
                                    }
                                } else if ("Content-Encoding".equals(header.getName())) {
                                    String value3 = header.getValue();
                                    if (!TextUtils.isEmpty(value3) && "gzip".equalsIgnoreCase(value3)) {
                                        inputStreamIn = new GZIPInputStream(inputStreamIn);
                                    }
                                } else if ("x-snssdk.remoteaddr".equals(header.getName())) {
                                    value = header.getValue();
                                }
                            }
                        }
                        if (iArr != null) {
                            try {
                                if (iArr.length > 0) {
                                    iArr[0] = 0;
                                    if (j <= 2147483647L) {
                                        iArr[0] = (int) j;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                LJIILLIIL(value, strArr);
                                throw th;
                            }
                        }
                        boolean zStream2File = NetworkUtils.stream2File(inputStreamIn, j, new InterfaceC2178091A6a(str, callDownloadFile) { // from class: X.1A6f
                            public final /* synthetic */ Call LIZ;

                            {
                                this.LIZ = callDownloadFile;
                            }
                        }, i, str2, str3, str4, interfaceC1277660jFB, str5, null);
                        LJIILLIIL(value, strArr);
                        return zStream2File;
                    }
                } else {
                    throw new HttpResponseException(ssResponseExecute.code(), LJIILL("Reason-Phrase", ssResponseExecute.headers()));
                }
            }
            LJIILLIIL(null, strArr);
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // X.C1A6Q
    public final boolean LIZJ(int i, String str, StringBuffer stringBuffer, StringBuffer stringBuffer2, StringBuffer stringBuffer3, InterfaceC1277660jFB interfaceC1277660jFB, String str2, List list, String[] strArr, int[] iArr, RedirectHandler redirectHandler) {
        return LIZIZ(i, str, stringBuffer.toString(), stringBuffer2.toString(), stringBuffer3.toString(), interfaceC1277660jFB, str2, list, strArr, iArr);
    }
}
