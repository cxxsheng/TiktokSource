package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C028N;
import X.C1015280cPz;
import X.C1015800cQp;
import X.C1493500orJ;
import X.C1906380zbF;
import X.C1908940zfN;
import X.C1909230zfq;
import X.C1913900znN;
import X.C1914190znq;
import X.C1917970ztw;
import X.C1917980ztx;
import X.C1917990zty;
import X.C1918000ztz;
import X.InterfaceC1912620zlJ;
import X.InterfaceC207658167p;
import Y.AObserverS267S0100000_37;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.poi.newdetail.mob.DouPlusStayEventHelper;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessStatisticsPlugin extends PoiDetailBizContainerPlugin {
    public DouPlusStayEventHelper f;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(202));
    public final C1914190znq e = new C1914190znq(PageSessionHandleDelay.DEFAULT, new ALambdaS868S0100000_37(this, 215));
    public final C1917970ztw g = new C1917970ztw();
    public String h = "75";

    public final String LJJIIZ() {
        Object obj = LJI().A.get("PoiDetailNewMobExtraParams");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null && (str = poiBundleLJIJJLI.sessionId) != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("detail_enter_page", "poi_page");
            HostServiceUtilsKt.LJJJJL().LJI(str, map, null);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String str;
        String strLIZ;
        DitoFragment ditoFragmentLJFF;
        String str2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        ConcurrentHashMap<String, Object> concurrentHashMap = LJI().A;
        ConcurrentHashMap<String, String> concurrentHashMap2 = LJI().z;
        concurrentHashMap.put("grid_mob_set", new HashSet());
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        String str3 = null;
        if (poiBundleLJIJJLI != null) {
            str3 = poiBundleLJIJJLI.from;
        }
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        concurrentHashMap2.put("enter_from", str3);
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 != null && (str2 = poiBundleLJIJJLI2.poiId) != null) {
            str4 = str2;
        }
        concurrentHashMap2.put("poi_id", str4);
        PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
        if (poiBundleLJIJJLI3 != null && poiBundleLJIJJLI3.hasMpSpu) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        concurrentHashMap2.put("anchor_has_mp_spu", str);
        concurrentHashMap2.put("is_location_permission_open", String.valueOf(((Boolean) this.d.getValue()).booleanValue()));
        PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
        if (poiBundleLJIJJLI4 == null || (strLIZ = poiBundleLJIJJLI4.sessionId) == null) {
            strLIZ = HostServiceUtilsKt.LJJJJL().LIZ();
        }
        concurrentHashMap2.put("dito_trace_session_id", strLIZ);
        LJI().A.put("poi_enter_method_model", this.g);
        C1913900znN c1913900znNLJIJJ = LJIJJ();
        if (c1913900znNLJIJJ != null && 1 == c1913900znNLJIJJ.LIZ && (ditoFragmentLJFF = LJFF()) != null) {
            LJI().g.LJJJJI().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 146));
            LJI().g.LJJJJ().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        FragmentActivity activity;
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DouPlusStayEventHelper douPlusStayEventHelper = this.f;
        String str2 = null;
        if (douPlusStayEventHelper != null) {
            QmiHandler.removeCallbacksAndMessages2((Handler) douPlusStayEventHelper.LIZIZ.getValue(), null);
        }
        C1917970ztw c1917970ztw = this.g;
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            activity = ditoFragmentLJFF.getActivity();
        } else {
            activity = null;
        }
        C1015800cQp c1015800cQp = new C1015800cQp("a2552.b8562.c0.d0", null);
        DitoFragment ditoFragmentLJFF2 = LJFF();
        c1015800cQp.LJ = ditoFragmentLJFF2;
        c1015800cQp.LIZJ.withBtmPage(ditoFragmentLJFF2);
        c1015800cQp.LIZJ.setAddBtmChain(true);
        c1917970ztw.LIZ(activity, c1015800cQp);
        DitoFragment ditoFragmentLJFF3 = LJFF();
        if (ditoFragmentLJFF3 != null) {
            int iHashCode = ditoFragmentLJFF3.hashCode();
            int size = ((ArrayList) C1917980ztx.LIZ).size() - 1;
            while (true) {
                if (-1 >= size) {
                    break;
                }
                ArrayList arrayList = (ArrayList) C1917980ztx.LIZ;
                if (((C1917990zty) arrayList.get(size)).LIZ == iHashCode) {
                    arrayList.remove(size);
                    break;
                }
                size--;
            }
        }
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null) {
            str2 = poiBundleLJIJJLI.enterId;
        }
        if (str2 != null) {
            C1493500orJ.LIZ.remove(str2);
        }
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 != null && (str = poiBundleLJIJJLI2.sessionId) != null) {
            C1493500orJ.LIZIZ.remove(str);
        }
    }

    public final void LJJIIJZLJL(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (!Intrinsics.areEqual(this.h, str)) {
            this.h = str;
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "poi_page");
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            String str7 = null;
            if (poiBundleLJIJJLI != null) {
                str2 = poiBundleLJIJJLI.poiId;
            } else {
                str2 = null;
            }
            c1909230zfq.LJ("poi_id", str2);
            PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
            if (poiBundleLJIJJLI2 != null) {
                str3 = poiBundleLJIJJLI2.backendType;
            } else {
                str3 = null;
            }
            c1909230zfq.LJ("poi_backend_type", str3);
            InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
            PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
            if (poiBundleLJIJJLI3 != null) {
                str7 = poiBundleLJIJJLI3.cityCode;
            }
            if (interfaceC207658167pLJIILL.LIZ(str7)) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            c1909230zfq.LJ("poi_device_samecity", str4);
            PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
            if (poiBundleLJIJJLI4 == null || (str5 = poiBundleLJIJJLI4.enterId) == null) {
                str5 = "";
            }
            c1909230zfq.LJ("poi_enter_id", str5);
            c1909230zfq.LJ("direction", this.h);
            PoiBundle poiBundleLJIJJLI5 = LJIJJLI();
            if (poiBundleLJIJJLI5 != null && poiBundleLJIJJLI5.enterBy75Page) {
                str6 = "75";
            } else {
                str6 = "full";
            }
            c1909230zfq.LJ("75_full_flag", str6);
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder.builder()");
            C1015280cPz.LIZJ("poi_slide_to_full_75", map);
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJI(C1908940zfN data) {
        FragmentActivity activity;
        String str;
        PoiStruct poiStruct;
        String cityCode;
        String str2;
        String backendTypeCode;
        String str3;
        String str4;
        String str5;
        JSONObject jSONObjectLIZJ;
        String strOptString;
        String str6;
        String str7;
        String str8;
        PoiStruct poiStruct2;
        String backendTypeCode2;
        String str9;
        Intrinsics.checkNotNullParameter(data, "data");
        C1917970ztw c1917970ztw = this.g;
        DitoFragment ditoFragmentLJFF = LJFF();
        String str10 = null;
        if (ditoFragmentLJFF != null) {
            activity = ditoFragmentLJFF.getActivity();
        } else {
            activity = null;
        }
        C1015800cQp c1015800cQp = new C1015800cQp("a2552.b8562.c0.d0", null);
        DitoFragment ditoFragmentLJFF2 = LJFF();
        c1015800cQp.LJ = ditoFragmentLJFF2;
        c1015800cQp.LIZJ.withBtmPage(ditoFragmentLJFF2);
        c1015800cQp.LIZJ.setAddBtmChain(true);
        c1917970ztw.LIZ(activity, c1015800cQp);
        C1918000ztz c1918000ztz = c1917970ztw.LIZ;
        if (c1918000ztz != null && !c1918000ztz.LJFF) {
            final PoiStruct poiStruct3 = c1918000ztz.LJ;
            final PoiBundle poiBundle = c1918000ztz.LIZJ;
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.167h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PoiBundle poiBundle2 = poiBundle;
                    if (poiBundle2 != null) {
                        PoiStruct poiStruct4 = poiStruct3;
                        String str11 = poiBundle2.from;
                        if (str11 == null) {
                            str11 = "";
                        }
                        C1909230zfq c1909230zfq = new C1909230zfq();
                        c1909230zfq.LJ("enter_from", str11);
                        c1909230zfq.LJ("group_id", poiBundle2.awemeid);
                        c1909230zfq.LJ("poi_type", poiBundle2.poiType);
                        c1909230zfq.LJ("poi_id", poiBundle2.poiId);
                        c1909230zfq.LJ("to_user_id", poiBundle2.toUserId);
                        c1909230zfq.LJ("poi_channel", poiBundle2.poiChannel);
                        c1909230zfq.LJ("enter_method", poiBundle2.clickMethod);
                        c1909230zfq.LJ("author_id", poiBundle2.authorId);
                        c1909230zfq.LJ("city_info", HostServiceUtilsKt.LJIILL().LIZLLL());
                        c1909230zfq.LJ("distance_info", poiBundle2.distanceInfo);
                        HashMap<String, String> map = poiBundle2.forwardTypeV3Params;
                        if (map != null) {
                            ((HashMap) c1909230zfq.LIZ).putAll(map);
                        }
                        if (HostServiceUtilsKt.LJJIJ().LIZ(str11)) {
                            c1909230zfq.LIZLLL("log_pb", HostServiceUtilsKt.LJJIJ().LIZIZ(poiBundle2.requestId));
                            if (poiStruct4 != null) {
                                if (!TextUtils.isEmpty(poiStruct4.getBackendTypeCode())) {
                                    c1909230zfq.LIZLLL("poi_backend_type", poiStruct4.getBackendTypeCode());
                                }
                                C1908660zev.LIZ(c1909230zfq, poiStruct4.getCityCode());
                            }
                            C1015280cPz.LIZLLL("request_poi_detail", HostServiceUtilsKt.LJJIJ().LIZJ(c1909230zfq.LIZ));
                            return;
                        }
                        if (poiStruct4 != null) {
                            if (!TextUtils.isEmpty(poiStruct4.getBackendTypeCode())) {
                                c1909230zfq.LIZLLL("poi_backend_type", poiStruct4.getBackendTypeCode());
                            }
                            C1908660zev.LIZ(c1909230zfq, poiStruct4.getCityCode());
                        }
                        C1015280cPz.LIZJ("request_poi_detail", c1909230zfq.LIZ);
                    }
                }
            });
            c1918000ztz.LJFF = true;
        }
        PoiDetail poiDetailLJIL = LJIL();
        if (poiDetailLJIL != null && (poiStruct2 = poiDetailLJIL.poiStruct) != null && (backendTypeCode2 = poiStruct2.getBackendTypeCode()) != null) {
            DitoFragment ditoFragmentLJFF3 = LJFF();
            Pair[] pairArr = new Pair[2];
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            if (poiBundleLJIJJLI != null) {
                str9 = poiBundleLJIJJLI.poiId;
            } else {
                str9 = null;
            }
            pairArr[0] = TuplesKt.to("previous_page_poi_id", str9);
            pairArr[1] = TuplesKt.to("previous_page_poi_backend_type", backendTypeCode2);
            Map<? extends String, ? extends Object> newDataMap = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(newDataMap, "newDataMap");
            if (ditoFragmentLJFF3 != null) {
                int iHashCode = ditoFragmentLJFF3.hashCode();
                int size = ((ArrayList) C1917980ztx.LIZ).size() - 1;
                while (true) {
                    if (-1 < size) {
                        C1917990zty c1917990zty = (C1917990zty) ((ArrayList) C1917980ztx.LIZ).get(size);
                        if (c1917990zty.LIZ == iHashCode) {
                            c1917990zty.LIZIZ.putAll(newDataMap);
                            break;
                        }
                        size--;
                    } else {
                        ((ArrayList) C1917980ztx.LIZ).add(new C1917990zty(ditoFragmentLJFF3.hashCode(), newDataMap));
                        break;
                    }
                }
            }
        }
        this.e.LIZIZ.LJ();
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 != null && (str = poiBundleLJIJJLI2.sessionId) != null) {
            HashMap<String, String> map = new HashMap<>();
            PoiDetail poiDetailLJIL2 = LJIL();
            if (poiDetailLJIL2 != null) {
                poiStruct = poiDetailLJIL2.poiStruct;
            } else {
                poiStruct = null;
            }
            map.put("detail_enter_method", "auto_mv");
            InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
            if (poiStruct != null) {
                cityCode = poiStruct.getCityCode();
            } else {
                cityCode = null;
            }
            if (interfaceC207658167pLJIILL.LIZ(cityCode)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("poi_device_samecity", str2);
            if (poiStruct == null || (backendTypeCode = poiStruct.getBackendTypeCode()) == null) {
                backendTypeCode = "";
            }
            map.put("poi_backend_type", backendTypeCode);
            map.put("poi_enter_id", str);
            PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
            if (poiBundleLJIJJLI3 != null && (str8 = poiBundleLJIJJLI3.sortId) != null) {
                map.put("sort_id", str8);
            }
            PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
            if (poiBundleLJIJJLI4 != null && (str7 = poiBundleLJIJJLI4.coiReqId) != null) {
                map.put("coi_req_id", str7);
            }
            PoiBundle poiBundleLJIJJLI5 = LJIJJLI();
            if (poiBundleLJIJJLI5 != null && (str6 = poiBundleLJIJJLI5.bizCode) != null) {
                map.put("biz_code", str6);
            }
            PoiBundle poiBundleLJIJJLI6 = LJIJJLI();
            if (poiBundleLJIJJLI6 != null) {
                str3 = poiBundleLJIJJLI6.enterSource;
            } else {
                str3 = null;
            }
            if (!Intrinsics.areEqual("from_recommend_coi", str3)) {
                PoiBundle poiBundleLJIJJLI7 = LJIJJLI();
                if (poiBundleLJIJJLI7 != null) {
                    str4 = poiBundleLJIJJLI7.searchParams;
                } else {
                    str4 = null;
                }
                if (!TextUtils.isEmpty(str4)) {
                    Intrinsics.checkNotNull(str4);
                    map.put("search_params", str4);
                } else {
                    PoiBundle poiBundleLJIJJLI8 = LJIJJLI();
                    if (poiBundleLJIJJLI8 != null && (str5 = poiBundleLJIJJLI8.prePageEnterId) != null && (jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(str5)) != null && (strOptString = jSONObjectLIZJ.optString("search_params")) != null && C028N.LIZ(strOptString)) {
                        map.put("search_params", strOptString);
                    }
                }
            }
            HostServiceUtilsKt.LJJJJL().LJI(str, map, null);
        }
        PoiBundle poiBundleLJIJJLI9 = LJIJJLI();
        if (poiBundleLJIJJLI9 != null) {
            str10 = poiBundleLJIJJLI9.enterId;
        }
        PoiBundle poiBundleLJIJJLI10 = LJIJJLI();
        if (str10 != null && poiBundleLJIJJLI10 != null) {
            ConcurrentHashMap<String, PoiBundle> concurrentHashMap = C1493500orJ.LIZ;
            if (concurrentHashMap.containsKey(str10)) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addBundle duplicate key: ");
                sb.append(str10);
                interfaceC1912620zlJLJIIIIZZ.d("PoiBundleManager", StringBuilderCache.release(sb));
                return;
            }
            concurrentHashMap.put(str10, poiBundleLJIJJLI10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0111 A[Catch: Exception -> 0x0155, TryCatch #3 {Exception -> 0x0155, blocks: (B:62:0x0106, B:64:0x0111, B:66:0x011a, B:67:0x011d, B:69:0x0123, B:70:0x012a, B:72:0x0130, B:73:0x0137), top: B:172:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a A[Catch: Exception -> 0x0155, TryCatch #3 {Exception -> 0x0155, blocks: (B:62:0x0106, B:64:0x0111, B:66:0x011a, B:67:0x011d, B:69:0x0123, B:70:0x012a, B:72:0x0130, B:73:0x0137), top: B:172:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0123 A[Catch: Exception -> 0x0155, TryCatch #3 {Exception -> 0x0155, blocks: (B:62:0x0106, B:64:0x0111, B:66:0x011a, B:67:0x011d, B:69:0x0123, B:70:0x012a, B:72:0x0130, B:73:0x0137), top: B:172:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0130 A[Catch: Exception -> 0x0155, TryCatch #3 {Exception -> 0x0155, blocks: (B:62:0x0106, B:64:0x0111, B:66:0x011a, B:67:0x011d, B:69:0x0123, B:70:0x012a, B:72:0x0130, B:73:0x0137), top: B:172:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d5  */
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C1906380zbF r26) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessStatisticsPlugin.LJIIJJI(X.0zbF):void");
    }
}
