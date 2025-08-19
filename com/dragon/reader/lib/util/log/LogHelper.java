package com.dragon.reader.lib.util.log;

/* loaded from: classes43.dex */
public final class LogHelper {
    public final String LIZ;

    public LogHelper(String str) {
        this.LIZ = str;
    }

    public final void error(String str) {
        ReaderLogX.INSTANCE.error(this.LIZ, str);
    }

    public final void info(String str) {
        ReaderLogX.INSTANCE.info(this.LIZ, str);
    }

    public final void debug(String str) {
        ReaderLogX readerLogX = ReaderLogX.INSTANCE;
        String str2 = this.LIZ;
        readerLogX.getClass();
        ReaderLogX.LIZ(3, str2, str);
    }

    public final void warn(String str) {
        ReaderLogX readerLogX = ReaderLogX.INSTANCE;
        String str2 = this.LIZ;
        readerLogX.getClass();
        ReaderLogX.LIZ(5, str2, str);
    }
}
