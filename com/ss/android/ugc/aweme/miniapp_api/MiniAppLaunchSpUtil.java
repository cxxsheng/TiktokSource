package com.ss.android.ugc.aweme.miniapp_api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.util.Predicate;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpInMpPreloadAB;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppLaunchSpUtil {
    public static final MiniAppLaunchSpUtil INSTANCE = new MiniAppLaunchSpUtil();
    public static final Lazy application$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(485));
    public static SharedPreferences launchSp;
    public static Predicate<SchemaInfo> miniAppSceneWriteCondition;
    public static Predicate<SchemaInfo> miniGameSceneWriteCondition;

    private final Context getApplication() {
        Object value = application$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    @JvmStatic
    public static final long getLastPersonalGameLaunchTime() {
        MiniAppLaunchSpUtil miniAppLaunchSpUtil = INSTANCE;
        return miniAppLaunchSpUtil.getLaunchSp(miniAppLaunchSpUtil.getApplication()).getLong("MiniAppPersonalGameButtonLaunchTs", -1L);
    }

    @JvmStatic
    public static final long getLastBoxMiniAppLaunchTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getLaunchSp(context).getLong("lastBoxMiniAppLaunchTime", -1L);
    }

    @JvmStatic
    public static final long getLastGameLaunchTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getLaunchSp(context).getLong("lastGameLaunchTime", -1L);
    }

    @JvmStatic
    public static final long getLastLaunchTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getLaunchSp(context).getLong("lastLaunchTime", -1L);
    }

    private final SharedPreferences getLaunchSp(Context context) {
        SharedPreferences sharedPreferences = launchSp;
        if (sharedPreferences == null) {
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "mini_app_launch_time_record_sp", 0);
            launchSp = sharedPreferences2;
            Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "also(...)");
            return sharedPreferences2;
        }
        return sharedPreferences;
    }

    @JvmStatic
    public static final long getMiniAppSceneLastLaunchTs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getLaunchSp(context).getLong("MiniAppSceneLastLaunchTs", -1L);
    }

    @JvmStatic
    public static final long getMiniGameSceneLastLaunchTs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getLaunchSp(context).getLong("MiniGameSceneLastLaunchTs", -1L);
    }

    @JvmStatic
    public static final boolean hasUsedMiniAppWithinNDays(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i > 0 && System.currentTimeMillis() - getLastLaunchTime(context) >= TimeUnit.DAYS.toMillis(i)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void updateLastGameLaunchTime(SchemaInfo schemaInfo, Context context) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorPutLong = INSTANCE.getLaunchSp(context).edit().putLong("lastGameLaunchTime", jCurrentTimeMillis);
        Predicate<SchemaInfo> predicate = miniGameSceneWriteCondition;
        if (predicate != null && predicate.test(schemaInfo)) {
            editorPutLong.putLong("MiniGameSceneLastLaunchTs", jCurrentTimeMillis);
        }
        editorPutLong.apply();
    }

    @JvmStatic
    public static final void updateLastLaunchTime(Context context, SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorPutLong = INSTANCE.getLaunchSp(context).edit().putLong("lastLaunchTime", jCurrentTimeMillis);
        String appId = schemaInfo.getAppId();
        String boxMiniAppId = BdpInMpPreloadAB.INSTANCE.getBoxMiniAppId();
        if (boxMiniAppId.length() > 0 && Intrinsics.areEqual(appId, boxMiniAppId)) {
            editorPutLong.putLong("lastBoxMiniAppLaunchTime", jCurrentTimeMillis);
        }
        if ("personal_homepage_function".equals(schemaInfo.getLaunchFrom()) && "game".equals(schemaInfo.getLocation())) {
            editorPutLong.putLong("MiniAppPersonalGameButtonLaunchTs", jCurrentTimeMillis);
        }
        Predicate<SchemaInfo> predicate = miniAppSceneWriteCondition;
        if (predicate != null && predicate.test(schemaInfo)) {
            editorPutLong.putLong("MiniAppSceneLastLaunchTs", jCurrentTimeMillis);
        }
        editorPutLong.apply();
    }
}
