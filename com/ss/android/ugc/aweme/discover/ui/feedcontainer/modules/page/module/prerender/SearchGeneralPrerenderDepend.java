package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.prerender;

import X.C084P;
import X.C0URQ;
import X.C0ZHL;
import X.C1211140hVt;
import X.C1212870hYg;
import X.C1212880hYh;
import X.C1213000hYt;
import X.C1213020hYv;
import X.C1213180hZB;
import X.C403680FlT;
import X.C403710FlW;
import X.C777330UUm;
import X.C870700Xyz;
import X.C894690Ywa;
import X.C897930Z4i;
import X.InterfaceC1213200hZD;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.IFeaturePool;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralSearchPrerenderClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.PreloadTrigger;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchGeneralPrerenderDepend implements InterfaceC1213200hZD {
    public static boolean e;
    public final C0ZHL a;
    public final AsyncVhManager<FeedStructModel> b;
    public final Lazy c;
    public long d;

    @Override // X.InterfaceC1213200hZD
    public final void LIZ() {
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213020hYv LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1213200hZD
    public final LifecycleOwner getLifeCycleOwner() {
        return this.a.LIZIZ;
    }

    public final C894690Ywa LJIIJ() {
        IAsyncPrefetchStrategy iAsyncPrefetchStrategy;
        AsyncBindManager<FeedStructModel> asyncBindManager = this.b.LJI;
        if (asyncBindManager != null) {
            iAsyncPrefetchStrategy = asyncBindManager.LJI;
        } else {
            iAsyncPrefetchStrategy = null;
        }
        if (!(iAsyncPrefetchStrategy instanceof C894690Ywa)) {
            return null;
        }
        return (C894690Ywa) iAsyncPrefetchStrategy;
    }

    @Override // X.InterfaceC1213200hZD
    public final void LIZJ() {
        boolean z;
        if (e) {
            C894690Ywa c894690YwaLJIIJ = LJIIJ();
            boolean z2 = true;
            if (c894690YwaLJIIJ != null && c894690YwaLJIIJ.LJFF) {
                C894690Ywa c894690YwaLJIIJ2 = LJIIJ();
                if (c894690YwaLJIIJ2 != null) {
                    c894690YwaLJIIJ2.LJFF = false;
                }
                C894690Ywa c894690YwaLJIIJ3 = LJIIJ();
                if (c894690YwaLJIIJ3 != null) {
                    if (GeneralSearchPrerenderClientExp.LIZ().getEnableRefreshPrerender() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c894690YwaLJIIJ3.LJI = z;
                }
                C894690Ywa c894690YwaLJIIJ4 = LJIIJ();
                if (c894690YwaLJIIJ4 != null) {
                    if (GeneralSearchPrerenderClientExp.LIZ().getEnableLoadMorePrerender() <= 0) {
                        z2 = false;
                    }
                    c894690YwaLJIIJ4.LJII = z2;
                }
            }
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final void onSuccess() {
        boolean z;
        boolean z2 = true;
        if (!e) {
            e = true;
        }
        C894690Ywa c894690YwaLJIIJ = LJIIJ();
        if (c894690YwaLJIIJ != null && c894690YwaLJIIJ.LJFF) {
            C894690Ywa c894690YwaLJIIJ2 = LJIIJ();
            if (c894690YwaLJIIJ2 != null) {
                c894690YwaLJIIJ2.LJFF = false;
            }
            C894690Ywa c894690YwaLJIIJ3 = LJIIJ();
            if (c894690YwaLJIIJ3 != null) {
                if (GeneralSearchPrerenderClientExp.LIZ().getEnableRefreshPrerender() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c894690YwaLJIIJ3.LJI = z;
            }
            C894690Ywa c894690YwaLJIIJ4 = LJIIJ();
            if (c894690YwaLJIIJ4 != null) {
                if (GeneralSearchPrerenderClientExp.LIZ().getEnableLoadMorePrerender() <= 0) {
                    z2 = false;
                }
                c894690YwaLJIIJ4.LJII = z2;
            }
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final CheckStatus LJFF(C1213000hYt searchSmartContext) {
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.d >= GeneralSearchPrerenderClientExp.LIZ().getPrerenderIntervalDuration()) {
            this.d = jCurrentTimeMillis;
            return CheckStatus.INTERMEDIATE_ALLOW;
        }
        return CheckStatus.FORBIDDEN_BY_INTERVAL;
    }

    @Override // X.InterfaceC1213200hZD
    public final C1213000hYt LIZIZ(String triggerSource) {
        String str;
        IFeaturePool commonFeaturePool;
        IFeaturePool commonFeaturePool2;
        Intrinsics.checkNotNullParameter(triggerSource, "triggerSource");
        String businessName = GeneralSearchPrerenderClientExp.LIZ().getBusinessName();
        if (businessName == null) {
            businessName = "";
        }
        IFeatureCenter iFeatureCenter = (IFeatureCenter) this.c.getValue();
        String str2 = null;
        if (iFeatureCenter != null && (commonFeaturePool2 = iFeatureCenter.getCommonFeaturePool()) != null) {
            str = (String) commonFeaturePool2.getFeatureAsClass("search_source");
        } else {
            str = null;
        }
        String strLJFF = C897930Z4i.LJFF(this.a);
        IFeatureCenter iFeatureCenter2 = (IFeatureCenter) this.c.getValue();
        if (iFeatureCenter2 != null && (commonFeaturePool = iFeatureCenter2.getCommonFeaturePool()) != null) {
            str2 = (String) commonFeaturePool.getFeatureAsClass("search_id");
        }
        C1212880hYh c1212880hYh = new C1212880hYh(businessName, str, strLJFF, str2);
        String str3 = c1212880hYh.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1213000hYt c1213000hYt = new C1213000hYt(str3, triggerSource, jCurrentTimeMillis, c1212880hYh, string);
        c1213000hYt.LJI = "general_search";
        c1213000hYt.LJFF = "rerender";
        return c1213000hYt;
    }

    @Override // X.InterfaceC1213200hZD
    public final JSONObject LJI(C1213000hYt searchSmartContext) {
        JSONObject feature;
        IFeaturePool commonFeaturePool;
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        JSONObject jSONObject = new JSONObject();
        try {
            LJII(jSONObject);
            jSONObject.putOpt("trigger_source", searchSmartContext.LIZIZ);
            IFeatureCenter iFeatureCenter = (IFeatureCenter) this.c.getValue();
            if (iFeatureCenter != null && (commonFeaturePool = iFeatureCenter.getCommonFeaturePool()) != null) {
                feature = commonFeaturePool.getFeature("search_id");
            } else {
                feature = null;
            }
            jSONObject.putOpt("search_id", feature);
            LJIIIIZZ(jSONObject);
            LJIIIZ(jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.pre7.sea134", "gald", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public final void LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        Set set;
        int i;
        IFeaturePool commonFeaturePool;
        IFeatureCenter iFeatureCenter = (IFeatureCenter) this.c.getValue();
        if (iFeatureCenter != null && (commonFeaturePool = iFeatureCenter.getCommonFeaturePool()) != null) {
            set = (Set) commonFeaturePool.getFeatureAsClass("lag_info");
        } else {
            set = null;
        }
        int lagSize = GeneralSearchPrerenderClientExp.LIZ().getLagSize();
        if (set != null && !set.isEmpty() && lagSize > 0) {
            int size = set.size();
            if (lagSize >= size) {
                i = 0;
            } else {
                i = size - lagSize;
            }
            JSONArray jSONArray = new JSONArray();
            int i2 = 0;
            for (Object obj : set) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0URQ c0urq = (C0URQ) obj;
                if (i <= i2 && i2 < size) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("lag_duration", c0urq.LIZ);
                    jSONObject2.put("timestamp", c0urq.LIZIZ);
                    jSONArray.put(jSONObject2);
                }
                i2 = i3;
            }
            jSONObject.putOpt("lag_info", jSONArray);
        }
    }

    public final void LJIIIZ(JSONObject jSONObject) throws JSONException {
        IFeaturePool commonFeaturePool;
        C1212870hYg c1212870hYg;
        IFeatureCenter iFeatureCenter = (IFeatureCenter) this.c.getValue();
        JSONObject jSONObject2 = null;
        if (iFeatureCenter != null && (commonFeaturePool = iFeatureCenter.getCommonFeaturePool()) != null && (c1212870hYg = (C1212870hYg) commonFeaturePool.getFeatureAsClass("slide_info")) != null) {
            jSONObject2 = new JSONObject();
            jSONObject2.put("direction", c1212870hYg.LIZ);
            jSONObject2.put("drag_start_ts", c1212870hYg.LIZIZ);
            jSONObject2.put("drag_distance", Float.valueOf(c1212870hYg.LIZJ));
            jSONObject2.put("drag_duration", c1212870hYg.LIZLLL);
            jSONObject2.put("drag_speed", Float.valueOf(c1212870hYg.LJIIIIZZ));
            jSONObject2.put("fling_start_ts", c1212870hYg.LJ);
            jSONObject2.put("fling_distance", Float.valueOf(c1212870hYg.LJFF));
            jSONObject2.put("fling_duration", c1212870hYg.LJI);
            jSONObject2.put("fling_speed", Float.valueOf(c1212870hYg.LJII));
        }
        jSONObject.putOpt("slide_info", jSONObject2);
    }

    public final void LJII(JSONObject jSONObject) throws JSONException {
        IFeaturePool commonFeaturePool;
        C403680FlT c403680FlT;
        List<C1211140hVt> listLIZ;
        int iNextIndex;
        List listTakeLast;
        int i;
        int i2;
        List listTake;
        JSONArray jSONArrayLIZ;
        JSONArray jSONArrayLIZ2;
        List<C1211140hVt> listSubList;
        IFeatureCenter iFeatureCenterLJII = C870700Xyz.LJII(this.a.LIZJ);
        JSONArray jSONArrayLIZ3 = null;
        if (iFeatureCenterLJII != null && (commonFeaturePool = iFeatureCenterLJII.getCommonFeaturePool()) != null && (c403680FlT = (C403680FlT) commonFeaturePool.getFeatureAsClass("list_status")) != null && (listLIZ = c403680FlT.LIZ()) != null) {
            int size = listLIZ.size();
            ListIterator<C1211140hVt> listIterator = listLIZ.listIterator(listLIZ.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (Intrinsics.areEqual(listIterator.previous().LJIILLIIL, "up")) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            Iterator<C1211140hVt> it = listLIZ.iterator();
            int i3 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LJIILLIIL, "down")) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = -1;
                    break;
                }
            }
            if (iNextIndex >= 0 && iNextIndex < size - 1) {
                i = iNextIndex + 1;
                listTakeLast = CollectionsKt___CollectionsKt.takeLast(listLIZ.subList(0, i), GeneralSearchPrerenderClientExp.LIZ().getUpListSize());
            } else {
                listTakeLast = null;
                i = 0;
            }
            if (1 <= i3 && i3 < size) {
                listTake = CollectionsKt___CollectionsKt.take(listLIZ.subList(i3, size), GeneralSearchPrerenderClientExp.LIZ().getDownListSize());
                i2 = i3 - 1;
            } else {
                i2 = size - 1;
                listTake = null;
            }
            if (i <= i2 && (listSubList = listLIZ.subList(i, i2 + 1)) != null) {
                jSONArrayLIZ = C403710FlW.LIZ(listSubList);
            } else {
                jSONArrayLIZ = null;
            }
            jSONObject.putOpt("visible_doc_info", jSONArrayLIZ);
            if (listTakeLast != null) {
                jSONArrayLIZ2 = C403710FlW.LIZ(listTakeLast);
            } else {
                jSONArrayLIZ2 = null;
            }
            jSONObject.putOpt("up_doc_info", jSONArrayLIZ2);
            if (listTake != null) {
                jSONArrayLIZ3 = C403710FlW.LIZ(listTake);
            }
            jSONObject.putOpt("down_doc_info", jSONArrayLIZ3);
        }
    }

    public SearchGeneralPrerenderDepend(C0ZHL moduleContext, AsyncVhManager<FeedStructModel> preloadManager) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Intrinsics.checkNotNullParameter(preloadManager, "preloadManager");
        this.a = moduleContext;
        this.b = preloadManager;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 185));
        C894690Ywa c894690YwaLJIIJ = LJIIJ();
        if (c894690YwaLJIIJ != null) {
            c894690YwaLJIIJ.LJFF = !e;
        }
    }

    @Override // X.InterfaceC1213200hZD
    public final void onError(int i, String str) {
        Lazy lazy = SearchSmartTools.LIZ;
        if (SearchSmartTools.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("智能预渲染出错：errorCode=");
            sb.append(i);
            sb.append(", errorMsg=");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (SearchSmartTools.LIZ()) {
                SearchSmartTools.LIZIZ(strRelease, false, true);
            }
        }
    }

    public final void LJIIJJI(C1213000hYt c1213000hYt, final Queue<Integer> queue) {
        final Trigger trigger;
        String str = c1213000hYt.LIZIZ;
        if (Intrinsics.areEqual(str, SearchSmartTrigger.PULL_REFRESH.getTrigger()) || Intrinsics.areEqual(str, SearchSmartTrigger.REFRESH.getTrigger())) {
            trigger = Trigger.FIRST_SCREEN_END;
        } else if (!Intrinsics.areEqual(str, SearchSmartTrigger.SCROLL_PAUSE.getTrigger()) && Intrinsics.areEqual(str, SearchSmartTrigger.LOAD_MORE.getTrigger())) {
            trigger = Trigger.ON_SET_DATA_AFTER_LOAD_MORE;
        } else {
            trigger = Trigger.SCROLL_STOP;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hYi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PreloadTrigger preloadTrigger;
                C894690Ywa c894690YwaLJIIJ = this.a.LJIIJ();
                if (c894690YwaLJIIJ != null && (preloadTrigger = c894690YwaLJIIJ.LJ) != null) {
                    PreloadTrigger.DefaultImpls.onTrigger$default(preloadTrigger, trigger, queue, false, 4, null);
                }
            }
        });
    }

    @Override // X.InterfaceC1213200hZD
    public final void LJ(JSONObject result, C1213000hYt searchSmartContext, C1213180hZB callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(searchSmartContext, "searchSmartContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            C084P c084p = (C084P) GsonUtil.getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(result), C084P.class);
            if (c084p == null) {
                callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_DATA_EMPTY.getErrorId(), "output data empty");
            } else {
                List<C777330UUm> listLIZ = c084p.LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    LinkedList linkedList = new LinkedList();
                    for (C777330UUm c777330UUm : listLIZ) {
                        Integer numLIZIZ = c777330UUm.LIZIZ();
                        if (numLIZIZ != null) {
                            int iIntValue = numLIZIZ.intValue();
                            if (Intrinsics.areEqual(c777330UUm.LIZ(), Boolean.TRUE)) {
                                linkedList.add(Integer.valueOf(iIntValue));
                            }
                        }
                    }
                    if (linkedList.isEmpty()) {
                        callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_DATA_EMPTY.getErrorId(), "render queue empty");
                    } else {
                        C894690Ywa c894690YwaLJIIJ = LJIIJ();
                        if (c894690YwaLJIIJ != null && !c894690YwaLJIIJ.LJFF) {
                            LJIIJJI(searchSmartContext, linkedList);
                        }
                        Lazy lazy = SearchSmartTools.LIZ;
                        if (SearchSmartTools.LIZ()) {
                            StringBuilder sb = new StringBuilder();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("智能预渲染位置：");
                            sb2.append(linkedList);
                            sb.append(StringBuilderCache.release(sb2));
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            if (SearchSmartTools.LIZ()) {
                                SearchSmartTools.LIZIZ(string, false, true);
                            }
                        }
                        callback.onSuccess();
                    }
                } else {
                    callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_DATA_EMPTY.getErrorId(), "render card info empty");
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.pre7.sea134", "ores", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            callback.onFailed(SearchSmartPitayaTrace.ErrorCode.RESULT_FAILED.getErrorId(), "onResult failed: " + Result.m1869exceptionOrNullimpl(objCreateFailure));
        }
    }
}
