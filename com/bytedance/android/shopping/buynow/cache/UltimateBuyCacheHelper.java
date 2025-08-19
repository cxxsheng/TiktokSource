package com.bytedance.android.shopping.buynow.cache;

import X.C0E62;
import X.C337620D5h;
import X.C348940DfN;
import X.C349530DgK;
import X.C350280DhX;
import X.C350400Dhj;
import X.C350410Dhk;
import X.C350420Dhl;
import X.C352220Dkf;
import X.C363060E5d;
import X.InterfaceC337280D3z;
import X.InterfaceC350430Dhm;
import android.os.SystemClock;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.sku.UltimateBuyCacheConfig;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.sku.common.controller.SkuCommonBigPicCacheController;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes53.dex */
public final class UltimateBuyCacheHelper {
    public static final long LIZ;
    public static final Map<String, UltimateBuyCacheQueryHelper> LIZIZ;

    static {
        UltimateBuyCacheConfig ultimateBuyCacheConfig = UltimateBuyQueryResponseCache.LIZ;
        LIZ = UltimateBuyQueryResponseCache.LIZ.getExpireTime() * 1000;
        LIZIZ = new LinkedHashMap();
    }

    public static boolean LIZ(C350400Dhj c350400Dhj) {
        C350280DhX c350280DhXLIZ;
        if (c350400Dhj == null || (c350280DhXLIZ = UltimateBuyQueryResponseCache.LIZ(c350400Dhj)) == null) {
            return false;
        }
        return LIZIZ(c350400Dhj, c350280DhXLIZ);
    }

    public static C350280DhX LIZJ(C350400Dhj c350400Dhj) {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        Map map;
        Map map2;
        Map<String, NodeData> data;
        NodeData nodeData;
        Map<String, Object> fields;
        Object obj4 = null;
        if (!(c350400Dhj instanceof C350400Dhj)) {
            return null;
        }
        String str = c350400Dhj.LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Lazy lazy = BuyNowLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("缓存key不合法:key:");
            sb.append(c350400Dhj);
            BuyNowLog.LIZLLL("UltimateBuyQueryCacheHelper", StringBuilderCache.release(sb));
            return null;
        }
        C350280DhX c350280DhXLIZ = UltimateBuyQueryResponseCache.LIZ(c350400Dhj);
        if (c350280DhXLIZ != null) {
            Lazy lazy2 = BuyNowLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("命中缓存:key:");
            sb2.append(c350400Dhj);
            BuyNowLog.LIZLLL("UltimateBuyQueryCacheHelper", StringBuilderCache.release(sb2));
            if (LIZIZ(c350400Dhj, c350280DhXLIZ)) {
                C349530DgK c349530DgK = SkuCommonBigPicCacheController.LIZ;
                String str2 = c350400Dhj.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                C348940DfN c348940DfNLIZ = SkuCommonBigPicCacheController.LIZ(str2);
                if (c348940DfNLIZ != null) {
                    if (System.currentTimeMillis() - c348940DfNLIZ.LIZIZ < 1800000) {
                        if (c348940DfNLIZ.LIZ) {
                            obj = "big_pic";
                        } else {
                            obj = "small_pic";
                        }
                        DownLinkData yataData = c350280DhXLIZ.LIZ.getYataData();
                        if (yataData != null && (data = yataData.getData()) != null && (nodeData = data.get("specs_1")) != null && (fields = nodeData.getFields()) != null) {
                            obj2 = fields.get("specs_state");
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                            obj3 = map2.get("0");
                        } else {
                            obj3 = null;
                        }
                        if (TypeIntrinsics.isMutableMap(obj3)) {
                            map = (Map) obj3;
                        } else {
                            map = null;
                        }
                        if (map != null) {
                            obj4 = map.get("cur_show_mode");
                        }
                        if (Intrinsics.areEqual(obj4, "small_pic") || Intrinsics.areEqual(obj4, "big_pic")) {
                            map.put("cur_show_mode", obj);
                        }
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("缓存数据 logId:");
                sb3.append(c350280DhXLIZ.LIZIZ);
                BuyNowLog.LIZLLL("UltimateBuyQueryCacheHelper", StringBuilderCache.release(sb3));
                return c350280DhXLIZ;
            }
        }
        return null;
    }

    public static boolean LIZIZ(C350400Dhj c350400Dhj, C350280DhX c350280DhX) {
        if (SystemClock.elapsedRealtime() - c350280DhX.LIZJ > LIZ) {
            Lazy lazy = BuyNowLog.LIZ;
            BuyNowLog.LIZIZ("UltimateBuyQueryCacheHelper", new ALambdaS838S0100000_7(c350280DhX, 483));
            return false;
        }
        List<String> sceneTypeBlackList = UltimateBuyQueryResponseCache.LIZ.getSceneTypeBlackList();
        if (sceneTypeBlackList == null || !CollectionsKt___CollectionsKt.contains(sceneTypeBlackList, c350400Dhj.LIZJ)) {
            return true;
        }
        BuyNowLog.LIZLLL("UltimateBuyQueryCacheHelper", "sceneTypeBlackList, so not get");
        return false;
    }

    public static UltimateBuyCacheQueryHelper LIZLLL(IOrderSchema orderSchema, String str) {
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        if (str != null && str.length() != 0 && orderSchema.LIZIZ()) {
            Map<String, UltimateBuyCacheQueryHelper> map = LIZIZ;
            UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper = (UltimateBuyCacheQueryHelper) ((LinkedHashMap) map).get(str);
            if (ultimateBuyCacheQueryHelper != null) {
                return ultimateBuyCacheQueryHelper;
            }
            UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper2 = new UltimateBuyCacheQueryHelper(str);
            map.put(str, ultimateBuyCacheQueryHelper2);
            return ultimateBuyCacheQueryHelper2;
        }
        return null;
    }

    public static boolean LJ(YaTaInstance yaTaInstance, C0E62 c0e62) {
        Object objLJIIIIZZ;
        String string;
        Map<String, Object> mapLJJII;
        Object obj;
        String string2;
        if (c0e62 != null && (mapLJJII = c0e62.LJJII()) != null && (obj = mapLJJII.get("is_client_cache")) != null && (string2 = obj.toString()) != null) {
            return C337620D5h.LJIIJJI(string2, false);
        }
        if (yaTaInstance == null || (objLJIIIIZZ = yaTaInstance.LJIIIIZZ("is_client_cache")) == null || (string = objLJIIIIZZ.toString()) == null) {
            return false;
        }
        return C337620D5h.LJIIJJI(string, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper$cropProtocolV2$newYataData$1] */
    public static boolean LJFF(InterfaceC337280D3z interfaceC337280D3z, C350280DhX ultimateBuyNowCacheResponse, boolean z, boolean z2, int i) {
        C350400Dhj c350400Dhj;
        String str;
        boolean zAreEqual;
        Object obj;
        Map linkedHashMap;
        Object obj2;
        Object obj3;
        Map map;
        Object obj4;
        Map map2;
        Map<String, NodeData> data;
        NodeData nodeData;
        Map<String, Object> fields;
        DownLinkData yataData;
        Map<String, Object> global;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(ultimateBuyNowCacheResponse, "ultimateBuyNowCacheResponse");
        if (interfaceC337280D3z != null && (interfaceC337280D3z instanceof C350400Dhj) && (str = (c350400Dhj = (C350400Dhj) interfaceC337280D3z).LIZIZ) != null && str.length() != 0) {
            if (!ultimateBuyNowCacheResponse.LIZ.isSuccess()) {
                BuyNowLog.LIZLLL("UltimateBuyQueryCacheHelper", "is not success ,so not put");
            } else {
                List<String> sceneTypeBlackList = UltimateBuyQueryResponseCache.LIZ.getSceneTypeBlackList();
                if (sceneTypeBlackList != null && CollectionsKt___CollectionsKt.contains(sceneTypeBlackList, c350400Dhj.LIZJ)) {
                    BuyNowLog.LIZLLL("UltimateBuyQueryCacheHelper", "sceneTypeBlackList, so not put");
                    return false;
                }
                Map mapLJFF = BuyNowPerformanceOpt.LJFF();
                if ((mapLJFF == null || !Intrinsics.areEqual(mapLJFF.get("iesec_enable_yata_ultimate_buy_response_cache"), (Object) 1)) && !z) {
                    Lazy lazy = BuyNowLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enableUltimateBuyResponseCache:");
                    Map mapLJFF2 = BuyNowPerformanceOpt.LJFF();
                    if (mapLJFF2 != null) {
                        zAreEqual = Intrinsics.areEqual(mapLJFF2.get("iesec_enable_yata_ultimate_buy_response_cache"), (Object) 1);
                    } else {
                        zAreEqual = false;
                    }
                    sb.append(zAreEqual);
                    sb.append(",so return");
                    BuyNowLog.LIZLLL("UltimateBuyQueryCacheHelper", StringBuilderCache.release(sb));
                    return false;
                }
                C350410Dhk c350410Dhk = ultimateBuyNowCacheResponse.LIZ;
                String string = null;
                if (c350410Dhk != null && (yataData = c350410Dhk.getYataData()) != null && (global = yataData.getGlobal()) != null) {
                    obj = global.get("tracker_common_params");
                } else {
                    obj = null;
                }
                if (!TypeIntrinsics.isMutableMap(obj) || (linkedHashMap = (Map) obj) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                if (!ExtensionsKt.getBoolean(linkedHashMap, "all_forbidden", false)) {
                    DownLinkData yataData2 = ultimateBuyNowCacheResponse.LIZ.getYataData();
                    if (yataData2 != null) {
                        ?? r1 = new InterfaceC350430Dhm() { // from class: com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper$cropProtocolV2$newYataData$1
                            @Override // X.InterfaceC350430Dhm
                            public final void LIZIZ() {
                            }

                            public final Facade LIZJ(Facade facade) {
                                if (facade == null) {
                                    return null;
                                }
                                facade.LJIIJJI(null);
                                return facade;
                            }

                            public final Map<String, Object> LIZLLL(Map<String, ? extends Object> map3) {
                                Map<String, Object> linkedHashMap2;
                                if (map3 == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(map3)) == null) {
                                    linkedHashMap2 = new LinkedHashMap<>();
                                }
                                linkedHashMap2.put("is_client_cache", Boolean.TRUE);
                                return linkedHashMap2;
                            }

                            @Override // X.InterfaceC350430Dhm
                            public final NodeData LIZ(String nodeKey, NodeData nodeData2) {
                                List<C363060E5d> list;
                                String strLJIIJ;
                                Collection<List<C363060E5d>> collectionValues;
                                Map<String, Object> fields2;
                                Map<String, Object> fields3;
                                Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
                                Intrinsics.checkNotNullParameter(nodeData2, "nodeData");
                                int iHashCode = nodeKey.hashCode();
                                if (iHashCode != -2003680565) {
                                    if (iHashCode != 618389030) {
                                        if (iHashCode == 1643184158 && nodeKey.equals("submit_bar_1") && (fields3 = nodeData2.getFields()) != null) {
                                            fields3.put("button_status", "loading");
                                        }
                                    } else if (nodeKey.equals("top_scroll_banner_1") && (fields2 = nodeData2.getFields()) != null) {
                                        fields2.put("top_banner", null);
                                    }
                                } else if (nodeKey.equals("after_render_1")) {
                                    ArrayList arrayList = new ArrayList();
                                    Map<String, List<C363060E5d>> mapLJII = nodeData2.LJII();
                                    if (mapLJII != null && (list = mapLJII.get("AfterRender")) != null) {
                                        for (C363060E5d c363060E5d : list) {
                                            if (c363060E5d != null) {
                                                strLJIIJ = c363060E5d.LJIIJ();
                                            } else {
                                                strLJIIJ = null;
                                            }
                                            if (!Intrinsics.areEqual(strLJIIJ, "selfUpdateStatusInfo") && c363060E5d != null) {
                                                arrayList.add(c363060E5d);
                                            }
                                        }
                                    }
                                    Map<String, List<C363060E5d>> mapLJII2 = nodeData2.LJII();
                                    if (mapLJII2 != null) {
                                        mapLJII2.put("AfterRender", arrayList);
                                    }
                                }
                                Map<String, List<C363060E5d>> mapLJII3 = nodeData2.LJII();
                                if (mapLJII3 != null && (collectionValues = mapLJII3.values()) != null) {
                                    Iterator<T> it = collectionValues.iterator();
                                    while (it.hasNext()) {
                                        List list2 = (List) it.next();
                                        if (list2 != null) {
                                            C352220Dkf.LIZ(list2, AFLambdaS359S0000000_7.get$arr$(149));
                                        }
                                    }
                                }
                                return nodeData2;
                            }
                        };
                        C350420Dhl c350420Dhl = new C350420Dhl(yataData2, r1);
                        Facade facadeLIZJ = r1.LIZJ(yataData2.LJII());
                        Map<String, Object> mapLIZLLL = r1.LIZLLL(yataData2.getGlobal());
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Map<String, NodeData> data2 = yataData2.getData();
                        if (data2 != null) {
                            for (Map.Entry<String, NodeData> entry : data2.entrySet()) {
                                String key = entry.getKey();
                                NodeData value = entry.getValue();
                                c350420Dhl.LIZIZ.LIZIZ();
                                c350420Dhl.LIZIZ.LIZ(key, value);
                                linkedHashMap2.put(key, value);
                            }
                        }
                        ultimateBuyNowCacheResponse.LIZ.LIZLLL(DownLinkData.LIZ(c350420Dhl.LIZ, facadeLIZJ, linkedHashMap2, null, mapLIZLLL, 490));
                    }
                    UltimateBuyCacheConfig ultimateBuyCacheConfig = UltimateBuyQueryResponseCache.LIZ;
                    AFLambdaS359S0000000_7 timeValidChecker = AFLambdaS359S0000000_7.get$arr$(150);
                    Intrinsics.checkNotNullParameter(timeValidChecker, "timeValidChecker");
                    Iterator<T> it = UltimateBuyQueryResponseCache.LIZIZ.getAllActual().iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        C350280DhX c350280DhX = (C350280DhX) pair.getSecond();
                        if (c350280DhX != null && !((Boolean) timeValidChecker.invoke(Long.valueOf(c350280DhX.LIZJ))).booleanValue()) {
                            UltimateBuyQueryResponseCache.LIZIZ.LIZ(pair.getFirst());
                        }
                    }
                    if (z2) {
                        DownLinkData yataData3 = ultimateBuyNowCacheResponse.LIZ.getYataData();
                        if (yataData3 != null && (data = yataData3.getData()) != null && (nodeData = data.get("specs_1")) != null && (fields = nodeData.getFields()) != null) {
                            obj2 = fields.get("specs_state");
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                            obj3 = map2.get("0");
                        } else {
                            obj3 = null;
                        }
                        if ((obj3 instanceof Map) && (map = (Map) obj3) != null && (obj4 = map.get("selected_spec_item_id")) != null && (obj4 instanceof String) && ((CharSequence) obj4).length() > 0) {
                            string = obj4.toString();
                        }
                        interfaceC337280D3z = new C350400Dhj(c350400Dhj.LIZ, c350400Dhj.LIZIZ, c350400Dhj.LIZJ, string);
                    }
                    UltimateBuyCacheConfig ultimateBuyCacheConfig2 = UltimateBuyQueryResponseCache.LIZ;
                    C350400Dhj key2 = (C350400Dhj) interfaceC337280D3z;
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Lazy lazy2 = BuyNowLog.LIZ;
                    BuyNowLog.LIZIZ("UltimateBuyQueryResponseCache", new ALambdaS838S0100000_7(key2, 486));
                    UltimateBuyQueryResponseCache.LIZIZ.putActual(key2, ultimateBuyNowCacheResponse);
                    return true;
                }
            }
        }
        return false;
    }
}
