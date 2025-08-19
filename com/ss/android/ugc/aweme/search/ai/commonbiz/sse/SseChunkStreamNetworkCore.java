package com.ss.android.ugc.aweme.search.ai.commonbiz.sse;

import X.AbstractC1184590gp4;
import X.C085R;
import X.C0Z0P;
import X.C0Z16;
import X.C0Z4L;
import X.C1184690gpE;
import X.C1184710gpG;
import X.C1184720gpH;
import X.C1196770h8i;
import X.C1196960h91;
import X.C1196980h93;
import X.C1197020h97;
import X.C1197160h9L;
import X.C1894850zIe;
import X.C1IR8;
import X.C3269018m;
import X.InterfaceC1183870gnu;
import X.InterfaceC1184650gpA;
import X.InterfaceC1197080h9D;
import X.InterfaceC535040Krr;
import X.InterfaceC896750Yzu;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1S0510000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SseChunkStreamNetworkCore<T extends C1IR8> extends AbstractC1184590gp4<T> {
    public static final Gson LJIJJLI = GsonHolder.LIZIZ().getGson();
    public final boolean LJFF;
    public final C1196770h8i<C1184710gpG<T>> LJI;
    public final C1196770h8i<C0Z16> LJII;
    public final C1196770h8i<C0Z16> LJIIIIZZ;
    public final Set<C085R<C1184720gpH<T>>> LJIIIZ;
    public RequestType LJIIJ;
    public Map<String, Object> LJIIJJI;
    public C0Z0P LJIIL;
    public Set<? extends C0Z4L> LJIILIIL;
    public Map<Executor, ? extends Set<InterfaceC1184650gpA>> LJIILJJIL;
    public Set<? extends InterfaceC1183870gnu> LJIILL;
    public InterfaceC1197080h9D<?> LJIILLIIL;
    public final boolean LJIIZILJ;
    public Function3<? super Integer, ? super Long, ? super Integer, Unit> LJIJ;
    public int LJIJI;
    public C1196980h93 LJIJJ;

    @Override // X.AbstractC1184590gp4
    public final void LJ(C0Z16 networkState) {
        String str;
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        if (networkState.LIZIZ == LoadState.START) {
            Map<String, Object> map = networkState.LIZLLL;
            Object obj = null;
            if (map != null) {
                obj = map.get("next_key");
            }
            if ((obj instanceof String) && (str = (String) obj) != null && str.length() > 0) {
                return;
            }
        }
        this.LIZLLL.LJIIIIZZ(networkState);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        if (r1 != false) goto L23;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0h9F, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.common.utility.NetworkUtils.NetworkType r6) {
        /*
            r5 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "core onChange: "
            r1.append(r0)
            r4 = 0
            if (r6 == 0) goto L71
            boolean r0 = r6.isAvailable()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L14:
            r1.append(r0)
            java.lang.String r0 = ", sseDataCallback: "
            r1.append(r0)
            X.0h93 r0 = r5.LJIJJ
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0h93 r3 = r5.LJIJJ
            if (r3 == 0) goto L56
            boolean r0 = r3.LIZJ()
            if (r0 != 0) goto L56
            r2 = 1
            if (r6 == 0) goto L6f
            boolean r0 = r6.isAvailable()
            if (r0 != r2) goto L6f
            r1 = 1
        L38:
            boolean r0 = r3.LJIJ
            if (r1 == r0) goto L5b
            r3.LJIJ = r1
            if (r1 == 0) goto L5e
            boolean r0 = r3.LJIJI
            if (r0 == 0) goto L4d
            boolean r0 = r3.LIZLLL()
            if (r0 == 0) goto L57
            r3.LJII(r2)
        L4d:
            X.0h9F r0 = r3.LJIJJLI
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZ(r0)
            r3.LJIJJLI = r4
        L56:
            return
        L57:
            r3.LJI(r4)
            goto L4d
        L5b:
            if (r1 == 0) goto L5e
            goto L4d
        L5e:
            int r0 = r3.LJFF
            if (r0 != 0) goto L56
            X.0h9F r2 = new X.0h9F
            r2.<init>()
            r3.LJIJJLI = r2
            r0 = 30000(0x7530, double:1.4822E-319)
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZJ(r0, r2)
            return
        L6f:
            r1 = 0
            goto L38
        L71:
            r0 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore.LJII(com.bytedance.common.utility.NetworkUtils$NetworkType):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SseChunkStreamNetworkCore(InterfaceC896750Yzu api, boolean z) {
        super(api, ResponseType.CHUNK_STREAM);
        Intrinsics.checkNotNullParameter(api, "api");
        this.LJFF = z;
        this.LJI = new C1196770h8i<>();
        this.LJII = new C1196770h8i<>();
        this.LJIIIIZZ = new C1196770h8i<>();
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIZILJ = C3269018m.LIZ;
        this.LJIJI = -1;
    }

    @Override // X.InterfaceC1184600gp5
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, final Observer<C1184720gpH<T>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (observer instanceof C085R) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0h9H
                public final /* synthetic */ SseChunkStreamNetworkCore<T> a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LJIIIZ.remove(observer);
                }

                {
                    this.a = this;
                }
            });
            this.LJIIIZ.add(observer);
        } else {
            this.LJI.LIZ(lifecycleOwner, observer);
        }
    }

    public final void LJI(Map<Executor, ? extends Set<InterfaceC1184650gpA>> map, RequestType requestType, Object obj, Map<String, Object> map2) {
        if (map != null) {
            Set set = (Set) ((LinkedHashMap) map).get(Task.BACKGROUND_EXECUTOR);
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1184650gpA) it.next()).LIZIZ(requestType, this.LIZIZ, obj, map2);
                }
            }
            Set set2 = (Set) ((LinkedHashMap) map).get(Task.UI_THREAD_EXECUTOR);
            if (set2 != null) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1184650gpA) it2.next()).LIZIZ(requestType, this.LIZIZ, obj, map2);
                }
            }
        }
    }

    public final void LJIIIIZZ(int i, String searchDupKey, Map<Executor, ? extends Set<InterfaceC1184650gpA>> responseHandlers, HashSet<C0Z4L> paramInterceptors, HashSet<InterfaceC1183870gnu> requestTaskPrefetchers) {
        Intrinsics.checkNotNullParameter(searchDupKey, "searchDupKey");
        Intrinsics.checkNotNullParameter(responseHandlers, "responseHandlers");
        Intrinsics.checkNotNullParameter(paramInterceptors, "paramInterceptors");
        Intrinsics.checkNotNullParameter(requestTaskPrefetchers, "requestTaskPrefetchers");
        try {
            InterfaceC1197080h9D<?> interfaceC1197080h9DLIZJ = C1197020h97.LIZJ(searchDupKey);
            if (interfaceC1197080h9DLIZJ == null) {
                CachalotALog.LJ("SseChunkStreamCore", "restoreLastRequest: fail, last core is null");
                return;
            }
            this.LJIILLIIL = interfaceC1197080h9DLIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restoreLastRequest: begin restore token=");
            sb.append(searchDupKey);
            CachalotALog.LJ("SseChunkStreamCore", StringBuilderCache.release(sb));
            Object objLIZLLL = interfaceC1197080h9DLIZJ.LIZLLL();
            Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type kotlin.Triple<bolts.Task<*>, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResultExtra, bolts.CancellationTokenSource?>");
            Triple triple = (Triple) objLIZLLL;
            Task<?> task = (Task) triple.getFirst();
            C1184690gpE c1184690gpE = (C1184690gpE) triple.getSecond();
            C1894850zIe c1894850zIe = (C1894850zIe) triple.getThird();
            Map<String, Object> map = c1184690gpE.LIZ;
            RequestType requestType = RequestType.REFRESH;
            this.LJIJI = i;
            this.LJIIJ = requestType;
            this.LJIIJJI = map;
            this.LJIIL = c1184690gpE.LIZIZ;
            this.LJIILIIL = paramInterceptors;
            this.LJIILJJIL = responseHandlers;
            this.LJIILL = requestTaskPrefetchers;
            C1196980h93 c1196980h93 = new C1196980h93(this, requestType, this.LIZIZ, map, responseHandlers, 0, "", this.LJFF, null);
            c1196980h93.LJIIJ = c1184690gpE;
            c1196980h93.LJIIL = task;
            c1196980h93.LJIIJJI = c1894850zIe;
            this.LJIJJ = c1196980h93;
            C1197160h9L c1197160h9LLIZ = C1196960h91.LIZ(searchDupKey);
            if (c1197160h9LLIZ != null) {
                c1196980h93.LJI = c1197160h9LLIZ.LIZ;
                c1196980h93.LJIIIIZZ = c1197160h9LLIZ.LIZIZ;
                c1196980h93.LJIILLIIL = c1197160h9LLIZ.LIZJ;
                c1196980h93.LJIIIZ = true;
                c1196980h93.LJII(false);
                return;
            }
            interfaceC1197080h9DLIZJ.LIZJ((InterfaceC535040Krr) new ALambdaS1S0510000_26((Map) responseHandlers, (Map<Executor, ? extends Set<InterfaceC1184650gpA>>) c1196980h93, (C1196980h93) false, (boolean) requestType, (RequestType) this, (Map) map, (Map<String, Object>) 2).invoke(task), false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("restoreLastRequest: call back= ");
            sb2.append(this.LJIJJ);
            StringBuilderCache.release(sb2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.sse.SseChunkStreamNetworkCore", "restoreLastRequest", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJFF(final com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore r26, final com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r27, java.util.Map r28, final X.C0Z0P r29, java.util.Set r30, final java.util.Map r31, java.util.Set r32, boolean r33, int r34, java.lang.String r35, java.util.Map r36, boolean r37, X.AbstractC1197040h99 r38, int r39) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore.LJFF(com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, java.util.Map, X.0Z0P, java.util.Set, java.util.Map, java.util.Set, boolean, int, java.lang.String, java.util.Map, boolean, X.0h99, int):kotlin.Pair");
    }
}
