package com.ss.android.ugc.aweme.settings;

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
public final class LunaDownloadRetryConfigStruct {
    public static final JsonObject LJIIIIZZ = new JsonObject();

    @SerializedName("low_speed_threshold_kbs")
    public final int LIZ;

    @SerializedName("max_retry_count")
    public final int LIZIZ;

    @SerializedName("min_start_time_ms")
    public final long LIZJ = -1;

    @SerializedName("retry_strategy")
    public final JsonObject LIZLLL;

    @SerializedName("retry_schedule")
    public final int LJ;

    @SerializedName("retry_schedule_config")
    public final JsonObject LJFF;
    public final transient Lazy LJI;
    public final transient Lazy LJII;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final JsonObject LJ() {
        return this.LJFF;
    }

    public final JsonObject LJFF() {
        return this.LIZLLL;
    }

    public LunaDownloadRetryConfigStruct() {
        JsonObject jsonObject = LJIIIIZZ;
        this.LIZLLL = jsonObject;
        this.LJ = -1;
        this.LJFF = jsonObject;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 526));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 525));
    }

    public static JSONObject LJI(JsonObject jsonObject) {
        Object objCreateFailure;
        try {
            objCreateFailure = FastJSONObject.LIZIZ(jsonObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.lun9", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }
}
