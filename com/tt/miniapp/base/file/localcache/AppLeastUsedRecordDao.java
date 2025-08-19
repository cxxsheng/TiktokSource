package com.tt.miniapp.base.file.localcache;

import android.content.Context;
import android.content.SharedPreferences;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.mmkv.KVUtil;
import java.io.File;
import java.io.FilenameFilter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class AppLeastUsedRecordDao {
    public static final AppLeastUsedRecordDao INSTANCE = new AppLeastUsedRecordDao();

    private final SharedPreferences getSp(Context context) {
        SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(context, "sp_app_least_used_record");
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(con…SP_APP_LEAST_USED_RECORD)");
        return sharedPreferences;
    }

    public final long getLastCleanTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getSp(context).getLong("__key_last_clean_time__", -1L);
    }

    public final boolean hasInitLastUsedTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getSp(context).getBoolean("__key_has_init_used_time__", false);
    }

    public final Map<String, Long> getAppLastUsedRecord(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ?> all = getSp(context).getAll();
        Intrinsics.checkNotNullExpressionValue(all, "all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            if (StringsKt__StringsJVMKt.startsWith$default(key, "tt", false, 2, null) && (value instanceof Long)) {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    public final void removeAppLastUsedRecord(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        getSp(context).edit().remove(appId).apply();
    }

    public final void setLastCleanTime(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        getSp(context).edit().putLong("__key_last_clean_time__", j).apply();
    }

    public final void setInitLastUsedTime(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] list = PathUtil.getUserDir(context).list(new FilenameFilter() { // from class: com.tt.miniapp.base.file.localcache.AppLeastUsedRecordDao.setInitLastUsedTime.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "tt", false, 2, null)) {
                    return false;
                }
                return true;
            }
        });
        if (list != null) {
            for (String str : list) {
                INSTANCE.getSp(context).edit().putLong(str, j).apply();
            }
        }
        getSp(context).edit().putBoolean("__key_has_init_used_time__", true).apply();
    }

    public final void updateAppLastUsedRecord(Context context, String appId, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        getSp(context).edit().putLong(appId, j).apply();
    }
}
