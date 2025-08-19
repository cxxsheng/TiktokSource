package com.ss.android.ugc.aweme.shortvideo.scan.mob;

import X.C0QX1;
import X.C675900QWj;
import X.C675910QWk;
import X.C684050Qlc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS12S0300100_16;
import kotlin.jvm.internal.ALambdaS1S0220100_16;
import kotlin.jvm.internal.ALambdaS1S3110000_16;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import kotlin.jvm.internal.ALambdaS3S2001000_16;
import kotlin.jvm.internal.ALambdaS3S2010000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS7S1000100_16;
import kotlin.jvm.internal.ALambdaS7S1010000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanMobHelper implements C0QX1 {
    public static boolean LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static Long LJII;
    public static long LJIIIIZZ;
    public static final ScanMobHelper LIZ = new ScanMobHelper();
    public static String LJFF = "";
    public static String LJI = "";

    public static String LIZIZ() {
        C684050Qlc.LIZ.getClass();
        return C684050Qlc.LIZIZ;
    }

    public static String LIZJ() {
        C684050Qlc.LIZ.getClass();
        return C684050Qlc.LIZJ;
    }

    public static String LIZLLL() {
        C684050Qlc.LIZ.getClass();
        return C684050Qlc.LIZLLL;
    }

    public final void LJJIIJ() {
        LIZLLL = System.currentTimeMillis();
    }

    public static void LJIIJJI() {
        CreativeMonitorExperiment.LJII("enter_video_shoot_page", AFLambdaS371S0000000_16.get$arr$(241));
    }

    public final void LJIILL() {
        CreativeMonitorExperiment.LJII("ar_show", AFLambdaS371S0000000_16.get$arr$(242));
    }

    public final void LJIJI() {
        AVPerformance.a.end("shoot_scan_page_boot", "firstFrame");
    }

    public static void LJII(String str) {
        CreativeMonitorExperiment.LJII("enter_scan_history_page", new ALambdaS67S1000000_16(str, 16));
    }

    public static void LJIIIIZZ(String str) {
        CreativeMonitorExperiment.LJII("click_record_reality", new ALambdaS67S1000000_16(str, 17));
    }

    public static void LJI(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CreativeMonitorExperiment.LJII("click_upload_entrance", new ALambdaS7S1000100_16(jCurrentTimeMillis, str, 1));
        LJ = jCurrentTimeMillis;
    }

    public final void LJIILLIIL(boolean z, C675900QWj c675900QWj) {
        CreativeMonitorExperiment.LJII("scan_camera_qrcode_monitor", new ALambdaS86S0110000_16(z, c675900QWj, 19));
    }

    public static void LJFF(String shootWay, String str) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        CreativeMonitorExperiment.LJII("choose_upload_content", new ALambdaS23S2000000_16(shootWay, str, 5));
    }

    public static void LJIIL(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("close_trigger_reality", new ALambdaS7S1010000_16(enterMethod, z, 3));
        LJII = null;
    }

    public static void LJJI(String str, String popupType) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        CreativeMonitorExperiment.LJII("scan_popup_show", new ALambdaS23S2000000_16(popupType, str, 6));
    }

    public final void LJ(final int i, final long j, final Integer num) {
        CreativeMonitorExperiment.LJII("shoot_scan_befview_load", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobBEFViewStickerDownload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("duration", j);
                Integer num2 = num;
                if (num2 != null) {
                    num2.intValue();
                    creativeMobEvent.appendParam("code", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJJII(final int i, final int i2, final long j) {
        CreativeMonitorExperiment.LJII("shoot_scan_collect_history", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobShootScanCollectHistory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("type", i2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIILIIL(int i, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("qr_code_identify", new ALambdaS3S2001000_16(i, enterFrom, enterMethod, 1));
    }

    public static void LJIJJLI(String tabName, String toStatus, boolean z) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        CreativeMonitorExperiment.LJII("scan_tab_flash_click", new ALambdaS3S2010000_16(tabName, toStatus, z, 1));
    }

    public static void LJIL(CommonScanItem item, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(item, "item");
        CreativeMonitorExperiment.LJII("reality_tag_first_screen_monitor", new ALambdaS12S0300100_16(item, System.currentTimeMillis(), l, l2, 0));
    }

    @Override // X.C0QX1
    public final void LIZ(Long l, String species, String label) {
        Intrinsics.checkNotNullParameter(species, "species");
        Intrinsics.checkNotNullParameter(label, "label");
        CreativeMonitorExperiment.LJII("shoot_scan_reality_duration", new ALambdaS37S2100000_16(species, label, l, 3));
    }

    public final void LJJIFFI(final int i, final int i2, final long j, final boolean z) {
        final int i3 = 0;
        CreativeMonitorExperiment.LJII("shoot_scan_picture_qrcode_detect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobShootDetectPictureQrcode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i3);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("qrcode", z ? 1 : 0);
                creativeMobEvent.appendParam("width", i);
                creativeMobEvent.appendParam("height", i2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIILJJIL(final int i, final String enterFrom, final String enterMethod, final String clickPos) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(clickPos, "clickPos");
        CreativeMonitorExperiment.LJII("qr_code_identify_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobQRCodeIdentifyClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code_num", String.valueOf(i)), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("click_pos", clickPos), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("tab_name", ScanMobHelper.LIZLLL())));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJ(final String enterFrom, final String str, final String str2, final String str3, final String str4) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("enter_reality_result_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobEnterResultPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", enterFrom));
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                String str8 = str4;
                if (str5 != null) {
                    mapMutableMapOf.put("scan_type", str5);
                }
                if (str6 != null) {
                    mapMutableMapOf.put("reality_id", ScanMobHelper.LJI);
                }
                if (str7 != null) {
                    mapMutableMapOf.put("reality_type", str7);
                }
                if (str8 != null) {
                    mapMutableMapOf.put("reality_tag_name", str8);
                }
                creativeMobEvent.appendParam(mapMutableMapOf);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(String species, String label, String scanId, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(species, "species");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(scanId, "scanId");
        CreativeMonitorExperiment.LJII("reality_tag_click", new ALambdaS1S3110000_16(species, label, false, bool, str, 1));
    }

    public static void LJIIZILJ(CommonScanItem item, long j, boolean z, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(item, "item");
        CreativeMonitorExperiment.LJII("reality_dot_first_screen_monitor", new ALambdaS1S0220100_16(item, j, z2, z, l, 0));
    }

    public static void LJIJ(CommonScanItem item, long j, boolean z, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(item, "item");
        CreativeMonitorExperiment.LJII("reality_dot_show", new ALambdaS1S0220100_16(item, j, z2, z, l, 1));
    }

    public static void LJIJJ(final int i, final String enterMethod, final Integer num, final String tabName, final String str) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("scan_tab_enter", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobScanTabEnter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("tab_name", tabName), TuplesKt.to("tab_rank", String.valueOf(i)));
                String str2 = str;
                Integer num2 = num;
                String str3 = enterMethod;
                String strValueOf = "";
                if (str2 != null) {
                    if (Intrinsics.areEqual(str3, "default_landing")) {
                        str2 = "";
                    }
                    mapMutableMapOf.put("pre_tab_name", str2);
                }
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    if (!Intrinsics.areEqual(str3, "default_landing")) {
                        strValueOf = String.valueOf(iIntValue);
                    }
                    mapMutableMapOf.put("pre_tab_rank", strValueOf);
                }
                creativeMobEvent.appendParam(mapMutableMapOf);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJ(final CommonScanItem item, final Long l, final Long l2, final boolean z, final Boolean bool, final String str) {
        Intrinsics.checkNotNullParameter(item, "item");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        CreativeMonitorExperiment.LJII("reality_tag_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobScanTagShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Object obj;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Pair[] pairArr = new Pair[8];
                String species = item.getSpecies();
                String str2 = "";
                if (species == null) {
                    species = "";
                }
                pairArr[0] = TuplesKt.to("reality_type", species);
                String label = item.getLabel();
                if (label != null) {
                    str2 = label;
                }
                pairArr[1] = TuplesKt.to("reality_tag_name", str2);
                pairArr[2] = TuplesKt.to("track_id", String.valueOf(item.getTrack_id()));
                pairArr[3] = TuplesKt.to("enter_from", ScanMobHelper.LIZIZ());
                pairArr[4] = TuplesKt.to("reality_id", ScanMobHelper.LJI);
                pairArr[5] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - ScanMobHelper.LIZJ));
                pairArr[6] = TuplesKt.to("reality_duration", String.valueOf(jCurrentTimeMillis - ScanMobHelper.LIZLLL));
                boolean z2 = z;
                String str3 = ProfileManager.VERSION;
                if (!z2) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[7] = TuplesKt.to("is_first_show", obj);
                Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Long l3 = l;
                long j = jCurrentTimeMillis;
                Long l4 = l2;
                Boolean bool2 = bool;
                String str4 = str;
                if (l3 != null) {
                    mapMutableMapOf.put("show_duration", String.valueOf(j - l3.longValue()));
                    if (l4 != null) {
                        mapMutableMapOf.put("ve_result_duration", String.valueOf(l4.longValue() - l3.longValue()));
                    }
                }
                if (bool2 != null) {
                    if (!bool2.booleanValue()) {
                        str3 = "0";
                    }
                    mapMutableMapOf.put("has_pic", str3);
                }
                if (str4 != null) {
                    mapMutableMapOf.put("tab_name", str4);
                }
                creativeMobEvent.appendParam(mapMutableMapOf);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJJIII(final String enterFrom, final long j, final boolean z, final boolean z2, final int i, final int i2, final long j2, final String str, final C675910QWk c675910QWk) {
        final int i3 = 0;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("shoot_scan_picture_qrcode", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper$mobShootScanPictureQrcode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("status", i3);
                creativeMobEvent.appendParam("duration", j);
                if (z2) {
                    str2 = "2";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("algorithm_type", str2);
                creativeMobEvent.appendParam(MiPushMessage.KEY_CONTENT, z ? 1 : 0);
                creativeMobEvent.appendParam("width", i);
                creativeMobEvent.appendParam("height", i2);
                creativeMobEvent.appendParam("size", j2);
                if (Intrinsics.areEqual(enterFrom, "album")) {
                    creativeMobEvent.appendParam("tab_name", ScanMobHelper.LIZLLL());
                }
                String str3 = str;
                if (str3 != null) {
                    creativeMobEvent.appendParam("format", str3);
                }
                C675910QWk c675910QWk2 = c675910QWk;
                if (c675910QWk2 != null) {
                    creativeMobEvent.appendParam("vesdk_before_algorithm_duration", c675910QWk2.LIZ);
                    creativeMobEvent.appendParam("vesdk_after_algorithm_duration", c675910QWk2.LIZJ);
                    creativeMobEvent.appendParam("vesdk_algorithm_duration", c675910QWk2.LIZIZ);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
