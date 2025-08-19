package com.bytedance.forest.model;

import X.C1529550pnS;
import android.webkit.WebResourceRequest;
import com.bytedance.forest.pollyfill.NetWorker;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes26.dex */
public class RequestParams {
    public List<? extends FetcherType> LIZ;
    public List<String> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public final Lazy LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public WebResourceRequest LJIILL;
    public NetWorker LJIILLIIL;
    public boolean LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public final Map<String, String> LJIJJ;
    public Set<String> LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public List<String> LJJI;
    public Scene LJJIFFI;
    public String accessKey;
    public String bundle;
    public String channel;
    public boolean checkGeckoFileAvailable;
    public boolean disableBuiltin;
    public boolean disableCdn;
    public boolean disableOffline;
    public Boolean enableCDNCache;
    public Boolean enableMemoryCache;
    public Boolean enableNegotiation;
    public boolean onlyLocal;
    public boolean onlyOnline;

    /* JADX WARN: Multi-variable type inference failed */
    public RequestParams() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final Map<String, Object> LIZIZ() {
        return (Map) this.LJIIJJI.getValue();
    }

    public final boolean LIZ() {
        return this.checkGeckoFileAvailable;
    }

    public final boolean LIZJ() {
        return this.disableBuiltin;
    }

    public final boolean LIZLLL() {
        return this.disableCdn;
    }

    public final boolean LJ() {
        return this.disableOffline;
    }

    public final Boolean LJFF() {
        return this.enableCDNCache;
    }

    public final Boolean LJI() {
        return this.enableMemoryCache;
    }

    public final Boolean LJII() {
        return this.enableNegotiation;
    }

    public final boolean LJIIIZ() {
        return this.onlyLocal;
    }

    public final boolean LJIIJ() {
        return this.onlyOnline;
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String LJIIIIZZ() {
        Object obj = LIZIZ().get("x-forest-injected-ua");
        if (!(obj instanceof String)) {
            obj = null;
        }
        return (String) obj;
    }

    public final void setAccessKey(String str) {
        this.accessKey = str;
    }

    public final void setBundle(String str) {
        this.bundle = str;
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public final void setCheckGeckoFileAvailable(boolean z) {
        this.checkGeckoFileAvailable = z;
    }

    public final void setDisableBuiltin(boolean z) {
        this.disableBuiltin = z;
    }

    public final void setDisableCdn(boolean z) {
        this.disableCdn = z;
    }

    public final void setDisableOffline(boolean z) {
        this.disableOffline = z;
    }

    public final void setEnableCDNCache(Boolean bool) {
        this.enableCDNCache = bool;
    }

    public final void setEnableMemoryCache(Boolean bool) {
        this.enableMemoryCache = bool;
    }

    public final void setEnableNegotiation(Boolean bool) {
        this.enableNegotiation = bool;
    }

    public final void setLoadRetryTimes(int i) {
        this.LJIIIIZZ = i;
    }

    public final void setOnlyLocal(boolean z) {
        this.onlyLocal = z;
    }

    public final void setOnlyOnline(boolean z) {
        this.onlyOnline = z;
    }

    public final void setWaitGeckoUpdate(boolean z) {
        this.LIZJ = z;
    }

    public final void LJIIJJI(String str) {
        if (str == null) {
            str = "";
        }
        LIZIZ().put("x-forest-preload-from", str);
    }

    public RequestParams(Scene scene) {
        this.LJJIFFI = scene;
        NetWorker netWorker = C1529550pnS.LIZ;
        this.LIZ = C1529550pnS.LIZLLL;
        this.accessKey = "";
        this.checkGeckoFileAvailable = true;
        this.LJIIIZ = "";
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(39));
        this.LJIJJ = new LinkedHashMap();
    }

    public RequestParams(RequestParams requestParams, boolean z) {
        this(requestParams.LJJIFFI);
        this.LIZ = requestParams.LIZ;
        this.accessKey = requestParams.accessKey;
        this.channel = requestParams.channel;
        this.bundle = requestParams.bundle;
        this.LIZIZ = requestParams.LIZIZ;
        this.LIZJ = requestParams.LIZJ;
        this.LIZLLL = requestParams.LIZLLL;
        this.LJ = requestParams.LJ;
        this.LJFF = requestParams.LJFF;
        this.checkGeckoFileAvailable = requestParams.checkGeckoFileAvailable;
        this.disableCdn = requestParams.disableCdn;
        this.disableBuiltin = requestParams.disableBuiltin;
        this.disableOffline = requestParams.disableOffline;
        this.LJI = requestParams.LJI;
        this.onlyLocal = requestParams.onlyLocal;
        this.onlyOnline = requestParams.onlyOnline;
        this.LJII = requestParams.LJII;
        this.LJIIIIZZ = requestParams.LJIIIIZZ;
        this.enableNegotiation = requestParams.enableNegotiation;
        this.enableMemoryCache = requestParams.enableMemoryCache;
        this.enableCDNCache = requestParams.enableCDNCache;
        this.LJIIIZ = requestParams.LJIIIZ;
        this.LJIIJ = requestParams.LJIIJ;
        LIZIZ().putAll(requestParams.LIZIZ());
        this.LJIILIIL = requestParams.LJIILIIL;
        this.LJIILJJIL = requestParams.LJIILJJIL;
        this.LJIILL = requestParams.LJIILL;
        this.LJIILLIIL = requestParams.LJIILLIIL;
        this.LJIIZILJ = requestParams.LJIIZILJ;
        this.LJIJ = requestParams.LJIJ;
        this.LJIJI = requestParams.LJIJI;
        this.LJIIL = z;
        this.LJIJJ.putAll(requestParams.LJIJJ);
        this.LJIJJLI = requestParams.LJIJJLI;
        this.LJIL = requestParams.LJIL;
    }

    public /* synthetic */ RequestParams(Scene scene, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Scene.OTHER : scene);
    }
}
