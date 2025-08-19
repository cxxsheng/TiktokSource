package com.ss.android.ugc.aweme.services.video;

import X.C1776250wDM;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImVideoCompileMob {
    public static final ImVideoCompileMob INSTANCE = new ImVideoCompileMob();

    public final String getHwFailedErrorKey(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hw_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String getOutputKey(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("out_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String getRemuxErrorKey(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rx_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void loggerVideoCompileInfo(final ImVideoCompileData imVideoCompileData, final int i, final boolean z, final boolean z2) {
        if (imVideoCompileData != null && imVideoCompileData.getOriginFileInfo() != null) {
            CreativeMonitorExperiment.LJII("event_video_info", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileMob.loggerVideoCompileInfo.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    VEUtils.VEVideoFileInfo originFileInfo = imVideoCompileData.getOriginFileInfo();
                    if (originFileInfo != null) {
                        creativeMobEvent.appendParam("key_video_width", originFileInfo.width);
                        creativeMobEvent.appendParam("key_video_hight", originFileInfo.height);
                        creativeMobEvent.appendParam("key_video_rotation", originFileInfo.rotation);
                        creativeMobEvent.appendParam("key_video_duration", originFileInfo.duration);
                        creativeMobEvent.appendParam("key_video_bitrate", originFileInfo.bitrate);
                        creativeMobEvent.appendParam("key_video_fps", originFileInfo.fps);
                        creativeMobEvent.appendParam("key_video_codec", originFileInfo.codec);
                        creativeMobEvent.appendParam("key_frame_count", originFileInfo.keyFrameCount);
                        creativeMobEvent.appendParam("key_max_duration", originFileInfo.maxDuration);
                        creativeMobEvent.appendParam("key_format_name", originFileInfo.formatName);
                        creativeMobEvent.appendParam("key_bit_depth", originFileInfo.bitDepth);
                        creativeMobEvent.appendParam("key_hdr", Boolean.valueOf(originFileInfo.bHDR));
                        creativeMobEvent.appendParam("key_support_import", originFileInfo.isSupportImport);
                    }
                    VEUtils.VEVideoFileInfo outputFileInfo = imVideoCompileData.getOutputFileInfo();
                    if (outputFileInfo != null) {
                        ImVideoCompileMob imVideoCompileMob = ImVideoCompileMob.INSTANCE;
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_video_width"), outputFileInfo.width);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_video_hight"), outputFileInfo.height);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_video_rotation"), outputFileInfo.rotation);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_video_duration"), outputFileInfo.duration);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_video_bitrate"), outputFileInfo.bitrate);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_video_fps"), outputFileInfo.fps);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_video_codec"), outputFileInfo.codec);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_frame_count"), outputFileInfo.keyFrameCount);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_max_duration"), outputFileInfo.maxDuration);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_format_name"), outputFileInfo.formatName);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_bit_depth"), outputFileInfo.bitDepth);
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_hdr"), Boolean.valueOf(outputFileInfo.bHDR));
                        creativeMobEvent.appendParam(imVideoCompileMob.getOutputKey("key_support_import"), outputFileInfo.isSupportImport);
                    }
                    ImVideoCompileData.VECallInfo errorInfo = imVideoCompileData.getErrorInfo();
                    if (errorInfo != null) {
                        creativeMobEvent.appendParam(PushMessageHelper.ERROR_TYPE, errorInfo.getType());
                        creativeMobEvent.appendParam("error_code", errorInfo.getExt());
                        creativeMobEvent.appendParam("error_f", Float.valueOf(errorInfo.getF()));
                        creativeMobEvent.appendParam("error_msg", errorInfo.getMsg());
                    }
                    ImVideoCompileData.VECallInfo remuxInfo = imVideoCompileData.getRemuxInfo();
                    if (remuxInfo != null) {
                        ImVideoCompileMob imVideoCompileMob2 = ImVideoCompileMob.INSTANCE;
                        creativeMobEvent.appendParam(imVideoCompileMob2.getRemuxErrorKey(PushMessageHelper.ERROR_TYPE), remuxInfo.getType());
                        creativeMobEvent.appendParam(imVideoCompileMob2.getRemuxErrorKey("error_code"), remuxInfo.getExt());
                        creativeMobEvent.appendParam(imVideoCompileMob2.getRemuxErrorKey("error_f"), Float.valueOf(remuxInfo.getF()));
                        creativeMobEvent.appendParam(imVideoCompileMob2.getRemuxErrorKey("error_msg"), remuxInfo.getMsg());
                    }
                    ImVideoCompileData.VECallInfo hwFailedInfo = imVideoCompileData.getHwFailedInfo();
                    if (hwFailedInfo != null) {
                        ImVideoCompileMob imVideoCompileMob3 = ImVideoCompileMob.INSTANCE;
                        creativeMobEvent.appendParam(imVideoCompileMob3.getHwFailedErrorKey(PushMessageHelper.ERROR_TYPE), hwFailedInfo.getType());
                        creativeMobEvent.appendParam(imVideoCompileMob3.getHwFailedErrorKey("error_code"), hwFailedInfo.getExt());
                        creativeMobEvent.appendParam(imVideoCompileMob3.getHwFailedErrorKey("error_f"), Float.valueOf(hwFailedInfo.getF()));
                        creativeMobEvent.appendParam(imVideoCompileMob3.getHwFailedErrorKey("error_msg"), hwFailedInfo.getMsg());
                    }
                    creativeMobEvent.appendParam("input_suggest_bps", i);
                    creativeMobEvent.appendParam("input_use_hardware", Boolean.valueOf(z));
                    creativeMobEvent.appendParam("input_use_compress", Boolean.valueOf(z2));
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ImVideoCompileMob");
                    sb.append(creativeMobEvent.builder());
                    C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
