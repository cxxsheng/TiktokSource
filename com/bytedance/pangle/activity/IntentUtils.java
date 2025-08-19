package com.bytedance.pangle.activity;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.pangle.Zeus;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class IntentUtils {
    public static HashMap<Long, Bundle> a = new HashMap<>();

    public static void setUseMemory(Intent intent) {
        intent.putExtra("pangle_use_memory", System.currentTimeMillis());
    }

    public static void a(Intent intent) {
        Bundle bundleRemove;
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (longExtra != 0 && (bundleRemove = a.remove(Long.valueOf(longExtra))) != null) {
            intent.putExtras(bundleRemove);
        }
    }

    public static void a(Intent intent, String str) {
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (Zeus.getPlugin(str).mUseMemoryForActivityIntent && longExtra == 0) {
            longExtra = System.currentTimeMillis();
        }
        if (longExtra != 0) {
            Bundle extras = intent.getExtras();
            intent.replaceExtras((Bundle) null);
            a.put(Long.valueOf(longExtra), extras);
            intent.putExtra("pangle_use_memory", longExtra);
        }
    }
}
