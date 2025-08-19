package com.tencent.open.b;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes52.dex */
public class c implements Serializable {
    public final HashMap<String, String> a;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseData{time=");
        sb.append(this.a.get("time"));
        sb.append(", name=");
        sb.append(this.a.get("interface_name"));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public c(HashMap<String, String> map) {
        this.a = new HashMap<>(map);
    }

    public c(Bundle bundle) {
        this.a = new HashMap<>();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                this.a.put(str, bundle.getString(str));
            }
        }
    }
}
