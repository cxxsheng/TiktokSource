package com.lynx.devtoolwrapper;

import X.C1893620zGf;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class MemoryListener {
    public final CopyOnWriteArrayList<MemoryReporter> LIZ = new CopyOnWriteArrayList<>();

    public interface MemoryReporter {
        void uploadImageInfo(JSONObject jSONObject);
    }

    public static MemoryListener getInstance() {
        return C1893620zGf.LIZ;
    }

    public boolean hasAvailableReporter() {
        return !this.LIZ.isEmpty();
    }

    public void addMemoryReporter(MemoryReporter memoryReporter) {
        this.LIZ.add(memoryReporter);
    }

    public void removeMemoryReporter(MemoryReporter memoryReporter) {
        this.LIZ.remove(memoryReporter);
    }
}
