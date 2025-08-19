package com.bytedance.webx;

import X.C0W96;
import X.C0W98;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class WebX {
    public static HashMap<String, C0W96> LIZ = new HashMap<>();

    public static <T extends IManager> T getContainerManager(String str, Class<T> cls) {
        C0W96 c0w98 = LIZ.get(str);
        if (c0w98 == null) {
            synchronized (WebX.class) {
                c0w98 = LIZ.get(str);
                if (c0w98 == null) {
                    c0w98 = new C0W98(str);
                    HashMap<String, C0W96> map = new HashMap<>(LIZ);
                    map.put(str, c0w98);
                    LIZ = map;
                }
            }
        }
        return (T) c0w98.LIZ(cls);
    }
}
