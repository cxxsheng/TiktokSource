package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import X.AbstractC1172400gVP;
import X.AbstractC1184590gp4;
import X.AbstractC1184630gp8;
import X.C0Z0P;
import X.C0Z16;
import X.C0ZHL;
import X.C0ZHU;
import X.C0ZHZ;
import X.C1172020gUn;
import X.C1172030gUo;
import X.C1172270gVC;
import X.C1183890gnw;
import X.C1184670gpC;
import X.C1184720gpH;
import X.C1894850zIe;
import X.C898510Z6o;
import X.InterfaceC1183870gnu;
import X.InterfaceC896750Yzu;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamNetworkTaskScheduleRefactorExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchPrefetchLocalToastExp;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchEventExperiment;
import com.ss.android.ugc.aweme.search.components.event.VerticalSearchMonitorEvent;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class CachalotRefactorNetworkModule extends AbstractC1184630gp8<C898510Z6o> implements InterfaceC1183870gnu {
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9527m;
    public final ResponseType n;
    public String o;
    public final C1184670gpC p;
    public final AbstractC1184590gp4 q;

    @Override // X.AbstractC1184630gp8, X.C0Z10
    public final void LLJJJIL() {
        this.o = null;
    }

    @Override // X.AbstractC1184630gp8, X.C0Z10
    public final String LLLLIIIILLL() {
        return this.f9527m;
    }

    @Override // X.AbstractC1184630gp8, X.C0Z10
    public final String m0() {
        return this.l;
    }

    @Override // X.C0Z4H
    public final void cancelAll() {
        this.q.cancel();
        this.p.LIZLLL();
    }

    @Override // X.AbstractC1184630gp8
    public final void I0(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.o = path;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.i.add(this);
        SearchParamsRefactorHelper.LIZIZ(this.k);
        this.k.LIZIZ();
    }

    @Override // X.C0Z4H
    public final void LJJIIZI(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ResponseType responseType = this.n;
        if (responseType == ResponseType.COMMON) {
            this.p.LIZJ(lifecycleOwner, observer);
        } else {
            if (responseType != ResponseType.CHUNK_STREAM) {
                return;
            }
            this.p.LIZJ(lifecycleOwner, observer);
            this.q.LIZJ(lifecycleOwner, observer);
        }
    }

    @Override // X.C0Z4H
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, Observer<C1184720gpH<C898510Z6o>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ResponseType responseType = this.n;
        if (responseType == ResponseType.COMMON) {
            this.p.LJJJJJ(lifecycleOwner, observer);
        } else {
            if (responseType != ResponseType.CHUNK_STREAM) {
                return;
            }
            this.p.LJJJJJ(lifecycleOwner, observer);
            this.q.LJJJJJ(lifecycleOwner, observer);
        }
    }

    @Override // X.AbstractC1184630gp8, X.C0Z4H
    public final void LLLLZLLIL(C1172020gUn requestEnv, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        if (((Boolean) LoadMoreCheckRefresh.LIZ.getValue()).booleanValue() && this.e) {
            return;
        }
        super.LLLLZLLIL(requestEnv, params);
    }

    @Override // X.AbstractC1184630gp8, X.C0Z4H
    public final Pair<Task<?>, C1894850zIe> LLLZLZ(RequestType requestType, Map<String, Object> params, C1172020gUn requestEnv) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        this.g = true;
        C1172030gUo c1172030gUoLIZIZ = requestEnv.LIZIZ(requestEnv.LIZ);
        SearchParamsRefactorHelper.LIZ(c1172030gUoLIZIZ, requestType, B0());
        C1172020gUn c1172020gUnLIZIZ = c1172030gUoLIZIZ.LIZIZ();
        Map mapLIZ = this.k.LIZ(c1172020gUnLIZIZ);
        Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ);
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            mutableMap.put(entry.getKey(), entry.getValue());
        }
        Pair<Task<?>, C1894850zIe> pairLJFF = this.p.LJFF(requestType, mutableMap, new C0Z0P(c1172020gUnLIZIZ, mapLIZ), SetsKt__SetsKt.emptySet(), this.h, this.i);
        C1894850zIe second = pairLJFF.getSecond();
        if (second != null) {
            second.LIZ().LIZIZ(new Runnable() { // from class: X.0gnv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g = false;
                }
            });
        }
        return pairLJFF;
    }

    @Override // X.InterfaceC1183870gnu
    public final AbstractC1172400gVP<?> LLLJ(RequestType requestType, Map<String, ? extends Object> params, C0Z0P c0z0p) throws JSONException {
        String str;
        PageConfig pageConfig;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (c0z0p != null && c0z0p.LIZ.LJII == NewRequestType.FIRST_BRUSH) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
                str = "";
            }
            SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
            Map<String, String> params2 = c0z0p.LIZIZ;
            Intrinsics.checkNotNullParameter(params2, "params");
            String str2 = params2.get("keyword");
            String str3 = params2.get("search_source");
            if (str2 == null) {
                CachalotALog.LIZJ("SearchFeedPrefetcher", "popByParams prefetchContext not found, keyword is null", null);
            } else {
                if (str3 == null) {
                    CachalotALog.LIZJ("SearchFeedPrefetcher", "popByParams prefetchContext not found, searchSource is null", null);
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try popByParams, scene: ");
                sb.append(str);
                sb.append(", keyword: ");
                sb.append(str2);
                sb.append(", searchSource: ");
                sb.append(str3);
                CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb));
                AbstractC1172400gVP<?> abstractC1172400gVPRemove = SearchFeedPrefetcher.LJ.remove(SearchFeedPrefetcher.LIZ(str, str2, str3));
                if (abstractC1172400gVPRemove == null) {
                    CachalotALog.LJ("SearchFeedPrefetcher", "popByParams prefetchContext not found");
                    if (SearchPrefetchLocalToastExp.LIZ()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "无预取缓存", 0));
                        return null;
                    }
                } else {
                    C1172270gVC c1172270gVCLIZIZ = abstractC1172400gVPRemove.LIZIZ(params2);
                    if (!c1172270gVCLIZIZ.LIZ.isEmpty()) {
                        CachalotALog.LJ("SearchFeedPrefetcher", "popByParams prefetchContext failed, params are different");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("_popByParams");
                        SearchFeedPrefetcher.LJFF(StringBuilderCache.release(sb2), str2, str3, c1172270gVCLIZIZ);
                        abstractC1172400gVPRemove.LJFF("timeout");
                        if (SearchPrefetchLocalToastExp.LIZ()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "预取缓存失效，参数存在diff", 0));
                            return null;
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("popByParams prefetchContext success, predictId: ");
                        sb3.append(abstractC1172400gVPRemove.LJFF);
                        CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb3));
                        abstractC1172400gVPRemove.LJIILIIL = true;
                        abstractC1172400gVPRemove.LJ();
                        if (SearchPrefetchLocalToastExp.LIZ()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "预取缓存成功", 0));
                        }
                        return abstractC1172400gVPRemove;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Yzu, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotRefactorNetworkModule$chunkStreamNetworkCore$1$chunkNetworkApi$1] */
    public CachalotRefactorNetworkModule(String path, String streamPath, ResponseType responseType, boolean z) {
        AbstractC1184590gp4 chunkStreamNetworkCore;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(streamPath, "streamPath");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.l = path;
        this.f9527m = streamPath;
        this.n = responseType;
        this.p = new C1184670gpC(new InterfaceC896750Yzu() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotRefactorNetworkModule$networkCore$1
            @Override // X.InterfaceC896750Yzu
            public final Pair<Task<Object>, C1183890gnw> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p) {
                String str;
                String path2;
                C1172020gUn c1172020gUn;
                C1172020gUn c1172020gUn2;
                VerticalSearchMonitorEvent verticalSearchMonitorEvent;
                String str2;
                String str3;
                PageConfig pageConfig;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(params, "params");
                FragmentActivity fragmentActivity = null;
                if (requestType == RequestType.LOAD_MORE && !TextUtils.isEmpty(this.LIZ.o)) {
                    path2 = this.LIZ.o;
                    Intrinsics.checkNotNull(path2);
                } else {
                    if (c0z0p != null && (c1172020gUn2 = c0z0p.LIZ) != null) {
                        str = c1172020gUn2.LJIIIIZZ;
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str) || c0z0p == null || (c1172020gUn = c0z0p.LIZ) == null || (path2 = c1172020gUn.LJIIIIZZ) == null) {
                        path2 = this.LIZ.l;
                    }
                }
                if (MonitorSearchEventExperiment.LIZIZ) {
                    C0ZHL c0zhlB0 = this.LIZ.B0();
                    if (c0zhlB0 != null) {
                        fragmentActivity = c0zhlB0.LIZJ;
                    }
                    C0ZHZ c0zhzLIZ = C0ZHU.LIZ(fragmentActivity);
                    if (c0zhzLIZ != null && (verticalSearchMonitorEvent = c0zhzLIZ.a) != null) {
                        verticalSearchMonitorEvent.LJJJJI("start_request");
                        C0ZHL c0zhlB02 = this.LIZ.B0();
                        if (c0zhlB02 == null || (pageConfig = c0zhlB02.LJ) == null || (str2 = pageConfig.LIZ) == null) {
                            str2 = "";
                        }
                        verticalSearchMonitorEvent.LJJJJJ(str2);
                        Intrinsics.checkNotNullParameter(path2, "path");
                        verticalSearchMonitorEvent.LJJI("network_path", path2);
                        if (requestType == RequestType.REFRESH) {
                            str3 = "refresh";
                        } else {
                            str3 = "load_more";
                        }
                        verticalSearchMonitorEvent.LJJJJIZL(str3);
                        verticalSearchMonitorEvent.post();
                    }
                }
                C1183890gnw c1183890gnw = new C1183890gnw();
                c1183890gnw.LIZ = System.currentTimeMillis();
                Intrinsics.checkNotNull(c0z0p);
                Task taskLJI = SearchNiceRequestTools.LJI(path2, c0z0p.LIZIZ, false, new ALambdaS905S0100000_21(c1183890gnw, 105), 8);
                Intrinsics.checkNotNull(taskLJI, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                return new Pair<>(taskLJI, c1183890gnw);
            }
        }, z);
        ?? r1 = new InterfaceC896750Yzu() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotRefactorNetworkModule$chunkStreamNetworkCore$1$chunkNetworkApi$1
            @Override // X.InterfaceC896750Yzu
            public final Pair<Task<Object>, C1183890gnw> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p) {
                String str;
                C1172020gUn c1172020gUn;
                C1172020gUn c1172020gUn2;
                FragmentActivity fragmentActivity;
                VerticalSearchMonitorEvent verticalSearchMonitorEvent;
                String str2;
                String str3;
                PageConfig pageConfig;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(params, "params");
                String str4 = null;
                if (MonitorSearchEventExperiment.LIZIZ) {
                    C0ZHL c0zhlB0 = this.LIZ.B0();
                    if (c0zhlB0 != null) {
                        fragmentActivity = c0zhlB0.LIZJ;
                    } else {
                        fragmentActivity = null;
                    }
                    C0ZHZ c0zhzLIZ = C0ZHU.LIZ(fragmentActivity);
                    if (c0zhzLIZ != null && (verticalSearchMonitorEvent = c0zhzLIZ.a) != null) {
                        verticalSearchMonitorEvent.LJJJJI("start_request");
                        C0ZHL c0zhlB02 = this.LIZ.B0();
                        if (c0zhlB02 == null || (pageConfig = c0zhlB02.LJ) == null || (str2 = pageConfig.LIZ) == null) {
                            str2 = "";
                        }
                        verticalSearchMonitorEvent.LJJJJJ(str2);
                        String path2 = this.LIZ.f9527m;
                        Intrinsics.checkNotNullParameter(path2, "path");
                        verticalSearchMonitorEvent.LJJI("network_path", path2);
                        if (requestType == RequestType.REFRESH) {
                            str3 = "refresh";
                        } else {
                            str3 = "load_more";
                        }
                        verticalSearchMonitorEvent.LJJJJIZL(str3);
                        verticalSearchMonitorEvent.post();
                    }
                }
                C1183890gnw c1183890gnw = new C1183890gnw();
                c1183890gnw.LIZ = System.currentTimeMillis();
                if (c0z0p != null && (c1172020gUn2 = c0z0p.LIZ) != null) {
                    str4 = c1172020gUn2.LJIIIIZZ;
                }
                if (TextUtils.isEmpty(str4) || c0z0p == null || (c1172020gUn = c0z0p.LIZ) == null || (str = c1172020gUn.LJIIIIZZ) == null) {
                    str = this.LIZ.f9527m;
                }
                Intrinsics.checkNotNull(c0z0p);
                Task taskLJI = SearchNiceRequestTools.LJI(str, c0z0p.LIZIZ, true, new ALambdaS905S0100000_21(c1183890gnw, 104), 8);
                Intrinsics.checkNotNull(taskLJI, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                return new Pair<>(taskLJI, c1183890gnw);
            }
        };
        if (((Boolean) ChunkStreamNetworkTaskScheduleRefactorExp.LIZ.getValue()).booleanValue()) {
            chunkStreamNetworkCore = new ChunkStreamNetworkCoreNew(r1);
        } else {
            chunkStreamNetworkCore = new ChunkStreamNetworkCore(r1);
        }
        this.q = chunkStreamNetworkCore;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e9  */
    @Override // X.AbstractC1184630gp8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bolts.Task<?> J0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r26, java.util.Map<java.lang.String, java.lang.Object> r27, X.C1172020gUn r28, com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r29) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotRefactorNetworkModule.J0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, java.util.Map, X.0gUn, com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent):bolts.Task");
    }
}
