package com.bytedance.android.livesdk.utils;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes34.dex */
public class GenerateApiMap {
    public final HashMap<String, String> LIZ = new HashMap<>();

    public HashMap<String, String> getMap() {
        return this.LIZ;
    }

    public GenerateApiMap putIfNotNull(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            this.LIZ.put(str, str2);
        }
        return this;
    }
}
