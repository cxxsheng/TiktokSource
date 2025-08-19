package com.bytedance.ies.bullet.web.scc;

import X.C1551150qMI;
import X.C19828912bM;
import X.C19829212bP;
import X.InterfaceC280720Asd;
import X.InterfaceC400060Ffd;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.depend.INetworkDepend;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.web.scc.SccDelegate;
import com.bytedance.lynx.scc.cloudservice.network.DefaultNetAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SccDelegate {
    public static boolean LIZIZ;
    public static Function2<? super String, ? super JSONObject, Unit> LIZJ;
    public final C19829212bP LIZ;

    public final void LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ.LIZIZ(StringsKt__StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null));
    }

    public final SccConfig.SccLevel LIZJ(String url) {
        boolean zRemove;
        Intrinsics.checkNotNullParameter(url, "url");
        String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null);
        C19829212bP c19829212bP = this.LIZ;
        c19829212bP.getClass();
        if (!TextUtils.isEmpty(strSubstringBefore$default)) {
            synchronized (c19829212bP.LIZIZ) {
                zRemove = c19829212bP.LIZIZ.remove(strSubstringBefore$default);
            }
            if (zRemove) {
                return SccConfig.SccLevel.NOTICE;
            }
        }
        if (this.LIZ.LIZLLL(strSubstringBefore$default)) {
            return SccConfig.SccLevel.DENY;
        }
        return SccConfig.SccLevel.SAFE;
    }

    public final WebResourceResponse LIZIZ(String url) throws ExecutionException, InterruptedException, TimeoutException {
        Intrinsics.checkNotNullParameter(url, "url");
        String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null);
        C19828912bM c19828912bMLIZJ = this.LIZ.LIZJ(strSubstringBefore$default);
        if (c19828912bMLIZJ == null) {
            return null;
        }
        String str = c19828912bMLIZJ.LIZJ;
        if (str != null) {
            if (!Intrinsics.areEqual("black", str) && !Intrinsics.areEqual("notice", str)) {
                if (Intrinsics.areEqual("deny", str)) {
                    this.LIZ.LIZ(strSubstringBefore$default);
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scc_sdk ");
                    sb.append(strSubstringBefore$default);
                    sb.append(" is deny.");
                    String strRelease = StringBuilderCache.release(sb);
                    hybridLogger.getClass();
                    HybridLogger.LIZIZ("SccDelegate", strRelease, null, null);
                    return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
                }
            } else {
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scc_sdk ");
                sb2.append(strSubstringBefore$default);
                sb2.append(" is notice.");
                String strRelease2 = StringBuilderCache.release(sb2);
                hybridLogger2.getClass();
                HybridLogger.LIZIZ("SccDelegate", strRelease2, null, null);
                C19829212bP c19829212bP = this.LIZ;
                c19829212bP.getClass();
                if (!TextUtils.isEmpty(strSubstringBefore$default)) {
                    synchronized (c19829212bP.LIZIZ) {
                        c19829212bP.LIZIZ.add(strSubstringBefore$default);
                    }
                }
                return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
            }
        }
        return this.LIZ.LJI(strSubstringBefore$default);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0hlO] */
    public SccDelegate(JsonObject sccConfig, final INetworkDepend networkDepend) {
        Intrinsics.checkNotNullParameter(sccConfig, "sccConfig");
        Intrinsics.checkNotNullParameter(networkDepend, "networkDepend");
        C19829212bP c19829212bP = new C19829212bP(null);
        this.LIZ = c19829212bP;
        if (!LIZIZ) {
            synchronized (SccDelegate.class) {
                if (!LIZIZ) {
                    LIZJ = new ALambdaS957S0100000_20(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getMethod("onEventV3", String.class, JSONObject.class), 2);
                    if (C1551150qMI.LIZ() == null) {
                        HybridLogger.INSTANCE.i("SccDelegate", "set SccSDK NetAdapter", null, null);
                        C1551150qMI.LIZLLL(new DefaultNetAdapter(new InterfaceC400060Ffd() { // from class: X.0hlO
                            @Override // X.InterfaceC400060Ffd
                            public final <T> T create(String baseUrl, Class<T> api) {
                                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                                Intrinsics.checkNotNullParameter(api, "api");
                                return (T) networkDepend.create(baseUrl, api);
                            }
                        }));
                    }
                    C1551150qMI.LIZJ(new InterfaceC280720Asd() { // from class: X.0Asc
                        @Override // X.InterfaceC280720Asd
                        public final void LIZ(String str, Map<String, String> map) throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            Intrinsics.checkNotNullExpressionValue(map, "map");
                            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                            Function2<? super String, ? super JSONObject, Unit> function2 = SccDelegate.LIZJ;
                            if (function2 != null) {
                                function2.invoke(str, jSONObject);
                            }
                        }
                    });
                    LIZIZ = true;
                }
            }
        }
        c19829212bP.LJFF(sccConfig);
    }
}
