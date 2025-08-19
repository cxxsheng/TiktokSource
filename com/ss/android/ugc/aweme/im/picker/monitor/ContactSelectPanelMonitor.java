package com.ss.android.ugc.aweme.im.picker.monitor;

import X.C1866710yZG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ContactSelectPanelMonitor {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static boolean LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PANEL {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PANEL[] $VALUES;
        public static final PANEL ContactSelectFragment;
        public static final PANEL RelationSelectActivity;
        public static final PANEL RipsPickerFragment;
        public final int type;

        public static EnumEntries<PANEL> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static PANEL[] values() {
            return (PANEL[]) $VALUES.clone();
        }

        static {
            PANEL panel = new PANEL("RelationSelectActivity", 0, 0);
            RelationSelectActivity = panel;
            PANEL panel2 = new PANEL("ContactSelectFragment", 1, 1);
            ContactSelectFragment = panel2;
            PANEL panel3 = new PANEL("RipsPickerFragment", 2, 2);
            RipsPickerFragment = panel3;
            PANEL[] panelArr = {panel, panel2, panel3};
            $VALUES = panelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(panelArr);
        }

        public static PANEL valueOf(String str) {
            return (PANEL) Enum.valueOf(PANEL.class, str);
        }

        public PANEL(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static void LIZLLL() {
        if (LJ) {
            LIZJ = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startRefreshTime = ");
            sb.append(LIZJ);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public static void LJI() {
        if (LJ && LIZIZ != 0) {
            Map<String, String> map = LIZ;
            map.put("start_duration", String.valueOf(System.currentTimeMillis() - LIZIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("map[START_DURATION] = ");
            sb.append((String) ((LinkedHashMap) map).get("start_duration"));
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public static void LIZ(int i) {
        if (LJ && LIZIZ > 0) {
            Map<String, String> map = LIZ;
            map.put("first_frame_duration", String.valueOf(System.currentTimeMillis() - LIZIZ));
            map.put("bind_total_count", String.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("contact_select_panel_monitor, ");
            sb.append(map);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            C1866710yZG.LJFF("contact_select_panel_monitor", map);
        }
        ((LinkedHashMap) LIZ).clear();
        LJ = false;
        LIZLLL = 0L;
        LIZJ = 0L;
    }

    public static void LJ(HashMap map, PANEL panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LJ = true;
        LIZIZ = System.currentTimeMillis();
        Map<String, String> map2 = LIZ;
        map2.put("is_new_panel", String.valueOf(panel.getType()));
        if (map != null) {
            map2.putAll(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTime = ");
        sb.append(LIZIZ);
        sb.append('\n');
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(Boolean bool, Boolean bool2) {
        String str;
        if (LJ && LIZJ != 0 && LIZLLL == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZLLL = jCurrentTimeMillis;
            Map<String, String> map = LIZ;
            map.put("data_load_time", String.valueOf(jCurrentTimeMillis - LIZJ));
            String str2 = ProfileManager.VERSION;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                map.put("data_from_fastshow", str);
            }
            if (bool2 != null) {
                if (!bool2.booleanValue()) {
                    str2 = "0";
                }
                map.put("data_from_page", str2);
            }
        }
    }

    public static void LJFF(int i, long j) {
        if (LJ) {
            Map<String, String> map = LIZ;
            map.put("bind_total_time", String.valueOf(IMExtKt.LJIJ((String) ((LinkedHashMap) map).get("bind_total_time")) + j));
            if (IMExtKt.LJIJ((String) ((LinkedHashMap) map).get("max_bind_type")) < j) {
                map.put("max_bind_time", String.valueOf(j));
                map.put("max_bind_type", String.valueOf(i));
            }
        }
    }
}
