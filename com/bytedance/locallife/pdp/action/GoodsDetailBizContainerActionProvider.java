package com.bytedance.locallife.pdp.action;

import X.C01Q0;
import X.C0CZ0;
import X.C0CZ1;
import X.C0CZT;
import X.C1018770cVc;
import X.C1018780cVd;
import X.C1279420jI1;
import X.C16BL;
import X.C16OB;
import X.C1910330zhc;
import X.C1911960zkF;
import X.C1911980zkH;
import X.C1HO0;
import X.C1HO1;
import X.C1HO2;
import X.InterfaceC1493690orc;
import X.InterfaceC1507250pDU;
import X.InterfaceC1912040zkN;
import X.InterfaceC1912060zkP;
import X.InterfaceC1913790znC;
import X.InterfaceC1916910zsE;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class GoodsDetailBizContainerActionProvider implements InterfaceC1912040zkN {
    public final DitoViewModel LIZ;
    public final InterfaceC1916910zsE LIZIZ;
    public final Map<String, InterfaceC1912060zkP> LIZJ;

    @Override // X.InterfaceC1912040zkN
    public final Map<String, InterfaceC1912060zkP> LIZ() {
        return this.LIZJ;
    }

    public GoodsDetailBizContainerActionProvider(DitoViewModel ditoViewModel, InterfaceC1916910zsE bizContext) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        this.LIZ = ditoViewModel;
        this.LIZIZ = bizContext;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("openShortImagePreview", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$1
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
                Object objCreateFailure;
                JsonElement jsonElement;
                boolean z;
                List<String> listLIZIZ;
                String strRelease;
                Boolean bool;
                C1279420jI1 data;
                JsonObject jsonObject;
                C1279420jI1 data2;
                JsonObject jsonObject2;
                Object obj;
                int i;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Context context = this.a.LIZ.a.getContext();
                if (context == null) {
                    return true;
                }
                Unit unit = null;
                try {
                    Map<String, Object> params = ditoAction.LIZ.getParams();
                    if (params != null) {
                        obj = params.get("index");
                    } else {
                        obj = null;
                    }
                    String str = (String) obj;
                    if (str != null) {
                        i = Integer.parseInt(str);
                    } else {
                        i = 0;
                    }
                    objCreateFailure = Integer.valueOf(i);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$1", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = 0;
                }
                int iIntValue = ((Number) objCreateFailure).intValue();
                BaseDitoModel<?> baseDitoModel = ditoAction.LIZJ;
                if (baseDitoModel != null) {
                    C1910330zhc c1910330zhc = baseDitoModel.LIZIZ;
                    while (true) {
                        if (c1910330zhc == null) {
                            break;
                        }
                        DitoNode ditoNode = c1910330zhc.LIZ;
                        if (ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && jsonObject.has("shortImageParams")) {
                            DitoNode ditoNode2 = c1910330zhc.LIZ;
                            if (ditoNode2 == null || (data2 = ditoNode2.getData()) == null || (jsonObject2 = data2.LIZ) == null) {
                                break;
                            }
                            jsonElement = jsonObject2.get("shortImageParams");
                        } else {
                            c1910330zhc = c1910330zhc.LIZJ;
                        }
                    }
                    jsonElement = null;
                } else {
                    jsonElement = null;
                }
                GoodsDetailBizContainerActionProvider goodsDetailBizContainerActionProvider = this.a;
                if (jsonElement != null) {
                    try {
                        C0CZ1 c0cz1 = (C0CZ1) goodsDetailBizContainerActionProvider.LIZ.f7976m.fromJson(jsonElement, C0CZ1.class);
                        if (c0cz1 != null && (listLIZIZ = c0cz1.LIZIZ()) != null && listLIZIZ.size() > 0) {
                            InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
                            List<String> listLIZIZ2 = c0cz1.LIZIZ();
                            if (listLIZIZ2 == null) {
                                listLIZIZ2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            List<String> listLIZ = c0cz1.LIZ();
                            if (listLIZ == null) {
                                listLIZ = CollectionsKt__CollectionsKt.emptyList();
                            }
                            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("openShortImagePreview");
                            try {
                                sb.append(System.currentTimeMillis());
                                strRelease = StringBuilderCache.release(sb);
                                bool = Boolean.FALSE;
                                z = true;
                            } catch (Throwable th2) {
                                th = th2;
                                z = true;
                                CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$1", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return z;
                            }
                            try {
                                interfaceC1493690orcLJJJ.LJJI(context, listLIZIZ2, mutableList, iIntValue, false, false, true, false, null, strRelease, bool, bool);
                            } catch (Throwable th3) {
                                th = th3;
                                CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$1", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return z;
                            }
                        } else {
                            z = true;
                        }
                        unit = Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        z = true;
                    }
                } else {
                    z = true;
                }
                Result.m1866constructorimpl(unit);
                return z;
            }
        });
        linkedHashMap.put("openLongImagePreview", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$2
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
                Object objCreateFailure;
                JsonElement jsonElement;
                boolean z;
                List<String> listLIZIZ;
                String strRelease;
                Boolean bool;
                C1279420jI1 data;
                JsonObject jsonObject;
                C1279420jI1 data2;
                JsonObject jsonObject2;
                Object obj;
                int i;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Context context = this.a.LIZ.a.getContext();
                if (context == null) {
                    return true;
                }
                Unit unit = null;
                try {
                    Map<String, Object> params = ditoAction.LIZ.getParams();
                    if (params != null) {
                        obj = params.get("index");
                    } else {
                        obj = null;
                    }
                    String str = (String) obj;
                    if (str != null) {
                        i = Integer.parseInt(str);
                    } else {
                        i = 0;
                    }
                    objCreateFailure = Integer.valueOf(i);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$2", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = 0;
                }
                int iIntValue = ((Number) objCreateFailure).intValue();
                BaseDitoModel<?> baseDitoModel = ditoAction.LIZJ;
                if (baseDitoModel != null) {
                    C1910330zhc c1910330zhc = baseDitoModel.LIZIZ;
                    while (true) {
                        if (c1910330zhc == null) {
                            break;
                        }
                        DitoNode ditoNode = c1910330zhc.LIZ;
                        if (ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && jsonObject.has("longImageParams")) {
                            DitoNode ditoNode2 = c1910330zhc.LIZ;
                            if (ditoNode2 == null || (data2 = ditoNode2.getData()) == null || (jsonObject2 = data2.LIZ) == null) {
                                break;
                            }
                            jsonElement = jsonObject2.get("longImageParams");
                        } else {
                            c1910330zhc = c1910330zhc.LIZJ;
                        }
                    }
                    jsonElement = null;
                } else {
                    jsonElement = null;
                }
                GoodsDetailBizContainerActionProvider goodsDetailBizContainerActionProvider = this.a;
                if (jsonElement != null) {
                    try {
                        C0CZ1 c0cz1 = (C0CZ1) goodsDetailBizContainerActionProvider.LIZ.f7976m.fromJson(jsonElement, C0CZ1.class);
                        if (c0cz1 != null && (listLIZIZ = c0cz1.LIZIZ()) != null && listLIZIZ.size() > 0) {
                            InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
                            List<String> listLIZIZ2 = c0cz1.LIZIZ();
                            if (listLIZIZ2 == null) {
                                listLIZIZ2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            List<String> listLIZ = c0cz1.LIZ();
                            if (listLIZ == null) {
                                listLIZ = CollectionsKt__CollectionsKt.emptyList();
                            }
                            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("openShortImagePreview");
                            try {
                                sb.append(System.currentTimeMillis());
                                strRelease = StringBuilderCache.release(sb);
                                bool = Boolean.FALSE;
                                z = true;
                            } catch (Throwable th2) {
                                th = th2;
                                z = true;
                                CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$2", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return z;
                            }
                            try {
                                interfaceC1493690orcLJJJ.LJJI(context, listLIZIZ2, mutableList, iIntValue, false, false, true, false, null, strRelease, bool, bool);
                            } catch (Throwable th3) {
                                th = th3;
                                CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$2", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return z;
                            }
                        } else {
                            z = true;
                        }
                        unit = Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        z = true;
                    }
                } else {
                    z = true;
                }
                Result.m1866constructorimpl(unit);
                return z;
            }
        });
        linkedHashMap.put("tracker", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$3
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
                Object obj;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Map<String, Object> params = ditoAction.LIZ.getParams();
                Object obj2 = null;
                if (params != null) {
                    obj = params.get("eventName");
                } else {
                    obj = null;
                }
                String str = (String) obj;
                if (str == null) {
                    return false;
                }
                Map<String, Object> params2 = ditoAction.LIZ.getParams();
                if (params2 != null) {
                    obj2 = params2.get("eventParams");
                }
                Map map = (Map) obj2;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : ditoAction.LIZLLL.entrySet()) {
                    try {
                        String string = entry.getValue().toString();
                        if (!TextUtils.isEmpty(string)) {
                            linkedHashMap2.put(entry.getKey(), string);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$3", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (map != null) {
                    for (Map.Entry entry2 : map.entrySet()) {
                        try {
                            if (entry2.getValue() instanceof Double) {
                                Object key = entry2.getKey();
                                Object value = entry2.getValue();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Double");
                                linkedHashMap2.put(key, String.valueOf((int) ((Double) value).doubleValue()));
                            } else {
                                linkedHashMap2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$3", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                }
                new C16OB(this.a.LIZIZ).LIZIZ(str, linkedHashMap2);
                return true;
            }
        });
        linkedHashMap.put("openImagePreview", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$4
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
                Object obj;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Context context = this.a.LIZ.a.getContext();
                if (context == null) {
                    return true;
                }
                Map<String, Object> params = ditoAction.LIZ.getParams();
                if (params != null) {
                    obj = params.get("data");
                } else {
                    obj = null;
                }
                C0CZ0 c0cz0 = (C0CZ0) obj;
                if (c0cz0 == null) {
                    return false;
                }
                List<String> list = c0cz0.LIZ;
                if (list != null && list.size() > 0) {
                    InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
                    List<String> listEmptyList = c0cz0.LIZ;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> listEmptyList2 = c0cz0.LIZIZ;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList2);
                    int i = c0cz0.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openImagePreview");
                    sb.append(System.currentTimeMillis());
                    String strRelease = StringBuilderCache.release(sb);
                    Boolean bool = Boolean.FALSE;
                    interfaceC1493690orcLJJJ.LJJI(context, listEmptyList, mutableList, i, false, false, true, false, null, strRelease, bool, bool);
                }
                return true;
            }
        });
        linkedHashMap.put("openPoiFeed", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$5
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
                Object obj;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Context context = this.a.LIZ.a.getContext();
                if (context == null) {
                    return true;
                }
                Map<String, Object> params = ditoAction.LIZ.getParams();
                if (params != null) {
                    obj = params.get("data");
                } else {
                    obj = null;
                }
                C16BL c16bl = (C16BL) obj;
                if (c16bl == null) {
                    return false;
                }
                HostServiceUtilsKt.LIZIZ().LJJIJIL(context, c16bl);
                return true;
            }
        });
        linkedHashMap.put("openPreviewImageDetailPage", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$6
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
                Object obj;
                JsonArray jsonArrayLIZIZ;
                JsonArray jsonArrayLIZJ;
                JsonArray jsonArrayLIZLLL;
                JsonObject jsonObjectLIZ;
                String strLJFF;
                String strLIZIZ;
                String strLIZJ;
                String strLIZLLL;
                String strLJ;
                String strLJFF2;
                C1HO2 c1ho2LJI;
                C1HO2 c1ho2LJI2;
                C1HO2 c1ho2LJI3;
                C1HO2 c1ho2LJI4;
                C1HO2 c1ho2LJI5;
                C1HO2 c1ho2LJI6;
                JsonObject jsonObjectLIZ2;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Context context = this.a.LIZ.a.getContext();
                if (context == null) {
                    return true;
                }
                Map<String, Object> params = ditoAction.LIZ.getParams();
                JsonObject jsonObjectLJ = null;
                if (params != null) {
                    obj = params.get("data");
                } else {
                    obj = null;
                }
                C1018780cVd c1018780cVd = (C1018780cVd) obj;
                if (c1018780cVd == null) {
                    return false;
                }
                JsonObject jsonObject = new JsonObject();
                JsonObject jsonObject2 = new JsonObject();
                C1HO1 c1ho1 = c1018780cVd.LIZ;
                if (c1ho1 != null) {
                    jsonArrayLIZIZ = c1ho1.LIZIZ();
                } else {
                    jsonArrayLIZIZ = null;
                }
                jsonObject2.add("head_image_tabs", jsonArrayLIZIZ);
                jsonObject.add("head_image_tabs", jsonObject2);
                C1HO1 c1ho12 = c1018780cVd.LIZ;
                if (c1ho12 != null) {
                    jsonArrayLIZJ = c1ho12.LIZJ();
                } else {
                    jsonArrayLIZJ = null;
                }
                jsonObject.add("images", jsonArrayLIZJ);
                jsonObject.addProperty("force_view_pager", Boolean.TRUE);
                jsonObject.addProperty("position", Integer.valueOf(c1018780cVd.LIZIZ));
                jsonObject.addProperty("uniqueId", UUID.randomUUID().toString());
                C1HO1 c1ho13 = c1018780cVd.LIZ;
                if (c1ho13 != null) {
                    jsonArrayLIZLLL = c1ho13.LIZLLL();
                } else {
                    jsonArrayLIZLLL = null;
                }
                jsonObject.add("item_group_list", jsonArrayLIZLLL);
                C1HO1 c1ho14 = c1018780cVd.LIZ;
                if (c1ho14 != null && (jsonObjectLIZ2 = c1ho14.LIZ()) != null) {
                    for (Map.Entry<String, JsonElement> entry : jsonObjectLIZ2.entrySet()) {
                        jsonObject.add(entry.getKey(), entry.getValue());
                    }
                }
                JsonObject jsonObject3 = new JsonObject();
                GoodsDetailBizContainerActionProvider goodsDetailBizContainerActionProvider = this.a;
                C1HO1 c1ho15 = c1018780cVd.LIZ;
                if (c1ho15 != null && (c1ho2LJI6 = c1ho15.LJI()) != null) {
                    jsonObjectLIZ = c1ho2LJI6.LIZ();
                } else {
                    jsonObjectLIZ = null;
                }
                jsonObject3.add("buttonInfo", jsonObjectLIZ);
                C1HO1 c1ho16 = c1018780cVd.LIZ;
                if (c1ho16 != null && (c1ho2LJI5 = c1ho16.LJI()) != null) {
                    strLJFF = c1ho2LJI5.LJFF();
                } else {
                    strLJFF = null;
                }
                jsonObject3.addProperty("productName", strLJFF);
                C1HO1 c1ho17 = c1018780cVd.LIZ;
                if (c1ho17 != null && (c1ho2LJI4 = c1ho17.LJI()) != null) {
                    strLIZIZ = c1ho2LJI4.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                jsonObject3.addProperty("currentPriceStr", strLIZIZ);
                C1HO1 c1ho18 = c1018780cVd.LIZ;
                if (c1ho18 != null && (c1ho2LJI3 = c1ho18.LJI()) != null) {
                    strLIZJ = c1ho2LJI3.LIZJ();
                } else {
                    strLIZJ = null;
                }
                jsonObject3.addProperty("discountText", strLIZJ);
                C1HO1 c1ho19 = c1018780cVd.LIZ;
                if (c1ho19 != null && (c1ho2LJI2 = c1ho19.LJI()) != null) {
                    strLIZLLL = c1ho2LJI2.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                jsonObject3.addProperty("originPriceStr", strLIZLLL);
                C1HO1 c1ho110 = c1018780cVd.LIZ;
                if (c1ho110 != null && (c1ho2LJI = c1ho110.LJI()) != null) {
                    strLJ = c1ho2LJI.LJ();
                } else {
                    strLJ = null;
                }
                jsonObject3.addProperty("paySubText", strLJ);
                jsonObject3.addProperty("traceSessionId", goodsDetailBizContainerActionProvider.LIZ.z.get("dito_trace_session_id"));
                jsonObject.add("preview_pay_button", jsonObject3);
                C1HO1 c1ho111 = c1018780cVd.LIZ;
                if (c1ho111 != null) {
                    jsonObjectLJ = c1ho111.LJ();
                }
                jsonObject.add("logParams", jsonObjectLJ);
                InterfaceC1913790znC interfaceC1913790znCLJJJJZ = HostServiceUtilsKt.LJJJJZ();
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "pageData.toString()");
                interfaceC1913790znCLJJJJZ.LIZ(string, "preview_image_data");
                C1HO1 c1ho112 = c1018780cVd.LIZ;
                if (c1ho112 != null && (strLJFF2 = c1ho112.LJFF()) != null) {
                    GoodsDetailBizContainerActionProvider goodsDetailBizContainerActionProvider2 = this.a;
                    Uri uriBuild = Uri.parse(strLJFF2).buildUpon().appendQueryParameter("trace_session_id", goodsDetailBizContainerActionProvider2.LIZ.z.get("dito_trace_session_id")).appendQueryParameter("activity_id", new C16OB(goodsDetailBizContainerActionProvider2.LIZIZ).LIZ().get("product_id")).appendQueryParameter("product_id", new C16OB(goodsDetailBizContainerActionProvider2.LIZIZ).LIZ().get("product_id")).build();
                    InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                    String string2 = uriBuild.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "schema.toString()");
                    interfaceC1507250pDULJJJJI.LJFF(context, string2).LIZ();
                }
                return true;
            }
        });
        linkedHashMap.put("openFoodBigImagePage", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$7
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) throws JSONException {
                Object obj;
                JsonArray jsonArrayLIZJ;
                JsonArray jsonArrayLIZLLL;
                JsonArray jsonArrayLJFF;
                String strLIZ;
                String strLJFF;
                String strLJ;
                String strLIZLLL;
                String strLIZIZ;
                String strLIZJ;
                String strLIZIZ2;
                List<C01Q0> listLJ;
                C1HO2 c1ho2LJI;
                C1HO2 c1ho2LJI2;
                C1HO2 c1ho2LJI3;
                C1HO2 c1ho2LJI4;
                C1HO2 c1ho2LJI5;
                Integer numValueOf;
                JsonArray jsonArrayLIZLLL2;
                JsonElement jsonElement;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Context context = this.a.LIZ.a.getContext();
                if (context == null) {
                    return true;
                }
                Map<String, Object> params = ditoAction.LIZ.getParams();
                if (params != null) {
                    obj = params.get("data");
                } else {
                    obj = null;
                }
                C1018770cVc c1018770cVc = (C1018770cVc) obj;
                if (c1018770cVc == null) {
                    return false;
                }
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("save_image_slide_data_");
                sb.append(this.a.LIZ.z.get("dito_trace_session_id"));
                String strRelease = StringBuilderCache.release(sb);
                JsonObject jsonObject = new JsonObject();
                C1HO0 c1ho0 = c1018770cVc.LIZ;
                if (c1ho0 != null) {
                    jsonArrayLIZJ = c1ho0.LIZJ();
                } else {
                    jsonArrayLIZJ = null;
                }
                jsonObject.add("imageItemsTag", jsonArrayLIZJ);
                C1HO0 c1ho02 = c1018770cVc.LIZ;
                if (c1ho02 != null) {
                    jsonArrayLIZLLL = c1ho02.LIZLLL();
                } else {
                    jsonArrayLIZLLL = null;
                }
                jsonObject.add("imageItemsTagIndex", jsonArrayLIZLLL);
                C1HO0 c1ho03 = c1018770cVc.LIZ;
                if (c1ho03 != null) {
                    jsonArrayLJFF = c1ho03.LJFF();
                } else {
                    jsonArrayLJFF = null;
                }
                jsonObject.add("items", jsonArrayLJFF);
                try {
                    C1HO0 c1ho04 = c1018770cVc.LIZ;
                    if (c1ho04 != null && (jsonArrayLIZLLL2 = c1ho04.LIZLLL()) != null && (jsonElement = jsonArrayLIZLLL2.get(c1018770cVc.LIZIZ)) != null) {
                        numValueOf = Integer.valueOf(jsonElement.getAsInt());
                    } else {
                        numValueOf = null;
                    }
                    jsonObject.addProperty("activeKey", numValueOf);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.pd.act1.GoodsDetailBizContainerActionProvider$actionMap$1$7", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                jsonObject.addProperty("uniqueId", string);
                InterfaceC1913790znC interfaceC1913790znCLJJJJZ = HostServiceUtilsKt.LJJJJZ();
                String string2 = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "imageData.toString()");
                interfaceC1913790znCLJJJJZ.LIZ(string2, strRelease);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, "group_on");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …             }.toString()");
                C1HO0 c1ho05 = c1018770cVc.LIZ;
                if (c1ho05 == null || (strLIZ = c1ho05.LIZ()) == null) {
                    strLIZ = "";
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                C1HO0 c1ho06 = c1018770cVc.LIZ;
                if (c1ho06 != null && (c1ho2LJI5 = c1ho06.LJI()) != null) {
                    strLJFF = c1ho2LJI5.LJFF();
                } else {
                    strLJFF = null;
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("productName", strLJFF);
                C1HO0 c1ho07 = c1018770cVc.LIZ;
                if (c1ho07 != null && (c1ho2LJI4 = c1ho07.LJI()) != null) {
                    strLJ = c1ho2LJI4.LJ();
                } else {
                    strLJ = null;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("paySubText", strLJ);
                C1HO0 c1ho08 = c1018770cVc.LIZ;
                if (c1ho08 == null || (c1ho2LJI3 = c1ho08.LJI()) == null || (strLIZLLL = c1ho2LJI3.LIZLLL()) == null) {
                    strLIZLLL = null;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("originPriceStr", strLIZLLL);
                C1HO0 c1ho09 = c1018770cVc.LIZ;
                if (c1ho09 == null || (c1ho2LJI2 = c1ho09.LJI()) == null || (strLIZIZ = c1ho2LJI2.LIZIZ()) == null) {
                    strLIZIZ = null;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("currentPriceStr", strLIZIZ);
                C1HO0 c1ho010 = c1018770cVc.LIZ;
                if (c1ho010 != null && (c1ho2LJI = c1ho010.LJI()) != null) {
                    strLIZJ = c1ho2LJI.LIZJ();
                } else {
                    strLIZJ = null;
                }
                Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("discountText", strLIZJ).appendQueryParameter("trace_session_id", this.a.LIZ.z.get("dito_trace_session_id")).appendQueryParameter("data_key", strRelease);
                C1HO0 c1ho011 = c1018770cVc.LIZ;
                if (c1ho011 == null || (strLIZIZ2 = c1ho011.LIZIZ()) == null) {
                    strLIZIZ2 = "";
                }
                Uri.Builder builderAppendQueryParameter6 = Uri.parse(strLIZIZ2).buildUpon().appendQueryParameter("data_key", strRelease).appendQueryParameter("trace_session_id", this.a.LIZ.z.get("dito_trace_session_id"));
                JSONArray jSONArray = new JSONArray();
                C1HO0 c1ho012 = c1018770cVc.LIZ;
                if (c1ho012 != null && (listLJ = c1ho012.LJ()) != null) {
                    int i = 0;
                    for (Object obj2 : listLJ) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C01Q0 c01q0 = (C01Q0) obj2;
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("uri", c01q0.LIZ());
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(c01q0.LIZIZ());
                        jSONObject3.put("url_list", jSONArray2);
                        jSONObject2.put("url", jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put(MiPushMessage.KEY_TITLE, "");
                        jSONObject5.put("index", i2);
                        jSONObject5.put("total", c1018770cVc.LIZ.LJ().size());
                        jSONObject4.put("raw_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                        jSONObject2.put("bottom_container_update", jSONObject4);
                        jSONArray.put(jSONObject2);
                        i = i2;
                    }
                }
                InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("defaultIndex", c1018770cVc.LIZIZ);
                jSONObject6.put(Scene.SCENE_SERVICE, "group_on");
                jSONObject6.put("traceSessionId", "");
                jSONObject6.put("logParams", new JSONObject());
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("photos", jSONArray);
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("lynx_url", builderAppendQueryParameter5);
                jSONObject8.put("raw_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                jSONObject7.put("bottom_container", jSONObject8);
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("lynx_url", builderAppendQueryParameter6);
                jSONObject9.put("raw_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                jSONObject7.put("header_container", jSONObject9);
                jSONObject6.put("data", jSONObject7);
                jSONObject6.put("useDefaultBounce", false);
                jSONObject6.put("uniqueId", string);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "JSONObject().apply {\n   …             }.toString()");
                interfaceC1493690orcLJJJ.LJJJJJL(context, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                return true;
            }
        });
        linkedHashMap.put("jsBroadcast", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider$actionMap$1$8
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            @Override // X.InterfaceC1912060zkP
            public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) throws JSONException {
                Object obj;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                Map<String, Object> params = ditoAction.LIZ.getParams();
                if (params != null) {
                    obj = params.get("data");
                } else {
                    obj = null;
                }
                C0CZT c0czt = (C0CZT) obj;
                if (c0czt == null) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                GoodsDetailBizContainerActionProvider goodsDetailBizContainerActionProvider = this.a;
                jSONObject.put("type", c0czt.LIZ);
                jSONObject.put("trace_session_id", goodsDetailBizContainerActionProvider.LIZ.z.get("dito_trace_session_id"));
                jSONObject.put("params", c0czt.LIZIZ);
                EventCenter.enqueueEvent(new Event("goods_detail_js_broadcast", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
                return true;
            }
        });
        this.LIZJ = linkedHashMap;
    }
}
