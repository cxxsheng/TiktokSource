package com.ss.android.ugc.aweme.memories.cloudalbum.utils;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.memories.cloudalbum.datasource.EcVideoInfoStatus;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CheckMediaErr;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S1002100_4;
import kotlin.jvm.internal.ALambdaS0S2111000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS13S1110000_12;
import kotlin.jvm.internal.ALambdaS17S0000100_12;
import kotlin.jvm.internal.ALambdaS18S2000000_4;
import kotlin.jvm.internal.ALambdaS22S0010000_12;
import kotlin.jvm.internal.ALambdaS27S0001000_12;
import kotlin.jvm.internal.ALambdaS2S2010000_12;
import kotlin.jvm.internal.ALambdaS2S2110000_12;
import kotlin.jvm.internal.ALambdaS34S2100000_12;
import kotlin.jvm.internal.ALambdaS3S1101100_4;
import kotlin.jvm.internal.ALambdaS5S1000100_9;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS6S1010000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class EcMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJII() {
        CreativeMonitorExperiment.LJII("click_choose_button", AFLambdaS365S0000000_12.get$arr$(491));
    }

    public static void LJIIL() {
        CreativeMonitorExperiment.LJII("download", AFLambdaS365S0000000_12.get$arr$(492));
    }

    public static void LJJII() {
        CreativeMonitorExperiment.LJII("confirm_delete_album", AFLambdaS365S0000000_12.get$arr$(493));
    }

    public static void LJJIIJ() {
        CreativeMonitorExperiment.LJII("confirm_delete_photo", AFLambdaS365S0000000_12.get$arr$(494));
    }

    public static void LIZLLL(boolean z) {
        CreativeMonitorExperiment.LJII("choose_cloud_album", new ALambdaS22S0010000_12(z, 7));
    }

    public static void LJFF(String str) {
        if (str != null) {
            CreativeMonitorExperiment.LJII("ec_click_upload_button_new", new ALambdaS63S1000000_12(str, 99));
        }
    }

    public static void LJIIIIZZ(String str) {
        if (str != null) {
            CreativeMonitorExperiment.LJII("click_upload_button", new ALambdaS63S1000000_12(str, 100));
        }
    }

    public static void LJJI(long j) {
        CreativeMonitorExperiment.LJII("ec_album_used_storage", new ALambdaS17S0000100_12(j, 0));
    }

    public static void LJJIFFI(boolean z) {
        CreativeMonitorExperiment.LJII("ec_click_publish", new ALambdaS22S0010000_12(z, 8));
    }

    public static void LJJIIZI(int i) {
        CreativeMonitorExperiment.LJII("stop_loading", new ALambdaS27S0001000_12(i, 1));
    }

    public static void LJ(String str, boolean z) {
        if (str != null) {
            CreativeMonitorExperiment.LJII("ec_choose_upload_content", new ALambdaS6S1010000_12(str, z, 4));
        }
    }

    public static void LJIILIIL(long j, String str) {
        CreativeMonitorExperiment.LJII("leave_cloud_album", new ALambdaS5S1000100_9(str, j, 1));
    }

    public static void LIZ(long j, String albumId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        CreativeMonitorExperiment.LJII("ec_album_detail_first_frame", new ALambdaS5S1000100_9(j, albumId, 0));
    }

    public static void LJI(String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("ec_click_content_detail", new ALambdaS6S1010000_12(z, enterFrom, 5));
    }

    public static void LJIIJJI(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS896S0100000_12(jsonObject, 536));
    }

    public static void LJIJ(EcVideoInfoStatus status, String assetId) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        CreativeMonitorExperiment.LJII("ec_fetch_video_info", new ALambdaS137S1100000_12(status, assetId, 47));
    }

    public static void LJIJI(String contentType, CheckMediaErr err) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(err, "err");
        CreativeMonitorExperiment.LJII("ec_upload_notallowed", new ALambdaS137S1100000_12(contentType, err, 48));
    }

    public static void LJIL(String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("ec_click_select_all", new ALambdaS6S1010000_12(enterFrom, z, 6));
    }

    public static void LJJIIZ(String albumId, List list) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CreativeMonitorExperiment.LJII("ec_item_upload", new ALambdaS18S2000000_4(albumId, (String) it.next(), 3));
            }
        }
    }

    public static void LJJ(Integer num, String str, boolean z) {
        CreativeMonitorExperiment.LJII("ec_cancel_upload", new ALambdaS13S1110000_12(z, num, str, 3));
    }

    public static void LJIIIZ(String agreeStatus, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(agreeStatus, "agreeStatus");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("cloud_album_agreement", new ALambdaS2S2010000_12(z, enterFrom, agreeStatus, 0));
    }

    public static void LJIIZILJ(Integer num, String str, List assetId) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Iterator it = assetId.iterator();
        while (it.hasNext()) {
            CreativeMonitorExperiment.LJII("ec_fetch_video_info", new ALambdaS34S2100000_12((String) it.next(), num, str, 10));
        }
    }

    public static void LJIIJ(String str, Integer num, String str2, boolean z) {
        CreativeMonitorExperiment.LJII("ec_create_album", new ALambdaS2S2110000_12(z, num, str2, str, 2));
    }

    public static void LJJIII(final int i, final String str, final long j, final Integer num) {
        CreativeMonitorExperiment.LJII("ec_delete_album", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob$removeAlbumRate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("album_id", String.valueOf(j));
                creativeMobEvent.appendParam("status", i);
                if (i == 1) {
                    Integer num2 = num;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = Integer.MIN_VALUE;
                    }
                    creativeMobEvent.appendParam("error_code", iIntValue);
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "unknown error msg";
                    }
                    creativeMobEvent.appendParam("error_msg", str2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(long j, int i, String albumId, Throwable error) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(error, "error");
        CreativeMonitorExperiment.LJII("ec_album_detail_load_data", new ALambdaS3S1101100_4(j, i, albumId, error, 1));
    }

    public static void LIZJ(int i, int i2, long j, String albumId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        CreativeMonitorExperiment.LJII("ec_album_detail_load_data", new ALambdaS0S1002100_4(j, i, i2, albumId, 0));
    }

    public static void LJJIIJZLJL(String albumId, Integer num, String str, boolean z) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        CreativeMonitorExperiment.LJII("ec_edit_title", new ALambdaS2S2110000_12(z, albumId, num, str, 3));
    }

    public static void LJIJJLI(Long l, Long l2, String str, String str2) {
        long jLongValue;
        String str3 = str;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        CreativeMonitorExperiment.LJII("ec_preview_media", new EcMob$mobPlayResult$1(true, jLongValue, str3, str4, jLongValue2, 0, ""));
    }

    public static void LJIILLIIL(int i, String albumId, String str, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        CreativeMonitorExperiment.LJII("ec_delete_assets_precheck", new ALambdaS0S2111000_12(z, i, albumId, num, str, 0));
    }

    public static void LJJIJ(final int i, final String str, final String str2, final Boolean bool, final int i2, final String str3) {
        CreativeMonitorExperiment.LJII("ec_item_upload", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob$uploadItem$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str4;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                String str5 = str;
                if (str5 == null) {
                    str5 = "no album id";
                }
                creativeMobEvent.appendParam("album_id", str5);
                String str6 = str2;
                if (str6 == null) {
                    str6 = "no asset id";
                }
                creativeMobEvent.appendParam("asset_id", str6);
                Boolean bool2 = bool;
                if (bool2 != null) {
                    if (bool2.booleanValue()) {
                        str4 = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str4 = UGCMonitor.TYPE_PHOTO;
                    }
                } else {
                    str4 = "unknown";
                }
                creativeMobEvent.appendParam("type", str4);
                if (i == 1) {
                    creativeMobEvent.appendParam("error_code", i2);
                    String str7 = str3;
                    if (str7 == null) {
                        str7 = "no msg";
                    }
                    creativeMobEvent.appendParam("error_msg", str7);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIILJJIL(final boolean z, final int i, final String str, final String albumId, final Integer num, final String str2) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        CreativeMonitorExperiment.LJII("ec_add_assets_into_album", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob$mobAddAssetsStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("count", i);
                creativeMobEvent.appendParam("step", 2);
                creativeMobEvent.appendParam("album_id", albumId);
                creativeMobEvent.appendParam("upload_from", str);
                if (!z) {
                    Integer num2 = num;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = Integer.MIN_VALUE;
                    }
                    creativeMobEvent.appendParam("error_code", iIntValue);
                    String str3 = str2;
                    if (str3 == null) {
                        str3 = "unknown error msg";
                    }
                    creativeMobEvent.appendParam("error_msg", str3);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIJJ(Integer num, Long l, String str, String str2, Long l2, String str3) {
        long jLongValue;
        int iIntValue;
        String str4 = str2;
        String str5 = str;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        if (str4 == null) {
            str4 = "";
        }
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (str3 != null) {
            str6 = str3;
        }
        CreativeMonitorExperiment.LJII("ec_preview_media", new EcMob$mobPlayResult$1(false, jLongValue, str5, str4, jLongValue2, Integer.valueOf(iIntValue), str6));
    }
}
