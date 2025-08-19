package com.ss.android.ugc.aweme.player;

import X.C01BV;
import X.C1256520ih5;
import X.C13S7;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.ab.abs.prender.PlayerPreRenderReplaceCoverIncludeAdExp;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class PlayerHelper {
    public static final PlayerHelper LIZ = new PlayerHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PlayerHelper$isBreakResumeCheckEnabledOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isBreakResumeCheckEnabledOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_break_resume_check_enabled", 31744, true));
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((PlayerHelper$isForceRequestValidationOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isForceRequestValidationOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_force_request_validation", 31744, false));
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((PlayerHelper$isPreRenderCoverNeedOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isPreRenderCoverNeedOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prerender_cover_need", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((PlayerHelper$isPreRenderEnabledOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isPreRenderEnabledOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prerender_enable", 31744, 1) != 1 || ABManager.getInstance().getIntValue(true, "preloader_type", 31744, 2) != C01BV.LIZ) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((PlayerHelper$isPreRenderDownloadDoneCheckEnabledOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isPreRenderDownloadDoneCheckEnabledOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prerender_download_done_check_enable", 31744, 0) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((PlayerHelper$isPreRenderRenderFirstFrameCheckEnabledOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isPreRenderRenderFirstFrameCheckEnabledOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prerender_first_frame_check_enable", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((PlayerHelper$isScrollPreRenderEnabledOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isScrollPreRenderEnabledOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_scroll_prerender_enable", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((PlayerHelper$isPrerenderPrevEnabledOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isPrerenderPrevEnabledOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prerender_prev_enable", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy((PlayerHelper$isPrerenderNeedCheckCacheSizeOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isPrerenderNeedCheckCacheSizeOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prerender_need_check_cache", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy((PlayerHelper$isPrerenderNeedScrollCheckCacheSizeOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isPrerenderNeedScrollCheckCacheSizeOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prerender_need_scroll_check_cache", 31744, 0) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy((PlayerHelper$getPrerenderCheckCacheSizeOpt$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$getPrerenderCheckCacheSizeOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_prerender_check_cache_size", 31744, 204800));
        }
    });
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy((PlayerHelper$getPrerenderBufferedPercentOpt$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$getPrerenderBufferedPercentOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_prerender_buffered_percent", 31744, 90));
        }
    });
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy((PlayerHelper$getPrerenderCheckVideoDurationOpt$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$getPrerenderCheckVideoDurationOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_prerender_check_video_duration", 31744, 50000));
        }
    });
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy((PlayerHelper$isReportBlockV2Opt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$isReportBlockV2Opt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "video_buffering_threshold_v2_enable", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy((PlayerHelper$getPlayStartTimeOpt$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.player.PlayerHelper$getPlayStartTimeOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_play_start_time_storge_opt", 31744, 1));
        }
    });

    public static final int LIZ() {
        return ((Number) LJIIJJI.getValue()).intValue();
    }

    public static boolean LIZJ() {
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        if ((PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_FEED_PRERENDER_DEGRADE() && !Cbof.LJI) || !C1256520ih5.LJFF) {
            return false;
        }
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (((Boolean) LIZLLL.getValue()).booleanValue() || aweme == null) {
            return true;
        }
        if (!((Boolean) PlayerPreRenderReplaceCoverIncludeAdExp.LIZ.getValue()).booleanValue() && (aweme.isAd() || aweme.getAwemeType() == 31)) {
            return true;
        }
        VideoUrlModel playAddr = null;
        if (C13S7.LJIIIZ(null, aweme)) {
            return false;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            playAddr = video.getPlayAddr();
        }
        if (C13S7.LIZLLL(playAddr) < LIZ()) {
            return true;
        }
        return false;
    }
}
