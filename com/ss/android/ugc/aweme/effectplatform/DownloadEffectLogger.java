package com.ss.android.ugc.aweme.effectplatform;

import X.C1DWT;
import X.C1G59;
import X.C676810QZw;
import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DownloadEffectLogger {
    public static void LIZIZ(Effect effect, long j) {
        if (effect != null) {
            StringBuilder sb = new StringBuilder();
            if (!C676810QZw.LIZ(effect.getRequirements())) {
                Iterator<String> it = effect.getRequirements().iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            final StringBuilder sb2 = new StringBuilder();
            sb2.append("effect id:");
            sb2.append(effect.getEffectId());
            sb2.append("; effect url:");
            sb2.append(effect.getFileUrl());
            sb2.append("; effect req:");
            sb2.append(sb.toString());
            sb2.append("; total size:");
            sb2.append(j / 1024);
            sb2.append(cj.k);
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("report start download effect alog: ");
            sb3.append((Object) sb2);
            C1G59.LIZJ(c1dwt, StringBuilderCache.release(sb3));
            CreativeMonitorExperiment.LJII("start_download_effect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.effectplatform.DownloadEffectLogger$startDownloadEffectAlog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("extra_info", sb2.toString());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZ(Effect effect, long j, long j2, int i, ExceptionResult exceptionResult) {
        if (effect != null) {
            StringBuilder sb = new StringBuilder();
            if (!C676810QZw.LIZ(effect.getRequirements())) {
                Iterator<String> it = effect.getRequirements().iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            final StringBuilder sb2 = new StringBuilder();
            sb2.append("effect id:");
            sb2.append(effect.getEffectId());
            sb2.append("; effect url:");
            sb2.append(effect.getFileUrl());
            sb2.append("; effect req:");
            sb2.append(sb.toString());
            sb2.append("; total size:");
            sb2.append(j / 1024);
            sb2.append("k; duration:");
            sb2.append(j2);
            sb2.append("ms");
            if (i == 0) {
                sb2.append("; errorcode: 0");
            } else if (exceptionResult != null) {
                sb2.append("; errorcode:");
                sb2.append(exceptionResult.getErrorCode());
                sb2.append("; errormsg:");
                sb2.append(exceptionResult.getMsg());
            }
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("report effect download alog: ");
            sb3.append((Object) sb2);
            C1G59.LIZJ(c1dwt, StringBuilderCache.release(sb3));
            CreativeMonitorExperiment.LJII("end_download_effect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.effectplatform.DownloadEffectLogger$endDownloadEffectAlog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("extra_info", sb2.toString());
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
