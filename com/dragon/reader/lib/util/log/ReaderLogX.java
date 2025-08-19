package com.dragon.reader.lib.util.log;

import com.dragon.reader.lib.interfaces.ILogDependency;

/* loaded from: classes43.dex */
public final class ReaderLogX {
    public static final ReaderLogX INSTANCE = new ReaderLogX();
    public static ILogDependency LIZ;

    public final void error(String str, String str2) {
        LIZ(6, str, str2);
    }

    public final void info(String str, String str2) {
        LIZ(4, str, str2);
    }

    public static void LIZ(int i, String str, String str2) {
        ILogDependency iLogDependency = LIZ;
        if (iLogDependency != null && i >= iLogDependency.getLogLevel()) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            return;
                        }
                        iLogDependency.error(str, str2);
                        return;
                    }
                    iLogDependency.warn(str, str2);
                    return;
                }
                iLogDependency.info(str, str2);
                return;
            }
            iLogDependency.debug(str, str2);
        }
    }
}
