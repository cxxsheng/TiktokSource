package com.bytedance.kmp.live.ug.livetab.skylight.util;

import X.C384740Ew1;
import X.C384770Ew4;
import X.C808090VgC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.applog.IKmpApplogService;
import com.bytedance.kmp.live.bean.LabelInfo;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.bean.feed.RoomFeedData;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.kmp.live.util.LiveKMPWrapperKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS151S0101000_4;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public final class KMPLiveTabMobHelper {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";

    public static void LJI(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        map.put("module_name", eventName);
        LJIIJ("livesdk_tab_module_click", map);
    }

    public static void LJII(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        map.put("module_name", eventName);
        LJIIJ("livesdk_tab_module_show", map);
    }

    public static void LIZ(Map map) {
        boolean z;
        map.put("enter_from", LIZ);
        String str = LIZIZ;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("guide_scene", str);
            map.put("tablive_feed_guide_scene", str);
        }
        String str2 = LIZJ;
        if (str2.length() > 0) {
            map.put("guide_type", str2);
        }
        String str3 = LJ;
        if (str3.length() > 0) {
            map.put("pre_enter_from", str3);
        }
        String str4 = LIZLLL;
        if (str4.length() > 0) {
            map.put("pre_enter_from_tag", str4);
        }
    }

    public static void LIZLLL(LiveTabPasterData paster) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(paster, "paster");
        HashMap map = new HashMap();
        int i = paster.LIZ;
        String str3 = "my_program";
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "my_program";
                } else {
                    str = "";
                }
            } else {
                str = "my_history";
            }
        } else {
            str = "my_follow";
        }
        map.put("module_name", str);
        if (paster.LJFF) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_onlive", str2);
        String str4 = paster.LIZLLL;
        str4.toString();
        map.put("tag_text", str4);
        if (paster.LIZ == 3) {
            if (!paster.LJFF) {
                str3 = "vs_match";
            }
            map.put("to_page", str3);
        }
        LJIIJ("livesdk_tab_module_show", map);
    }

    public static void LJ(int i, FeedItem feedItem) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        LiveKMPWrapperKt.LIZIZ(new ALambdaS151S0101000_4(i, feedItem, 1), new ALambdaS151S0101000_4(i, feedItem, 2));
    }

    public static void LJIIJ(String event, Map params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LiveKMPWrapperKt.LIZIZ(new ALambdaS181S1100000_4(event, (String) params, (Map<String, String>) 14), new ALambdaS181S1100000_4(event, (String) params, (Map<String, String>) 15));
    }

    public static void LIZJ(String event, Map params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        LIZ(linkedHashMap);
        IKmpApplogService iKmpApplogService = (IKmpApplogService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpApplogService.class));
        if (iKmpApplogService != null) {
            iKmpApplogService.onEvent(event, linkedHashMap);
        }
    }

    public static void LJFF(KMPTabUIInfo tab, String moduleName) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        HashMap map = new HashMap();
        map.put("module_name", moduleName);
        map.put("tag_text", tab.LIZIZ);
        map.put("tab_order", String.valueOf(tab.LIZJ));
        LJIIJ("livesdk_tab_module_click", map);
    }

    public static void LJIIIIZZ(KMPTabUIInfo tab, String moduleName) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        HashMap map = new HashMap();
        map.put("module_name", moduleName);
        map.put("tag_text", tab.LIZIZ);
        map.put("tab_order", String.valueOf(tab.LIZJ));
        LJIIJ("livesdk_tab_module_show", map);
    }

    public static void LJIIIZ(int i, int i2) {
        HashMap map = new HashMap();
        map.put("module_name", "tab");
        map.put("max_tab_order", String.valueOf(i));
        map.put("total_tab_order", String.valueOf(i2));
        LJIIJ("livesdk_tab_cross_slide", map);
    }

    public static void LIZIZ(int i, FeedItem feedItem) {
        String str;
        LabelInfo labelInfo;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Room room = feedItem.LIZJ;
        if (room != null) {
            Intrinsics.checkNotNullParameter(C384740Ew1.LJII, "<this>");
            C384740Ew1 c384740Ew1 = new C384740Ew1();
            c384740Ew1.LIZJ = Long.valueOf(room.LIZ);
            c384740Ew1.LIZLLL = String.valueOf(room.LJFF);
            if (room.LJIILL == 1) {
                str = "game";
            } else if (room.LJIILLIIL) {
                str = "voice_live";
            } else if (room.LJIIZILJ) {
                str = "thirdparty";
            } else {
                str = "video_live";
            }
            c384740Ew1.LIZ("live_type", str);
            c384740Ew1.LIZ = "homepage_tablive";
            c384740Ew1.LIZIZ = "live_cover";
            c384740Ew1.LJ = "click";
            String requestId = feedItem.LIZIZ;
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            c384740Ew1.LJFF = requestId;
            HashMap map = new HashMap();
            map.put("order", String.valueOf(i));
            LIZ(map);
            LabelInfo labelInfo2 = room.LJIIIIZZ;
            Long lValueOf = null;
            if (labelInfo2 != null) {
                lValueOf = Long.valueOf(labelInfo2.LIZJ);
            }
            map.put("tag_type", String.valueOf(lValueOf));
            RoomFeedData roomFeedData = room.LJIILJJIL;
            if (roomFeedData != null && (labelInfo = roomFeedData.LIZ) != null) {
                Long lValueOf2 = Long.valueOf(labelInfo.LIZJ);
                if (lValueOf2.longValue() >= 0) {
                    map.put("sub_tag_type", String.valueOf(lValueOf2.longValue()));
                }
            }
            c384740Ew1.LJI.putAll(map);
            C384770Ew4.LIZ.LIZ("livesdk_live_show", c384740Ew1);
        }
    }
}
