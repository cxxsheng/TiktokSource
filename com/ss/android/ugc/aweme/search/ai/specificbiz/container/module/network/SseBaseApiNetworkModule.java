package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import X.AbstractC1184630gp8;
import X.C0Z0P;
import X.C0Z16;
import X.C0Z4V;
import X.C0Z4X;
import X.C0ZCZ;
import X.C0ZHL;
import X.C1172020gUn;
import X.C1172030gUo;
import X.C1178380gf3;
import X.C1183680gnb;
import X.C1183890gnw;
import X.C1184690gpE;
import X.C1184720gpH;
import X.C1197020h97;
import X.C1197110h9G;
import X.C1197130h9I;
import X.C1200500hEj;
import X.C1205140hMD;
import X.C1894850zIe;
import X.C896600Yzf;
import X.C898510Z6o;
import X.InterfaceC1184650gpA;
import X.InterfaceC1197080h9D;
import X.InterfaceC1197390h9i;
import X.InterfaceC891850Ys0;
import X.InterfaceC896750Yzu;
import X.InterfaceC899940ZCb;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiStopStreamOnDestroyExp;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SseBaseApiNetworkModule extends AbstractC1184630gp8<AiStreamCommandData> implements InterfaceC1197390h9i<AiStreamCommandData> {
    public final NetworkStateManager l;

    /* renamed from: m, reason: collision with root package name */
    public final C1197130h9I f12029m;
    public final SseChunkStreamNetworkCore<AiStreamCommandData> n;

    public SseBaseApiNetworkModule() {
        this(0);
    }

    @Override // X.C0Z4H
    public final void cancelAll() {
        if (!C1197020h97.LIZ(this.n.LJIILLIIL)) {
            this.n.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void onDetach() {
        super.onDetach();
        this.l.unRegisterChangeListener(this.f12029m);
    }

    @Override // X.InterfaceC1197390h9i
    public final void LJIJJ() {
        SseChunkStreamNetworkCore<AiStreamCommandData> sseChunkStreamNetworkCore = this.n;
        C1894850zIe c1894850zIe = sseChunkStreamNetworkCore.LIZJ;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        sseChunkStreamNetworkCore.LIZJ = null;
        InterfaceC1197080h9D<?> interfaceC1197080h9D = this.n.LJIILLIIL;
        if (interfaceC1197080h9D != null) {
            interfaceC1197080h9D.stopStream();
        }
        this.n.LJIILLIIL = null;
    }

    @Override // X.AbstractC1184630gp8, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        InterfaceC1197080h9D<?> interfaceC1197080h9D;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (((Boolean) AiStopStreamOnDestroyExp.LIZ.getValue()).booleanValue() && !C1197020h97.LIZ(this.n.LJIILLIIL) && (interfaceC1197080h9D = this.n.LJIILLIIL) != null) {
            interfaceC1197080h9D.stopStream();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    @Override // X.InterfaceC1197390h9i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore<com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData> r5 = r8.n
            r5.getClass()
            boolean r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiQueryKeepLiveExperiment.LIZ()
            if (r0 == 0) goto La2
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.LJIIJJI
            if (r0 == 0) goto La2
            X.0h9D<?> r3 = r5.LJIILLIIL
            if (r3 == 0) goto La2
            r3.LIZ()
            java.util.Map<java.lang.String, java.lang.Object> r4 = r5.LJIIJJI
            r2 = 0
            if (r4 != 0) goto La3
            java.lang.String r0 = "lastParams"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r4 = r2
        L21:
            r1 = r2
            if (r4 == 0) goto L30
        L24:
            java.lang.String r0 = "search_source"
            java.lang.Object r0 = r4.get(r0)
            if (r0 == 0) goto L30
            java.lang.String r2 = r0.toString()
        L30:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r7 = ""
            r0.append(r7)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.0h93 r6 = r5.LJIJJ
            if (r6 == 0) goto L9a
            boolean r0 = r6.LJIJI
            if (r0 == 0) goto L9a
            boolean r0 = r6.LIZLLL()
            if (r0 == 0) goto L9a
            X.0h9L r5 = new X.0h9L
            java.lang.String r2 = r6.LJI
            java.lang.String r1 = r6.LJIIIIZZ
            if (r1 != 0) goto L5a
            r1 = r7
        L5a:
            java.lang.String r0 = r6.LJIILLIIL
            if (r0 == 0) goto L5f
            r7 = r0
        L5f:
            r5.<init>(r2, r1, r7)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "saveStreamCore:  "
            r1.append(r0)
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SearchStreamSseDataManager"
            X.C1200500hEj.LJII(r0, r1)
            java.util.Map<java.lang.String, java.util.HashMap<java.lang.String, X.0h9L>> r2 = X.C1196960h91.LIZ
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.String r1 = "search_ai"
            java.lang.Object r0 = r2.get(r1)
            if (r0 != 0) goto L95
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.put(r1, r0)
        L95:
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r5)
        L9a:
            X.C1197020h97.LIZJ(r4)
            java.lang.String r0 = "save"
            X.C1197020h97.LIZLLL(r4, r3, r0)
        La2:
            return
        La3:
            java.lang.String r0 = "keyword"
            java.lang.Object r0 = r4.get(r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = r0.toString()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule.LJLJJLL():void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0h9I] */
    public SseBaseApiNetworkModule(int i) {
        ResponseType responseType = ResponseType.CHUNK_STREAM;
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.l = NetworkStateManager.getInstance();
        this.f12029m = new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0h9I
            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            public final void onChange(NetworkUtils.NetworkType networkType) {
                Boolean boolValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("networkStateChangeListener onChange: ");
                if (networkType != null) {
                    boolValueOf = Boolean.valueOf(networkType.isAvailable());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                StringBuilderCache.release(sb);
                this.a.n.LJII(networkType);
            }
        };
        this.n = new SseChunkStreamNetworkCore<>(new InterfaceC896750Yzu() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule$chunkStreamNetworkCore$1
            @Override // X.InterfaceC896750Yzu
            public final Pair<Task<Object>, C1183890gnw> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(params, "params");
                final C1183680gnb c1183680gnb = new C1183680gnb();
                Map<String, String> map = c1183680gnb.LIZLLL;
                for (Map.Entry<String, Object> entry : params.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
                C1183890gnw c1183890gnw = new C1183890gnw();
                c1183890gnw.LIZ = System.currentTimeMillis();
                Task taskLJ = SearchNiceRequestTools.LJ(SearchToken.LIZJ, c1183680gnb, new InterfaceC899940ZCb() { // from class: X.0ZCY
                    @Override // X.InterfaceC899940ZCb
                    public final Map<String, String> LIZ(AbstractSearchRequest<?> request) {
                        C1183680gnb c1183680gnb2;
                        Map<String, String> map2;
                        Intrinsics.checkNotNullParameter(request, "request");
                        if ((request instanceof C1183680gnb) && (map2 = (c1183680gnb2 = (C1183680gnb) request).LIZLLL) != null && !map2.isEmpty()) {
                            return c1183680gnb2.LIZLLL;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC899940ZCb
                    public final Task<?> LIZIZ(Map<String, String> requestParamMap) {
                        Intrinsics.checkNotNullParameter(requestParamMap, "requestParamMap");
                        if (c1183680gnb instanceof C1183680gnb) {
                            Task<?> taskLIZIZ = SearchAiApi.LIZIZ(requestParamMap);
                            Intrinsics.checkNotNull(taskLIZIZ, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                            return taskLIZIZ;
                        }
                        return null;
                    }
                }, new ALambdaS244S0300000_21(c1183890gnw, c0z0p, this.LIZ, 15));
                Intrinsics.checkNotNull(taskLJ, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                return new Pair<>(taskLJ, c1183890gnw);
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (C0ZCZ.LIZ(moduleContext.LJ.LIZ)) {
            SearchParamsRefactorHelper.LIZIZ(this.k);
        }
        this.k.LIZIZ();
        this.l.registerChangeListener(this.f12029m);
        this.n.LJIJ = new ALambdaS1012S0100000_26(moduleContext, 10);
    }

    @Override // X.InterfaceC1197390h9i
    public final ConcurrentLinkedDeque<C1197110h9G<AiStreamCommandData>> LJL(String searchDupKey) {
        AiStreamCommandData aiStreamCommandData;
        Set set;
        final Set set2;
        Intrinsics.checkNotNullParameter(searchDupKey, "searchDupKey");
        final SseChunkStreamNetworkCore<AiStreamCommandData> sseChunkStreamNetworkCore = this.n;
        Map<Executor, Set<InterfaceC1184650gpA>> map = this.h;
        sseChunkStreamNetworkCore.getClass();
        try {
            InterfaceC1197080h9D interfaceC1197080h9DLIZIZ = C1197020h97.LIZIZ(searchDupKey);
            if (interfaceC1197080h9DLIZIZ == null) {
                return null;
            }
            ConcurrentLinkedDeque<C1197110h9G<AiStreamCommandData>> concurrentLinkedDequeLJ = interfaceC1197080h9DLIZIZ.LJ();
            Object objLIZLLL = interfaceC1197080h9DLIZIZ.LIZLLL();
            Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type kotlin.Triple<bolts.Task<*>, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResultExtra, bolts.CancellationTokenSource?>");
            Triple triple = (Triple) objLIZLLL;
            Task task = (Task) triple.getFirst();
            C1184690gpE c1184690gpE = (C1184690gpE) triple.getSecond();
            final Map<String, Object> map2 = c1184690gpE.LIZ;
            final RequestType requestType = RequestType.REFRESH;
            if (concurrentLinkedDequeLJ != null) {
                Iterator<C1197110h9G<AiStreamCommandData>> it = concurrentLinkedDequeLJ.iterator();
                final int i = 0;
                while (it.hasNext()) {
                    C1197110h9G<AiStreamCommandData> next = it.next();
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    sseChunkStreamNetworkCore.LJI(map, requestType, result, map2);
                    if (!Intrinsics.areEqual(next.LIZIZ, "done")) {
                        AiStreamCommandData aiStreamCommandData2 = next.LIZJ;
                        if (aiStreamCommandData2 instanceof AiStreamCommandData) {
                            aiStreamCommandData = aiStreamCommandData2;
                        } else {
                            aiStreamCommandData = null;
                        }
                        if (aiStreamCommandData != null) {
                            if (map != null) {
                                set = (Set) ((LinkedHashMap) map).get(Task.BACKGROUND_EXECUTOR);
                            } else {
                                set = null;
                            }
                            if (set != null) {
                                Iterator it2 = set.iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC1184650gpA) it2.next()).LIZIZ(requestType, sseChunkStreamNetworkCore.LIZIZ, aiStreamCommandData, c1184690gpE.LIZ);
                                }
                            }
                            if (map != null) {
                                set2 = (Set) ((LinkedHashMap) map).get(Task.UI_THREAD_EXECUTOR);
                            } else {
                                set2 = null;
                            }
                            if (set2 != null) {
                                final AiStreamCommandData aiStreamCommandData3 = aiStreamCommandData;
                                SearchTool.LJIILJJIL(new Runnable() { // from class: X.0h90
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Set<InterfaceC1184650gpA> set3 = set2;
                                        int i2 = i;
                                        RequestType requestType2 = requestType;
                                        SseChunkStreamNetworkCore<C1IR8> sseChunkStreamNetworkCore2 = sseChunkStreamNetworkCore;
                                        AiStreamCommandData aiStreamCommandData4 = aiStreamCommandData3;
                                        Map<String, Object> map3 = map2;
                                        for (InterfaceC1184650gpA interfaceC1184650gpA : set3) {
                                            if (!(interfaceC1184650gpA instanceof InterfaceC1197200h9P) || i2 == 0) {
                                                ResponseType responseType = sseChunkStreamNetworkCore2.LIZIZ;
                                                Intrinsics.checkNotNull(aiStreamCommandData4, "null cannot be cast to non-null type kotlin.Any");
                                                interfaceC1184650gpA.LIZIZ(requestType2, responseType, aiStreamCommandData4, map3);
                                            }
                                        }
                                    }
                                });
                            }
                            i++;
                        }
                    }
                }
            }
            return concurrentLinkedDequeLJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.sse.SseChunkStreamNetworkCore", "fetchPreviousRequestData", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" fetchPreviousRequestData ,");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
            C1200500hEj.LJ("SseChunkStreamCore", StringBuilderCache.release(sb), null);
            Lazy lazy = SearchTool.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchPreviousRequestData  ");
            sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
            sb2.append(' ');
            SearchTool.LIZJ(StringBuilderCache.release(sb2));
            return null;
        }
    }

    public final void K0(C1172020gUn requestEnv, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        LJJLIIIJL(requestEnv, params);
    }

    public void LJJIIZI(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.n.LIZJ(lifecycleOwner, observer);
    }

    public void LJJJJJ(LifecycleOwner lifecycleOwner, Observer<C1184720gpH<AiStreamCommandData>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.n.LJJJJJ(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC897020Z0v
    public final void G(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SseChunkStreamNetworkCore<AiStreamCommandData> sseChunkStreamNetworkCore = this.n;
        sseChunkStreamNetworkCore.getClass();
        sseChunkStreamNetworkCore.LJIIIIZZ.LIZ(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC897020Z0v
    public final void LLJJJ(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SseChunkStreamNetworkCore<AiStreamCommandData> sseChunkStreamNetworkCore = this.n;
        sseChunkStreamNetworkCore.getClass();
        sseChunkStreamNetworkCore.LJII.LIZ(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1197390h9i
    public final void r0(int i, String searchDupKey) {
        Intrinsics.checkNotNullParameter(searchDupKey, "searchDupKey");
        this.n.LJIIIIZZ(i, searchDupKey, this.h, this.j, this.i);
    }

    @Override // X.AbstractC1184630gp8
    public final Task<?> J0(RequestType requestType, Map<String, Object> params, C1172020gUn requestEnv0, SearchResultShowEvent searchResultShowEvent) {
        String str;
        C0Z0P c0z0p;
        Fragment fragment;
        C0Z4V c0z4vLIZ;
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        C896600Yzf c896600Yzf;
        PageConfig pageConfig;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv0, "requestEnv0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request, ts: ");
        sb.append(System.currentTimeMillis());
        CachalotALog.LJ("SseBaseApiNetworkModule", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
            str = "";
        }
        AiContainerScene aiContainerScene = null;
        if (C0ZCZ.LIZ(str)) {
            C1172030gUo c1172030gUoLIZIZ = requestEnv0.LIZIZ(requestEnv0.LIZ);
            SearchParamsRefactorHelper.LIZ(c1172030gUoLIZIZ, requestType, B0());
            C1172020gUn c1172020gUnLIZIZ = c1172030gUoLIZIZ.LIZIZ();
            c0z0p = new C0Z0P(c1172020gUnLIZIZ, this.k.LIZ(c1172020gUnLIZIZ));
        } else {
            c0z0p = null;
        }
        this.d = false;
        Pair pairLJFF = SseChunkStreamNetworkCore.LJFF(this.n, requestType, params, c0z0p, this.j, this.h, this.i, false, 0, null, null, false, null, 4032);
        Task<?> task = (Task) pairLJFF.getFirst();
        C1184690gpE c1184690gpE = (C1184690gpE) pairLJFF.getSecond();
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragment = c0zhlB02.LIZIZ) != null && (c0z4vLIZ = C0Z4X.LIZ(fragment)) != null && (c1205140hMD = c0z4vLIZ.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null && (c896600Yzf = (C896600Yzf) interfaceC891850Ys0LJIILIIL.LLZLI(C896600Yzf.class)) != null) {
            aiContainerScene = c896600Yzf.LIZIZ;
        }
        if (aiContainerScene != AiContainerScene.MAIN_BOT) {
            return task;
        }
        C1183890gnw c1183890gnw = c1184690gpE.LIZLLL;
        long j = c1183890gnw.LIZ;
        long j2 = c1183890gnw.LIZIZ;
        long j3 = c1183890gnw.LIZJ;
        long j4 = c1183890gnw.LJ;
        long j5 = c1183890gnw.LJFF;
        if (c1184690gpE.LIZJ) {
            jCurrentTimeMillis = c1183890gnw.LIZLLL;
        }
        if (searchResultShowEvent != null) {
            searchResultShowEvent.LJIJJLI(j);
            SearchResultShowEvent searchResultShowEvent2 = C1178380gf3.LIZIZ;
            if (!Intrinsics.areEqual(searchResultShowEvent, searchResultShowEvent2)) {
                searchResultShowEvent.LJIIJ = j2;
            }
            if (!Intrinsics.areEqual(searchResultShowEvent, searchResultShowEvent2)) {
                searchResultShowEvent.LJII = j3;
            }
            searchResultShowEvent.LJFF(jCurrentTimeMillis);
            if (!Intrinsics.areEqual(searchResultShowEvent, searchResultShowEvent2)) {
                searchResultShowEvent.LJIIIIZZ = j4;
            }
            if (!Intrinsics.areEqual(searchResultShowEvent, searchResultShowEvent2)) {
                searchResultShowEvent.LJIIIZ = j5;
            }
        }
        return task;
    }
}
