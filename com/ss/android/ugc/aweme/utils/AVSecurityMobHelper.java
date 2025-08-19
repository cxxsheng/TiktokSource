package com.ss.android.ugc.aweme.utils;

import X.C0T61;
import X.C1G59;
import X.C530450KkS;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S2001000_50;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVSecurityMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        if (ActivityStack.isAppBackGround()) {
            return "background";
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            return topActivity.toString();
        }
        return null;
    }

    public static void LIZIZ(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onCloseFlash creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_flash_close", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 9));
    }

    public static void LIZJ(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenCamera creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_open", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 10));
    }

    public static void LJ(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenCameraSuccess creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_open_success", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 11));
    }

    public static void LJFF(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenFlash creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_flash_open", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 12));
    }

    public static void LJII(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenMic creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_mic_open", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 13));
    }

    public static void LJIIIZ(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenMicSuccess creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_mic_open_success", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 14));
    }

    public static void LJIIJJI(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onReleaseCameraSuccess creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_release_success", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 15));
    }

    public static void LJIIL(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onReleaseMic creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_mic_release", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 16));
    }

    public static void LJIILIIL(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onReleaseMicSuccess creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_mic_release_success", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 17));
    }

    public static void LJIILJJIL(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onStartPreview creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_start_preview", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 18));
    }

    public static void LJIILL(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onStartPreviewSuccess creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_start_preview_success", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 19));
    }

    public static void LJIILLIIL(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onStopPreview creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_stop_preview", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 20));
    }

    public static void LJIIZILJ(ShortVideoContext shortVideoContext, String creationId) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onStopPreviewSuccess creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_stop_preview_success", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS99S1000000_50(creationId, 21));
    }

    public static void LJIIIIZZ(String creationId, int i, ShortVideoContext shortVideoContext) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenMicFailed creationId: ");
        sb.append(creationId);
        sb.append(" errCode: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append("");
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_mic_open_fail", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS6S2001000_50(creationId, i, "", 3));
    }

    public static void LIZLLL(String creationId, int i, String msg, ShortVideoContext shortVideoContext) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenCameraFailed creationId: ");
        sb.append(creationId);
        sb.append(" errCode: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(msg);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_open_fail", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS6S2001000_50(creationId, i, msg, 1));
    }

    public static void LJI(String creationId, int i, String msg, ShortVideoContext shortVideoContext) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onOpenFlashFailed creationId: ");
        sb.append(creationId);
        sb.append(" errCode: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(msg);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_flash_open_fail", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS6S2001000_50(creationId, i, msg, 2));
    }

    public static void LJIIJ(final EditReportModel editReportModel, final String creationId, final Boolean bool, final Boolean bool2, final long j, final boolean z, ShortVideoContext shortVideoContext) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSecurityMobHelper onReleaseCamera creationId: ");
        sb.append(creationId);
        sb.append(" currentPage ");
        sb.append(LIZ());
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("tool_camera_release", trackExtKt$asTrackingContext$1LIZIZ, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.utils.AVSecurityMobHelper$mobReleaseCamera$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", creationId);
                Boolean bool3 = bool;
                if (bool3 != null) {
                    long j2 = j;
                    Boolean bool4 = bool2;
                    boolean z2 = z;
                    EditReportModel editReportModel2 = editReportModel;
                    creativeMobEvent.appendParam("is_camera_first_frame_shown", Boolean.valueOf(bool3.booleanValue()));
                    creativeMobEvent.appendParam("camera_show_duration", j2);
                    creativeMobEvent.appendParam("is_effect_first_frame_shown", bool4);
                    creativeMobEvent.appendParam("has_effect", Boolean.valueOf(z2));
                    PerfStepMonitorAddParamHelperKt.LJI(creativeMobEvent, editReportModel2);
                }
                creativeMobEvent.appendParam("page", AVSecurityMobHelper.LIZ());
                return Unit.INSTANCE;
            }
        });
    }
}
