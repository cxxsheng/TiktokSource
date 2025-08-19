package com.ss.android.ugc.aweme.commerce.sdk.legou_download.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadTaskConfigStruct {
    public static final JsonObject LJIJ = new JsonObject();

    @SerializedName("segment_settings")
    public String LIZIZ;

    @SerializedName("show_notification")
    public boolean LIZJ;

    @SerializedName("low_speed_threshold_kbs")
    public final int LJIIJ;

    @SerializedName("max_retry_count")
    public final int LJIIJJI;

    @SerializedName("retry_strategy")
    public final JsonObject LJIILIIL;

    @SerializedName("retry_schedule")
    public final int LJIILJJIL;

    @SerializedName("retry_schedule_config")
    public final JsonObject LJIILL;
    public final transient Lazy LJIILLIIL;
    public final transient Lazy LJIIZILJ;

    @SerializedName("download_settings")
    public String LIZ = "{\"modify_force\":0}";

    @SerializedName("monitor_scene")
    public String LIZLLL = "legou_download";

    @SerializedName("mime_type")
    public String LJ = "application/vnd.android.package-archive";

    @SerializedName("need_sdk_monitor")
    public boolean LJFF = true;

    @SerializedName("task_priority")
    public int LJI = 5;

    @SerializedName("download_clear_cache_expired_enable")
    public boolean LJII = true;

    @SerializedName("use_downloaded_apk_cache_expired_time")
    public long LJIIIIZZ = 604800000;

    @SerializedName("retry_count")
    public int LJIIIZ = 4;

    @SerializedName("min_start_time_ms")
    public final long LJIIL = -1;

    public final boolean LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJIIJ;
    }

    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final long LJFF() {
        return this.LJIIL;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJIIIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final JsonObject LJIIIZ() {
        return this.LJIILL;
    }

    public final JsonObject LJIIJ() {
        return this.LJIILIIL;
    }

    public final String LJIIJJI() {
        return this.LIZIZ;
    }

    public final boolean LJIIL() {
        return this.LIZJ;
    }

    public final int LJIILIIL() {
        return this.LJI;
    }

    public final long LJIILJJIL() {
        return this.LJIIIIZZ;
    }

    public DownloadTaskConfigStruct() {
        JsonObject jsonObject = LJIJ;
        this.LJIILIIL = jsonObject;
        this.LJIILJJIL = -1;
        this.LJIILL = jsonObject;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 477));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 476));
    }

    public final String toString() {
        return "DownloadTaskConfigStruct(downloadSettings='" + this.LIZ + "', segmentSettings=" + this.LIZIZ + ", showNotification=" + this.LIZJ + ", monitorScene='" + this.LIZLLL + "', mimeType='" + this.LJ + "', needSDKMonitor=" + this.LJFF + ", taskPriority=" + this.LJI + ", useDownloadedApkCacheExpiredTime=" + this.LJIIIIZZ + ", retryCount=" + this.LJIIIZ + ", lowSpeedThresholdKbs=" + this.LJIIJ + ", maxRetryCount=" + this.LJIIJJI + ", minStartTimeMs=" + this.LJIIL + ", retryStrategy=" + this.LJIILIIL + ", retrySchedule=" + this.LJIILJJIL + ", retryScheduleConfig=" + this.LJIILL + ", retryStrategyJSON=" + this.LJIILLIIL.getValue() + ", retryScheduleConfigJSON=" + this.LJIIZILJ.getValue() + ')';
    }

    public static JSONObject LJIILL(JsonObject jsonObject) {
        Object objCreateFailure;
        try {
            objCreateFailure = FastJSONObject.LIZIZ(jsonObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.leg4.set1.dow70", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }
}
