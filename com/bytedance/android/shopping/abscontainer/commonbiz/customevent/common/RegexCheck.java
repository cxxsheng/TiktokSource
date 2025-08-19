package com.bytedance.android.shopping.abscontainer.commonbiz.customevent.common;

import X.C02TR;
import X.C354880Dox;
import X.InterfaceC354600DoV;
import X.InterfaceC355370Dpk;
import X.InterfaceC355570Dq4;
import com.bytedance.scene.Scene;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes53.dex */
public final class RegexCheck {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC355570Dq4 interfaceC355570Dq4, String str, Map map) {
        String str2;
        Object obj = map.get("failed_trigger");
        Map map2 = null;
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        Object obj2 = map.get("trigger_match_vo");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        }
        if (map2 != null) {
            List<InterfaceC354600DoV> nodeListFilterFields = interfaceC355570Dq4.LIZJ().getNodeListFilterFields(new ALambdaS891S0100000_7(map2, (Map<String, ?>) 66));
            if (nodeListFilterFields != null) {
                for (InterfaceC354600DoV interfaceC354600DoV : nodeListFilterFields) {
                    if (str2.length() > 0) {
                        InterfaceC355370Dpk interfaceC355370DpkLIZJ = interfaceC355570Dq4.LIZJ();
                        String strLIZ = interfaceC354600DoV.LIZ();
                        String str4 = (String) map.get(Scene.SCENE_SERVICE);
                        if (str4 == null) {
                            str4 = "";
                        }
                        interfaceC355370DpkLIZJ.LJII(null, strLIZ, str2, null, str4);
                    }
                }
                return;
            }
            return;
        }
        if (str2.length() > 0 && str.length() > 0) {
            InterfaceC355370Dpk interfaceC355370DpkLIZJ2 = interfaceC355570Dq4.LIZJ();
            String str5 = (String) map.get(Scene.SCENE_SERVICE);
            if (str5 != null) {
                str3 = str5;
            }
            interfaceC355370DpkLIZJ2.LJII(null, str, str2, null, str3);
        }
    }

    public static boolean LIZ(String selfEventName, InterfaceC355570Dq4 abilities, List regexRules, Map map, C354880Dox eventData, String nodeId) {
        Intrinsics.checkNotNullParameter(selfEventName, "selfEventName");
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        Intrinsics.checkNotNullParameter(regexRules, "regexRules");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Iterator it = regexRules.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            String str = (String) map2.get("field_path");
            if (str != null && str.length() != 0) {
                String str2 = (String) map2.get("regex");
                Object objValueOf = "";
                if (str2 == null) {
                    str2 = "";
                }
                Object objLIZIZ = C02TR.LIZIZ(map, str);
                if (objLIZIZ instanceof Boolean) {
                    objValueOf = String.valueOf(((Boolean) objLIZIZ).booleanValue());
                } else if (objLIZIZ instanceof Number) {
                    objValueOf = String.valueOf(objLIZIZ);
                } else if (objLIZIZ != null) {
                    if (objLIZIZ instanceof String) {
                        objValueOf = objLIZIZ;
                    } else {
                        LIZIZ(abilities, nodeId, map2);
                    }
                }
                if (!new Regex(str2).matches((CharSequence) objValueOf)) {
                    LIZIZ(abilities, nodeId, map2);
                }
            }
            return false;
        }
        return true;
    }
}
