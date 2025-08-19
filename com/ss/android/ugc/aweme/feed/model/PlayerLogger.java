package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PlayerLogger {
    public static final Companion Companion = new Companion();
    public long startPlayTime;
    public long startShowTime;
    public final long stream_audio_device_open_end;
    public final long stream_audio_device_open_start;
    public final long stream_find_stream_info_end;
    public final long stream_find_stream_info_start;
    public final long stream_first_audio_frame_decode_end;
    public final long stream_first_audio_package_end;
    public final long stream_first_frame_from_player_core;
    public final long stream_first_frame_render_end;
    public final long stream_first_video_frame_decode_end;
    public final long stream_first_video_package_end;
    public final long stream_player_dns_analysis_end;
    public final long stream_prepare_block_end;
    public final long stream_prepare_end;
    public final long stream_sdk_dns_analysis_end;
    public final long stream_set_surface_time;
    public final long stream_start;
    public final long stream_tcp_connect_end;
    public final long stream_tcp_first_package_end;
    public final long stream_tfo_fall_back_time;
    public final long stream_video_device_open_end;
    public final long stream_video_device_open_start;
    public final long stream_video_device_wait_end;
    public final long stream_video_device_wait_start;

    public static final class Companion {
    }

    public final void LIZJ(long j) {
        this.startPlayTime = j;
    }

    public final void LIZLLL(long j) {
        this.startShowTime = j;
    }

    public PlayerLogger(JSONObject logInfo) {
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        this.stream_start = logInfo.optLong("start");
        this.stream_sdk_dns_analysis_end = logInfo.optLong("sdk_dns_analysis_end");
        this.stream_prepare_block_end = logInfo.optLong("prepare_block_end");
        this.stream_player_dns_analysis_end = logInfo.optLong("player_dns_analysis_end");
        this.stream_tfo_fall_back_time = logInfo.optLong("tfo_fall_back_time");
        this.stream_tcp_connect_end = logInfo.optLong("tcp_connect_end");
        this.stream_tcp_first_package_end = logInfo.optLong("tcp_first_package_end");
        this.stream_first_video_package_end = logInfo.optLong("first_video_package_end");
        this.stream_first_audio_package_end = logInfo.optLong("first_audio_package_end");
        this.stream_first_video_frame_decode_end = logInfo.optLong("first_video_frame_decode_end");
        this.stream_first_audio_frame_decode_end = logInfo.optLong("first_audio_frame_decode_end");
        this.stream_first_frame_from_player_core = logInfo.optLong("first_frame_from_player_core");
        this.stream_first_frame_render_end = logInfo.optLong("first_frame_render_end");
        this.stream_video_device_open_start = logInfo.optLong("video_device_open_start");
        this.stream_video_device_open_end = logInfo.optLong("video_device_open_end");
        this.stream_audio_device_open_start = logInfo.optLong("audio_device_open_start");
        this.stream_audio_device_open_end = logInfo.optLong("audio_device_open_end");
        this.stream_prepare_end = logInfo.optLong("prepare_end");
        this.stream_set_surface_time = logInfo.optLong("set_surface_time");
        this.stream_video_device_wait_start = logInfo.optLong("video_device_wait_start");
        this.stream_video_device_wait_end = logInfo.optLong("video_device_wait_end");
        this.stream_find_stream_info_start = logInfo.optLong("find_stream_info_start");
        this.stream_find_stream_info_end = logInfo.optLong("find_stream_info_end");
    }

    public final void LIZ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("duration_stream_duration", LIZIZ(this.stream_start, this.stream_first_frame_render_end));
        builder.appendParam("duration_sdk_dns_analysis", LIZIZ(this.stream_start, this.stream_sdk_dns_analysis_end));
        builder.appendParam("duration_player_dns_analysis", LIZIZ(this.stream_sdk_dns_analysis_end, this.stream_player_dns_analysis_end));
        builder.appendParam("duration_tcp_connect", LIZIZ(this.stream_player_dns_analysis_end, this.stream_tcp_connect_end));
        builder.appendParam("duration_tcp_first_package", LIZIZ(this.stream_tcp_connect_end, this.stream_tcp_first_package_end));
        builder.appendParam("duration_first_video_package", LIZIZ(this.stream_tcp_first_package_end, this.stream_first_video_package_end));
        builder.appendParam("duration_first_video_decode", LIZIZ(this.stream_first_video_package_end, this.stream_first_video_frame_decode_end));
        builder.appendParam("duration_first_frame_render", LIZIZ(this.stream_first_video_frame_decode_end, this.stream_first_frame_render_end));
        long j = this.startShowTime;
        if (j > 0) {
            builder.appendParam("duration_invoke", LIZIZ(j, this.stream_start));
        }
        long j2 = this.startPlayTime;
        if (j2 > 0) {
            builder.appendParam("duration_callback", LIZIZ(this.stream_first_frame_render_end, j2));
        }
    }

    public static long LIZIZ(long j, long j2) {
        if (j > 0 && j2 > 0) {
            long j3 = j2 - j;
            if (j3 <= 3600000) {
                return RangesKt___RangesKt.coerceAtLeast(j3, 0L);
            }
            return -1L;
        }
        return -1L;
    }
}
