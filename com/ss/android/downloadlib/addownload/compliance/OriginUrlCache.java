package com.ss.android.downloadlib.addownload.compliance;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.socialbase.downloader.utils.LruCache;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* loaded from: classes35.dex */
public class OriginUrlCache extends LruCache<String, String> {
    public static volatile OriginUrlCache INSTANCE;

    public static OriginUrlCache getInstance() {
        if (INSTANCE == null) {
            synchronized (OriginUrlCache.class) {
                if (INSTANCE == null) {
                    INSTANCE = new OriginUrlCache();
                }
            }
        }
        return INSTANCE;
    }

    public OriginUrlCache() {
        super(16, 16);
        for (Map.Entry<String, ?> entry : SharedPrefsManager.getSpByName("sp_origin_url", 0).getAll().entrySet()) {
            if (entry.getValue() != null) {
                put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
    }

    public String getNewUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            return get(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.utils.LruCache, java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, String> entry) {
        SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_origin_url", 0).edit();
        editorEdit.remove(entry.getKey());
        editorEdit.apply();
        return super.removeEldestEntry(entry);
    }

    public String getOriginUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(keySet());
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str.equals(get(str2))) {
                    return str2;
                }
            }
        }
        return null;
    }

    public synchronized void putOriginUrl(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            put(str, str2);
            SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_origin_url", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }
}
