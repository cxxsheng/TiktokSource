package com.ss.android.ugc.aweme.common;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes45.dex */
public class SerializableMap implements Serializable {
    public Map<String, String> map = new HashMap();

    public Map<String, String> getMap() {
        return this.map;
    }

    public void setMap(Map<String, String> map) {
        this.map = map;
    }
}
