package com.ss.android.ugc.aweme.external;

import X.C1G59;
import X.C530450KkS;
import X.C697720RIh;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.ecg.BBoxEcgDialog;
import com.ss.android.ugc.aweme.services.performance.ICrashCustomTagListener;
import com.ss.android.ugc.aweme.services.performance.ICrashReportService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AVCrashReportServiceImpl implements ICrashReportService {
    public final CopyOnWriteArrayList<ICrashCustomTagListener> LIZ = new CopyOnWriteArrayList<>();

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public final void addCrashCustomTagListener(ICrashCustomTagListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public final void report(int i) throws Exception {
        String str;
        String string;
        HashMap<String, Object> map = C697720RIh.LIZ.get(i);
        if (map != null) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null && (string = value.toString()) != null && string.length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            String str2 = "java_crash_detected";
            if (i == 1) {
                str = "oom_detected";
            } else if (i == 2) {
                str = "native_crash_detected";
            } else if (i == 3) {
                str = "java_crash_detected";
            } else {
                throw new Exception("Unknown error type");
            }
            sb.append(str);
            sb.append(": ");
            sb.append(linkedHashMap);
            C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
            if (i == 1) {
                str2 = "oom_detected";
            } else if (i == 2) {
                str2 = "native_crash_detected";
            }
            CreativeMonitorExperiment.LJII(str2, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.external.AVCrashReportServiceImpl$report$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) linkedHashMap);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public final void remove(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C697720RIh.LIZIZ(i, key);
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public final void showEcgDialog(FragmentManager fm, String tag) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(tag, "tag");
        new BBoxEcgDialog().show(fm, tag);
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public final void setCustomTag(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Iterator<ICrashCustomTagListener> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().setCustomTag(key, value);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public final void append(int i, String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        C697720RIh.LIZ(i, key, obj);
    }
}
