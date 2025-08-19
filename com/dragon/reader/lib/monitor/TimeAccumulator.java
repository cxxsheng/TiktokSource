package com.dragon.reader.lib.monitor;

/* loaded from: classes43.dex */
public final class TimeAccumulator {
    public final long[] LIZ = new long[KEY.values().length];
    public final int[] LIZIZ = new int[KEY.values().length];

    public enum KEY {
        LAYOUT_DRAW_LINE("bdreader_epub_layout_draw_line"),
        DRAW_EPUB_LINE("bdreader_draw_epub_line"),
        DRAW_NORMAL_LINE("bdreader_draw_normal_line"),
        DRAW_ENGLISH_LINE("bdreader_draw_english_line"),
        DRAW_UNKNOWN_LINE("bdreader_draw_unknown_line");

        public final String event;

        public final String getEvent() {
            return this.event;
        }

        KEY(String str) {
            this.event = str;
        }
    }

    public final void LIZ(KEY key, long j) {
        long[] jArr = this.LIZ;
        int iOrdinal = key.ordinal();
        jArr[iOrdinal] = jArr[iOrdinal] + (System.nanoTime() - j);
        int[] iArr = this.LIZIZ;
        int iOrdinal2 = key.ordinal();
        iArr[iOrdinal2] = iArr[iOrdinal2] + 1;
    }
}
