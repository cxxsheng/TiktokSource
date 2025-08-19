package com.bytedance.ug.sdk.tools.debug.api;

import X.C471060ISn;
import com.bytedance.ug.sdk.tools.debug.api.model.IDebugFloatViewCreateListener;
import com.bytedance.ug.sdk.tools.debug.api.model.IDebugToolAPI;
import com.bytedance.ug.sdk.tools.debug.api.model.SimpleEntity;
import java.util.List;

/* loaded from: classes4.dex */
public class DebugToolSDK {
    public static void show() {
        IDebugToolAPI iDebugToolAPILIZ = C471060ISn.LIZ();
        if (iDebugToolAPILIZ != null) {
            iDebugToolAPILIZ.show();
        }
    }

    public static void addDebugFloatViewCreated(IDebugFloatViewCreateListener iDebugFloatViewCreateListener) {
        IDebugToolAPI iDebugToolAPILIZ = C471060ISn.LIZ();
        if (iDebugToolAPILIZ != null) {
            iDebugToolAPILIZ.addDebugFloatViewCreated(iDebugFloatViewCreateListener);
        }
    }

    public static void addPage(String str, int i, List<SimpleEntity> list) {
        IDebugToolAPI iDebugToolAPILIZ = C471060ISn.LIZ();
        if (iDebugToolAPILIZ != null) {
            iDebugToolAPILIZ.addPage(str, i, list);
        }
    }
}
