package com.ss.android.ugc.aweme.interceptor;

import X.C1002310c54;
import X.C1902970zVk;
import X.C908903a8;
import X.InterfaceC1523450pdc;
import X.InterfaceC1533830puM;
import X.InterfaceC320040CZr;
import X.InterfaceC909103aA;
import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.interceptor.ForestInterceptor;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS1016S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PrefetchInterceptorServiceImpl implements IPrefetchInterceptorService, InterfaceC1523450pdc {
    public static volatile PrefetchInterceptorServiceImpl LJ;
    public final long LIZ;
    public final Map<String, InterfaceC909103aA> LIZIZ = new LinkedHashMap();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((PrefetchInterceptorServiceImpl$prefetchConfigs$2) new Function0<PrefetchInterceptorConfigs>() { // from class: com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorServiceImpl$prefetchConfigs$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PrefetchInterceptorConfigs invoke() {
            PrefetchInterceptorConfigs prefetchInterceptorConfigs = LocalLifePrefetchOptAB.LIZ;
            PrefetchInterceptorConfigs prefetchInterceptorConfigs2 = (PrefetchInterceptorConfigs) LocalLifePrefetchOptAB.LIZIZ.getValue();
            if (prefetchInterceptorConfigs2 == null) {
                return LocalLifePrefetchOptAB.LIZ;
            }
            return prefetchInterceptorConfigs2;
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(558));

    public static PrefetchInterceptorServiceImpl LIZLLL() {
        if (LJ == null) {
            synchronized (PrefetchInterceptorServiceImpl.class) {
                if (LJ == null) {
                    LJ = new PrefetchInterceptorServiceImpl();
                }
            }
        }
        return LJ;
    }

    public final PrefetchInterceptorConfigs LJ() {
        return (PrefetchInterceptorConfigs) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.interceptor.IPrefetchInterceptorService
    public final boolean enable() {
        return LJ().LIZJ();
    }

    public PrefetchInterceptorServiceImpl() {
        if (enable()) {
            this.LIZ = System.currentTimeMillis();
            ALog.d("PrefetchInterceptor", "===>PoiGeckoPrefetchInterceptorTask start");
            Cube.LIZIZ = this;
            LocalLifeService.LIZIZ().LJIIIIZZ();
            C1902970zVk.LIZ.LIZ(new ALambdaS1016S0100000_31(this, 2));
            GlobalInterceptor.INSTANCE.registerHook(new ForestInterceptor() { // from class: X.0pdk
                @Override // com.bytedance.forest.interceptor.ForestInterceptor
                public final void onRequestCreated(Request request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    if (request.isPreload() && this.LIZ.LIZ(request.getUrl(), request.getGeckoModel(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "forest")))) {
                        request.getFetcherSequence().clear();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("===>url: ");
                        sb.append(request.getUrl());
                        sb.append(" is intercepted");
                        ALog.w("PrefetchInterceptor", StringBuilderCache.release(sb));
                    }
                }
            });
            return;
        }
        ALog.d("PrefetchInterceptor", "===>PoiGeckoPrefetchInterceptorTask not enable");
    }

    @Override // com.ss.android.ugc.aweme.interceptor.IPrefetchInterceptorService
    public final void LIZIZ(C908903a8 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        synchronized (this.LIZIZ) {
            this.LIZIZ.put("life_service_use_interval", interceptor);
        }
    }

    public static GeckoModel LJFF(String schema) {
        String strLIZJ;
        String path;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        String queryParameter = uri.getQueryParameter("surl");
        if (queryParameter != null && (path = Uri.parse(queryParameter).getPath()) != null) {
            GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(queryParameter, GeckoXAdapter.Companion.getPrefixAsGeckoCDN(path));
            if (channelBundleByPrefix != null) {
                return channelBundleByPrefix;
            }
        }
        InterfaceC1533830puM interfaceC1533830puM = (InterfaceC1533830puM) ServiceManager.get().getService(InterfaceC1533830puM.class);
        String str = "";
        if (interfaceC1533830puM == null || (strLIZJ = interfaceC1533830puM.LIZJ()) == null) {
            strLIZJ = "";
        }
        String queryParameter2 = uri.getQueryParameter("channel");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("bundle");
        if (queryParameter3 != null) {
            str = queryParameter3;
        }
        return new GeckoModel(strLIZJ, queryParameter2, str);
    }

    @Override // X.InterfaceC1523450pdc
    public final boolean LIZJ(String schema, GeckoModel geckoModel) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return LIZ(schema, geckoModel, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "cube")));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0097, code lost:
    
        if (r0.intercept(r8, r1) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a5, code lost:
    
        if (LJ().LIZLLL() != false) goto L30;
     */
    @Override // com.ss.android.ugc.aweme.interceptor.IPrefetchInterceptorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r8, com.bytedance.forest.model.GeckoModel r9, java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            r7 = this;
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = ".json"
            r2 = 0
            r3 = 2
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r0, r2, r3, r1)
            r5 = 1
            if (r0 == 0) goto L32
            java.lang.String r0 = ".mp4"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r0, r2, r3, r1)
            if (r0 != 0) goto L32
            r0 = 0
        L1a:
            java.lang.String r4 = "PrefetchInterceptor"
            if (r0 != 0) goto L34
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "===>no need intercept, schema: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r4, r0)
            return r2
        L32:
            r0 = 1
            goto L1a
        L34:
            java.util.Map<java.lang.String, X.03aA> r6 = r7.LIZIZ
            boolean r0 = r7.enable()
            if (r0 == 0) goto Ld8
            com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorConfigs r0 = r7.LJ()
            boolean r0 = r0.LJ()
            if (r0 != 0) goto L99
            com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorConfigs r0 = r7.LJ()
            java.util.List r0 = r0.LJI()
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto Ld8
            com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorConfigs r0 = r7.LJ()
            java.util.List r0 = r0.LIZIZ()
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto L99
            if (r9 != 0) goto La8
            LJFF(r8)
        L67:
            com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorConfigs r0 = r7.LJ()
            kotlin.Lazy r0 = r0.LJII
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r1)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L9d
            java.lang.Object r3 = r0.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r0.getSecond()
            java.util.Map r1 = (java.util.Map) r1
            if (r6 == 0) goto Lbd
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6
            java.lang.Object r0 = r6.get(r3)
            X.03aA r0 = (X.InterfaceC909103aA) r0
            if (r0 == 0) goto Lbd
            boolean r0 = r0.intercept(r8, r1)
            if (r0 == 0) goto Ld8
        L99:
            r7.LJII(r5, r8, r9, r10)
            return r5
        L9d:
            com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorConfigs r0 = r7.LJ()
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto Ld8
            goto L99
        La8:
            java.lang.String r1 = r9.getChannel()
            if (r1 == 0) goto L67
            com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorConfigs r0 = r7.LJ()
            java.util.List r0 = r0.LIZ()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L67
            goto L99
        Lbd:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "intercept strategy:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " is null,schema:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r4, r0)
        Ld8:
            r7.LJII(r2, r8, r9, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorServiceImpl.LIZ(java.lang.String, com.bytedance.forest.model.GeckoModel, java.util.Map):boolean");
    }

    public final void LJII(boolean z, String str, GeckoModel geckoModel, Map<String, String> map) {
        if (geckoModel == null) {
            try {
                geckoModel = LJFF(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int2.PrefetchInterceptorServiceImpl", "sendPrefetchLog", "java/lang/Throwable", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(th);
                return;
            }
        }
        LJI(str, geckoModel.getAccessKey(), z, map, geckoModel.getChannel(), geckoModel.getBundle());
    }

    public final void LJI(String str, String str2, boolean z, Map map, String str3, String str4) {
        List<Fragment> fragments;
        int size;
        Fragment fragment;
        String simpleName;
        String string;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (!((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            return;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        String simpleName2 = null;
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            fragments = supportFragmentManager.getFragments();
        } else {
            fragments = null;
        }
        if (fragments != null) {
            size = fragments.size();
        } else {
            size = 0;
        }
        if (size > 0 && fragments != null) {
            fragment = fragments.get(fragments.size() - 1);
        } else {
            fragment = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (fragment instanceof InterfaceC320040CZr) {
            for (Map.Entry<String, Object> entry : ((InterfaceC320040CZr) fragment).getPageInfo().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                linkedHashMap.put(key, string);
            }
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("intercept", String.valueOf(z));
        if (topActivity != null) {
            simpleName = topActivity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        pairArr[1] = TuplesKt.to("activity", simpleName);
        if (fragment != null) {
            simpleName2 = fragment.getClass().getSimpleName();
        }
        pairArr[2] = TuplesKt.to("fragment", simpleName2);
        pairArr[3] = TuplesKt.to("schema", str);
        pairArr[4] = TuplesKt.to("accessKey", str2);
        pairArr[5] = TuplesKt.to("channel", str3);
        pairArr[6] = TuplesKt.to("bundle", str4);
        pairArr[7] = TuplesKt.to("boot_finish_interval", String.valueOf((System.currentTimeMillis() - this.LIZ) / 1000));
        C1002310c54.LIZJ("life_service_gecko_prefetch", MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(pairArr), linkedHashMap));
    }
}
