package com.ss.android.ugc.aweme.music.network;

/* loaded from: classes50.dex */
public final class ShootModeConverter {
    public static int LIZ(int i) {
        switch (i) {
            case 1:
                return ShootModeServer.LONG_PRESS_MODE.code;
            case 2:
                return ShootModeServer.PHOTO_MODE.code;
            case 3:
            default:
                return 0;
            case 4:
                return ShootModeServer.STORY_MODE.code;
            case 5:
                return ShootModeServer.LIVE_MODE.code;
            case 6:
                return ShootModeServer.STORY_BOOM_MODE.code;
            case 7:
                return ShootModeServer.STORY_SCENE_MODE.code;
            case 8:
                return ShootModeServer.COMBINE_MODE.code;
            case 9:
                return ShootModeServer.TEXT_MODE.code;
            case 10:
                return ShootModeServer.COMBINE_15_SECOND_MODE.code;
            case 11:
                return ShootModeServer.COMBINE_60_SECOND_MODE.code;
            case 12:
                return ShootModeServer.STITCH_MODE.code;
            case 13:
                return ShootModeServer.GREEN_SCREEN_MODE.code;
            case 14:
                return ShootModeServer.COMBINE_180_SECOND_MODE.code;
            case 15:
                return ShootModeServer.QUICK_MODE.code;
        }
    }

    public enum ShootModeServer {
        LONG_PRESS_MODE(1),
        PHOTO_MODE(2),
        STORY_MODE(3),
        LIVE_MODE(4),
        STORY_BOOM_MODE(5),
        STORY_SCENE_MODE(6),
        QUICK_MODE(7),
        COMBINE_MODE(8),
        COMBINE_15_SECOND_MODE(9),
        COMBINE_60_SECOND_MODE(10),
        COMBINE_180_SECOND_MODE(11),
        TEXT_MODE(12),
        STITCH_MODE(13),
        GREEN_SCREEN_MODE(14);

        public int code;

        ShootModeServer(int i) {
            this.code = i;
        }
    }
}
