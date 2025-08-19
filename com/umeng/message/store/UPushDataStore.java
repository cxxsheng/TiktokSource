package com.umeng.message.store;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.umeng.message.core.UPushSdk;
import java.util.Map;

/* loaded from: classes3.dex */
public class UPushDataStore {
    public static volatile UPushDataStore a;
    public final SharedPreferences b = KevaSpAopHook.getSharedPreferences(UPushSdk.getContext(), "umeng_push", 0);

    public Map<String, ?> getAll() {
        return this.b.getAll();
    }

    public static UPushDataStore getInstance() {
        if (a == null) {
            synchronized (UPushDataStore.class) {
                if (a == null) {
                    a = new UPushDataStore();
                }
            }
        }
        return a;
    }

    public void remove(String str) {
        if (this.b.contains(str)) {
            this.b.edit().remove(str).apply();
        }
    }

    public int remove(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return 0;
        }
        SharedPreferences.Editor editorEdit = this.b.edit();
        int i = 0;
        for (String str : strArr) {
            if (this.b.contains(str)) {
                editorEdit.remove(str);
                i++;
            }
        }
        if (i > 0) {
            editorEdit.apply();
        }
        return i;
    }

    public String getString(String str, String str2) {
        return this.b.getString(str, str2);
    }

    public void putString(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.b.edit().putString(str, str2).apply();
        }
    }
}
