package com.dragon.reader.lib.monitor.duration;

import com.dragon.reader.lib.monitor.IReaderMonitor;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class DurationTxtSDKMonitor extends BaseDurationMonitor {
    public static final DurationTxtSDKMonitor LIZ = new DurationTxtSDKMonitor();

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

    @JvmStatic
    public static final void LIZJ(IReaderMonitor iReaderMonitor, LayoutFailCode layoutFailCode) throws JSONException {
        HashMap map = new HashMap();
        map.put("failure_reason", "");
        BaseDurationMonitor.LIZ(LIZ, iReaderMonitor, "bdreader_txt_layout", layoutFailCode.getValue(), map);
    }

    @JvmStatic
    public static final void LIZLLL(IReaderMonitor iReaderMonitor, PageCoreFailCode pageCoreFailCode, boolean z) throws JSONException {
        HashMap map = new HashMap();
        map.put("failure_reason", "");
        map.put("page_orientation", String.valueOf(z ? 1 : 0));
        BaseDurationMonitor.LIZ(LIZ, iReaderMonitor, "bdreader_txt_page_core", pageCoreFailCode.getValue(), map);
    }

    @JvmStatic
    public static final void LJ(IReaderMonitor iReaderMonitor, int i, long j, int i2, boolean z) throws JSONException {
        HashMap map = new HashMap();
        map.put("line_size", String.valueOf(i));
        map.put("page_size", String.valueOf(i2));
        HashMap map2 = new HashMap();
        map2.put("page_orientation", String.valueOf(z ? 1 : 0));
        DurationTxtSDKMonitor durationTxtSDKMonitor = LIZ;
        long jNanoTime = System.nanoTime() - j;
        durationTxtSDKMonitor.getClass();
        BaseDurationMonitor.LIZIZ(iReaderMonitor, "bdreader_txt_page_core", jNanoTime, map2, map);
    }
}
