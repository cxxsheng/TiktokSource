package com.bytedance.ug.sdk.luckycat.offline;

import O.O;
import X.C1160410gC4;
import X.C1161520gDr;
import X.C1293940jfR;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckycat.base.network.CommonApi;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class GeckoNetworkImpl implements INetWork {
    @Override // com.bytedance.geckox.net.INetWork
    public final Response doGet(String str) {
        try {
            return LIZIZ(C1161520gDr.LIZJ(str, null));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.off.GeckoNetworkImpl", "dog", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            if (th instanceof Exception) {
                throw th;
            }
            String strC = O.C("do get error, url: ", str, ", caused by: ", th.getMessage());
            C1160410gC4.LIZIZ("GeckoNetworkImpl", strC);
            throw new RuntimeException(strC, th);
        }
    }

    public static Response LIZIZ(SsResponse ssResponse) {
        if (ssResponse == null) {
            C1160410gC4.LIZJ("GeckoNetworkImpl", "ssResponse is null");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Header> listHeaders = ssResponse.headers();
        if (listHeaders != null) {
            for (Header header : listHeaders) {
                if (header != null) {
                    String name = header.getName();
                    String value = header.getValue();
                    if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(value)) {
                        Intrinsics.checkExpressionValueIsNotNull(name, "name");
                        Intrinsics.checkExpressionValueIsNotNull(value, "value");
                        linkedHashMap.put(name, value);
                    }
                }
            }
        }
        return new Response(linkedHashMap, (String) ssResponse.body(), ssResponse.code(), "");
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doPost(String str, String str2) {
        Pair<String, String> pairBuildBDNetworkTag;
        try {
            try {
                pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ug.sdk.luckycat.offline.GeckoNetworkImpl$doPost$tag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.off.GeckoNetworkImpl", "dopo", "java/lang/Throwable", ProfileManager.VERSION);
                pairBuildBDNetworkTag = null;
            }
            ArrayList arrayList = new ArrayList();
            if (pairBuildBDNetworkTag != null) {
                arrayList.add(new Header((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
            }
            return LIZIZ(C1161520gDr.LIZLLL(str, str2, arrayList));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.off.GeckoNetworkImpl", "dopo", "java/lang/Throwable", ProfileManager.VERSION);
            th2.getMessage();
            if (th2 instanceof Exception) {
                throw th2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do post error, url: ");
            sb.append(str);
            sb.append(", caused by: ");
            sb.append(th2.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            C1160410gC4.LIZIZ("GeckoNetworkImpl", strRelease);
            throw new RuntimeException(strRelease, th2);
        }
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doPost(String str, List<Pair<String, String>> list) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (pair != null && !TextUtils.isEmpty((CharSequence) pair.first) && !TextUtils.isEmpty((CharSequence) pair.second)) {
                        Object obj = pair.first;
                        Intrinsics.checkExpressionValueIsNotNull(obj, "it.first");
                        Object obj2 = pair.second;
                        Intrinsics.checkExpressionValueIsNotNull(obj2, "it.second");
                        linkedHashMap.put(obj, obj2);
                    }
                }
            }
            C1161520gDr.LIZ();
            return LIZIZ(C1161520gDr.LIZIZ(((CommonApi) C1293940jfR.LIZ(CommonApi.class)).getDataForPost(LuckyCatConfigManager.getInstance().addCommonParams(str, true), linkedHashMap), str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.off.GeckoNetworkImpl", "dopo", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof Exception) {
                throw th;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do post error, url: ");
            sb.append(str);
            sb.append(", caused by: ");
            sb.append(th.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            C1160410gC4.LIZIZ("GeckoNetworkImpl", strRelease);
            throw new RuntimeException(strRelease, th);
        }
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws IOException {
        BufferedInputStream bufferedInputStream;
        int i = 0;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
            SsResponse<TypedInput> ssResponseExecute = ((INetworkApi) RetrofitUtils.createSsService((String) url.first, INetworkApi.class)).downloadFile(true, -1, (String) url.second, linkedHashMap).execute();
            Intrinsics.checkExpressionValueIsNotNull(ssResponseExecute, "netWorkApi.downloadFile(…Path, queryMap).execute()");
            int iCode = ssResponseExecute.code();
            try {
                bufferedInputStream = new BufferedInputStream(ssResponseExecute.body().in());
                try {
                    byte[] bArr = new byte[2048];
                    Ref.IntRef intRef = new Ref.IntRef();
                    while (true) {
                        int i2 = bufferedInputStream.read(bArr, 0, 2048);
                        intRef.element = i2;
                        if (i2 != -1) {
                            if (bufferOutputStream == null) {
                                Intrinsics.throwNpe();
                            }
                            bufferOutputStream.write(bArr, 0, intRef.element);
                        } else {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    i = iCode;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.off.GeckoNetworkImpl", "dowfi", "java/lang/Throwable", ProfileManager.VERSION);
                        th.getMessage();
                        if (th instanceof Exception) {
                            throw th;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("downloadFile failed, code: ");
                        sb.append(i);
                        sb.append(", url:");
                        sb.append(str);
                        sb.append(", caused by:");
                        sb.append(th.getMessage());
                        String strRelease = StringBuilderCache.release(sb);
                        C1160410gC4.LIZIZ("GeckoNetworkImpl", strRelease);
                        throw new RuntimeException(strRelease, th);
                    } finally {
                        CloseableUtils.close(bufferedInputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
        }
    }
}
