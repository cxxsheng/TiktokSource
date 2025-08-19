package com.bytedance.ies.ugc.aweme.novelapi;

import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NovelResourceProxy {
    public static final NovelResourceProxy INSTANCE = new NovelResourceProxy();

    public final int getExitDialogStyle() {
        return R.style.__res_0x7f1209ae;
    }

    public final int getResourceId(String resourceName) {
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
        switch (resourceName.hashCode()) {
            case -1921735829:
                if (!resourceName.equals("R.anim.audio_page_in")) {
                    return -1;
                }
                return R.anim.__res_0x7f01004f;
            case -1851158941:
                if (!resourceName.equals("novel_audio_player_service_ic_notification_music_prev_disabled")) {
                    return -1;
                }
                return R.drawable.__res_0x7f084abd;
            case -1640563283:
                if (!resourceName.equals("novel_audio_player_service_ic_notification_musci_play")) {
                    return -1;
                }
                return R.drawable.__res_0x7f084ab8;
            case -782349000:
                if (!resourceName.equals("novel_audio_player_service_ic_notification_music_next")) {
                    return -1;
                }
                return R.drawable.__res_0x7f084ab9;
            case -782277512:
                if (!resourceName.equals("novel_audio_player_service_ic_notification_music_prev")) {
                    return -1;
                }
                return R.drawable.__res_0x7f084abc;
            case 158645266:
                if (!resourceName.equals("tag_image_video_key")) {
                    return -1;
                }
                return R.id.zy8;
            case 555737544:
                if (!resourceName.equals("R.anim.audio_page_out")) {
                    return -1;
                }
                return R.anim.__res_0x7f010050;
            case 827713267:
                if (!resourceName.equals("novel_audio_common_feed_icon_media_notification")) {
                    return -1;
                }
                return R.drawable.__res_0x7f080102;
            case 1407052941:
                if (!resourceName.equals("awe_player_service_notification_base_id")) {
                    return -1;
                }
                return R.id.bg9;
            case 1518709841:
                if (!resourceName.equals("novel_audio_player_service_ic_notification_music_pause")) {
                    return -1;
                }
                return R.drawable.__res_0x7f084abb;
            case 1963228579:
                if (!resourceName.equals("novel_audio_player_service_ic_notification_music_next_disabled")) {
                    return -1;
                }
                return R.drawable.__res_0x7f084aba;
            default:
                return -1;
        }
    }
}
