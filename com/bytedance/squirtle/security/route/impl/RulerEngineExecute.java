package com.bytedance.squirtle.security.route.impl;

import X.C02G4;
import X.C1235360i8x;
import X.C1235380i8z;
import X.C1235430i94;
import X.C1235450i96;
import X.C1235470i98;
import X.C1235750i9a;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RulerEngineExecute {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(278));

    public final boolean LIZIZ() {
        return ((Boolean) this.LIZ.getValue()).booleanValue();
    }

    public final Map LIZ(int i, C02G4 c02g4, C1235360i8x c1235360i8x) {
        boolean z;
        String str;
        Boolean boolValueOf;
        String str2;
        String str3;
        String str4;
        String strLJ;
        String strLIZ;
        String encodedPath;
        Map<String, String> mapEmptyMap;
        String strLJ2;
        String strLIZ2;
        String strLIZJ;
        Map<String, String> mapEmptyMap2;
        String str5;
        String str6;
        String strLJ3;
        String strLIZ3;
        String strLIZJ2;
        Map<String, String> mapEmptyMap3;
        String str7;
        String str8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("url", c02g4.toString());
        String strLJ4 = c02g4.LJ();
        String str9 = "";
        if (strLJ4 == null) {
            strLJ4 = "";
        }
        linkedHashMap.put("scheme", strLJ4);
        String strLIZ4 = c02g4.LIZ();
        if (strLIZ4 == null) {
            strLIZ4 = "";
        }
        linkedHashMap.put("host", strLIZ4);
        String encodedPath2 = c02g4.LIZJ.getEncodedPath();
        if (encodedPath2 == null) {
            encodedPath2 = "";
        }
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, encodedPath2);
        linkedHashMap.put("query", c02g4.LIZLLL(LIZIZ()));
        if (c1235360i8x != null) {
            linkedHashMap.put("is_external_self", Boolean.valueOf(Intrinsics.areEqual(c1235360i8x.LIZJ, "external")));
            boolean z2 = true;
            if (c1235360i8x.LJII != null) {
                z = true;
            } else {
                z = false;
            }
            linkedHashMap.put("follow_external", Boolean.valueOf(z));
            C1235470i98 c1235470i98 = c1235360i8x.LJII;
            if (c1235470i98 == null || (str = c1235470i98.LIZ) == null) {
                str = "";
            }
            linkedHashMap.put("biz_token", str);
            C1235470i98 c1235470i982 = c1235360i8x.LJII;
            if (c1235470i982 != null) {
                boolValueOf = Boolean.valueOf(c1235470i982.LIZJ);
            } else {
                boolValueOf = Boolean.FALSE;
            }
            linkedHashMap.put("is_from_self", boolValueOf);
            linkedHashMap.put("traffic_type", c1235360i8x.LIZJ);
            linkedHashMap.put("prev_risk", Integer.valueOf(i));
            linkedHashMap.put("first_landing", Boolean.valueOf(c1235360i8x.LJIJI));
            C1235750i9a c1235750i9a = c1235360i8x.LJIILLIIL;
            if (c1235750i9a == null || (str2 = c1235750i9a.LIZ) == null) {
                str2 = "";
            }
            linkedHashMap.put("from_page", str2);
            C1235750i9a c1235750i9a2 = c1235360i8x.LJFF;
            if (c1235750i9a2 == null || (str3 = c1235750i9a2.LIZ) == null) {
                str3 = "";
            }
            linkedHashMap.put("to_page", str3);
            C1235470i98 c1235470i983 = c1235360i8x.LJII;
            String str10 = null;
            if (c1235470i983 != null) {
                str4 = c1235470i983.LIZ;
            } else {
                str4 = null;
            }
            linkedHashMap.put("is_virtual_self", Boolean.valueOf(Intrinsics.areEqual(str4, "fake")));
            linkedHashMap.put("route_source", c1235360i8x.LJJI);
            List<String> listLIZJ = c1235360i8x.LIZJ();
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZJ, "|", null, null, 0, null, null, 62, null);
            if (strJoinToString$default == null) {
                strJoinToString$default = "";
            }
            linkedHashMap.put("current_scene_name", strJoinToString$default);
            linkedHashMap.put("current_scene_info", c1235360i8x.LIZ());
            linkedHashMap.put("current_scene_name_list", listLIZJ);
            linkedHashMap.put("scene_stack", c1235360i8x.LIZIZ());
            C1235430i94 c1235430i94 = c1235360i8x.LIZIZ;
            if (c1235430i94 instanceof C1235360i8x) {
                if (c1235360i8x.LJIJJLI == null) {
                    z2 = false;
                }
                linkedHashMap.put("is_scene_self", Boolean.valueOf(z2));
                linkedHashMap.put("prev_native_traffic_type", c1235430i94.LIZJ);
                C1235470i98 c1235470i984 = c1235430i94.LJII;
                if (c1235470i984 != null) {
                    str10 = c1235470i984.LIZ;
                }
                linkedHashMap.put("prev_native_is_virtual_self", Boolean.valueOf(Intrinsics.areEqual(str10, "fake")));
                C1235360i8x c1235360i8x2 = (C1235360i8x) c1235430i94;
                linkedHashMap.put("prev_native_checkin_url", String.valueOf(c1235360i8x2.LJIILJJIL));
                C02G4 c02g42 = c1235360i8x2.LJIILJJIL;
                if (c02g42 == null || (strLJ = c02g42.LJ()) == null) {
                    strLJ = "";
                }
                linkedHashMap.put("prev_native_checkin_scheme", strLJ);
                C02G4 c02g43 = c1235360i8x2.LJIILJJIL;
                if (c02g43 == null || (strLIZ = c02g43.LIZ()) == null) {
                    strLIZ = "";
                }
                linkedHashMap.put("prev_native_checkin_host", strLIZ);
                C02G4 c02g44 = c1235360i8x2.LJIILJJIL;
                if (c02g44 == null || (encodedPath = c02g44.LIZJ.getEncodedPath()) == null) {
                    encodedPath = "";
                }
                linkedHashMap.put("prev_native_checkin_path", encodedPath);
                C02G4 c02g45 = c1235360i8x2.LJIILJJIL;
                if (c02g45 == null || (mapEmptyMap = c02g45.LIZLLL(LIZIZ())) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.put("prev_native_checkin_query", mapEmptyMap);
                linkedHashMap.put("prev_native_checkin_shield_action", c1235430i94.LJ.LJ);
                linkedHashMap.put("prev_native_checkin_action_result", c1235430i94.LJ.LJFF);
                linkedHashMap.put("prev_native_checkin_policy_name", c1235430i94.LJ.LIZLLL);
                linkedHashMap.put("prev_native_checkout_url", String.valueOf(c1235360i8x2.LJIILL));
                C02G4 c02g46 = c1235360i8x2.LJIILL;
                if (c02g46 == null || (strLJ2 = c02g46.LJ()) == null) {
                    strLJ2 = "";
                }
                linkedHashMap.put("prev_native_checkout_scheme", strLJ2);
                C02G4 c02g47 = c1235360i8x2.LJIILL;
                if (c02g47 == null || (strLIZ2 = c02g47.LIZ()) == null) {
                    strLIZ2 = "";
                }
                linkedHashMap.put("prev_native_checkout_host", strLIZ2);
                C02G4 c02g48 = c1235360i8x2.LJIILL;
                if (c02g48 == null || (strLIZJ = c02g48.LIZJ()) == null) {
                    strLIZJ = "";
                }
                linkedHashMap.put("prev_native_checkout_path", strLIZJ);
                C02G4 c02g49 = c1235360i8x2.LJIILL;
                if (c02g49 == null || (mapEmptyMap2 = c02g49.LIZLLL(LIZIZ())) == null) {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.put("prev_native_checkout_query", mapEmptyMap2);
                linkedHashMap.put("prev_native_checkout_shield_action", Integer.valueOf(c1235430i94.LJI.LIZIZ));
                linkedHashMap.put("prev_native_checkout_policy_name", c1235430i94.LJI.LIZJ);
                linkedHashMap.put("prev_native_trace_risk", Integer.valueOf(c1235430i94.LJI.LIZIZ));
                C1235750i9a c1235750i9a3 = c1235360i8x2.LJIILLIIL;
                if (c1235750i9a3 == null || (str5 = c1235750i9a3.LIZ) == null) {
                    str5 = "";
                }
                linkedHashMap.put("prev_native_from_page", str5);
                C1235750i9a c1235750i9a4 = c1235430i94.LJFF;
                if (c1235750i9a4 == null || (str6 = c1235750i9a4.LIZ) == null) {
                    str6 = "";
                }
                linkedHashMap.put("prev_native_to_page", str6);
                linkedHashMap.put("prev_native_traffic_type", c1235430i94.LIZJ);
                linkedHashMap.put("prev_native_route_source", c1235360i8x2.LJJI);
                C1235380i8z c1235380i8z = c1235360i8x2.LJIJJ;
                if (c1235380i8z != null) {
                    linkedHashMap.put("prev_hybrid_url", String.valueOf(c1235380i8z.LIZ));
                    C02G4 c02g410 = c1235380i8z.LIZ;
                    if (c02g410 == null || (strLJ3 = c02g410.LJ()) == null) {
                        strLJ3 = "";
                    }
                    linkedHashMap.put("prev_hybrid_scheme", strLJ3);
                    C02G4 c02g411 = c1235380i8z.LIZ;
                    if (c02g411 == null || (strLIZ3 = c02g411.LIZ()) == null) {
                        strLIZ3 = "";
                    }
                    linkedHashMap.put("prev_hybrid_host", strLIZ3);
                    C02G4 c02g412 = c1235380i8z.LIZ;
                    if (c02g412 == null || (strLIZJ2 = c02g412.LIZJ()) == null) {
                        strLIZJ2 = "";
                    }
                    linkedHashMap.put("prev_hybrid_path", strLIZJ2);
                    C02G4 c02g413 = c1235380i8z.LIZ;
                    if (c02g413 == null || (mapEmptyMap3 = c02g413.LIZLLL(LIZIZ())) == null) {
                        mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
                    }
                    linkedHashMap.put("prev_hybrid_query", mapEmptyMap3);
                    String str11 = c1235380i8z.LJIILJJIL;
                    if (str11 == null) {
                        str11 = "";
                    }
                    linkedHashMap.put("prev_hybrid_platform", str11);
                    String str12 = c1235380i8z.LJIILIIL;
                    if (str12 == null) {
                        str12 = "";
                    }
                    linkedHashMap.put("prev_hybrid_container", str12);
                    C1235450i96 c1235450i96 = c1235380i8z.LJ;
                    if (c1235450i96 == null || (str7 = c1235450i96.LJ) == null) {
                        str7 = "";
                    }
                    linkedHashMap.put("prev_hybrid_policy_action", str7);
                    C1235450i96 c1235450i962 = c1235380i8z.LJ;
                    if (c1235450i962 == null || (str8 = c1235450i962.LIZLLL) == null) {
                        str8 = "";
                    }
                    linkedHashMap.put("prev_hybrid_policy_name", str8);
                    linkedHashMap.put("prev_hybrid_seclink_installed", Boolean.valueOf(c1235380i8z.LJIJ));
                    String str13 = c1235380i8z.LJIILL;
                    if (str13 != null) {
                        str9 = str13;
                    }
                    linkedHashMap.put("prev_hybrid_biz_tag", str9);
                    linkedHashMap.put("prev_hybrid_from_3rd", Boolean.valueOf(c1235380i8z.LJIIL));
                    linkedHashMap.put("prev_hybrid_seclink_checked", Boolean.valueOf(c1235380i8z.LJIIJJI));
                    int i2 = c1235380i8z.LJIIZILJ;
                    if (i2 == null) {
                        i2 = -1;
                    }
                    linkedHashMap.put("prev_hybrid_seclink_risk", i2);
                }
            }
        }
        return linkedHashMap;
    }
}
