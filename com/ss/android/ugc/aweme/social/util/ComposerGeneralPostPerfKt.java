package com.ss.android.ugc.aweme.social.util;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ComposerGeneralPostPerfKt {
    public static final void LIZ(final String str, final String str2, final long j, final boolean z, final Integer num, final String str3) {
        CreativeMonitorExperiment.LJII("composer_general_post_template_download_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.social.util.ComposerGeneralPostPerfKt$mobComposerGeneralPostDownloadPerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("theme_id", str);
                creativeMobEvent.appendParam("template_id", str2);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                if (!z) {
                    Integer num2 = num;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -2;
                    }
                    creativeMobEvent.appendParam("error_code", iIntValue);
                    String str4 = str3;
                    if (str4 == null) {
                        str4 = "unknown";
                    }
                    creativeMobEvent.appendParam("error_msg", str4);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(final boolean z, final String str, final Integer num, final long j, final Integer num2, final String str2) {
        CreativeMonitorExperiment.LJII("composer_general_post_template_fetch_list_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.social.util.ComposerGeneralPostPerfKt$mobComposerGeneralPostListFetchPerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("theme_id", str);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("count", num);
                if (!z) {
                    Integer num3 = num2;
                    if (num3 != null) {
                        iIntValue = num3.intValue();
                    } else {
                        iIntValue = -2;
                    }
                    creativeMobEvent.appendParam("error_code", iIntValue);
                    String str3 = str2;
                    if (str3 == null) {
                        str3 = "unknown";
                    }
                    creativeMobEvent.appendParam("error_msg", str3);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
