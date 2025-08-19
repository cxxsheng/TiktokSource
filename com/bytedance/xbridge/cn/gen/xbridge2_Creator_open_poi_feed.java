package com.bytedance.xbridge.cn.gen;

import X.C16BS;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_open_poi_feed {
    public static IDLXBridgeMethod create() {
        return new C16BS() { // from class: X.16BN
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            /* JADX WARN: Type inference failed for: r1v25, types: [X.16BQ, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String string;
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                int iIntValue4;
                int iIntValue5;
                int iIntValue6;
                boolean z;
                JSONObject jSONObjectOptJSONObject;
                Context context;
                ContextProviderFactory contextProviderFactory;
                String strValueOf;
                String str;
                String strOptString;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                String strOptString6;
                String strOptString7;
                String strOptString8;
                String strOptString9;
                String string2;
                String strValueOf2;
                C16BR params = (C16BR) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new C16BS() { // from class: X.16BQ
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                        public final void release() {
                        }

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(C16BR params2, CompletionBlock<InterfaceC20775416Bh> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            HostServiceUtilsKt.LIZIZ().LJJIJIL(C1493410orA.LIZ(getContextProviderFactory()), new C16BL(params2.getAwemeId(), params2.getInitialTime(), params2.getVideoStyle(), params2.getPoiInfo(), params2.getPoiId(), params2.getInitialCursor(), params2.getSceneType(), params2.getInitialCount(), params2.getPageCount(), params2.getAwemeList(), params2.getVideoCount(), getXValue(params2.getExtraParams()), getXValue(params2.getTrackerData()), params2.getReactId(), params2.getIndex(), params2.getSessionId(), params2.getPoiFeedTrackParams(), params2.getDisableSliderPoiDetail()));
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC20775416Bh.class), null, 2, null);
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                C16DW c16dw = new C16DW();
                Bundle bundle = new Bundle();
                String awemeId = params.getAwemeId();
                Number initialTime = params.getInitialTime();
                if (initialTime != null) {
                    string = initialTime.toString();
                } else {
                    string = null;
                }
                Number videoStyle = params.getVideoStyle();
                if (videoStyle != null) {
                    iIntValue = videoStyle.intValue();
                } else {
                    iIntValue = 0;
                }
                String poiInfo = params.getPoiInfo();
                String poiId = params.getPoiId();
                Number initialCursor = params.getInitialCursor();
                if (initialCursor != null) {
                    iIntValue2 = initialCursor.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Number sceneType = params.getSceneType();
                if (sceneType != null) {
                    iIntValue3 = sceneType.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Number initialCount = params.getInitialCount();
                int iIntValue7 = 20;
                if (initialCount != null) {
                    iIntValue4 = initialCount.intValue();
                } else {
                    iIntValue4 = 20;
                }
                Number pageCount = params.getPageCount();
                if (pageCount != null) {
                    iIntValue7 = pageCount.intValue();
                }
                String awemeList = params.getAwemeList();
                Number videoCount = params.getVideoCount();
                if (videoCount != null) {
                    iIntValue5 = videoCount.intValue();
                } else {
                    iIntValue5 = 0;
                }
                Object extraParams = params.getExtraParams();
                Object trackerData = params.getTrackerData();
                String reactId = params.getReactId();
                Number index = params.getIndex();
                if (index != null) {
                    iIntValue6 = index.intValue();
                } else {
                    iIntValue6 = 0;
                }
                String sessionId = params.getSessionId();
                String poiFeedTrackParams = params.getPoiFeedTrackParams();
                Number disableSliderPoiDetail = params.getDisableSliderPoiDetail();
                if (disableSliderPoiDetail != null && disableSliderPoiDetail.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (awemeId != null && awemeId.length() != 0) {
                    Intrinsics.checkNotNull(awemeId);
                    bundle.putString("id", awemeId);
                }
                if (string != null && string.length() != 0) {
                    Intrinsics.checkNotNull(string);
                    bundle.putString("video_current_position", string);
                }
                if (reactId != null && reactId.length() != 0) {
                    Intrinsics.checkNotNull(reactId);
                    bundle.putString("react_session_id", reactId);
                }
                if (awemeId != null && awemeId.length() != 0) {
                    Intrinsics.checkNotNull(awemeId);
                    c16dw.LJIILIIL = awemeId;
                }
                c16dw.LJJJJZI = iIntValue;
                if (poiInfo != null && poiInfo.length() != 0) {
                    Intrinsics.checkNotNull(poiInfo);
                    c16dw.LJJJLIIL = (PoiStruct) GsonUtil.fromJson(poiInfo, PoiStruct.class);
                }
                if (extraParams != null) {
                    Object xValue = getXValue(extraParams);
                    if (xValue instanceof Map) {
                        strValueOf2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600502Fs.LIZLLL((Map) xValue));
                    } else {
                        strValueOf2 = String.valueOf(xValue);
                    }
                    Intrinsics.checkNotNull(strValueOf2);
                    c16dw.LJJJLL = strValueOf2;
                }
                if (poiId != null && poiId.length() != 0) {
                    Intrinsics.checkNotNull(poiId);
                    c16dw.LJIIL = poiId;
                    c16dw.LJJIJL = poiId;
                }
                c16dw.LJJJLZIJ = iIntValue3;
                if (iIntValue3 == 14) {
                    c16dw.LJJLIIIJJI = true;
                    c16dw.LJJLIIIJJIZ = SetsKt__SetsKt.mutableSetOf(Integer.valueOf(iIntValue5));
                }
                if (sessionId != null && sessionId.length() != 0) {
                    Intrinsics.checkNotNull(sessionId);
                    c16dw.LJLIIL = sessionId;
                }
                c16dw.LJJJJZ = Integer.valueOf(iIntValue2);
                c16dw.LJJL = iIntValue4;
                c16dw.LJJLI = iIntValue7;
                c16dw.LJJLIIIIJ = iIntValue6;
                if (awemeList != null && awemeList.length() != 0) {
                    Intrinsics.checkNotNull(awemeList);
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    c16dw.LJJJZ = awemeList;
                }
                String str2 = C163N.LIZ;
                c16dw.LIZ(C163M.LIZ());
                if (trackerData != null) {
                    Object xValue2 = getXValue(trackerData);
                    if (xValue2 instanceof Map) {
                        strValueOf = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600502Fs.LIZLLL((Map) xValue2));
                    } else {
                        strValueOf = String.valueOf(xValue2);
                    }
                    Intrinsics.checkNotNull(strValueOf);
                    try {
                        HashMap map = (HashMap) GsonUtil.fromJson(strValueOf, (Class) new HashMap().getClass());
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Set setKeySet = map.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        Iterator it = setKeySet.iterator();
                        while (true) {
                            str = "";
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            Object obj = map.get(next);
                            if (obj != null && (string2 = obj.toString()) != null) {
                                str = string2;
                            }
                            linkedHashMap.put(next, str);
                        }
                        String str3 = (String) linkedHashMap.get("extra_params");
                        if (str3 != null && str3.length() != 0) {
                            Intrinsics.checkNotNull(str3);
                            c16dw.LJJJLL = str3;
                        }
                        c16dw.LJJLIIIJ = linkedHashMap;
                        String str4 = (String) linkedHashMap.get("enter_from");
                        if (str4 != null && str4.length() != 0) {
                            Intrinsics.checkNotNull(str4);
                            if (str4 != null) {
                                bundle.putString("refer", str4);
                                if (bundle.equals("poi_hotel_general_search") && awemeId != null && awemeId.length() != 0) {
                                    bundle.putString("list_item_id", awemeId);
                                }
                            }
                        }
                        String str5 = (String) linkedHashMap.get("module_name");
                        if (str5 != null && str5.length() != 0) {
                            Intrinsics.checkNotNull(str5);
                            if (str5 != null) {
                                c16dw.LJIIJJI = str5;
                            }
                        }
                        String str6 = (String) linkedHashMap.get("search_id");
                        if (str6 != null && str6.length() != 0) {
                            Intrinsics.checkNotNull(str6);
                            bundle.putString("search_id", str6);
                        }
                        String str7 = (String) linkedHashMap.get("search_result_id");
                        if (str7 != null && str7.length() != 0) {
                            Intrinsics.checkNotNull(str7);
                            bundle.putString("search_result_id", str7);
                        }
                        String str8 = (String) linkedHashMap.get("trace_session_id");
                        if (str8 != null && str8.length() != 0) {
                            Intrinsics.checkNotNull(str8);
                            JSONObject jSONObjectLJ = C167H.LJ(str8);
                            if (jSONObjectLJ == null) {
                                strOptString = null;
                            } else {
                                strOptString = jSONObjectLJ.optString("poi_enter_page");
                            }
                            bundle.putString("previous_page", strOptString);
                            if (jSONObjectLJ == null) {
                                strOptString2 = null;
                            } else {
                                strOptString2 = jSONObjectLJ.optString("search_params");
                            }
                            bundle.putString("search_params", strOptString2);
                            if (jSONObjectLJ == null) {
                                strOptString3 = null;
                            } else {
                                strOptString3 = jSONObjectLJ.optString("poi_backend_type");
                            }
                            c16dw.LJJIIJZLJL = strOptString3;
                            if (jSONObjectLJ == null) {
                                strOptString4 = null;
                            } else {
                                strOptString4 = jSONObjectLJ.optString("poi_backend_type");
                            }
                            c16dw.LJJIJLIJ = strOptString4;
                            if (jSONObjectLJ == null) {
                                strOptString5 = null;
                            } else {
                                strOptString5 = jSONObjectLJ.optString("poi_device_samecity");
                            }
                            c16dw.LJJIIZ = strOptString5;
                            if (jSONObjectLJ == null || (strOptString6 = jSONObjectLJ.optString("poi_device_samecity")) == null) {
                                strOptString6 = "";
                            }
                            c16dw.LJJIL = strOptString6;
                            if (jSONObjectLJ == null || (strOptString7 = jSONObjectLJ.optString("poi_enter_page", "")) == null) {
                                strOptString7 = "";
                            }
                            c16dw.LJIIIZ = strOptString7;
                            if (jSONObjectLJ != null && (strOptString9 = jSONObjectLJ.optString("poi_enter_method", "")) != null) {
                                str = strOptString9;
                            }
                            c16dw.LJIIJ = str;
                            if (jSONObjectLJ == null) {
                                strOptString8 = null;
                            } else {
                                strOptString8 = jSONObjectLJ.optString("group_id");
                            }
                            c16dw.LJJJJLL = strOptString8;
                        }
                        String str9 = (String) linkedHashMap.get("challenge_id");
                        if (str9 != null && str9.length() != 0) {
                            Intrinsics.checkNotNull(str9);
                            bundle.putString("challenge_id", str9);
                        }
                        String str10 = (String) linkedHashMap.get("enter_hot_item_feed_page");
                        if (str10 != null && str10.length() != 0) {
                            Intrinsics.checkNotNull(str10);
                            c16dw.LJLIL = str10;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.XOpenPoiFeedMethod", "inbun", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                if (poiFeedTrackParams != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(poiFeedTrackParams);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("extra_params");
                        if (jSONObjectOptJSONObject2 != null) {
                            HashMap map2 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2), (Class) new HashMap().getClass());
                            Intrinsics.checkNotNull(map2);
                            linkedHashMap2.putAll(map2);
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("poi_video_play_dictionary");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strOptString10 = jSONObjectOptJSONObject3.optString("poi_config_first_click_enter_method");
                            if (strOptString10 != null && strOptString10.length() != 0) {
                                Intrinsics.checkNotNull(strOptString10);
                                c16dw.LJLILLLLZI = strOptString10;
                            }
                            String strOptString11 = jSONObjectOptJSONObject3.optString("poi_config_slide_enter_method");
                            if (strOptString11 != null && strOptString11.length() != 0) {
                                Intrinsics.checkNotNull(strOptString11);
                                c16dw.LJLJI = strOptString11;
                            }
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("extra_params");
                            if (jSONObjectOptJSONObject4 != null) {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                HashMap map3 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4), (Class) new HashMap().getClass());
                                linkedHashMap3.putAll(linkedHashMap2);
                                Intrinsics.checkNotNull(map3);
                                linkedHashMap3.putAll(map3);
                                c16dw.LJLJJI = linkedHashMap3;
                            }
                        }
                        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("poi_groupon_dictionary");
                        if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("session_params")) != null) {
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            HashMap map4 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), (Class) new HashMap().getClass());
                            linkedHashMap4.putAll(linkedHashMap2);
                            Intrinsics.checkNotNull(map4);
                            linkedHashMap4.putAll(map4);
                            c16dw.LJLJJL = linkedHashMap4;
                        }
                        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("poi_detail_dictionary");
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        if (jSONObjectOptJSONObject6 != null) {
                            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("extra_params");
                            if (jSONObjectOptJSONObject7 != null) {
                                HashMap map5 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject7), (Class) new HashMap().getClass());
                                Intrinsics.checkNotNull(map5);
                                linkedHashMap5.putAll(map5);
                            }
                            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject6.optJSONObject("enter_detail_params");
                            if (jSONObjectOptJSONObject8 != null) {
                                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                linkedHashMap6.putAll(linkedHashMap2);
                                linkedHashMap6.putAll(linkedHashMap5);
                                HashMap map6 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject8), (Class) new HashMap().getClass());
                                Intrinsics.checkNotNull(map6);
                                linkedHashMap6.putAll(map6);
                                c16dw.LJLJJLL = linkedHashMap6;
                            }
                            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject6.optJSONObject("session_params");
                            if (jSONObjectOptJSONObject9 != null) {
                                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                linkedHashMap7.putAll(linkedHashMap2);
                                linkedHashMap7.putAll(linkedHashMap5);
                                HashMap map7 = (HashMap) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject9), (Class) new HashMap().getClass());
                                Intrinsics.checkNotNull(map7);
                                linkedHashMap7.putAll(map7);
                                c16dw.LJLJL = linkedHashMap7;
                            }
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.br.xb.XOpenPoiFeedMethod", "inbun", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                bundle.putString("enter_from", "from_fe_to_feed");
                bundle.putString("video_from", "from_fe_to_feed");
                String str11 = c16dw.LJJLIIIJ.get("trace_session_id");
                if (C041T.LIZ(str11)) {
                    c16dw.LJJLIIIJL = str11;
                } else {
                    String str12 = c16dw.LJJLIIIJ.get("enter_from");
                    if (str12 != null && str12.length() != 0) {
                        Intrinsics.checkNotNull(str12);
                        if (str12 != null) {
                            c16dw.LJJLIIIJL = C167H.LIZLLL(MapsKt__MapsKt.hashMapOf(TuplesKt.to("detail_enter_page", str12)));
                        }
                    }
                }
                PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
                bundle.putSerializable("poi_feed_param", poiFeedParamLIZIZ);
                if (poiFeedParamLIZIZ.isShowFlippedRestaurant() || poiFeedParamLIZIZ.isShowRoomBook()) {
                    z = false;
                }
                bundle.putBoolean("disable_swipe_to_left", z);
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
                    XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                    if (contextProviderFactory3 != null) {
                        context = (Context) contextProviderFactory3.provideInstance(Context.class);
                    } else {
                        context = null;
                    }
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC20775416Bh.class), null, 2, null);
            }
        };
    }
}
