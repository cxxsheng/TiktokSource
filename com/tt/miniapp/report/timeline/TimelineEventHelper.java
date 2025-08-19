package com.tt.miniapp.report.timeline;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TimelineEventHelper {
    public static final TimelineEventHelper INSTANCE = new TimelineEventHelper();

    public final void tlDynamicPluginInfo(BdpAppContext bdpAppContext, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        ((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).addPoint("plugin_info", new Callable() { // from class: com.tt.miniapp.report.timeline.TimelineEventHelper.tlDynamicPluginInfo.1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("plugin_id", str);
                extraBuilder.kv("plugin_version", str2);
                return extraBuilder.build();
            }
        });
    }

    public final void tlAppInfo(BdpAppContext bdpAppContext, final float f, final int i, final String str) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        ((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).addPoint("app_info", new Callable() { // from class: com.tt.miniapp.report.timeline.TimelineEventHelper.tlAppInfo.1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("screen_split_rate", String.valueOf(f));
                extraBuilder.kv("pkg_cache_type", Integer.valueOf(i));
                extraBuilder.kv("subpackage", str);
                extraBuilder.kv("app_type", 0);
                return extraBuilder.build();
            }
        });
    }

    public final void tlOpenSchema(BdpAppContext bdpAppContext, final String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        if (j != -1 && j2 != -1) {
            ((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).addPoint("open_app_schema", j, j2, new Callable() { // from class: com.tt.miniapp.report.timeline.TimelineEventHelper.tlOpenSchema.1
                @Override // java.util.concurrent.Callable
                public final JSONObject call() {
                    MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                    extraBuilder.kv("launch_type", str);
                    return extraBuilder.build();
                }
            });
        }
    }
}
