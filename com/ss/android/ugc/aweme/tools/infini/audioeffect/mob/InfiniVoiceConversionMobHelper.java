package com.ss.android.ugc.aweme.tools.infini.audioeffect.mob;

import X.C1901000zSZ;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InfiniVoiceConversionMobHelper {
    public static final HashMap<String, String> LIZJ = new HashMap<>();
    public long LIZ;
    public long LIZIZ;

    public final void LIZ(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "pre_origin")) {
        }
        switch (i) {
            case 1:
                C1901000zSZ.LIZIZ(0, "is_stream_vc");
                this.LIZ = System.currentTimeMillis();
                if (Intrinsics.areEqual(type, "origin")) {
                    C1901000zSZ.LIZ("process_track", 1);
                }
                C1901000zSZ.LIZ("origin_track_cache_status", 0);
                C1901000zSZ.LIZ("dub_track_cache_status", 0);
                break;
            case 3:
                this.LIZIZ = System.currentTimeMillis();
                break;
            case 4:
                this.LIZIZ = System.currentTimeMillis();
                break;
            case 5:
                this.LIZIZ = System.currentTimeMillis();
                break;
            case 6:
                this.LIZIZ = System.currentTimeMillis();
                break;
            case 7:
                C1901000zSZ.LIZ("stream_vc_pause_time", 0);
                C1901000zSZ.LIZIZ(1, "is_stream_vc");
                this.LIZIZ = System.currentTimeMillis();
                break;
            case 11:
            case 21:
                C1901000zSZ.LIZJ(System.currentTimeMillis() - this.LIZ, "total_duration");
                CreativeMonitorExperiment.LJII("aweme_voice_conversion_apply", new ALambdaS921S0100000_37(this, 525));
                HashMap<String, String> map = LIZJ;
                if (!map.isEmpty()) {
                    CreativeMonitorExperiment.LJII("voice_conversion_effect", AFLambdaS395S0000000_37.get$arr$(BuildConfig.VERSION_CODE));
                    map.clear();
                }
                this.LIZIZ = 0L;
                this.LIZ = 0L;
                break;
            case 13:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                C1901000zSZ.LIZJ(System.currentTimeMillis() - this.LIZIZ, "upload_duration");
                break;
            case 14:
            case 24:
                C1901000zSZ.LIZJ(System.currentTimeMillis() - this.LIZIZ, "export_duration");
                break;
            case 15:
            case MotionEventCompat.AXIS_TILT /* 25 */:
                C1901000zSZ.LIZJ(System.currentTimeMillis() - this.LIZIZ, "fetch_duration");
                break;
            case 16:
            case 26:
                C1901000zSZ.LIZJ(System.currentTimeMillis() - this.LIZIZ, "download_duration");
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                C1901000zSZ.LIZJ(System.currentTimeMillis() - this.LIZIZ, "first_audio_frame_duration");
                break;
        }
    }
}
