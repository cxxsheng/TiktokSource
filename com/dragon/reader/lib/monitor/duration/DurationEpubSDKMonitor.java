package com.dragon.reader.lib.monitor.duration;

import com.dragon.reader.lib.monitor.IReaderMonitor;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class DurationEpubSDKMonitor extends BaseDurationMonitor {
    public static final DurationEpubSDKMonitor LIZ = new DurationEpubSDKMonitor();

    public enum LayoutFailCode {
        EXCEPTION(-10001),
        RAW_DATA_EMPTY(-20001),
        LINE_LIST_EMPTY(-20002),
        PARAM_ERROR_OF_WIDTH(-30001);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        LayoutFailCode(int i) {
            this.value = i;
        }
    }

    public enum PageCoreFailCode {
        EXCEPTION(-10001),
        LINE_LIST_EMPTY(-20001),
        PAGE_LIST_EMPTY(-20002);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        PageCoreFailCode(int i) {
            this.value = i;
        }
    }

    public enum ParseFailCode {
        EXCEPTION(-10001),
        CONTENT_EMPTY(-20001),
        SPANNABLE_LIST_EMPTY(-20002);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        ParseFailCode(int i) {
            this.value = i;
        }
    }

    @JvmStatic
    public static final void recordLayoutFailed(IReaderMonitor iReaderMonitor, LayoutFailCode layoutFailCode, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("failure_reason", str);
        BaseDurationMonitor.LIZ(LIZ, iReaderMonitor, "bdreader_epub_layout", layoutFailCode.getValue(), map);
    }

    @JvmStatic
    public static final void recordParseFailed(IReaderMonitor iReaderMonitor, ParseFailCode parseFailCode, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("failure_reason", str);
        BaseDurationMonitor.LIZ(LIZ, iReaderMonitor, "bdreader_epub_parse", parseFailCode.getValue(), map);
    }

    @JvmStatic
    public static final void LIZJ(IReaderMonitor iReaderMonitor, PageCoreFailCode pageCoreFailCode, boolean z) throws JSONException {
        HashMap map = new HashMap();
        map.put("failure_reason", "");
        map.put("page_orientation", String.valueOf(z ? 1 : 0));
        BaseDurationMonitor.LIZ(LIZ, iReaderMonitor, "bdreader_epub_page_core", pageCoreFailCode.getValue(), map);
    }

    @JvmStatic
    public static final void recordLayoutSucceed(IReaderMonitor iReaderMonitor, long j, int i, int i2) throws JSONException {
        HashMap map = new HashMap();
        map.put("length", String.valueOf(i));
        map.put("line_size", String.valueOf(i2));
        HashMap map2 = new HashMap();
        DurationEpubSDKMonitor durationEpubSDKMonitor = LIZ;
        long jNanoTime = System.nanoTime() - j;
        durationEpubSDKMonitor.getClass();
        BaseDurationMonitor.LIZIZ(iReaderMonitor, "bdreader_epub_layout", jNanoTime, map2, map);
    }

    @JvmStatic
    public static final void LIZLLL(IReaderMonitor iReaderMonitor, int i, long j, int i2, boolean z) throws JSONException {
        HashMap map = new HashMap();
        map.put("line_size", String.valueOf(i));
        map.put("page_size", String.valueOf(i2));
        HashMap map2 = new HashMap();
        map2.put("page_orientation", String.valueOf(z ? 1 : 0));
        DurationEpubSDKMonitor durationEpubSDKMonitor = LIZ;
        long jNanoTime = System.nanoTime() - j;
        durationEpubSDKMonitor.getClass();
        BaseDurationMonitor.LIZIZ(iReaderMonitor, "bdreader_epub_page_core", jNanoTime, map2, map);
    }

    @JvmStatic
    public static final void recordParseSucceed(IReaderMonitor iReaderMonitor, long j, int i, int i2, int i3) throws JSONException {
        HashMap map = new HashMap();
        map.put("length", String.valueOf(i));
        map.put("spannable_size", String.valueOf(i2));
        map.put("spans_size", String.valueOf(i3));
        HashMap map2 = new HashMap();
        DurationEpubSDKMonitor durationEpubSDKMonitor = LIZ;
        long jNanoTime = System.nanoTime() - j;
        durationEpubSDKMonitor.getClass();
        BaseDurationMonitor.LIZIZ(iReaderMonitor, "bdreader_epub_parse", jNanoTime, map2, map);
    }
}
