package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C028M;
import X.C1015280cPz;
import X.C1504030p8I;
import X.C1906380zbF;
import X.C1906630zbe;
import X.C1908220zeD;
import X.C1908750zf4;
import X.C1908940zfN;
import X.C1909230zfq;
import X.InterfaceC1909220zfp;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiProductInfo;
import com.bytedance.locallife.model.poi.resp.PoiServiceEntryStruct;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessAutoModalViewPlugin extends PoiDetailBizContainerPlugin {
    public static final /* synthetic */ int h = 0;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;

    public final void LJJIIJZLJL() {
        PoiServiceEntryStruct poiServiceEntryStruct;
        String url;
        String str;
        Context context;
        PoiServiceEntryStruct poiServiceEntryStruct2;
        Context context2;
        LinkedHashMap linkedHashMap;
        String poiId;
        String backendType;
        String str2;
        String poiId2;
        String backendType2;
        String str3;
        PoiProductInfo poiProductInfo;
        PoiProductInfo poiProductInfo2;
        String str4;
        JSONObject jSONObject;
        String str5;
        PoiProductInfo poiProductInfo3;
        Context context3;
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null) {
            if (poiBundleLJIJJLI.shouldOpenGoodsDetailAuto()) {
                if (this.f) {
                    return;
                }
                String str6 = "";
                if (!Intrinsics.areEqual(C1908750zf4.LIZIZ, "") && C1908750zf4.LIZ != 0) {
                    C1015280cPz.LIZJ("SHOW_AUTO_GROUPON_TIME", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", C1908750zf4.LIZIZ), TuplesKt.to("enter_from", C1908750zf4.LIZJ), TuplesKt.to("total_time", String.valueOf(System.currentTimeMillis() - C1908750zf4.LIZ))));
                    C1908750zf4.LIZ = 0L;
                    C1908750zf4.LIZIZ = "";
                } else {
                    C1015280cPz.LIZJ("SHOW_AUTO_GROUPON_TIME", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", "error")));
                }
                this.f = true;
                List<String> list = C028M.LIZ;
                String str7 = poiBundleLJIJJLI.modalViewUrl;
                if (str7 != null) {
                    str6 = str7;
                }
                String strLIZ = C028M.LIZ(str6, C1908220zeD.LIZ(poiBundleLJIJJLI));
                LJI().g.LJJJJZI(1, "auto_open_modal_view").setValue(new JSONObject());
                DitoFragment ditoFragmentLJFF = LJFF();
                if (ditoFragmentLJFF != null && (context3 = ditoFragmentLJFF.getContext()) != null && strLIZ != null && C1504030p8I.LIZIZ(strLIZ)) {
                    HostServiceUtilsKt.LJJJJI().LJFF(context3, strLIZ).LIZ();
                    return;
                }
                return;
            }
            if (!poiBundleLJIJJLI.isMiniShowAnchor) {
                if (Intrinsics.areEqual(poiBundleLJIJJLI.enterSource, "poi_collect")) {
                    String grouponProductId = poiBundleLJIJJLI.grouponProductId;
                    Intrinsics.checkNotNullExpressionValue(grouponProductId, "grouponProductId");
                    if (grouponProductId.length() <= 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            PoiDetail poiDetailLJIL = LJIL();
            if (poiDetailLJIL != null && (poiServiceEntryStruct = poiDetailLJIL.poiServiceEntryStruct) != null && (url = poiServiceEntryStruct.getUrl()) != null) {
                InterfaceC1909220zfp interfaceC1909220zfpLJJIJIL = HostServiceUtilsKt.LJJIJIL();
                PoiDetail poiDetailLJIL2 = LJIL();
                if (poiDetailLJIL2 != null && (poiProductInfo3 = poiDetailLJIL2.productInfo) != null) {
                    str = poiProductInfo3.supplierId;
                } else {
                    str = null;
                }
                String strLIZLLL = interfaceC1909220zfpLJJIJIL.LIZLLL(poiBundleLJIJJLI, url, str);
                PoiDetail poiDetailLJIL3 = LJIL();
                if (poiDetailLJIL3 != null && (poiServiceEntryStruct2 = poiDetailLJIL3.poiServiceEntryStruct) != null && poiServiceEntryStruct2.getSchemaType() == 2) {
                    this.e = true;
                    this.g = System.currentTimeMillis();
                    LJI().g.LJJJJZI(1, "auto_open_modal_view").setValue(new JSONObject());
                    InterfaceC1909220zfp interfaceC1909220zfpLJJIJIL2 = HostServiceUtilsKt.LJJIJIL();
                    DitoFragment ditoFragmentLJFF2 = LJFF();
                    if (ditoFragmentLJFF2 != null) {
                        context2 = ditoFragmentLJFF2.getContext();
                    } else {
                        context2 = null;
                    }
                    if (strLIZLLL == null) {
                        strLIZLLL = url;
                    }
                    String str8 = poiBundleLJIJJLI.sessionId;
                    PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
                    if (poiBundleLJIJJLI2 != null && (str4 = poiBundleLJIJJLI2.externalBdpLog) != null && str4.length() != 0) {
                        try {
                            PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
                            if (poiBundleLJIJJLI3 != null) {
                                str5 = poiBundleLJIJJLI3.externalBdpLog;
                            } else {
                                str5 = null;
                            }
                            Intrinsics.checkNotNull(str5);
                            jSONObject = new JSONObject(str5);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.plu.bu.poi212", "gext2bdpl", "org/json/JSONException", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        linkedHashMap = new LinkedHashMap();
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "externalBdpLog.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            Object objOpt = jSONObject.opt(key);
                            if (objOpt != null) {
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                linkedHashMap.put(key, objOpt.toString());
                            }
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    interfaceC1909220zfpLJJIJIL2.LIZIZ(context2, strLIZLLL, str8, linkedHashMap);
                    if (poiBundleLJIJJLI.isMiniShowAnchor) {
                        C1909230zfq c1909230zfq = new C1909230zfq();
                        c1909230zfq.LJ("enter_from", "poi_modal_view");
                        c1909230zfq.LJ("group_id", poiBundleLJIJJLI.awemeid);
                        c1909230zfq.LJ("author_id", poiBundleLJIJJLI.authorId);
                        c1909230zfq.LJ("poi_id", poiBundleLJIJJLI.poiId);
                        c1909230zfq.LJ("poi_backend_type", poiBundleLJIJJLI.backendType);
                        Map<String, String> map = c1909230zfq.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                        C1015280cPz.LIZJ("show_mini_app_modal_view", map);
                        C1909230zfq c1909230zfq2 = new C1909230zfq();
                        c1909230zfq2.LJ("group_id", poiBundleLJIJJLI.awemeid);
                        c1909230zfq2.LJ("author_id", poiBundleLJIJJLI.authorId);
                        PoiDetail poiDetailLJIL4 = LJIL();
                        if (poiDetailLJIL4 != null) {
                            poiId = poiDetailLJIL4.getPoiId();
                        } else {
                            poiId = null;
                        }
                        c1909230zfq2.LJ("poi_id", poiId);
                        PoiDetail poiDetailLJIL5 = LJIL();
                        if (poiDetailLJIL5 != null) {
                            backendType = poiDetailLJIL5.getBackendType();
                        } else {
                            backendType = null;
                        }
                        c1909230zfq2.LJ("poi_backend_type", backendType);
                        c1909230zfq2.LIZIZ(poiBundleLJIJJLI.poiDeviceDistance, "poi_device_samecity");
                        c1909230zfq2.LJ("product_id", poiBundleLJIJJLI.grouponProductId);
                        c1909230zfq2.LJ("service_type", poiBundleLJIJJLI.serviceType);
                        c1909230zfq2.LJ("poi_enter_page", "poi_modal_view");
                        c1909230zfq2.LJ("poi_enter_method", poiBundleLJIJJLI.clickMethod);
                        PoiDetail poiDetailLJIL6 = LJIL();
                        if (poiDetailLJIL6 != null && (poiProductInfo2 = poiDetailLJIL6.productInfo) != null) {
                            str2 = poiProductInfo2.supplierId;
                        } else {
                            str2 = null;
                        }
                        c1909230zfq2.LJ("supplier_id", str2);
                        c1909230zfq2.LJ("entrance_form", "poi_detail");
                        c1909230zfq2.LJ("enter_from_merge", poiBundleLJIJJLI.from);
                        c1909230zfq2.LJ("enter_position", "auto_detail");
                        Map<String, String> map2 = c1909230zfq2.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map2, "newBuilder()\n           …               .builder()");
                        C1015280cPz.LIZJ("mp_show", map2);
                        C1909230zfq c1909230zfq3 = new C1909230zfq();
                        c1909230zfq3.LJ("group_id", poiBundleLJIJJLI.awemeid);
                        c1909230zfq3.LJ("author_id", poiBundleLJIJJLI.authorId);
                        PoiDetail poiDetailLJIL7 = LJIL();
                        if (poiDetailLJIL7 != null) {
                            poiId2 = poiDetailLJIL7.getPoiId();
                        } else {
                            poiId2 = null;
                        }
                        c1909230zfq3.LJ("poi_id", poiId2);
                        PoiDetail poiDetailLJIL8 = LJIL();
                        if (poiDetailLJIL8 != null) {
                            backendType2 = poiDetailLJIL8.getBackendType();
                        } else {
                            backendType2 = null;
                        }
                        c1909230zfq3.LJ("poi_backend_type", backendType2);
                        c1909230zfq3.LIZIZ(poiBundleLJIJJLI.poiDeviceDistance, "poi_device_samecity");
                        c1909230zfq3.LJ("product_id", poiBundleLJIJJLI.grouponProductId);
                        c1909230zfq3.LJ("service_type", poiBundleLJIJJLI.serviceType);
                        c1909230zfq3.LJ("poi_enter_page", "poi_modal_view");
                        c1909230zfq3.LJ("poi_enter_method", poiBundleLJIJJLI.clickMethod);
                        PoiDetail poiDetailLJIL9 = LJIL();
                        if (poiDetailLJIL9 != null && (poiProductInfo = poiDetailLJIL9.productInfo) != null) {
                            str3 = poiProductInfo.supplierId;
                        } else {
                            str3 = null;
                        }
                        c1909230zfq3.LJ("supplier_id", str3);
                        c1909230zfq3.LJ("entrance_form", "poi_detail");
                        c1909230zfq3.LJ("enter_from_merge", poiBundleLJIJJLI.enterSource);
                        c1909230zfq3.LJ("enter_position", "auto_detail");
                        Map<String, String> map3 = c1909230zfq3.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map3, "newBuilder()\n           …               .builder()");
                        C1015280cPz.LIZJ("mp_click", map3);
                        return;
                    }
                    return;
                }
                LJI().g.LJJJJZI(1, "auto_open_modal_view").setValue(new JSONObject());
                DitoFragment ditoFragmentLJFF3 = LJFF();
                if (ditoFragmentLJFF3 != null && (context = ditoFragmentLJFF3.getContext()) != null) {
                    HostServiceUtilsKt.LJJJJI().LJFF(context, url).LIZ();
                }
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.e) {
            this.d = true;
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906380zbF lifeData) {
        PoiBundle poiBundleLJIJJLI;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (C1906630zbe.LIZ() >= 3 && (poiBundleLJIJJLI = LJIJJLI()) != null && poiBundleLJIJJLI.shouldOpenGoodsDetailAuto()) {
            LJJIIJZLJL();
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJI(C1908940zfN data) {
        PoiBundle poiBundleLJIJJLI;
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1906630zbe.LIZ() >= 3 && (poiBundleLJIJJLI = LJIJJLI()) != null && poiBundleLJIJJLI.shouldOpenGoodsDetailAuto()) {
            return;
        }
        LJJIIJZLJL();
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        String str;
        String str2;
        String poiId;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.d) {
            this.e = false;
            this.d = false;
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "poi_modal_view");
            c1909230zfq.LIZIZ(System.currentTimeMillis() - this.g, "duration");
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            String backendType = null;
            if (poiBundleLJIJJLI != null) {
                str = poiBundleLJIJJLI.awemeid;
            } else {
                str = null;
            }
            c1909230zfq.LJ("group_id", str);
            PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
            if (poiBundleLJIJJLI2 != null) {
                str2 = poiBundleLJIJJLI2.authorId;
            } else {
                str2 = null;
            }
            c1909230zfq.LJ("author_id", str2);
            PoiDetail poiDetailLJIL = LJIL();
            if (poiDetailLJIL != null) {
                poiId = poiDetailLJIL.getPoiId();
            } else {
                poiId = null;
            }
            c1909230zfq.LJ("poi_id", poiId);
            PoiDetail poiDetailLJIL2 = LJIL();
            if (poiDetailLJIL2 != null) {
                backendType = poiDetailLJIL2.getBackendType();
            }
            c1909230zfq.LJ("poi_backend_type", backendType);
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
            C1015280cPz.LIZJ("close_mini_app_modal_view", map);
        }
    }
}
