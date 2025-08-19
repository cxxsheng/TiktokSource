package com.bytedance.ies.ui_for_d.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class EventHelper {
    public static final EventHelper LIZ = new EventHelper();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final Map<String, String> LIZJ = new LinkedHashMap();

    public static String LIZ(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return (String) ((LinkedHashMap) LIZIZ).get(param);
    }

    public static void LJIIJJI(String param, String value) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ.put(param, value);
    }

    public final void onEvent(String eventName, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new Function1<EventMapBuilder, Unit>() { // from class: com.bytedance.ies.ui_for_d.utils.EventHelper.onEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(String pageName, final Map params) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("page_name", pageName);
        CreativeMonitorExperiment.LJII("avatar_page_event_trace", new Function1<EventMapBuilder, Unit>() { // from class: com.bytedance.ies.ui_for_d.utils.EventHelper$onEventPageTrace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(params);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJ(String eventName, Map param) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(param, "param");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS143S1100000_18(param, (Map<String, String>) eventName, (String) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(java.lang.Integer r3, java.lang.String r4) {
        /*
            if (r3 == 0) goto L36
            int r1 = r3.intValue()
            r0 = 4
            if (r1 != r0) goto L22
            java.lang.String r3 = "space"
        Lb:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r4 == 0) goto L1e
            java.lang.String r0 = "err_msg"
            r2.put(r0, r4)
            java.lang.String r1 = "err_code"
            java.lang.String r0 = "99"
            r2.put(r1, r0)
        L1e:
            LJII(r3, r2)
            return
        L22:
            int r1 = r3.intValue()
            r0 = 5
            if (r1 != r0) goto L2c
            java.lang.String r3 = "duet"
            goto Lb
        L2c:
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L36
            java.lang.String r3 = "publish"
            goto Lb
        L36:
            java.lang.String r3 = "creation"
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.utils.EventHelper.LJIIIZ(java.lang.Integer, java.lang.String):void");
    }

    public static void LIZLLL(Long l, String str, int i) {
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l != null) {
            l.longValue();
            linkedHashMap.put("fetch_friends_list_cost", l.toString());
        }
        if (str != null) {
            linkedHashMap.put("err_msg", str);
            linkedHashMap.put("err_code", ProfileManager.VERSION);
        }
        LJII("duet", linkedHashMap);
    }

    public static void LJ(Long l, String str, Long l2, int i) {
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            l2 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l != null) {
            l.longValue();
            linkedHashMap.put("upload_navi_cost", l.toString());
        }
        if (str != null) {
            linkedHashMap.put("err_code", ProfileManager.VERSION);
            linkedHashMap.put("err_msg", str);
            linkedHashMap.put("uid", String.valueOf(l2));
        }
        LJII("creation", linkedHashMap);
    }

    public static void LJFF(Integer num, String pageName, String str, String str2) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (num != null) {
            num.intValue();
            linkedHashMap.put("err_code", num.toString());
        }
        if (str != null) {
            linkedHashMap.put("err_msg", str);
        }
        if (str2 != null) {
            linkedHashMap.put("uid", str2);
        }
        LJII(pageName, linkedHashMap);
    }

    public static void LJIIIIZZ(String pageName, Long l, String str, int i) {
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l != null) {
            l.longValue();
            linkedHashMap.put("record_video_cost", l.toString());
        }
        if (str != null) {
            linkedHashMap.put("err_msg", str);
            linkedHashMap.put("err_code", "6");
        }
        LJII(pageName, linkedHashMap);
    }

    public static void LIZIZ(Integer num, String actionName, String str, String str2, Long l) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("change_effects", actionName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("music_id=");
        sb.append(str);
        linkedHashMap.put("reset_pose_music", StringBuilderCache.release(sb));
        if (l != null) {
            l.longValue();
            linkedHashMap.put("download_effects_cost", l.toString());
        }
        if (num != null) {
            linkedHashMap.put("change_type", String.valueOf(num.intValue()));
        }
        if (str2 != null) {
            linkedHashMap.put("err_msg", str2);
            linkedHashMap.put("err_code", "2");
        }
        LJII("duet", linkedHashMap);
    }

    public static void LJI(String pageName, int i, Boolean bool, Long l, Long l2, Long l3, Integer num, String str, int i2) {
        String str2;
        if ((i2 & 8) != 0) {
            l = null;
        }
        if ((i2 & 16) != 0) {
            l2 = null;
        }
        if ((i2 & 32) != 0) {
            l3 = null;
        }
        if ((i2 & 64) != 0) {
            num = null;
        }
        if ((i2 & 128) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("page_name", pageName);
        linkedHashMap.put("result", String.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            linkedHashMap.put("gecko_need_download", str2);
        }
        if (l != null) {
            l.longValue();
            linkedHashMap.put("effect_init_cost", l.toString());
        }
        if (l2 != null) {
            l2.longValue();
            linkedHashMap.put("effect_first_frame_cost", l2.toString());
        }
        if (l3 != null) {
            l3.longValue();
            linkedHashMap.put("rendering_cost", l3.toString());
        }
        if (num != null) {
            num.intValue();
            linkedHashMap.put("err_code", num.toString());
        }
        if (str != null) {
            linkedHashMap.put("err_msg", str);
        }
        LJIIJ("enter_avatar_page_result", linkedHashMap);
    }
}
