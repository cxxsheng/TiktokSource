package com.bytedance.ies.ugc.aweme.dito.provider;

import X.C028L;
import X.C1002310c54;
import X.C1279410jI0;
import X.C1910320zhb;
import X.C1911940zkD;
import X.C1911970zkG;
import X.C1917470zt8;
import X.C1917650ztQ;
import X.C506450Jmq;
import X.InterfaceC1912030zkM;
import X.InterfaceC1912050zkO;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoActionProvider implements InterfaceC1912030zkM {
    public final DitoViewModel LIZ;
    public final Map<String, Set<String>> LIZIZ;
    public final Map<String, InterfaceC1912050zkO> LIZJ;

    @Override // X.InterfaceC1912030zkM
    public final Map<String, InterfaceC1912050zkO> LIZ() {
        return this.LIZJ;
    }

    public DitoActionProvider(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.LIZ = ditoViewModel;
        this.LIZIZ = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dispatch", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$1
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD actionParams) {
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
                C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) this.a.LIZ.q).get(obj);
                if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null && (actions = ditoNode.getActions(str)) != null) {
                    DitoViewModel.LIZJ(this.a.LIZ, actions, null, null, null, null, 30);
                    return true;
                }
                return false;
            }
        });
        linkedHashMap.put("request", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$2
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:57:0x011c  */
            /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1912050zkO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJJIIZ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r17, X.C1911940zkD r18) {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$2.LJJIIZ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, X.0zkD):boolean");
            }
        });
        linkedHashMap.put("clear", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$3
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD actionParams) {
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
                DitoExtUtilsKt.LIZ(this.a.LIZ, str);
                return true;
            }
        });
        linkedHashMap.put("remove", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$4
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD actionParams) {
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
                DitoExtUtilsKt.LJIILIIL(this.a.LIZ, str);
                return true;
            }
        });
        linkedHashMap.put("refresh", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$5
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x0154 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x014d A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:47:0x00e7, B:49:0x0109, B:51:0x0118, B:53:0x0122, B:55:0x0128, B:56:0x0130, B:58:0x0136, B:61:0x013d, B:59:0x0139, B:65:0x0147, B:67:0x014d, B:68:0x0154, B:69:0x0158), top: B:118:0x00e7 }] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0184  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01b6  */
            @Override // X.InterfaceC1912050zkO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJJIIZ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r18, X.C1911940zkD r19) {
                /*
                    Method dump skipped, instructions count: 677
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$5.LJJIIZ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, X.0zkD):boolean");
            }
        });
        linkedHashMap.put("dito_quit", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$6
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD actionParams) {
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
        linkedHashMap.put("dito_route", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$7
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD actionParams) {
                String str;
                Map linkedHashMap2;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                Map<String, Object> params = actionParams.LIZ.getParams();
                if (params == null) {
                    return false;
                }
                Object obj = params.get("base_url");
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    return false;
                }
                Object obj2 = params.get("query_items");
                if (obj2 instanceof Map) {
                    linkedHashMap2 = (Map) obj2;
                } else {
                    linkedHashMap2 = null;
                }
                Map<String, String> mapLIZLLL = C1917470zt8.LIZLLL(this.a.LIZ);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                linkedHashMap3.putAll(linkedHashMap2);
                linkedHashMap3.putAll(mapLIZLLL);
                String strLIZ = C028L.LIZ(str, linkedHashMap3, null, 12);
                Context context = this.a.LIZ.a.getContext();
                if (context != null) {
                    SmartRouter.buildRoute(context, strLIZ).open();
                    return true;
                }
                return true;
            }
        });
        linkedHashMap.put("DitoUserTrack", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$8
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD actionParams) {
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
                C1910320zhb c1910320zhb = null;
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
                    linkedHashMap3.putAll(this.a.LIZ.y);
                    DitoPageInfo ditoPageInfo = this.a.LIZ.f;
                    if (ditoPageInfo != null && (globalTrackParams = ditoPageInfo.getGlobalTrackParams()) != null) {
                        linkedHashMap2 = DitoExtUtilsKt.LJIIZILJ(globalTrackParams);
                    } else {
                        linkedHashMap2 = new LinkedHashMap();
                    }
                    linkedHashMap3.putAll(linkedHashMap2);
                    DitoActionProvider ditoActionProvider = this.a;
                    BaseDitoModel<?> baseDitoModel = actionParams.LIZJ;
                    if (baseDitoModel != null) {
                        c1910320zhb = baseDitoModel.LIZIZ;
                    }
                    ditoActionProvider.getClass();
                    DitoActionProvider.LIZIZ(linkedHashMap3, c1910320zhb);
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
                    C1002310c54.LIZJ(str, linkedHashMap3);
                    return true;
                }
                return false;
            }
        });
        linkedHashMap.put("locate", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$9
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD actionParams) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                new DitoLocateActionHandler(this.a.LIZ).LJJIIZ(this.a.LIZ, actionParams);
                return true;
            }
        });
        linkedHashMap.put("load_headless_lynx", new InterfaceC1912050zkO() { // from class: com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider$actionMap$1$10
            @Override // X.InterfaceC1912050zkO
            public final String getName() {
                return C1911970zkG.LIZ(this);
            }

            @Override // X.InterfaceC1912050zkO
            public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD ditoAction) {
                String string;
                Object objCreateFailure;
                String pageKey;
                String id;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                this.a.getClass();
                Map<String, Object> map = ditoAction.LJII;
                if (map != null) {
                    string = PublishEventKt.getString(map, "url");
                } else {
                    string = null;
                }
                Context context = viewModel.a.getContext();
                if (context != null && StringUtilKt.isNotNullOrEmpty(string)) {
                    try {
                        JsonObject asJsonObject = viewModel.n.toJsonTree(ditoAction.LJII).getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                        objCreateFailure = new C1279410jI0(asJsonObject);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.pro4.dit23", "hlohea9ly", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C1279410jI0 c1279410jI0 = (C1279410jI0) objCreateFailure;
                    if (c1279410jI0 == null) {
                        Function1<C1917650ztQ<Object>, Unit> function1 = ditoAction.LJ;
                        if (function1 != null) {
                            function1.invoke(new C1917650ztQ<>(0, "failed to load headless lynx, failed to parse component data", null, false));
                            return true;
                        }
                    } else {
                        Intrinsics.checkNotNull(string);
                        DitoNode ditoNode = new DitoNode("component", "lynx", false, "refresh", false, c1279410jI0, 1, null, null, MapsKt__MapsKt.mapOf(TuplesKt.to("url", string), TuplesKt.to("priority", String.valueOf(LynxViewPriorityLoaderOld.LJIILLIIL))), null, false, null, null, null, null, null, null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("headless-");
                        sb.append(Math.random());
                        C1910320zhb c1910320zhb = new C1910320zhb(ditoNode, StringBuilderCache.release(sb), (C1910320zhb) null, 12);
                        BaseDitoModel<?> baseDitoModelLIZLLL = viewModel.j.LIZLLL(c1910320zhb, true);
                        if (baseDitoModelLIZLLL == null) {
                            Function1<C1917650ztQ<Object>, Unit> function12 = ditoAction.LJ;
                            if (function12 != null) {
                                function12.invoke(new C1917650ztQ<>(0, "failed to load headless lynx, failed to create model", null, false));
                                return true;
                            }
                        } else {
                            BaseDitoView<?> baseDitoViewLIZJ = viewModel.h.LIZJ(context, c1910320zhb, baseDitoModelLIZLLL);
                            if (baseDitoViewLIZJ == null) {
                                Function1<C1917650ztQ<Object>, Unit> function13 = ditoAction.LJ;
                                if (function13 != null) {
                                    function13.invoke(new C1917650ztQ<>(0, "failed to load headless lynx, failed to create dito view", null, false));
                                    return true;
                                }
                            } else {
                                baseDitoViewLIZJ.setAutoDestroy(false);
                                baseDitoViewLIZJ.LJJIJIIJI(baseDitoModelLIZLLL, 0);
                                viewModel.g.LJJLI().observeForever(new C506450Jmq(new ALambdaS921S0100000_37((BaseDitoView) baseDitoViewLIZJ, 203)));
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
                                } else {
                                    id = null;
                                }
                                pairArr[2] = TuplesKt.to("dito_page_entity_id", id);
                                pairArr[3] = TuplesKt.to("url", string);
                                C1002310c54.LIZJ("dito_load_headless_lynx", MapsKt__MapsKt.mapOf(pairArr));
                                Function1<C1917650ztQ<Object>, Unit> function14 = ditoAction.LJ;
                                if (function14 != null) {
                                    function14.invoke(new C1917650ztQ<>(1, null, null, false));
                                    return true;
                                }
                            }
                        }
                    }
                } else {
                    Function1<C1917650ztQ<Object>, Unit> function15 = ditoAction.LJ;
                    if (function15 != null) {
                        function15.invoke(new C1917650ztQ<>(0, "activity is null or url is null", null, false));
                    }
                }
                return true;
            }
        });
        this.LIZJ = linkedHashMap;
    }

    public static void LIZIZ(Map mobMap, C1910320zhb c1910320zhb) {
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        Set<String> setKeySet;
        String asString;
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        if (c1910320zhb == null) {
            return;
        }
        LIZIZ(mobMap, c1910320zhb.LIZJ);
        DitoNode ditoNode = c1910320zhb.LIZ;
        if (ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject = jsonObject.getAsJsonObject("components_track_params")) != null && (setKeySet = asJsonObject.keySet()) != null) {
            for (String str : setKeySet) {
                JsonElement jsonElement = asJsonObject.get(str);
                if (jsonElement == null || !(!(jsonElement instanceof JsonNull)) || (asString = jsonElement.getAsString()) == null) {
                    asString = "";
                }
                mobMap.put(str, asString);
            }
        }
    }
}
