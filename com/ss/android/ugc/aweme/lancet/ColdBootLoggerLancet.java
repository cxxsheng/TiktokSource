package com.ss.android.ugc.aweme.lancet;

import android.os.Process;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public class ColdBootLoggerLancet {
    public static ColdBootLoggerLancet INSTANCE = new ColdBootLoggerLancet();
    public static final Map<String, long[]> phase = new HashMap();

    public static Map<String, long[]> getPhase() {
        HashMap map;
        Map<String, long[]> map2 = phase;
        synchronized (map2) {
            map = new HashMap(map2);
        }
        return map;
    }

    public static void dispatch(String str, int i) {
        long[] jArr;
        str.getClass();
        switch (str.hashCode()) {
            case -1036031897:
                if (!str.equals("cold_boot_application_attach_to_create")) {
                    return;
                }
                break;
            case -817856381:
                if (!str.equals("cold_boot_main_create_duration")) {
                    return;
                }
                break;
            case -235528807:
                if (!str.equals("feed_video_duration")) {
                    return;
                }
                break;
            case -26678042:
                if (!str.equals("feed_boot_to_feed_request")) {
                    return;
                }
                break;
            case 323032197:
                if (!str.equals("feed_video_to_total")) {
                    return;
                }
                break;
            case 475492022:
                if (!str.equals("cold_boot_application_create_duration")) {
                    return;
                }
                break;
            case 485273954:
                if (!str.equals("cold_boot_main_create_to_resume")) {
                    return;
                }
                break;
            case 514180239:
                if (!str.equals("cold_boot_main_focus_duration")) {
                    return;
                }
                break;
            case 532022157:
                if (!str.equals("cold_boot_application_attach_duration")) {
                    return;
                }
                break;
            case 582743395:
                if (!str.equals("feed_total")) {
                    return;
                }
                break;
            case 676534483:
                if (!str.equals("feed_network_init_ttnet_duration")) {
                    return;
                }
                break;
            case 686384390:
                if (!str.equals("feed_network_duration")) {
                    return;
                }
                break;
            case 765649010:
                if (!str.equals("cold_boot_main_resume_duration")) {
                    return;
                }
                break;
            case 939890273:
                if (!str.equals("feed_parse_duration")) {
                    return;
                }
                break;
            case 1134124478:
                if (!str.equals("feed_ui_duration")) {
                    return;
                }
                break;
            case 1252309723:
                if (!str.equals("app_start_to_main_focus")) {
                    return;
                }
                break;
            case 1311265010:
                if (!str.equals("cold_boot_main_resume_to_focus")) {
                    return;
                }
                break;
            case 1528068187:
                if (!str.equals("feed_request_to_network")) {
                    return;
                }
                break;
            case 1649787179:
                if (!str.equals("feed_parse_to_ui")) {
                    return;
                }
                break;
            case 1694338529:
                if (!str.equals("feed_ui_to_video")) {
                    return;
                }
                break;
            case 1743481148:
                if (!str.equals("cold_boot_application_to_main")) {
                    return;
                }
                break;
            default:
                return;
        }
        long jNanoTime = System.nanoTime();
        Map<String, long[]> map = phase;
        synchronized (map) {
            jArr = map.get(str);
            if (jArr == null) {
                jArr = new long[4];
                map.put(str, jArr);
            }
        }
        jArr[i] = Process.myTid();
        int i2 = i + 1;
        if (jArr[i2] != 0) {
            return;
        }
        jArr[i2] = jNanoTime;
    }

    public void begin(String str, long j, boolean z) {
        dispatch(str, 0);
    }

    public void end(String str, long j, boolean z) {
        dispatch(str, 2);
    }
}
