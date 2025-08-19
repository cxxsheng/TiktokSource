package com.ss.android.ugc.aweme.property.bytebench;

import X.C0RK8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ExpandFastImportListByByteBenchHelper {
    public static final boolean[] LIZ;
    public static final boolean[] LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6  */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.ArrayList] */
    static {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.<clinit>():void");
    }

    public static Pair LIZ(String str, String str2, boolean z) {
        Pair pair;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean z2 = JSONObjectProtectorUtils.getBoolean(jSONObject, "is_fast_import");
                boolean z3 = JSONObjectProtectorUtils.getBoolean(jSONObject, "depend_hwdecode");
                C0RK8 c0rk8 = C0RK8.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fast import by ByteBench key:");
                sb.append(str2);
                sb.append(", config:");
                sb.append(str);
                sb.append(" isFastImport:");
                sb.append(z2);
                sb.append(" dependHWDecode:");
                sb.append(z3);
                ToolsLogUtil.i(c0rk8, "hw", StringBuilderCache.release(sb));
                pair = TuplesKt.to(Boolean.valueOf(z2), Boolean.valueOf(z3));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.by.exp25", "pafas1imp1con", "java/lang/Throwable", ProfileManager.VERSION);
                C0RK8 c0rk82 = C0RK8.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("json parse fail: ");
                sb2.append(str);
                ToolsLogUtil.e(c0rk82, "expand_hw_decoder_list_by_bytebench", new Throwable(StringBuilderCache.release(sb2), th));
                CreativeMonitorExperiment.LJII("event_parse_fast_import_config_failed", new ALambdaS37S2100000_16(th, str2, str, 0));
                pair = TuplesKt.to(Boolean.valueOf(z), Boolean.FALSE);
            }
            if (pair != null) {
                return pair;
            }
        }
        CreativeMonitorExperiment.LJII("event_parse_fast_import_config_failed", new ALambdaS23S2000000_16(str2, str, 2));
        return TuplesKt.to(Boolean.valueOf(z), Boolean.FALSE);
    }
}
