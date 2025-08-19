package com.lynx.tasm.theme;

import java.util.HashMap;
import java.util.Set;

/* loaded from: classes36.dex */
public class LynxTheme {
    public HashMap<String, String> mMap = new HashMap<>();
    public int mChangeCount = 0;

    public int changeCount() {
        return this.mChangeCount;
    }

    public Set<String> keySet() {
        return this.mMap.keySet();
    }

    public String get(String str) {
        if (str == null) {
            return null;
        }
        return this.mMap.get(str);
    }

    public boolean replaceWithTheme(LynxTheme lynxTheme) {
        if (lynxTheme == null) {
            return false;
        }
        this.mMap = lynxTheme.mMap;
        this.mChangeCount++;
        return true;
    }

    public void addToHashMap(HashMap map, String str) {
        map.put(str, this.mMap);
    }

    public boolean update(String str, String str2) {
        if (str != null && !str.isEmpty() && !str.startsWith("__")) {
            if (str2 == null) {
                this.mMap.remove(str);
            } else {
                this.mMap.put(str, str2);
            }
            this.mChangeCount++;
            return true;
        }
        return false;
    }
}
