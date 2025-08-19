package com.bytedance.locallife.dito.common.provider;

import X.C1279420jI1;
import X.C16JG;
import X.C1906390zbG;
import X.C1908380zeT;
import X.C1910330zhc;
import X.C1911960zkF;
import X.C1911980zkH;
import X.C1912220zkf;
import X.C1912680zlP;
import X.C1917600ztL;
import X.C556101zQ;
import X.C5784027f;
import X.InterfaceC1293750jf8;
import X.InterfaceC1912040zkN;
import X.InterfaceC1912060zkP;
import X.InterfaceC1912210zke;
import Y.AObserverS398S0200000_37;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.manager.DitoDataManager;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes32.dex */
public final class DitoActionProvider implements InterfaceC1912040zkN {
    public final DitoViewModel LIZ;
    public final Map<String, Set<String>> LIZIZ;
    public final TransmitHandler LIZJ;
    public final int LIZLLL;
    public final Map<String, InterfaceC1912060zkP> LJ;

    @Override // X.InterfaceC1912040zkN
    public final Map<String, InterfaceC1912060zkP> LIZ() {
        return this.LJ;
    }

    public DitoActionProvider(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.LIZ = ditoViewModel;
        this.LIZIZ = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DitoActionProvider_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = 1000;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dispatch", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$1
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                Object obj;
                Object obj2;
                DitoNode ditoNode;
                List<DitoActionModel> actions;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                Map<String, Object> params = actionParams.LIZ.getParams();
                String str = null;
                if (params != null) {
                    obj = params.get("node_tag");
                } else {
                    obj = null;
                }
                Map<String, Object> params2 = actionParams.LIZ.getParams();
                if (params2 != null) {
                    obj2 = params2.get("node_event_name");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                }
                C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) this.a.LIZ.p).get(obj);
                if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null && (actions = ditoNode.getActions(str)) != null) {
                    DitoViewModel.LIZIZ(this.a.LIZ, actions, null, null, null, null, 30);
                    return true;
                }
                return false;
            }
        });
        linkedHashMap.put("request", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$2
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                String str;
                String str2;
                Map map;
                Map map2;
                String str3;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                Object obj = null;
                C1908380zeT c1908380zeT = new C1908380zeT(null, 31);
                DitoActionModel ditoActionModel = actionParams.LIZ;
                String str4 = "";
                if (ditoActionModel.getDitoParams() == null) {
                    Map<String, Object> params = ditoActionModel.getParams();
                    if (params == null) {
                        return false;
                    }
                    Object obj2 = params.get("dito_params");
                    if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                        for (Object obj3 : map2.keySet()) {
                            Object obj4 = map2.get(obj3);
                            if (obj4 != null) {
                                c1908380zeT.LIZJ.put(obj3, obj4);
                            }
                        }
                        Object obj5 = map2.get("status_view_tag");
                        if ((obj5 instanceof String) && (str3 = (String) obj5) != null) {
                            str4 = str3;
                        }
                    }
                    Object obj6 = params.get("biz_params");
                    if ((obj6 instanceof Map) && (map = (Map) obj6) != null) {
                        c1908380zeT.LIZIZ.putAll(actionParams.LIZLLL);
                        for (Object obj7 : map.keySet()) {
                            Object obj8 = map.get(obj7);
                            if (obj8 != null) {
                                c1908380zeT.LIZIZ.put(obj7, obj8);
                            }
                        }
                    }
                    Object obj9 = params.get("service_type");
                    if (obj9 != null) {
                        String value = obj9.toString();
                        Intrinsics.checkNotNullParameter(value, "value");
                        c1908380zeT.LJFF = value;
                        c1908380zeT.LIZJ.put("service_type", value);
                    }
                } else {
                    Map<String, Object> map3 = c1908380zeT.LIZIZ;
                    Map<String, Object> params2 = ditoActionModel.getParams();
                    if (params2 == null) {
                        params2 = new LinkedHashMap<>();
                    }
                    params2.putAll(actionParams.LIZLLL);
                    map3.putAll(params2);
                    Map<String, Object> map4 = c1908380zeT.LIZJ;
                    Map<String, Object> ditoParams = ditoActionModel.getDitoParams();
                    if (ditoParams == null) {
                        ditoParams = new LinkedHashMap<>();
                    }
                    map4.putAll(ditoParams);
                    Object obj10 = c1908380zeT.LIZJ.get("service_type");
                    if (!(obj10 instanceof String) || (str = (String) obj10) == null) {
                        str = "main";
                    }
                    c1908380zeT.LJFF = str;
                    c1908380zeT.LIZJ.put("service_type", str);
                    Map<String, Object> ditoParams2 = ditoActionModel.getDitoParams();
                    if (ditoParams2 != null) {
                        obj = ditoParams2.get("status_view_tag");
                    }
                    if ((obj instanceof String) && (str2 = (String) obj) != null) {
                        str4 = str2;
                    }
                }
                DitoViewModel.LJIJJ(this.a.LIZ, null, c1908380zeT, str4, null, 25);
                Map<String, DitoActionModel> value2 = this.a.LIZ.g.LJJZ().getValue();
                if (value2 != null) {
                    value2.put(str4, actionParams.LIZ);
                    return true;
                }
                return true;
            }
        });
        linkedHashMap.put("clear", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$3
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                Object obj;
                C1910330zhc c1910330zhc;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                Map<String, Object> params = actionParams.LIZ.getParams();
                Object obj2 = null;
                if (params != null) {
                    obj = params.get("node_tag");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    obj2 = obj;
                }
                DitoViewModel ditoViewModel2 = this.a.LIZ;
                int i = C1912220zkf.LIZ;
                Intrinsics.checkNotNullParameter(ditoViewModel2, "<this>");
                if (obj2 != null && (c1910330zhc = (C1910330zhc) ((LinkedHashMap) ditoViewModel2.p).get(obj2)) != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel2.q).get(C1910330zhc.LJIIIIZZ(c1910330zhc));
                    if (copyOnWriteArrayList != null) {
                        ArrayList arrayList = new ArrayList();
                        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel2.q).get("body");
                        if (copyOnWriteArrayList2 != null) {
                            arrayList.addAll(copyOnWriteArrayList2);
                        }
                        DitoDataManager.LJII(ditoViewModel2.j, copyOnWriteArrayList, c1910330zhc, ditoViewModel2.p);
                        DitoDataManager ditoDataManager = ditoViewModel2.j;
                        List<BaseDitoModel<?>> listLJ = C1912220zkf.LJ(ditoViewModel2);
                        ditoDataManager.getClass();
                        ditoViewModel2.LJJIFFI("body", copyOnWriteArrayList, DitoDataManager.LIZ(arrayList, listLJ));
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        linkedHashMap.put("refresh", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$4
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x0154 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x014d A[Catch: all -> 0x022b, TryCatch #0 {all -> 0x022b, blocks: (B:47:0x00e7, B:49:0x0109, B:51:0x0118, B:53:0x0122, B:55:0x0128, B:56:0x0130, B:58:0x0136, B:61:0x013d, B:59:0x0139, B:65:0x0147, B:67:0x014d, B:68:0x0154, B:69:0x0158), top: B:118:0x00e7 }] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0184  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01b6  */
            @Override // X.InterfaceC1912060zkP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJJIFFI(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r18, X.C1911960zkF r19) {
                /*
                    Method dump skipped, instructions count: 675
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$4.LJJIFFI(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, X.0zkF):boolean");
            }
        });
        linkedHashMap.put("remove", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$5
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                Object obj;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                Map<String, Object> params = actionParams.LIZ.getParams();
                String str = null;
                if (params != null) {
                    obj = params.get("node_tag");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                }
                C1912220zkf.LJIILIIL(this.a.LIZ, str);
                return true;
            }
        });
        linkedHashMap.put("dito_quit", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$6
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                FragmentActivity activity = this.a.LIZ.a.getActivity();
                if (activity != null) {
                    activity.finish();
                    return true;
                }
                return true;
            }
        });
        linkedHashMap.put("dito_route", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$7
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                String string;
                Map linkedHashMap2;
                Object linkedHashMap3;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                Map<String, Object> params = actionParams.LIZ.getParams();
                if (params == null) {
                    return false;
                }
                Object obj = params.get("base_url");
                if (!(obj instanceof String) || (string = (String) obj) == null) {
                    return false;
                }
                Object obj2 = params.get("query_items");
                if (obj2 instanceof Map) {
                    linkedHashMap2 = (Map) obj2;
                } else {
                    linkedHashMap2 = null;
                }
                DitoViewModel ditoViewModel2 = this.a.LIZ;
                Intrinsics.checkNotNullParameter(ditoViewModel2, "<this>");
                Object obj3 = ditoViewModel2.A.get("dito_user_router_map");
                if (!TypeIntrinsics.isMutableMap(obj3) || (linkedHashMap3 = (Map) obj3) == null) {
                    linkedHashMap3 = new LinkedHashMap();
                    ditoViewModel2.A.put("dito_user_router_map", linkedHashMap3);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                linkedHashMap4.putAll(linkedHashMap2);
                linkedHashMap4.putAll(linkedHashMap3);
                List<String> secLevelParamsTarget = C5784027f.LIZ;
                Intrinsics.checkNotNullParameter(secLevelParamsTarget, "secLevelParamsTarget");
                try {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Uri uri = Uri.parse(string);
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    if (queryParameterNames != null) {
                        for (String key : queryParameterNames) {
                            if (linkedHashMap4.containsKey(key)) {
                                String str = (String) linkedHashMap4.get(key);
                                if (C1912220zkf.LJIIIZ(str)) {
                                    builderClearQuery.appendQueryParameter(key, str);
                                    Intrinsics.checkNotNullExpressionValue(key, "key");
                                    linkedHashSet.add(key);
                                }
                            } else {
                                builderClearQuery.appendQueryParameter(key, uri.getQueryParameter(key));
                            }
                        }
                    }
                    for (Map.Entry entry : linkedHashMap4.entrySet()) {
                        if (!linkedHashSet.contains(entry.getKey()) && C1912220zkf.LJIIIZ((String) entry.getValue())) {
                            builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    String string2 = builderClearQuery.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "schemaBuilder.build().toString()");
                    Uri uri2 = Uri.parse(string2);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(\n                i…          }\n            )");
                    string = uri2.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ut.sch25", "aporsep", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                Context context = this.a.LIZ.a.getContext();
                if (context != null && string != null) {
                    Dito dito = Dito.LIZ;
                    InterfaceC1912210zke interfaceC1912210zkeLJIIIZ = C1912680zlP.LJIIIZ();
                    if (interfaceC1912210zkeLJIIIZ != null) {
                        ((C16JG) interfaceC1912210zkeLJIIIZ).LIZ(context, string);
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        linkedHashMap.put("DitoUserTrack", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$8
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                Map<String, Object> params;
                Map<String, Object> ditoParams;
                String str;
                Object obj;
                Map map;
                boolean zBooleanValue;
                Map linkedHashMap2;
                String string;
                String string2;
                String string3;
                Map<String, Object> globalTrackParams;
                Boolean bool;
                Object obj2;
                Object obj3;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                DitoActionModel ditoActionModel = actionParams.LIZ;
                if (ditoActionModel == null) {
                    return false;
                }
                C1910330zhc c1910330zhc = null;
                if (ditoActionModel.getDitoParams() == null) {
                    Map<String, Object> params2 = ditoActionModel.getParams();
                    if (params2 != null) {
                        obj3 = params2.get("biz_params");
                    } else {
                        obj3 = null;
                    }
                    if (obj3 instanceof Map) {
                        params = (Map) obj3;
                    } else {
                        params = null;
                    }
                } else {
                    params = ditoActionModel.getParams();
                }
                if (ditoActionModel.getDitoParams() == null) {
                    Map<String, Object> params3 = ditoActionModel.getParams();
                    if (params3 != null) {
                        obj2 = params3.get("dito_params");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof Map) {
                        ditoParams = (Map) obj2;
                    }
                    return false;
                }
                ditoParams = ditoActionModel.getDitoParams();
                if (ditoParams != null) {
                    Object obj4 = ditoParams.get("track_event_name");
                    if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
                        return false;
                    }
                    if (params != null) {
                        obj = params.get("ut_params");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    } else {
                        map = null;
                    }
                    Object obj5 = ditoParams.get("repeat_track");
                    if ((obj5 instanceof Boolean) && (bool = (Boolean) obj5) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Object obj6 = actionParams.LIZLLL.get("view_tag");
                    if ((!(obj6 instanceof String) || obj6 == null) && (obj6 = actionParams.LIZIZ) == null) {
                        obj6 = "common";
                    }
                    if (!this.a.LIZIZ.containsKey(obj6)) {
                        this.a.LIZIZ.put(obj6, new LinkedHashSet());
                    }
                    Set set = (Set) ((LinkedHashMap) this.a.LIZIZ).get(obj6);
                    if (set == null) {
                        return false;
                    }
                    if (!zBooleanValue) {
                        if (set.contains(str)) {
                            return false;
                        }
                        set.add(str);
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.putAll(this.a.LIZ.z);
                    DitoPageInfo ditoPageInfo = this.a.LIZ.f;
                    if (ditoPageInfo != null && (globalTrackParams = ditoPageInfo.getGlobalTrackParams()) != null) {
                        linkedHashMap2 = C1912220zkf.LJIJ(globalTrackParams);
                    } else {
                        linkedHashMap2 = new LinkedHashMap();
                    }
                    linkedHashMap3.putAll(linkedHashMap2);
                    DitoActionProvider ditoActionProvider = this.a;
                    BaseDitoModel<?> baseDitoModel = actionParams.LIZJ;
                    if (baseDitoModel != null) {
                        c1910330zhc = baseDitoModel.LIZIZ;
                    }
                    ditoActionProvider.getClass();
                    DitoActionProvider.LIZIZ(linkedHashMap3, c1910330zhc);
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            if (key == null || (string2 = key.toString()) == null) {
                                string2 = "";
                            }
                            Object value = entry.getValue();
                            if (value == null || (string3 = value.toString()) == null) {
                                string3 = "";
                            }
                            linkedHashMap3.put(string2, string3);
                        }
                    }
                    Map<String, Object> map2 = actionParams.LIZLLL;
                    if (map2 != null) {
                        for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                            String key2 = entry2.getKey();
                            Object value2 = entry2.getValue();
                            if (value2 == null || (string = value2.toString()) == null) {
                                string = "";
                            }
                            linkedHashMap3.put(key2, string);
                        }
                    }
                    Dito dito = Dito.LIZ;
                    InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
                    if (interfaceC1293750jf8LJII != null) {
                        ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ(str, linkedHashMap3);
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        linkedHashMap.put("locate", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$9
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF actionParams) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                new DitoLocateActionHandler(this.a.LIZ).LJJIFFI(this.a.LIZ, actionParams);
                return true;
            }
        });
        linkedHashMap.put("load_headless_lynx", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.dito.common.provider.DitoActionProvider$actionMap$1$10
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
                String strLIZ;
                Object objCreateFailure;
                String pageKey;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                DitoActionProvider ditoActionProvider = this.a;
                ditoActionProvider.getClass();
                Map<String, Object> map = ditoAction.LJII;
                if (map != null) {
                    strLIZ = C556101zQ.LIZ(map, "url");
                } else {
                    strLIZ = null;
                }
                Context context = viewModel.a.getContext();
                if (context != null && C1912220zkf.LJIIIZ(strLIZ)) {
                    try {
                        JsonObject asJsonObject = viewModel.f7976m.toJsonTree(ditoAction.LJII).getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject, "viewModel.ditoGson.run {…           }.asJsonObject");
                        objCreateFailure = new C1279420jI1(asJsonObject);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.pro4.dit23", "hlohea9ly", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C1279420jI1 c1279420jI1 = (C1279420jI1) objCreateFailure;
                    if (c1279420jI1 == null) {
                        Function1<C1917600ztL<Object>, Unit> function1 = ditoAction.LJ;
                        if (function1 != null) {
                            function1.invoke(new C1917600ztL<>(0, "failed to load headless lynx, failed to parse component data", null, false));
                            return true;
                        }
                    } else {
                        Intrinsics.checkNotNull(strLIZ);
                        DitoNode ditoNode = new DitoNode("component", "lynx", false, "refresh", false, c1279420jI1, 1, null, null, MapsKt__MapsKt.mapOf(TuplesKt.to("url", strLIZ), TuplesKt.to("priority", String.valueOf(ditoActionProvider.LIZLLL))), null, false, null, null, null, null, null, null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("headless-");
                        sb.append(Math.random());
                        String id = null;
                        C1910330zhc c1910330zhc = new C1910330zhc(ditoNode, StringBuilderCache.release(sb), (C1910330zhc) null, 12);
                        BaseDitoModel<?> baseDitoModelLIZLLL = viewModel.j.LIZLLL(c1910330zhc, true);
                        if (baseDitoModelLIZLLL == null) {
                            Function1<C1917600ztL<Object>, Unit> function12 = ditoAction.LJ;
                            if (function12 != null) {
                                function12.invoke(new C1917600ztL<>(0, "failed to load headless lynx, failed to create model", null, false));
                                return true;
                            }
                        } else {
                            BaseDitoView<?> baseDitoViewLIZLLL = viewModel.h.LIZLLL(context, c1910330zhc, baseDitoModelLIZLLL);
                            if (baseDitoViewLIZLLL == null) {
                                Function1<C1917600ztL<Object>, Unit> function13 = ditoAction.LJ;
                                if (function13 != null) {
                                    function13.invoke(new C1917600ztL<>(0, "failed to load headless lynx, failed to create dito view", null, false));
                                    return true;
                                }
                            } else {
                                baseDitoViewLIZLLL.setAutoDestroy(false);
                                baseDitoViewLIZLLL.LJJIII(baseDitoModelLIZLLL, 0);
                                viewModel.g.LJJLIIIIJ().observeForever(new AObserverS398S0200000_37(ditoActionProvider, baseDitoViewLIZLLL, 5));
                                Dito dito = Dito.LIZ;
                                InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
                                if (interfaceC1293750jf8LJII != null) {
                                    Pair[] pairArr = new Pair[4];
                                    pairArr[0] = TuplesKt.to("dito_scene", viewModel.d);
                                    DitoPageInfo ditoPageInfo = viewModel.f;
                                    if (ditoPageInfo != null) {
                                        pageKey = ditoPageInfo.getPageKey();
                                    } else {
                                        pageKey = null;
                                    }
                                    pairArr[1] = TuplesKt.to("dito_page_key", pageKey);
                                    DitoPageInfo ditoPageInfo2 = viewModel.f;
                                    if (ditoPageInfo2 != null) {
                                        id = ditoPageInfo2.getId();
                                    }
                                    pairArr[2] = TuplesKt.to("dito_page_entity_id", id);
                                    pairArr[3] = TuplesKt.to("url", strLIZ);
                                    ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("dito_load_headless_lynx", MapsKt__MapsKt.mapOf(pairArr));
                                }
                                Function1<C1917600ztL<Object>, Unit> function14 = ditoAction.LJ;
                                if (function14 != null) {
                                    function14.invoke(new C1917600ztL<>(1, null, null, false));
                                    return true;
                                }
                            }
                        }
                    }
                } else {
                    Function1<C1917600ztL<Object>, Unit> function15 = ditoAction.LJ;
                    if (function15 != null) {
                        function15.invoke(new C1917600ztL<>(0, "activity is null or url is null", null, false));
                    }
                }
                return true;
            }
        });
        this.LJ = linkedHashMap;
    }

    public static void LIZIZ(Map mobMap, C1910330zhc c1910330zhc) {
        C1279420jI1 data;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        Set<String> setKeySet;
        String asString;
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        if (c1910330zhc == null) {
            return;
        }
        LIZIZ(mobMap, c1910330zhc.LIZJ);
        DitoNode ditoNode = c1910330zhc.LIZ;
        if (ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject = jsonObject.getAsJsonObject("components_track_params")) != null && (setKeySet = asJsonObject.keySet()) != null) {
            for (String it : setKeySet) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                JsonElement jsonElement = asJsonObject.get(it);
                if (jsonElement == null || !(!(jsonElement instanceof JsonNull)) || (asString = jsonElement.getAsString()) == null) {
                    asString = "";
                }
                mobMap.put(it, asString);
            }
        }
    }
}
