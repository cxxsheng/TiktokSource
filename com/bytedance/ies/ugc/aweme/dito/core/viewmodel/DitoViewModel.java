package com.bytedance.ies.ugc.aweme.dito.core.viewmodel;

import O.O;
import X.C03G0;
import X.C1758200vkF;
import X.C1905900zaT;
import X.C1906420zbJ;
import X.C1908480zed;
import X.C1909670zgY;
import X.C1909730zge;
import X.C1909740zgf;
import X.C1909870zgs;
import X.C1910190zhO;
import X.C1910270zhW;
import X.C1910310zha;
import X.C1910320zhb;
import X.C1911070zio;
import X.C1911400zjL;
import X.C1911940zkD;
import X.C1914680zod;
import X.C1915910zqc;
import X.C1916670zrq;
import X.C775200UMh;
import X.C965360b7T;
import X.InterfaceC1908650zeu;
import X.InterfaceC1909750zgg;
import X.InterfaceC1909760zgh;
import X.InterfaceC1912030zkM;
import X.InterfaceC944803fv;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.DitoStyleManager;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoActionManager;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoViewProviderManager;
import com.bytedance.ies.ugc.aweme.dito.core.page.PageStage;
import com.bytedance.ies.ugc.aweme.dito.core.update.Op;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.provider.DitoCoreViewProvider;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.view.VisibleState;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoViewModel implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int H = 0;
    public final ConcurrentHashMap<String, Object> A;
    public final ConcurrentHashMap<String, String> B;
    public final Lazy C;
    public final ConcurrentHashMap<String, String> D;
    public PageStage E;
    public final Map<String, C1910320zhb> F;
    public final Map<String, BaseDitoModel<?>> G;
    public final DitoFragment a;
    public final Lazy b;
    public final TransmitHandler c;
    public String d;
    public String e;
    public DitoPageInfo f;
    public final DitoDataCenter g;
    public final C1910190zhO h;
    public final DitoActionManager i;
    public final C1910310zha j;
    public final DitoStyleManager k;
    public final C1909740zgf l;

    /* renamed from: m, reason: collision with root package name */
    public final C1911400zjL f7658m;
    public Gson n;
    public final List<Disposable> o;
    public final List<Function0<Unit>> p;
    public final Map<String, C1910320zhb> q;
    public final Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> r;
    public C1909870zgs s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7659t;
    public boolean u;
    public boolean v;
    public final InterfaceC1908650zeu w;
    public DitoPage x;
    public final ConcurrentHashMap<String, String> y;
    public final ConcurrentHashMap<String, Object> z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final C1909870zgs LJIIJ() {
        C1909870zgs c1909870zgs = this.s;
        if (c1909870zgs != null) {
            return c1909870zgs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoParams");
        return null;
    }

    @Deprecated(message = "use getRequestSceneNew replace", replaceWith = @ReplaceWith(expression = "getRequestSceneNew", imports = {}))
    public final String LJIILIIL() {
        C1909870zgs c1909870zgsLJIIJ = LJIIJ();
        if (c1909870zgsLJIIJ != null) {
            return c1909870zgsLJIIJ.LIZ;
        }
        return null;
    }

    public final Map<String, List<String>> LIZIZ() {
        C965360b7T extraConfig;
        DitoPageInfo ditoPageInfo = this.f;
        if (ditoPageInfo != null && (extraConfig = ditoPageInfo.getExtraConfig()) != null) {
            return extraConfig.LIZ();
        }
        return null;
    }

    public final boolean LJIIIIZZ() {
        if (this.a.HV()) {
            Dito dito = Dito.LIZ;
            if (!Dito.LIZJ().getForceShutDownSwitchLayout()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C1906420zbJ LJIIL() {
        if (this.s != null) {
            return LJIIJ().LJFF;
        }
        return new C1906420zbJ(null, 0L, 0L, 31);
    }

    public final String LJIILJJIL() {
        C1908480zed value = this.g.LJJZZIII().getValue();
        String str = null;
        if (value != null) {
            str = value.LIZ;
        }
        if (!DitoExtUtilsKt.isNotNullOrEmpty(str) || str == null) {
            if (this.s != null) {
                return LJIIJ().LIZ;
            }
            return "";
        }
        return str;
    }

    public final void LJ() {
        if (!LJIIIIZZ()) {
            return;
        }
        int i = DitoExtUtilsKt.LIZ;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            this.g.LJJLJ().setValue(this.f);
        } else {
            this.g.LJJLJ().postValue(this.f);
        }
    }

    public final void LJIIZILJ() {
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        Iterator<Function0<Unit>> it2 = this.p.iterator();
        while (it2.hasNext()) {
            it2.next().invoke();
        }
        DitoDataCenter ditoDataCenter = this.g;
        ((LinkedHashMap) ditoDataCenter.b).clear();
        ((LinkedHashMap) ditoDataCenter.c).clear();
    }

    public final CopyOnWriteArrayList<BaseDitoModel<?>> LJIIIZ(String str) {
        CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.r).get(str);
        if (copyOnWriteArrayList == null) {
            return new CopyOnWriteArrayList<>();
        }
        return copyOnWriteArrayList;
    }

    public final void LJIJJLI(List<DitoUpdateData> updateList) {
        DitoPageInfo pageInfo;
        int iPageColumns;
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(updateList, "updateList");
        C1915910zqc<C1909670zgY> c1915910zqcLJJIJ = this.g.LJJIJ();
        DitoPage ditoPage = this.x;
        if (ditoPage != null) {
            pageInfo = ditoPage.getPageInfo();
        } else {
            pageInfo = null;
        }
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) this.q).get("body");
        if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null) {
            iPageColumns = ditoNode.pageColumns();
        } else {
            iPageColumns = 1;
        }
        c1915910zqcLJJIJ.setValue(new C1909670zgY(pageInfo, iPageColumns, updateList, 16));
    }

    public final void LJIJI(C1914680zod c1914680zod) {
        Object objCreateFailure;
        DitoPageInfo pageInfo;
        Map<String, Object> qualityParams;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.C.getValue();
        if (c1914680zod != null) {
            try {
                String str = c1914680zod.LIZIZ.get("x-tt-logid");
                if (str == null) {
                    str = "";
                }
                concurrentHashMap.put("dito_tt_log_id", str);
                DitoPage ditoPage = c1914680zod.LIZ;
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
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.co.vie1.dit39", "uquap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1916670zrq.LIZ.e("DitoViewModel", O.C("updateQualityParams error:", thM1869exceptionOrNullimpl.getMessage(), ",stack:", Log.getStackTraceString(thM1869exceptionOrNullimpl)));
            }
        }
    }

    public DitoViewModel(DitoFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 68));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DitoViewModel_<init>_handler");
        this.c = transmitHandler;
        this.d = "";
        this.e = "";
        DitoDataCenter ditoDataCenter = new DitoDataCenter();
        this.g = ditoDataCenter;
        this.h = new C1910190zhO(this);
        this.i = new DitoActionManager(this);
        this.j = new C1910310zha(this);
        this.k = new DitoStyleManager(this);
        this.l = new C1909740zgf(this);
        this.f7658m = new C1911400zjL(this);
        Dito dito = Dito.LIZ;
        Gson gson = (Gson) Dito.LIZ().LIZ(Gson.class);
        this.n = gson == null ? new Gson() : gson;
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("body", new CopyOnWriteArrayList());
        linkedHashMap.put("float", new CopyOnWriteArrayList());
        linkedHashMap.put("footer", new CopyOnWriteArrayList());
        linkedHashMap.put("background", new CopyOnWriteArrayList());
        linkedHashMap.put("header", new CopyOnWriteArrayList());
        this.r = linkedHashMap;
        new C1911070zio(15);
        this.u = true;
        this.v = true;
        this.w = (InterfaceC1908650zeu) Dito.LIZ().LIZ(InterfaceC1908650zeu.class);
        this.y = new ConcurrentHashMap<>();
        this.z = new ConcurrentHashMap<>();
        this.A = new ConcurrentHashMap<>();
        this.B = new ConcurrentHashMap<>();
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 218));
        this.D = new ConcurrentHashMap<>();
        this.E = PageStage.CREATE;
        ditoDataCenter.LJJLJLI().observeForever(new C03G0(new ALambdaS921S0100000_37(this, 137)));
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
    }

    public final void LJIILLIIL(C1909870zgs ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        this.s = ditoParams;
        String value = ditoParams.LIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        this.d = value;
        Dito dito = Dito.LIZ;
        this.y.putAll(ditoParams.LJIIJ);
        this.z.putAll(ditoParams.LJIIJJI);
        this.A.putAll(ditoParams.LJIIL);
        LJIIJ().LIZJ.add(new DitoCoreViewProvider());
        C1910190zhO c1910190zhO = this.h;
        List<InterfaceC944803fv> viewProviderList = LJIIJ().LIZJ;
        c1910190zhO.getClass();
        Intrinsics.checkNotNullParameter(viewProviderList, "viewProviderList");
        DitoViewProviderManager ditoViewProviderManager = c1910190zhO.LIZIZ;
        ditoViewProviderManager.getClass();
        ((ArrayList) ditoViewProviderManager.LIZ).addAll(viewProviderList);
        ((List) ditoViewProviderManager.LIZJ.getValue()).clear();
        List list = (List) ditoViewProviderManager.LIZJ.getValue();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ditoViewProviderManager.LIZ);
        arrayList.addAll((List) ditoViewProviderManager.LIZIZ.getValue());
        list.addAll(arrayList);
        C1910310zha c1910310zha = this.j;
        List<InterfaceC1909760zgh> ditoEventBusProviderList = LJIIJ().LJI;
        c1910310zha.getClass();
        Intrinsics.checkNotNullParameter(ditoEventBusProviderList, "ditoEventBusProviderList");
        c1910310zha.LIZIZ.addAll(ditoEventBusProviderList);
        Iterator<InterfaceC1909760zgh> it = ditoEventBusProviderList.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1910310zha.LIZ);
        }
        DitoActionManager ditoActionManager = this.i;
        List<InterfaceC1912030zkM> providerList = LJIIJ().LJII;
        ditoActionManager.getClass();
        Intrinsics.checkNotNullParameter(providerList, "providerList");
        ditoActionManager.LIZ.addAll(providerList);
        this.f7658m.LIZIZ(LJIIJ().LIZLLL);
        this.g.LJ().observeForever(new C03G0(new ALambdaS921S0100000_37(this, 139)));
        this.g.LJJZ().observeForever(new C03G0(new ALambdaS921S0100000_37(this, 140)));
        this.g.LJI().observeForever(new C03G0(new ALambdaS921S0100000_37(this, 141)));
        this.g.LJJIJLIJ().observeForever(new C03G0(new ALambdaS921S0100000_37(this, 142)));
    }

    public final void LIZLLL(DitoPage ditoPage) {
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap map;
        HashMap map2;
        List<String> list;
        List<String> list2;
        DitoPage ditoPage2 = ditoPage;
        ((LinkedHashMap) this.q).clear();
        Iterator it = ((LinkedHashMap) this.r).entrySet().iterator();
        while (it.hasNext()) {
            ((CopyOnWriteArrayList) ((Map.Entry) it.next()).getValue()).clear();
        }
        C1909730zge finalUIConfig = LJIIJ().LJIJ;
        if (ditoPage2 != null) {
            this.f7659t = true;
            Pair<String, Object> pair = LJIIJ().LJIIIZ.LIZ;
            if (pair != null) {
                C1910190zhO c1910190zhO = this.h;
                String nodeSubType = pair.getFirst();
                Object second = pair.getSecond();
                c1910190zhO.getClass();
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
                LJIL((String) entry.getKey(), (List) entry.getValue(), null);
            }
        }
    }

    public static BaseDitoView LJII(View view, String targetNodeTag) {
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
                BaseDitoView baseDitoViewLJII = LJII(viewGroup.getChildAt(i), targetNodeTag);
                if (baseDitoViewLJII != null) {
                    return baseDitoViewLJII;
                }
            }
        }
        return null;
    }

    public final IndexedValue<BaseDitoModel<?>> LJFF(String str, String containerType) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Iterable iterableWithIndex;
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Object obj = null;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.r).get(containerType)) == null || (iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList)) == null) {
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

    public final List<C1910320zhb> LJIIJJI(String str, VisibleState visibleState) {
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) this.q).get(str);
        if (c1910320zhb != null) {
            ArrayList arrayList = new ArrayList();
            C1910320zhb.LJFF(arrayList, new ALambdaS921S0100000_37(visibleState, 138), c1910320zhb);
            return arrayList;
        }
        return new ArrayList();
    }

    public static void LJIJJ(DitoViewModel ditoViewModel, int i) {
        if (i != 1) {
            if (i == 2 && ditoViewModel.f7659t) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("body", new CopyOnWriteArrayList());
                linkedHashMap.put("footer", new CopyOnWriteArrayList());
                linkedHashMap.put("background", new CopyOnWriteArrayList());
                linkedHashMap.put("header", new CopyOnWriteArrayList());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ditoViewModel.LJIL((String) entry.getKey(), (List) entry.getValue(), null);
                }
            }
        } else {
            ditoViewModel.f7659t = false;
        }
        ditoViewModel.g.LJJLJLI().setValue(new Pair<>(Integer.valueOf(i), 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<BaseDitoModel<?>> LJIILL(String str, List<BaseDitoModel<?>> list) {
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) this.q).get(str);
        if (c1910320zhb == null) {
            return null;
        }
        String strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
        List<BaseDitoModel<?>> arrayList = list;
        if (list == null) {
            arrayList = new ArrayList();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.r).get(strLJIIJ);
        if (c1910320zhb.LJIJI()) {
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((BaseDitoModel) next).LIZIZ.LIZIZ, c1910320zhb.LIZIZ)) {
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
                if (baseDitoModel.LIZIZ.LIZ(c1910320zhb)) {
                    Intrinsics.checkNotNull(baseDitoModel);
                    arrayList.add(baseDitoModel);
                }
            }
        }
        return arrayList;
    }

    public final C1905900zaT LJJ(Object obj, String nodeTag) {
        DitoNode ditoNode;
        int iIntValue;
        String subType;
        Integer numValueOf;
        String subType2;
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) this.q).get(nodeTag);
        if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null) {
            if (ditoNode.isViewStubAndNotInflated(DitoExtUtilsKt.LJIIIZ(this))) {
                Dito dito = Dito.LIZ;
                InterfaceC1909750zgg interfaceC1909750zgg = (InterfaceC1909750zgg) Dito.LIZ().LIZ(InterfaceC1909750zgg.class);
                if (interfaceC1909750zgg != null) {
                    interfaceC1909750zgg.LIZ(this, c1910320zhb);
                }
                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wake up node ");
                sb.append(nodeTag);
                c1916670zrq.i("DitoViewModel", StringBuilderCache.release(sb));
                String strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
                String type = null;
                if (strLJIIJ == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("containerType Not Found!! node info: tag:");
                    sb2.append(c1910320zhb.LIZIZ);
                    sb2.append(",subType: ");
                    DitoNode ditoNode2 = c1910320zhb.LIZ;
                    if (ditoNode2 != null) {
                        subType2 = ditoNode2.getSubType();
                    } else {
                        subType2 = null;
                    }
                    sb2.append(subType2);
                    sb2.append(", type:");
                    DitoNode ditoNode3 = c1910320zhb.LIZ;
                    if (ditoNode3 != null) {
                        type = ditoNode3.getType();
                    }
                    sb2.append(type);
                    sb2.append(",container: null");
                    return new C1905900zaT(false, StringBuilderCache.release(sb2));
                }
                CopyOnWriteArrayList<BaseDitoModel<?>> modelList = LJIIIZ(strLJIIJ);
                C1910310zha c1910310zha = this.j;
                c1910310zha.getClass();
                Intrinsics.checkNotNullParameter(modelList, "modelList");
                IndexedValue indexedValueLIZJ = C1910310zha.LIZJ(c1910310zha, c1910320zhb, modelList);
                if (indexedValueLIZJ != null && (numValueOf = Integer.valueOf(indexedValueLIZJ.getIndex())) != null) {
                    iIntValue = numValueOf.intValue() + 1;
                } else {
                    iIntValue = 0;
                }
                BaseDitoModel<?> baseDitoModelLIZLLL = this.j.LIZLLL(c1910320zhb, false);
                if (baseDitoModelLIZLLL == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("BaseDitoModel Create Failed!! node info: tag:");
                    sb3.append(c1910320zhb.LIZIZ);
                    sb3.append(",subType: ");
                    DitoNode ditoNode4 = c1910320zhb.LIZ;
                    if (ditoNode4 != null) {
                        subType = ditoNode4.getSubType();
                    } else {
                        subType = null;
                    }
                    sb3.append(subType);
                    sb3.append(", type:");
                    DitoNode ditoNode5 = c1910320zhb.LIZ;
                    if (ditoNode5 != null) {
                        type = ditoNode5.getType();
                    }
                    sb3.append(type);
                    sb3.append(",container:");
                    sb3.append(strLJIIJ);
                    return new C1905900zaT(false, StringBuilderCache.release(sb3));
                }
                baseDitoModelLIZLLL.LJ = obj;
                this.g.LJJIJIIJIL().setValue(new C1758200vkF(CollectionsKt__CollectionsJVMKt.listOf(new C1910270zhW(Op.ADD, strLJIIJ, iIntValue, CollectionsKt__CollectionsJVMKt.listOf(baseDitoModelLIZLLL)))));
                ditoNode.markViewStubInflated();
            }
            return new C1905900zaT(true, "");
        }
        return new C1905900zaT(false, "ditoTreeNode or node is null");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void LJIL(String str, List<BaseDitoModel<?>> modelList, List<DitoUpdateData> list) {
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        if (str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1332194002:
                if (str.equals("background")) {
                    this.g.LJLJJL().setValue(modelList);
                    break;
                }
                break;
            case -1268861541:
                if (str.equals("footer")) {
                    this.g.LJLLILLLL().setValue(modelList);
                    break;
                }
                break;
            case -1221270899:
                if (str.equals("header")) {
                    this.g.LJLLL().setValue(modelList);
                    break;
                }
                break;
            case 3029410:
                if (str.equals("body")) {
                    this.g.LJLJL().setValue(new Pair<>(modelList, list));
                    break;
                }
                break;
            case 97526364:
                if (str.equals("float")) {
                    this.g.LJLL().setValue(modelList);
                    break;
                }
                break;
        }
    }

    public final void LIZ(String str, int i, int i2, VisibleState visibleState, Function2<? super Boolean, ? super String, Unit> function2) {
        int i3 = i;
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) this.q).get(str);
        if (c1910320zhb == null) {
            Boolean bool = Boolean.FALSE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not found the target node Tag:");
            sb.append(str);
            function2.invoke(bool, StringBuilderCache.release(sb));
            return;
        }
        String strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) this.r).get(strLJIIJ);
        if (copyOnWriteArrayList == null) {
            Boolean bool2 = Boolean.FALSE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not support this container type ");
            sb2.append(strLJIIJ);
            function2.invoke(bool2, StringBuilderCache.release(sb2));
            return;
        }
        int i4 = C775200UMh.LIZ[visibleState.ordinal()];
        int i5 = 0;
        int i6 = -1;
        if (i4 != 1) {
            if (i4 == 2) {
                List<C1910320zhb> listLJIIJJI = LJIIJJI(str, null);
                if (listLJIIJJI.size() < i3) {
                    Boolean bool3 = Boolean.FALSE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("out of range,expect ");
                    sb3.append(i3);
                    sb3.append(",but only ");
                    sb3.append(listLJIIJJI.size());
                    function2.invoke(bool3, StringBuilderCache.release(sb3));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int iMin = Math.min(i2, listLJIIJJI.size());
                while (i3 < iMin) {
                    C1910320zhb c1910320zhb2 = listLJIIJJI.get(i3);
                    if (c1910320zhb2.LJ == VisibleState.VISIBLE) {
                        VisibleState visibleState2 = VisibleState.GONE;
                        Intrinsics.checkNotNullParameter(visibleState2, "<set-?>");
                        c1910320zhb2.LJ = visibleState2;
                        arrayList.add(c1910320zhb2);
                    }
                    i3++;
                }
                if (arrayList.isEmpty()) {
                    function2.invoke(Boolean.FALSE, "not contains components need fold");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = copyOnWriteArrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                int i7 = -1;
                while (it.hasNext()) {
                    BaseDitoModel<?> baseDitoModel = (BaseDitoModel) it.next();
                    if (arrayList.contains(baseDitoModel.LIZIZ)) {
                        if (i7 == -1) {
                            i7 = i5;
                        }
                        this.G.put(baseDitoModel.LIZIZ.LIZIZ, baseDitoModel);
                    } else {
                        arrayList2.add(baseDitoModel);
                    }
                    i5++;
                }
                copyOnWriteArrayList.clear();
                copyOnWriteArrayList.addAll(arrayList2);
                LJIJJLI(CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIJ, "remove", i7, arrayList.size())));
                function2.invoke(Boolean.TRUE, null);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        List<C1910320zhb> listLJIIJJI2 = LJIIJJI(str, null);
        if (listLJIIJJI2.size() < i3) {
            Boolean bool4 = Boolean.FALSE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("out of range,expect ");
            sb4.append(i3);
            sb4.append(",but only ");
            sb4.append(listLJIIJJI2.size());
            function2.invoke(bool4, StringBuilderCache.release(sb4));
            return;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (((BaseDitoModel) it2.next()).LIZIZ.LIZ(c1910320zhb)) {
                i6 = i5;
                break;
            }
            i5++;
        }
        ArrayList arrayList3 = new ArrayList();
        int iMin2 = Math.min(i2, listLJIIJJI2.size());
        for (int i8 = i3; i8 < iMin2; i8++) {
            C1910320zhb c1910320zhb3 = listLJIIJJI2.get(i8);
            if (c1910320zhb3.LJ == VisibleState.GONE) {
                VisibleState visibleState3 = VisibleState.VISIBLE;
                Intrinsics.checkNotNullParameter(visibleState3, "<set-?>");
                c1910320zhb3.LJ = visibleState3;
                BaseDitoModel<?> baseDitoModelRemove = this.G.remove(c1910320zhb3.LIZIZ);
                if (baseDitoModelRemove != null || (baseDitoModelRemove = this.j.LIZLLL(c1910320zhb3, true)) != null) {
                    arrayList3.add(baseDitoModelRemove);
                }
            }
        }
        if (arrayList3.isEmpty()) {
            function2.invoke(Boolean.FALSE, "not contains components need expand");
            return;
        }
        int i9 = i6 + i3;
        copyOnWriteArrayList.addAll(i9, arrayList3);
        LJIJJLI(CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIJ, "loadMore", i9, arrayList3.size())));
        function2.invoke(Boolean.TRUE, null);
    }

    public static void LIZJ(DitoViewModel ditoViewModel, List list, Map map, String str, BaseDitoModel baseDitoModel, Function1 function1, int i) {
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
            aFLambdaS395S0000000_37 = AFLambdaS395S0000000_37.get$arr$(24);
        }
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(extParams, "extParams");
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ditoViewModel.i.LIZJ(new C1911940zkD((DitoActionModel) it.next(), str2, baseDitoModel2, extParams, aFLambdaS395S0000000_37));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r11, com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailIDitoApiRequestBizWrapper r12, X.C1908480zed r13, java.lang.String r14, com.bytedance.ies.ugc.aweme.dito.data.DitoPage r15, io.reactivex.Observable r16, int r17) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel.LJIJ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailIDitoApiRequestBizWrapper, X.0zed, java.lang.String, com.bytedance.ies.ugc.aweme.dito.data.DitoPage, io.reactivex.Observable, int):void");
    }
}
