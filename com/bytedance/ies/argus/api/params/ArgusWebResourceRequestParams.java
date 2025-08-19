package com.bytedance.ies.argus.api.params;

import X.AbstractC1523690pe0;
import X.C03BY;
import X.C1524060peb;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.net.URI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ArgusWebResourceRequestParams extends BaseAspectParams<C1524060peb> {
    public static final Map<String, Integer> LJIIL;
    public static final Map<String, Integer> LJIILIIL;
    public final ArgusRequestNetworkType LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final String LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    @Override // com.bytedance.ies.argus.api.params.BaseAspectParams
    public final AbstractC1523690pe0 LJI() {
        return new C1524060peb(0);
    }

    static {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"audio", UGCMonitor.TYPE_VIDEO, "image", "style", "audioworklet", "paintworklet", "font", "track", "report"});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), 1);
        }
        LJIIL = linkedHashMap;
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mcs.snssdk.com", "mon.zijieapi.com"});
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf2, 10)), 16));
        Iterator it2 = listListOf2.iterator();
        while (it2.hasNext()) {
            linkedHashMap2.put(it2.next(), 1);
        }
        LJIILIIL = linkedHashMap2;
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return C03BY.LIZIZ("url", this.LIZLLL, new JSONObject());
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObjectLIZIZ = C03BY.LIZIZ("type", this.LJIIJ.getValue(), C03BY.LIZIZ("method", this.LJI, C03BY.LIZIZ("is_redirect", this.LJFF, C03BY.LIZIZ("is_for_main_frame", this.LJ, C03BY.LIZIZ("url", this.LIZLLL, C03BY.LIZIZ("url_host", this.LJIIIIZZ, new JSONObject()))))));
        Map<String, String> map = this.LJII;
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        return C03BY.LIZIZ("view_url", this.LIZJ, C03BY.LIZIZ("is_inner_host", Boolean.valueOf(((Boolean) this.LJIIJJI.getValue()).booleanValue()), C03BY.LIZIZ("network_type", this.LIZIZ.getStr(), C03BY.LIZIZ("header_keys", setKeySet, jSONObjectLIZIZ))));
    }

    @Override // X.AbstractC1524090pee
    public final Object LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1511175343:
                if (!key.equals("is_redirect")) {
                    return null;
                }
                return this.LJFF;
            case -1166331866:
                if (!key.equals("is_inner_host")) {
                    return null;
                }
                return Boolean.valueOf(((Boolean) this.LJIIJJI.getValue()).booleanValue());
            case -1077554975:
                if (!key.equals("method")) {
                    return null;
                }
                return this.LJI;
            case -970525064:
                if (!key.equals("url_host")) {
                    return null;
                }
                return this.LJIIIIZZ;
            case -19457365:
                if (!key.equals("network_type")) {
                    return null;
                }
                return this.LIZIZ.getStr();
            case 116079:
                if (!key.equals("url")) {
                    return null;
                }
                return this.LIZLLL;
            case 3575610:
                if (!key.equals("type")) {
                    return null;
                }
                return this.LJIIJ.getValue();
            case 154299474:
                if (!key.equals("is_for_main_frame")) {
                    return null;
                }
                return this.LJ;
            case 795307910:
                if (!key.equals("headers")) {
                    return null;
                }
                return this.LJII;
            case 1196184789:
                if (!key.equals("view_url")) {
                    return null;
                }
                return this.LIZJ;
            default:
                return null;
        }
    }

    public ArgusWebResourceRequestParams(String str, WebResourceRequest webResourceRequest, ArgusRequestNetworkType networkType) {
        String strValueOf;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String method;
        Map<String, String> requestHeaders;
        Object objCreateFailure;
        Uri url;
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.LIZIZ = networkType;
        int i = Build.VERSION.SDK_INT;
        if (str == null) {
            if (webResourceRequest != null) {
                url = webResourceRequest.getUrl();
            } else {
                url = null;
            }
            strValueOf = String.valueOf(url);
        } else {
            strValueOf = str;
        }
        this.LIZLLL = strValueOf;
        if (webResourceRequest != null) {
            boolValueOf = Boolean.valueOf(webResourceRequest.isForMainFrame());
        } else {
            boolValueOf = null;
        }
        this.LJ = boolValueOf;
        if (i >= 24 && webResourceRequest != null) {
            boolValueOf2 = Boolean.valueOf(webResourceRequest.isRedirect());
        } else {
            boolValueOf2 = null;
        }
        this.LJFF = boolValueOf2;
        if (webResourceRequest != null) {
            method = webResourceRequest.getMethod();
        } else {
            method = null;
        }
        this.LJI = method;
        if (webResourceRequest != null) {
            requestHeaders = webResourceRequest.getRequestHeaders();
        } else {
            requestHeaders = null;
        }
        this.LJII = requestHeaders;
        try {
            objCreateFailure = new URI(str).getHost();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.api.par2.ArgusWebResourceRequestParams", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.LJIIIIZZ = (String) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 156));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 155));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS207S1100000_31(str, this, 12));
    }
}
