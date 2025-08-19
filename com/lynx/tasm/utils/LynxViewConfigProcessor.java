package com.lynx.tasm.utils;

import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.base.LLog;
import java.util.Map;

/* loaded from: classes30.dex */
public class LynxViewConfigProcessor {
    public static void parseForLynxViewBuilder(Map<String, String> map, LynxViewBuilder lynxViewBuilder) throws NumberFormatException {
        if (map != null && !map.isEmpty()) {
            try {
                String str = map.get(LynxViewBuilderProperty.AUTO_CONCURRENCY.getKey());
                if (str != null) {
                    int i = Integer.parseInt(str);
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    lynxViewBuilder.setEnableAutoConcurrency(z);
                }
            } catch (NumberFormatException e) {
                LLog.e("LynxViewConfigProcessor", e.toString());
            }
        }
    }
}
