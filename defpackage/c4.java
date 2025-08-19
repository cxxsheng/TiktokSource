package defpackage;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("rule_engine_config")
/* loaded from: classes.dex */
public final class c4 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        JsonElement jsonElement;
        int asInt = 1000;
        try {
            JsonObject jsonObjectLIZIZ = LIZIZ();
            if (jsonObjectLIZIZ == null || (jsonElement = jsonObjectLIZIZ.get("expression_cache_size")) == null) {
                return 1000;
            }
            asInt = jsonElement.getAsInt();
            return asInt;
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return asInt;
        }
    }

    public static JsonObject LIZIZ() {
        return (JsonObject) C385001Uv.LJ("ab_repo_cold_boot").LJII("rule_engine_config", "RulerEngineConfig", JsonObject.class, null, "ExpGroup2");
    }

    public static boolean LIZJ() {
        JsonElement jsonElement;
        try {
            JsonObject jsonObjectLIZIZ = LIZIZ();
            if (jsonObjectLIZIZ != null && (jsonElement = jsonObjectLIZIZ.get("enable_rule_engine")) != null) {
                return jsonElement.getAsBoolean();
            }
            return true;
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static int LIZLLL() {
        JsonElement jsonElement;
        int asInt = 5;
        try {
            JsonObject jsonObjectLIZIZ = LIZIZ();
            if (jsonObjectLIZIZ == null || (jsonElement = jsonObjectLIZIZ.get("log_level")) == null) {
                return 5;
            }
            asInt = jsonElement.getAsInt();
            return asInt;
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return asInt;
        }
    }
}
