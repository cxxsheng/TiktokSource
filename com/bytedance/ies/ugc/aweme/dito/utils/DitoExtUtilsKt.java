package com.bytedance.ies.ugc.aweme.dito.utils;

import X.C1906430zbK;
import X.C1908480zed;
import X.C1910310zha;
import X.C1910320zhb;
import X.C1913510zmk;
import X.C1915910zqc;
import X.InterfaceC1909750zgg;
import X.InterfaceC1912230zkg;
import X.InterfaceC1913570zmq;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.exception.DitoException;
import com.bytedance.ies.ugc.aweme.dito.exception.DitoNetworkException;
import com.bytedance.ies.ugc.aweme.dito.log.error.DitoImmediatelyExceptionType;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes32.dex */
public final class DitoExtUtilsKt {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        new C1910320zhb((DitoNode) null, "", (C1910320zhb) (0 == true ? 1 : 0), 12);
    }

    public static final boolean isNotNullOrEmpty(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final DitoPageInfo LIZIZ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        DitoPageInfo ditoPageInfo = ditoViewModel.f;
        if (ditoPageInfo == null) {
            DitoPage ditoPage = ditoViewModel.x;
            if (ditoPage != null) {
                return ditoPage.getPageInfo();
            }
            return null;
        }
        return ditoPageInfo;
    }

    public static final String LJ(DitoViewModel ditoViewModel) {
        String bizCode;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        DitoPageInfo ditoPageInfo = ditoViewModel.f;
        if (ditoPageInfo == null || (bizCode = ditoPageInfo.getBizCode()) == null) {
            Object obj = ditoViewModel.z.get("dito_biz_code");
            if (obj != null) {
                return obj.toString();
            }
            return null;
        }
        return bizCode;
    }

    public static final List<BaseDitoModel<?>> LJFF(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.r).get("body");
        if (copyOnWriteArrayList == null) {
            return new ArrayList();
        }
        return copyOnWriteArrayList;
    }

    public static final int LJII(DitoViewModel ditoViewModel) {
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) ditoViewModel.q).get("body");
        if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null) {
            return ditoNode.pageColumns();
        }
        return 1;
    }

    public static final boolean LJIIIZ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Dito dito = Dito.LIZ;
        InterfaceC1909750zgg interfaceC1909750zgg = (InterfaceC1909750zgg) Dito.LIZ().LIZ(InterfaceC1909750zgg.class);
        if (interfaceC1909750zgg != null && interfaceC1909750zgg.LIZIZ(ditoViewModel)) {
            return true;
        }
        return false;
    }

    public static final Map<String, String> LJIIZILJ(Map<String, Object> map) {
        String string;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof Map) && !(value instanceof List)) {
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                linkedHashMap.put(key, string);
            } else {
                Dito dito = Dito.LIZ;
                linkedHashMap.put(key, GsonProtectorUtils.toJson(Dito.LIZIZ(), value));
            }
        }
        return linkedHashMap;
    }

    public static final Map<String, String> LJIJ(ConcurrentHashMap<String, Object> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : concurrentHashMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof Map) && !(value instanceof List)) {
                linkedHashMap.put(key, value.toString());
            } else {
                Dito dito = Dito.LIZ;
                linkedHashMap.put(key, GsonProtectorUtils.toJson(Dito.LIZIZ(), value));
            }
        }
        return linkedHashMap;
    }

    public static Map LJIJI(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof Map) && !(value instanceof List)) {
                if (value != null) {
                    String string = value.toString();
                    if (string == null) {
                        string = "";
                    }
                    linkedHashMap.put(key, string);
                }
            } else {
                Dito dito = Dito.LIZ;
                linkedHashMap.put(key, GsonProtectorUtils.toJson(Dito.LIZIZ(), value));
            }
        }
        return linkedHashMap;
    }

    public static final <T> T LIZLLL(String str, Function2<? super String, ? super String, ? extends T> block) {
        T t2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            t2 = (T) LIZJ(uri, block);
            Result.m1866constructorimpl(t2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.dit7", "extcha2bun", "java/lang/Throwable", ProfileManager.VERSION);
            t2 = (T) ResultKt.createFailure(th);
            Result.m1866constructorimpl(t2);
        }
        if (Result.m1872isFailureimpl(t2)) {
            return null;
        }
        return t2;
    }

    public static final void LIZ(DitoViewModel ditoViewModel, String str) {
        C1910320zhb c1910320zhb;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        if (str == null || (c1910320zhb = (C1910320zhb) ((LinkedHashMap) ditoViewModel.q).get(str)) == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.r).get(C1910320zhb.LJIIJ(c1910320zhb));
        if (copyOnWriteArrayList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.r).get("body");
        if (copyOnWriteArrayList2 != null) {
            arrayList.addAll(copyOnWriteArrayList2);
        }
        C1910310zha.LJII(ditoViewModel.j, copyOnWriteArrayList, c1910320zhb, ditoViewModel.q);
        C1910310zha c1910310zha = ditoViewModel.j;
        List<BaseDitoModel<?>> listLJFF = LJFF(ditoViewModel);
        c1910310zha.getClass();
        ditoViewModel.LJIL("body", copyOnWriteArrayList, C1910310zha.LIZ(arrayList, listLJFF));
    }

    public static final <T> T LIZJ(Uri uri, Function2<? super String, ? super String, ? extends T> block) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String queryParameter = uri.getQueryParameter("channel");
        String queryParameter2 = uri.getQueryParameter("bundle");
        if (queryParameter != null && queryParameter.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (queryParameter2 != null && queryParameter2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                String queryParameter3 = uri.getQueryParameter("surl");
                if (isNotNullOrEmpty(queryParameter3)) {
                    try {
                        Uri uri2 = Uri.parse(queryParameter3);
                        List<String> pathSegments = uri2.getPathSegments();
                        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
                        Iterator<String> it = pathSegments.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                String next = it.next();
                                Intrinsics.checkNotNull(next);
                                if (StringsKt__StringsJVMKt.startsWith$default(next, "template", false, 2, null)) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if (i >= 2) {
                            queryParameter = uri2.getPathSegments().get(i - 2);
                            queryParameter2 = uri2.getPathSegments().get(i - 1);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.dit7", "extcha2bun", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        return block.invoke(queryParameter, queryParameter2);
    }

    public static final void LJIILIIL(DitoViewModel ditoViewModel, String str) {
        C1910320zhb c1910320zhb;
        Object next;
        CopyOnWriteArrayList copyOnWriteArrayList;
        List<C1910320zhb> list;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        if (str == null || (c1910320zhb = (C1910320zhb) ((LinkedHashMap) ditoViewModel.q).get(str)) == null || !c1910320zhb.LJIJI()) {
            return;
        }
        String strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.r).get(strLJIIJ);
        if (copyOnWriteArrayList2 == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((BaseDitoModel) next).LIZIZ, c1910320zhb)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BaseDitoModel baseDitoModel = (BaseDitoModel) next;
        if (strLJIIJ != null && baseDitoModel != null && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.r).get(strLJIIJ)) != null) {
            int iIndexOf = copyOnWriteArrayList.indexOf(baseDitoModel);
            baseDitoModel.LJII();
            copyOnWriteArrayList.remove(baseDitoModel);
            C1910320zhb c1910320zhb2 = baseDitoModel.LIZIZ;
            C1910320zhb c1910320zhb3 = c1910320zhb2.LIZJ;
            if (c1910320zhb3 != null && (list = c1910320zhb3.LIZLLL) != null) {
                list.remove(c1910320zhb2);
            }
            ditoViewModel.LJIL(strLJIIJ, copyOnWriteArrayList, CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIJ, "remove", iIndexOf, 1)));
        }
    }

    public static final void LJIJJ(DitoDataCenter ditoDataCenter, C1915910zqc liveData, Bundle bundle) {
        Intrinsics.checkNotNullParameter(ditoDataCenter, "<this>");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        if (liveData.hasObservers()) {
            liveData.setValue(new C1906430zbK(bundle));
        }
    }

    public static final Object LJI(BaseDitoModel<?> baseDitoModel, String key, Function0<? extends Object> putValueWhenAbsentBlock) {
        Intrinsics.checkNotNullParameter(baseDitoModel, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(putValueWhenAbsentBlock, "putValueWhenAbsentBlock");
        Object objLJ = baseDitoModel.LJ(key);
        if (objLJ != null) {
            return objLJ;
        }
        Object objInvoke = putValueWhenAbsentBlock.invoke();
        if (objInvoke != null) {
            baseDitoModel.LJIIIZ(objInvoke, key);
            return objInvoke;
        }
        return null;
    }

    public static final void LJIILJJIL(DitoViewModel ditoViewModel, long j, final Function0<Unit> code) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(code, "code");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && j <= 0) {
            code.invoke();
        } else {
            ditoViewModel.c.postDelayed(new Runnable() { // from class: X.0JaJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    code.invoke();
                }
            }, j);
        }
    }

    public static final void LJIILLIIL(DitoViewModel ditoViewModel, DitoImmediatelyExceptionType errorType, Function0 logicBlock) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(logicBlock, "logicBlock");
        try {
            logicBlock.invoke();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.dit7", "ruwermo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean boolValueOf = Boolean.valueOf(Result.m1872isFailureimpl(objCreateFailure));
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            LJIIJ(ditoViewModel, errorType, Log.getStackTraceString(thM1869exceptionOrNullimpl), new LinkedHashMap(), thM1869exceptionOrNullimpl, null);
            if (thM1869exceptionOrNullimpl != null) {
                throw thM1869exceptionOrNullimpl;
            }
        }
    }

    public static final void LJIIIIZZ(DitoViewModel ditoViewModel, String nodeTag, DitoNode ditoNode, String groupTag) {
        DitoNode ditoNode2;
        DitoNode ditoNodeCopy;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(ditoNode, "ditoNode");
        Intrinsics.checkNotNullParameter(groupTag, "groupTag");
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) ditoViewModel.q).get(groupTag);
        if (c1910320zhb != null && (ditoNode2 = c1910320zhb.LIZ) != null && (ditoNodeCopy = ditoNode2.copy(ditoNode2.type, ditoNode2.subType, ditoNode2.multiColumn, "loadMore", ditoNode2.isFloat, ditoNode2.data, ditoNode2.pageColumns, ditoNode2.style, ditoNode2.config, ditoNode2.template, ditoNode2.events, ditoNode2.receivePageScroll, ditoNode2.customTag, ditoNode2.trackParams, ditoNode2.btmParams, ditoNode2.dataRef, ditoNode2.trackParamsRef, ditoNode2.rawData)) != null) {
            DitoViewModel.LJIJ(ditoViewModel, null, null, null, new DitoPage(null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(groupTag, CollectionsKt__CollectionsJVMKt.listOf(nodeTag))), MapsKt__MapsKt.mapOf(TuplesKt.to(groupTag, ditoNodeCopy), TuplesKt.to(nodeTag, ditoNode))), null, 23);
        }
    }

    public static final void LJIIJ(DitoViewModel ditoViewModel, InterfaceC1913570zmq type, String str, Map<String, String> params, Throwable th, String str2) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Dito dito = Dito.LIZ;
        InterfaceC1912230zkg interfaceC1912230zkg = (InterfaceC1912230zkg) Dito.LIZ().LIZ(InterfaceC1912230zkg.class);
        if (interfaceC1912230zkg != null) {
            LJIIL(ditoViewModel, type, str, params, interfaceC1912230zkg.LIZIZ(ditoViewModel, type, params, th), str2);
        } else {
            Dito.LIZ().getClass();
            LJIIL(ditoViewModel, type, str, params, th, str2);
        }
    }

    public static final void LJIIL(DitoViewModel ditoViewModel, InterfaceC1913570zmq interfaceC1913570zmq, String str, Map<String, String> map, Throwable th, String str2) {
        String id;
        Throwable targetException;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dito_scene", ditoViewModel.d);
        String str3 = ditoViewModel.e;
        if (str3.length() == 0) {
            str3 = ditoViewModel.d;
        }
        linkedHashMap.put("dito_page_key", str3);
        DitoPageInfo ditoPageInfo = ditoViewModel.f;
        if (ditoPageInfo != null) {
            id = ditoPageInfo.getId();
        } else {
            id = null;
        }
        String str4 = "";
        if (id == null) {
            id = "";
        }
        linkedHashMap.put("dito_page_entity_id", id);
        String strLJ = LJ(ditoViewModel);
        if (strLJ == null) {
            strLJ = "";
        }
        linkedHashMap.put("dito_biz_code", strLJ);
        linkedHashMap.put("is_chunk", String.valueOf(ditoViewModel.LJIIJ().LJIILIIL));
        String str5 = ditoViewModel.D.get("x-tt-logid");
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("log_id", str5);
        if (str2 != null) {
            linkedHashMap.put("dito_node_tag", str2);
        }
        ditoViewModel.B.put("response_header", GsonProtectorUtils.toJson(ditoViewModel.n, ditoViewModel.D));
        map.putAll(ditoViewModel.B);
        linkedHashMap.put("dito_ext_msg", GsonProtectorUtils.toJson(ditoViewModel.n, map));
        Dito dito = Dito.LIZ;
        C1908480zed c1908480zed = Dito.LIZIZ.LIZ;
        if (c1908480zed != null) {
            Gson gson = (Gson) Dito.LIZ().LIZ(Gson.class);
            if (gson == null) {
                gson = new Gson();
            }
            String json = GsonProtectorUtils.toJson(gson, c1908480zed);
            if (json != null) {
                str4 = json;
            }
        }
        linkedHashMap.put("dito_request_params", str4);
        linkedHashMap.putAll(ditoViewModel.B);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        if (th instanceof DitoException) {
            interfaceC1913570zmq = ((DitoException) th).getType();
        }
        if (th instanceof DitoNetworkException) {
            DitoNetworkException ditoNetworkException = (DitoNetworkException) th;
            linkedHashMap.put("network_status_code", String.valueOf(ditoNetworkException.getCode()));
            linkedHashMap.put("network_status_message", String.valueOf(ditoNetworkException.getMessage()));
        }
        if (!(th instanceof InvocationTargetException) || (targetException = ((InvocationTargetException) th).getTargetException()) == null) {
            targetException = th;
        }
        if (str == null || str.length() == 0) {
            if (th != null) {
                str = th.getMessage();
            } else {
                str = null;
            }
        }
        C1913510zmk c1913510zmk = new C1913510zmk(interfaceC1913570zmq, str, linkedHashMap, targetException);
        ditoViewModel.g.LJJIFFI().setValue(c1913510zmk);
        if (th != null) {
            Dito dito2 = Dito.LIZ;
            InterfaceC1912230zkg interfaceC1912230zkg = (InterfaceC1912230zkg) Dito.LIZ().LIZ(InterfaceC1912230zkg.class);
            if (interfaceC1912230zkg != null) {
                interfaceC1912230zkg.LIZ(ditoViewModel, th, c1913510zmk);
            }
        }
    }
}
