package com.tt.miniapp.storage.kv;

import O.O;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes30.dex */
public abstract class AbsKVStorage {
    public final long DATA_PER_LIMIT;
    public final String SP_FILE_PREFIX;
    public final long STORAGE_LIMIT;
    public final String appId;
    public Long mCurrentSize;
    public SharedPreferences sp;

    public interface KeyFilter {
        void onKeyAccepted(String str);
    }

    public String getFilePrefix() {
        return this.SP_FILE_PREFIX;
    }

    public long getItemLimitSize() {
        return this.DATA_PER_LIMIT;
    }

    public long getLimitSize() {
        return this.STORAGE_LIMIT;
    }

    private void resetCurrentSize() {
        synchronized (this) {
            this.mCurrentSize = 0L;
        }
    }

    public JSONArray getKeys() {
        return getKeys(getSp().getAll());
    }

    private void monitorNullKey() {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.storage.kv.AbsKVStorage.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                AppBrandMonitor.reportError(null, null, null, "mp_storage_get_a_null_key", "Get a null key.", "");
            }
        });
        BdpLogger.e("AbsKVStorage", "Key is null");
    }

    private SharedPreferences getSp() {
        if (this.sp == null) {
            synchronized (this) {
                if (this.sp == null) {
                    StorageUtils storageUtils = StorageUtils.INSTANCE;
                    Application application = BdpBaseApp.getApplication();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getFilePrefix());
                    sb.append(this.appId);
                    this.sp = storageUtils.getSharedPreferences(application, StringBuilderCache.release(sb));
                }
            }
        }
        return this.sp;
    }

    public void clear() {
        getSp().edit().putBoolean("clear_storage", true).apply();
        getSp().edit().clear().apply();
        resetCurrentSize();
    }

    public long getCurrentSize() {
        long jLongValue;
        synchronized (this) {
            if (this.mCurrentSize == null) {
                this.mCurrentSize = Long.valueOf(calculateFileSize(getSp().getAll()));
            }
            jLongValue = this.mCurrentSize.longValue();
        }
        return jLongValue;
    }

    public String getValue(String str) {
        return getSp().getString(str, null);
    }

    private JSONArray getKeys(Map<String, ?> map) {
        final JSONArray jSONArray = new JSONArray();
        if (map == null) {
            return jSONArray;
        }
        filterKeys(map.keySet(), new KeyFilter() { // from class: com.tt.miniapp.storage.kv.AbsKVStorage.1
            @Override // com.tt.miniapp.storage.kv.AbsKVStorage.KeyFilter
            public void onKeyAccepted(String str) {
                jSONArray.put(str);
            }
        });
        return jSONArray;
    }

    private void updateCurrentSize(long j) {
        synchronized (this) {
            this.mCurrentSize = Long.valueOf(getCurrentSize() + j);
        }
    }

    public String getDataType(String str) {
        SharedPreferences sp = getSp();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("__type__");
        return sp.getString(StringBuilderCache.release(sb), null);
    }

    private long calculateFileSize(final Map<String, ?> map) {
        if (map == null) {
            return 0L;
        }
        boolean z = BdpTrace.ENABLE;
        if (z) {
            BdpTrace.appendTrace("Storage_calculateFileSize_begin", null);
        }
        final long[] jArr = {0};
        filterKeys(map.keySet(), new KeyFilter() { // from class: com.tt.miniapp.storage.kv.AbsKVStorage.2
            @Override // com.tt.miniapp.storage.kv.AbsKVStorage.KeyFilter
            public void onKeyAccepted(String str) {
                if (map.get(str) instanceof String) {
                    long[] jArr2 = jArr;
                    jArr2[0] = jArr2[0] + ((String) r1).length();
                }
            }
        });
        if (z) {
            BdpTrace.appendTrace("Storage_calculateFileSize_end", null);
        }
        return jArr[0];
    }

    public Map<String, String> getAllNS(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("::");
        final String strRelease = StringBuilderCache.release(sb);
        final Map<String, ?> all = getSp().getAll();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        filterKeys(all.keySet(), new KeyFilter() { // from class: X.0wtt
            @Override // com.tt.miniapp.storage.kv.AbsKVStorage.KeyFilter
            public final void onKeyAccepted(String str2) {
                AbsKVStorage.lambda$getAllNS$0(strRelease, all, linkedHashMap, str2);
            }
        });
        return linkedHashMap;
    }

    public Pair<String, String> getValueAndDataType(String str) {
        SharedPreferences sp = getSp();
        String string = sp.getString(str, null);
        if (string == null) {
            return new Pair<>(null, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("__type__");
        return new Pair<>(string, sp.getString(StringBuilderCache.release(sb), null));
    }

    public void remove(String str) {
        SharedPreferences sp = getSp();
        try {
            if (sp.getString(str, null) != null) {
                updateCurrentSize(-r0.length());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.sto1.kv.AbsKVStorage", "rem", "java/lang/Exception", ProfileManager.VERSION);
        }
        SharedPreferences.Editor editorRemove = sp.edit().remove(str);
        new StringBuilder();
        editorRemove.remove(O.C(str, "__type__")).apply();
    }

    public void clearNS(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("::");
        String strRelease = StringBuilderCache.release(sb);
        SharedPreferences sp = getSp();
        Map<String, ?> all = sp.getAll();
        sp.edit().putBoolean("clear_storage", true).apply();
        SharedPreferences.Editor editorRemove = sp.edit().remove("clear_storage");
        for (String str2 : all.keySet()) {
            if (str2 != null && str2.startsWith(strRelease)) {
                editorRemove.remove(str2);
            }
        }
        editorRemove.apply();
        resetCurrentSize();
    }

    private void filterKeys(Set<String> set, KeyFilter keyFilter) {
        for (String str : set) {
            if (str == null) {
                monitorNullKey();
            } else if (!str.endsWith("__type__")) {
                keyFilter.onKeyAccepted(str);
            }
        }
    }

    public SetValueResult setValue(String str, String str2, String str3) {
        int length;
        long length2 = str2.length();
        if (length2 > this.DATA_PER_LIMIT) {
            return SetValueResult.ITEM_LIMIT;
        }
        String value = getValue(str);
        if (!TextUtils.isEmpty(value)) {
            length = value.length();
        } else {
            length = 0;
        }
        if ((getCurrentSize() + length2) - length > this.STORAGE_LIMIT) {
            return SetValueResult.TOTAL_LIMIT;
        }
        SharedPreferences.Editor editorPutString = getSp().edit().putString(str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("__type__");
        editorPutString.putString(StringBuilderCache.release(sb), str3).apply();
        updateCurrentSize(r4 - length);
        return SetValueResult.OK;
    }

    public AbsKVStorage(String str, String str2, long j, long j2) {
        this.appId = str;
        this.SP_FILE_PREFIX = str2;
        this.STORAGE_LIMIT = j;
        this.DATA_PER_LIMIT = j2;
    }

    public static /* synthetic */ void lambda$getAllNS$0(String str, Map map, Map map2, String str2) {
        if (str2.startsWith(str)) {
            Object obj = map.get(str2);
            if (obj instanceof String) {
                map2.put(str2, obj);
            }
        }
    }
}
