package com.dragon.reader.lib.monitor.duration;

import com.dragon.reader.lib.monitor.IReaderMonitor;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class DurationTTSDKMonitor extends BaseDurationMonitor {
    public static final DurationTTSDKMonitor INSTANCE = new DurationTTSDKMonitor();

    @JvmStatic
    public static final void recordDrawEnd(IReaderMonitor iReaderMonitor, int i, long j, int i2) throws JSONException {
        String str;
        HashMap map = new HashMap();
        map.put("line_size", String.valueOf(i2));
        HashMap map2 = new HashMap();
        DurationTTSDKMonitor durationTTSDKMonitor = INSTANCE;
        if (i == 0 || i == 1 || (i != 2 && i != 3)) {
            str = "bdreader_tt_draw_normal";
        } else {
            str = "bdreader_tt_draw_epub";
        }
        long jNanoTime = System.nanoTime() - j;
        durationTTSDKMonitor.getClass();
        BaseDurationMonitor.LIZIZ(iReaderMonitor, str, jNanoTime, map2, map);
    }

    @JvmStatic
    public static final void recordAnalyseSucceed(IReaderMonitor iReaderMonitor, int i, long j, int i2, boolean z) throws JSONException {
        String str;
        HashMap map = new HashMap();
        map.put("line_size", String.valueOf(i2));
        HashMap map2 = new HashMap();
        map2.put("is_relayout", String.valueOf(z));
        DurationTTSDKMonitor durationTTSDKMonitor = INSTANCE;
        if (i == 0 || i == 1 || (i != 2 && i != 3)) {
            str = "bdreader_txt_layout_analyse";
        } else {
            str = "bdreader_epub_layout_analyse";
        }
        long jNanoTime = System.nanoTime() - j;
        durationTTSDKMonitor.getClass();
        BaseDurationMonitor.LIZIZ(iReaderMonitor, str, jNanoTime, map2, map);
    }

    @JvmStatic
    public static final void recordLayoutSucceed(IReaderMonitor iReaderMonitor, int i, long j, int i2, boolean z) throws JSONException {
        String str;
        HashMap map = new HashMap();
        map.put("line_size", String.valueOf(i2));
        HashMap map2 = new HashMap();
        map2.put("is_relayout", String.valueOf(z));
        DurationTTSDKMonitor durationTTSDKMonitor = INSTANCE;
        if (i == 0 || i == 1 || (i != 2 && i != 3)) {
            str = "bdreader_txt_layout";
        } else {
            str = "bdreader_epub_layout";
        }
        long jNanoTime = System.nanoTime() - j;
        durationTTSDKMonitor.getClass();
        BaseDurationMonitor.LIZIZ(iReaderMonitor, str, jNanoTime, map2, map);
    }
}
