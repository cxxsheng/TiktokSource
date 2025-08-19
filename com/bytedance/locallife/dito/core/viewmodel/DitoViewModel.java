package com.bytedance.locallife.dito.core.viewmodel;

import O.O;
import X.C1758190vkE;
import X.C1906020zaf;
import X.C1906080zal;
import X.C1906350zbC;
import X.C1908380zeT;
import X.C1909660zgX;
import X.C1909680zgZ;
import X.C1909880zgt;
import X.C1909980zh3;
import X.C1910290zhY;
import X.C1910330zhc;
import X.C1910390zhi;
import X.C1910470zhq;
import X.C1911080zip;
import X.C1911390zjK;
import X.C1911960zkF;
import X.C1912220zkf;
import X.C1912680zlP;
import X.C1914690zoe;
import X.C1915940zqf;
import X.C1916390zrO;
import X.C1917600ztL;
import X.C2333901GHh;
import X.C965370b7U;
import X.InterfaceC1908640zet;
import X.InterfaceC1909700zgb;
import Y.AObserverS267S0100000_37;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.manager.DitoActionManager;
import com.bytedance.locallife.dito.core.manager.DitoDataManager;
import com.bytedance.locallife.dito.core.manager.DitoUpdateData;
import com.bytedance.locallife.dito.core.page.PageStage;
import com.bytedance.locallife.dito.core.update.Op;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.data.DitoStyle;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.BounceBehavior;
import com.bytedance.locallife.dito.interact.BounceExpandBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoViewModel implements ByteXGenericLifecycleObserver {
    public static final Map<String, Double> I;
    public final ConcurrentHashMap<String, Object> A;
    public final ConcurrentHashMap<String, Object> B;
    public final ConcurrentHashMap<String, String> C;
    public final Lazy D;
    public C1914690zoe E;
    public final ConcurrentHashMap<String, String> F;
    public PageStage G;
    public final Map<String, C1910330zhc> H;
    public final DitoFragment a;
    public final Lazy b;
    public final TransmitHandler c;
    public String d;
    public String e;
    public DitoPageInfo f;
    public final DitoDataCenter g;
    public final C1910390zhi h;
    public final DitoActionManager i;
    public final DitoDataManager j;
    public final C1909980zh3 k;
    public final C1911390zjK l;

    /* renamed from: m, reason: collision with root package name */
    public final Gson f7976m;
    public final List<Disposable> n;
    public final List<Function0<Unit>> o;
    public final Map<String, C1910330zhc> p;
    public final Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> q;
    public C1909880zgt r;
    public C1911080zip s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7977t;
    public boolean u;
    public boolean v;
    public volatile boolean w;
    public final InterfaceC1908640zet x;
    public DitoPage y;
    public final ConcurrentHashMap<String, String> z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final C1909880zgt LJIIL() {
        C1909880zgt c1909880zgt = this.r;
        if (c1909880zgt != null) {
            return c1909880zgt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoParams");
        return null;
    }

    @Deprecated(message = "use getRequestSceneNew replace", replaceWith = @ReplaceWith(expression = "getRequestSceneNew", imports = {}))
    public final String LJIILL() {
        C1909880zgt c1909880zgtLJIIL = LJIIL();
        if (c1909880zgtLJIIL != null) {
            return c1909880zgtLJIIL.LIZ;
        }
        return null;
    }

    public final Map<String, List<String>> LIZ() {
        C965370b7U extraConfig;
        DitoPageInfo ditoPageInfo = this.f;
        if (ditoPageInfo != null && (extraConfig = ditoPageInfo.getExtraConfig()) != null) {
            return extraConfig.LIZ();
        }
        return null;
    }

    public final boolean LJIIJ() {
        if (this.a.IV()) {
            Dito dito = Dito.LIZ;
            if (!C1912680zlP.LJIIJ().getForceShutDownSwitchLayout()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C1906350zbC LJIILIIL() {
        if (this.r != null) {
            return LJIIL().LJFF;
        }
        return new C1906350zbC(null, 0L, 0L, 0L, 31);
    }

    public final String LJIILLIIL() {
        C1908380zeT value = this.g.LJL().getValue();
        String str = null;
        if (value != null) {
            str = value.LIZ;
        }
        if (!C1912220zkf.LJIIIZ(str) || str == null) {
            if (this.r != null) {
                return LJIIL().LIZ;
            }
            return "";
        }
        return str;
    }

    static {
        boolean z = C1910470zhq.LIZ;
        I = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("SW", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(C1910470zhq.LJII())))), TuplesKt.to("SH", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(C1910470zhq.LJI(null))))));
    }

    public final void LIZLLL() {
        if (!LJIIJ()) {
            return;
        }
        int i = C1912220zkf.LIZ;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            this.g.LJJLJLI().setValue(this.f);
        } else {
            this.g.LJJLJLI().postValue(this.f);
        }
    }

    public final void LJIJI() {
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        Iterator<Function0<Unit>> it2 = this.o.iterator();
        while (it2.hasNext()) {
            it2.next().invoke();
        }
        DitoDataCenter ditoDataCenter = this.g;
        ((LinkedHashMap) ditoDataCenter.b).clear();
        ((LinkedHashMap) ditoDataCenter.c).clear();
    }

    public final void LJ() {
        int iFW;
        boolean zIsFloat;
        int iMax;
        DitoNode ditoNode;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = this.a.gW();
        if (abstractInteractBehaviorGW instanceof CustomBottomBehavior) {
            boolean z = C1910470zhq.LIZ;
            iFW = C1910470zhq.LJI(null) - ((CustomBottomBehavior) abstractInteractBehaviorGW).f7987m;
        } else if (abstractInteractBehaviorGW instanceof BounceBehavior) {
            iFW = ((BounceBehavior) abstractInteractBehaviorGW).o;
        } else if (abstractInteractBehaviorGW instanceof BounceExpandBehavior) {
            iFW = ((BounceExpandBehavior) abstractInteractBehaviorGW).o;
        } else {
            iFW = 0;
        }
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) this.p).get("header");
        if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null) {
            zIsFloat = ditoNode.isFloat();
        } else {
            zIsFloat = LJIIL().LJIJ.LJI;
        }
        if (!zIsFloat) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.q).get("header");
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                iMax = 0;
                while (it.hasNext()) {
                    BaseDitoModel baseDitoModel = (BaseDitoModel) it.next();
                    DitoNode ditoNode2 = baseDitoModel.LIZIZ.LIZ;
                    if (ditoNode2 == null || !ditoNode2.isViewStubAndNotInflated(true)) {
                        iMax = Math.max(iMax, LJIILJJIL(baseDitoModel));
                    }
                }
            } else {
                iMax = 0;
            }
            iFW += iMax;
        }
        if (this.a.GV()) {
            iFW += this.a.fW();
        }
        int iLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(iFW));
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) ((LinkedHashMap) this.q).get("body");
        if (copyOnWriteArrayList2 != null) {
            Iterator it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                BaseDitoModel baseDitoModel2 = (BaseDitoModel) it2.next();
                baseDitoModel2.LIZJ = iLIZLLL;
                DitoNode ditoNode3 = baseDitoModel2.LIZIZ.LIZ;
                if (ditoNode3 == null || !ditoNode3.isViewStubAndNotInflated(true)) {
                    iLIZLLL += LJIILJJIL(baseDitoModel2);
                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("estimateDistanceFromScreenTop, nodeTag: ");
                    sb.append(baseDitoModel2.LIZIZ.LIZIZ);
                    sb.append(", height add ");
                    sb.append(LJIILJJIL(baseDitoModel2));
                    sb.append(", total ");
                    sb.append(iLIZLLL);
                    c1916390zrO.d("DitoViewModel", StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final C1910330zhc LJIIIIZZ(String str) {
        return (C1910330zhc) ((LinkedHashMap) this.p).get(str);
    }

    public final void LJIJJLI(C1911960zkF action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.i.LIZLLL(action);
    }

    public final CopyOnWriteArrayList<BaseDitoModel<?>> LJIIJJI(String str) {
        CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.q).get(str);
        if (copyOnWriteArrayList == null) {
            return new CopyOnWriteArrayList<>();
        }
        return copyOnWriteArrayList;
    }

    public final boolean LJIJ(String nodeTag) {
        DitoNode ditoNode;
        DitoStickLayout ditoStickLayoutDW;
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) this.p).get(nodeTag);
        if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null && ditoNode.isStickNode() && (ditoStickLayoutDW = this.a.dW()) != null && ditoStickLayoutDW.a.containsKey(nodeTag)) {
            return true;
        }
        return false;
    }

    public final void LJJI(List<DitoUpdateData> updateList) {
        DitoPageInfo pageInfo;
        int iPageColumns;
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(updateList, "updateList");
        C1915940zqf<C1909660zgX> c1915940zqfLJJIJ = this.g.LJJIJ();
        DitoPage ditoPage = this.y;
        if (ditoPage != null) {
            pageInfo = ditoPage.getPageInfo();
        } else {
            pageInfo = null;
        }
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) this.p).get("body");
        if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null) {
            iPageColumns = ditoNode.pageColumns();
        } else {
            iPageColumns = 1;
        }
        c1915940zqfLJJIJ.setValue(new C1909660zgX(pageInfo, iPageColumns, updateList, 16));
    }

    public static int LJIILJJIL(BaseDitoModel baseDitoModel) {
        DitoStyle style;
        Object presetHeight;
        Object objCreateFailure;
        DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
        if (ditoNode != null && (style = ditoNode.getStyle()) != null && (presetHeight = style.getPresetHeight()) != null) {
            try {
                objCreateFailure = Integer.valueOf((int) C2333901GHh.LIZIZ(presetHeight, I));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.co.vie1.dit39", "getPresetHeight", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        return 0;
    }

    public final void LJIL(C1914690zoe c1914690zoe) {
        Object objCreateFailure;
        DitoPageInfo pageInfo;
        Map<String, Object> qualityParams;
        this.E = c1914690zoe;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.D.getValue();
        if (c1914690zoe != null) {
            try {
                String str = c1914690zoe.LIZIZ.get("x-tt-logid");
                if (str == null) {
                    str = "";
                }
                concurrentHashMap.put("dito_tt_log_id", str);
                DitoPage ditoPage = c1914690zoe.LIZ;
                if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (qualityParams = pageInfo.getQualityParams()) != null) {
                    for (Map.Entry<String, Object> entry : qualityParams.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            concurrentHashMap.put(key, value);
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.co.vie1.dit39", "uquap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916390zrO.LIZ.e("DitoViewModel", O.C("updateQualityParams error:", thM1869exceptionOrNullimpl.getMessage(), ",stack:", Log.getStackTraceString(thM1869exceptionOrNullimpl)));
            }
        }
    }

    public DitoViewModel(DitoFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 254));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DitoViewModel_<init>_handler");
        this.c = transmitHandler;
        this.d = "";
        this.e = "";
        DitoDataCenter ditoDataCenter = new DitoDataCenter();
        this.g = ditoDataCenter;
        this.h = new C1910390zhi(this);
        this.i = new DitoActionManager(this);
        this.j = new DitoDataManager(this);
        this.k = new C1909980zh3(this);
        new Object(this) { // from class: X.0zga
            {
                Intrinsics.checkNotNullParameter(this, "viewModel");
                new LinkedHashMap();
            }
        };
        this.l = new C1911390zjK(this);
        Dito dito = Dito.LIZ;
        Gson gson = (Gson) Dito.LIZ().LIZ(Gson.class);
        this.f7976m = gson == null ? new Gson() : gson;
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("body", new CopyOnWriteArrayList());
        linkedHashMap.put("float", new CopyOnWriteArrayList());
        linkedHashMap.put("footer", new CopyOnWriteArrayList());
        linkedHashMap.put("background", new CopyOnWriteArrayList());
        linkedHashMap.put("header", new CopyOnWriteArrayList());
        this.q = linkedHashMap;
        this.s = new C1911080zip(0, null, null, 15);
        this.u = true;
        this.v = true;
        this.x = (InterfaceC1908640zet) Dito.LIZ().LIZ(InterfaceC1908640zet.class);
        this.z = new ConcurrentHashMap<>();
        this.A = new ConcurrentHashMap<>();
        this.B = new ConcurrentHashMap<>();
        this.C = new ConcurrentHashMap<>();
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 237));
        this.F = new ConcurrentHashMap<>();
        this.G = PageStage.CREATE;
        ditoDataCenter.LJJLL().observeForever(new AObserverS267S0100000_37(this, 57));
        this.H = new LinkedHashMap();
        new LinkedHashMap();
    }

    public final void LIZJ(DitoPage ditoPage) {
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap map;
        HashMap map2;
        List<String> list;
        List<String> list2;
        DitoPage ditoPage2 = ditoPage;
        ((LinkedHashMap) this.p).clear();
        Iterator it = ((LinkedHashMap) this.q).entrySet().iterator();
        while (it.hasNext()) {
            ((CopyOnWriteArrayList) ((Map.Entry) it.next()).getValue()).clear();
        }
        C1909680zgZ finalUIConfig = LJIIL().LJIJ;
        if (ditoPage2 != null) {
            this.f7977t = true;
            Pair<String, Object> pair = LJIIL().LJIIIZ.LIZ;
            if (pair != null) {
                C1910390zhi c1910390zhi = this.h;
                String nodeSubType = pair.getFirst();
                Object second = pair.getSecond();
                c1910390zhi.getClass();
                Intrinsics.checkNotNullParameter(nodeSubType, "nodeSubType");
                Map<String, List<String>> layout = ditoPage2.getLayout();
                Map<String, DitoNode> nodes = ditoPage2.getNodes();
                if (layout != null && (list2 = layout.get("float")) != null) {
                    arrayList = new ArrayList(list2);
                } else {
                    arrayList = new ArrayList();
                }
                if (!arrayList.contains(nodeSubType)) {
                    arrayList.add(nodeSubType);
                }
                if (layout != null && (list = layout.get("page")) != null) {
                    arrayList2 = new ArrayList(list);
                } else {
                    arrayList2 = new ArrayList();
                }
                if (!arrayList2.contains("float")) {
                    arrayList2.add("float");
                }
                if (layout == null) {
                    map = new HashMap();
                } else {
                    map = new HashMap(layout);
                }
                map.put("float", arrayList);
                map.put("page", arrayList2);
                if (nodes == null) {
                    map2 = new HashMap();
                } else {
                    map2 = new HashMap(nodes);
                }
                if (!map2.containsKey("float")) {
                    map2.put("float", new DitoNode("container", "float", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
                }
                map2.put(nodeSubType, new DitoNode("component", nodeSubType, false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, second));
                ditoPage2 = ditoPage2.copy(ditoPage2.pageInfo, map, map2);
            }
        } else {
            this.h.getClass();
            Intrinsics.checkNotNullParameter(finalUIConfig, "finalUIConfig");
            ArrayList arrayList3 = new ArrayList();
            Iterator<Pair<String, Object>> it2 = finalUIConfig.LIZ.iterator();
            while (it2.hasNext()) {
                arrayList3.add(it2.next().getFirst());
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator<Pair<String, Object>> it3 = finalUIConfig.LIZJ.iterator();
            while (it3.hasNext()) {
                arrayList4.add(it3.next().getFirst());
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<Pair<String, Object>> it4 = finalUIConfig.LIZLLL.iterator();
            while (it4.hasNext()) {
                arrayList5.add(it4.next().getFirst());
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator<Pair<String, Object>> it5 = finalUIConfig.LIZIZ.iterator();
            while (it5.hasNext()) {
                arrayList6.add(it5.next().getFirst());
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator<Pair<String, Object>> it6 = finalUIConfig.LJ.iterator();
            while (it6.hasNext()) {
                arrayList7.add(it6.next().getFirst());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("root", CollectionsKt__CollectionsJVMKt.listOf("page"));
            linkedHashMap.put("page", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"header", "footer", "body", "background", "float"}));
            linkedHashMap.put("body", arrayList5);
            linkedHashMap.put("footer", arrayList6);
            linkedHashMap.put("header", arrayList3);
            linkedHashMap.put("background", arrayList7);
            linkedHashMap.put("float", arrayList4);
            this.h.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("root", new DitoNode("root", null, false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
            linkedHashMap2.put("page", new DitoNode("page", null, false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
            linkedHashMap2.put("header", new DitoNode("container", "header", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
            linkedHashMap2.put("footer", new DitoNode("container", "footer", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
            linkedHashMap2.put("body", new DitoNode("container", "body", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
            linkedHashMap2.put("background", new DitoNode("container", "background", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
            boolean z = false;
            linkedHashMap2.put("float", new DitoNode("container", "float", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null));
            for (Pair<String, Object> pair2 : finalUIConfig.LIZIZ) {
                z = z;
                linkedHashMap2.put(pair2.getFirst(), new DitoNode("component", pair2.getFirst(), z, "refresh", z, null, 1, null, null, null, null, z, null, null, null, null, null, pair2.getSecond()));
            }
            for (Pair<String, Object> pair3 : finalUIConfig.LIZ) {
                z = z;
                linkedHashMap2.put(pair3.getFirst(), new DitoNode("component", pair3.getFirst(), z, "refresh", z, null, 1, null, null, null, null, z, null, null, null, null, null, pair3.getSecond()));
            }
            for (Pair<String, Object> pair4 : finalUIConfig.LIZLLL) {
                z = z;
                linkedHashMap2.put(pair4.getFirst(), new DitoNode("component", pair4.getFirst(), z, "refresh", z, null, 1, null, null, null, null, z, null, null, null, null, null, pair4.getSecond()));
            }
            for (Pair<String, Object> pair5 : finalUIConfig.LIZJ) {
                z = z;
                linkedHashMap2.put(pair5.getFirst(), new DitoNode("component", pair5.getFirst(), z, "refresh", z, null, 1, null, null, null, null, z, null, null, null, null, null, pair5.getSecond()));
            }
            for (Pair<String, Object> pair6 : finalUIConfig.LJ) {
                z = z;
                linkedHashMap2.put(pair6.getFirst(), new DitoNode("component", pair6.getFirst(), z, "refresh", z, null, 1, null, null, null, null, z, null, null, null, null, null, pair6.getSecond()));
            }
            ditoPage2 = new DitoPage(null, linkedHashMap, linkedHashMap2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("body", new CopyOnWriteArrayList());
        linkedHashMap3.put("float", new CopyOnWriteArrayList());
        linkedHashMap3.put("footer", new CopyOnWriteArrayList());
        linkedHashMap3.put("background", new CopyOnWriteArrayList());
        linkedHashMap3.put("header", new CopyOnWriteArrayList());
        this.j.LJI(ditoPage2, new LinkedHashMap(), linkedHashMap3);
        for (Map.Entry entry : linkedHashMap3.entrySet()) {
            if (!((Collection) entry.getValue()).isEmpty()) {
                Iterator it7 = ((Iterable) entry.getValue()).iterator();
                while (it7.hasNext()) {
                    ((BaseDitoModel) it7.next()).LJIIIZ(Boolean.TRUE, "create_from_default_view");
                }
                LJJIFFI((String) entry.getKey(), (List) entry.getValue(), null);
            }
        }
    }

    public static BaseDitoModel LJFF(DitoViewModel ditoViewModel, String str) {
        ditoViewModel.getClass();
        IndexedValue<BaseDitoModel<?>> indexedValueLJI = ditoViewModel.LJI(str, "body");
        if (indexedValueLJI != null) {
            return indexedValueLJI.getValue();
        }
        return null;
    }

    public static BaseDitoView LJIIIZ(View view, String targetNodeTag) {
        String str;
        Intrinsics.checkNotNullParameter(targetNodeTag, "targetNodeTag");
        if (view instanceof BaseDitoView) {
            BaseDitoView baseDitoView = (BaseDitoView) view;
            BaseDitoModel model = baseDitoView.getModel();
            if (model != null) {
                str = model.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, targetNodeTag)) {
                return baseDitoView;
            }
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                BaseDitoView baseDitoViewLJIIIZ = LJIIIZ(viewGroup.getChildAt(i), targetNodeTag);
                if (baseDitoViewLJIIIZ != null) {
                    return baseDitoViewLJIIIZ;
                }
            }
        }
        return null;
    }

    public final IndexedValue<BaseDitoModel<?>> LJI(String str, String containerType) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Iterable iterableWithIndex;
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Object obj = null;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.q).get(containerType)) == null || (iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList)) == null) {
            return null;
        }
        Iterator it = iterableWithIndex.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next).getValue()).LIZIZ.LIZIZ, str)) {
                obj = next;
                break;
            }
        }
        return (IndexedValue) obj;
    }

    public static void LJJ(DitoViewModel ditoViewModel, int i) {
        if (i != 1) {
            if (i == 2 && ditoViewModel.f7977t) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("body", new CopyOnWriteArrayList());
                linkedHashMap.put("footer", new CopyOnWriteArrayList());
                linkedHashMap.put("background", new CopyOnWriteArrayList());
                linkedHashMap.put("header", new CopyOnWriteArrayList());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ditoViewModel.LJJIFFI((String) entry.getKey(), (List) entry.getValue(), null);
                }
            }
        } else {
            ditoViewModel.f7977t = false;
        }
        ditoViewModel.g.LJJLL().setValue(new Pair<>(Integer.valueOf(i), 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<BaseDitoModel<?>> LJIIZILJ(String str, List<BaseDitoModel<?>> list) {
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) this.p).get(str);
        if (c1910330zhc == null) {
            return null;
        }
        String strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc);
        List<BaseDitoModel<?>> arrayList = list;
        if (list == null) {
            arrayList = new ArrayList();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.q).get(strLJIIIIZZ);
        if (c1910330zhc.LJIIZILJ()) {
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((BaseDitoModel) next).LIZIZ.LIZIZ, c1910330zhc.LIZIZ)) {
                        if (next != null) {
                            arrayList.add(next);
                        }
                    }
                }
            }
        } else if (copyOnWriteArrayList != null) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                BaseDitoModel baseDitoModel = (BaseDitoModel) it2.next();
                if (baseDitoModel.LIZIZ.LIZ(c1910330zhc)) {
                    arrayList.add(baseDitoModel);
                }
            }
        }
        return arrayList;
    }

    public final C1906020zaf LJJII(Object obj, String nodeTag) {
        DitoNode ditoNode;
        int iIntValue;
        String subType;
        Integer numValueOf;
        String subType2;
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C1910330zhc c1910330zhcLJIIIIZZ = LJIIIIZZ(nodeTag);
        if (c1910330zhcLJIIIIZZ != null && (ditoNode = c1910330zhcLJIIIIZZ.LIZ) != null) {
            if (ditoNode.isViewStubAndNotInflated(C1912220zkf.LJIIIIZZ(this))) {
                Dito dito = Dito.LIZ;
                InterfaceC1909700zgb interfaceC1909700zgb = (InterfaceC1909700zgb) Dito.LIZ().LIZ(InterfaceC1909700zgb.class);
                if (interfaceC1909700zgb != null) {
                    interfaceC1909700zgb.LIZ(this, c1910330zhcLJIIIIZZ);
                }
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wake up node ");
                sb.append(nodeTag);
                c1916390zrO.i("DitoViewModel", StringBuilderCache.release(sb));
                String strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhcLJIIIIZZ);
                String type = null;
                if (strLJIIIIZZ == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("containerType Not Found!! node info: tag:");
                    sb2.append(c1910330zhcLJIIIIZZ.LIZIZ);
                    sb2.append(",subType: ");
                    DitoNode ditoNode2 = c1910330zhcLJIIIIZZ.LIZ;
                    if (ditoNode2 != null) {
                        subType2 = ditoNode2.getSubType();
                    } else {
                        subType2 = null;
                    }
                    sb2.append(subType2);
                    sb2.append(", type:");
                    DitoNode ditoNode3 = c1910330zhcLJIIIIZZ.LIZ;
                    if (ditoNode3 != null) {
                        type = ditoNode3.getType();
                    }
                    sb2.append(type);
                    sb2.append(",container: null");
                    return new C1906020zaf(false, StringBuilderCache.release(sb2));
                }
                CopyOnWriteArrayList<BaseDitoModel<?>> modelList = LJIIJJI(strLJIIIIZZ);
                DitoDataManager ditoDataManager = this.j;
                ditoDataManager.getClass();
                Intrinsics.checkNotNullParameter(modelList, "modelList");
                IndexedValue indexedValueLIZJ = DitoDataManager.LIZJ(ditoDataManager, c1910330zhcLJIIIIZZ, modelList);
                if (indexedValueLIZJ != null && (numValueOf = Integer.valueOf(indexedValueLIZJ.getIndex())) != null) {
                    iIntValue = numValueOf.intValue() + 1;
                } else {
                    iIntValue = 0;
                }
                BaseDitoModel<?> baseDitoModelLIZLLL = this.j.LIZLLL(c1910330zhcLJIIIIZZ, false);
                if (baseDitoModelLIZLLL == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("BaseDitoModel Create Failed!! node info: tag:");
                    sb3.append(c1910330zhcLJIIIIZZ.LIZIZ);
                    sb3.append(",subType: ");
                    DitoNode ditoNode4 = c1910330zhcLJIIIIZZ.LIZ;
                    if (ditoNode4 != null) {
                        subType = ditoNode4.getSubType();
                    } else {
                        subType = null;
                    }
                    sb3.append(subType);
                    sb3.append(", type:");
                    DitoNode ditoNode5 = c1910330zhcLJIIIIZZ.LIZ;
                    if (ditoNode5 != null) {
                        type = ditoNode5.getType();
                    }
                    sb3.append(type);
                    sb3.append(",container:");
                    sb3.append(strLJIIIIZZ);
                    return new C1906020zaf(false, StringBuilderCache.release(sb3));
                }
                baseDitoModelLIZLLL.LJFF = obj;
                this.g.LJJIJIIJIL().setValue(new C1758190vkE(CollectionsKt__CollectionsJVMKt.listOf(new C1910290zhY(Op.ADD, strLJIIIIZZ, iIntValue, CollectionsKt__CollectionsJVMKt.listOf(baseDitoModelLIZLLL)))));
                ditoNode.markViewStubInflated();
            }
            return new C1906020zaf(true, "");
        }
        return new C1906020zaf(false, "ditoTreeNode or node is null");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void LJJIFFI(String str, List<BaseDitoModel<?>> modelList, List<DitoUpdateData> list) {
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1332194002:
                if (str.equals("background")) {
                    this.g.LJLJJLL().setValue(modelList);
                    break;
                }
                break;
            case -1268861541:
                if (str.equals("footer")) {
                    this.g.LJLLJ().setValue(modelList);
                    break;
                }
                break;
            case -1221270899:
                if (str.equals("header")) {
                    this.g.LJLLLL().setValue(modelList);
                    break;
                }
                break;
            case 3029410:
                if (str.equals("body")) {
                    this.g.LJLJLJ().setValue(new Pair<>(modelList, list));
                    break;
                }
                break;
            case 97526364:
                if (str.equals("float")) {
                    this.g.LJLLI().setValue(modelList);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJ(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r14, X.C1916690zrs r15, X.C1908380zeT r16, java.lang.String r17, com.bytedance.locallife.dito.data.DitoPage r18, int r19) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.core.viewmodel.DitoViewModel.LJIJJ(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, X.0zrs, X.0zeT, java.lang.String, com.bytedance.locallife.dito.data.DitoPage, int):void");
    }

    public static void LIZIZ(DitoViewModel ditoViewModel, List list, Map map, String str, BaseDitoModel baseDitoModel, Function1 function1, int i) {
        BaseDitoModel baseDitoModel2 = baseDitoModel;
        AFLambdaS395S0000000_37 aFLambdaS395S0000000_37 = function1;
        String str2 = str;
        Map extParams = map;
        if ((i & 2) != 0) {
            extParams = new LinkedHashMap();
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            baseDitoModel2 = null;
        }
        if ((i & 16) != 0) {
            aFLambdaS395S0000000_37 = AFLambdaS395S0000000_37.get$arr$(29);
        }
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(extParams, "extParams");
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ditoViewModel.i.LIZLLL(new C1911960zkF((DitoActionModel) it.next(), str2, (BaseDitoModel<?>) baseDitoModel2, (Map<String, ? extends Object>) extParams, (Function1<? super C1917600ztL<Object>, Unit>) aFLambdaS395S0000000_37));
            }
        }
    }
}
