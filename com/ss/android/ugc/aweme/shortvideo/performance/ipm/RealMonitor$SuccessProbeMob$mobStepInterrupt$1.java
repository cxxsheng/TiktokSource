package com.ss.android.ugc.aweme.shortvideo.performance.ipm;

import X.C1097050eXs;
import X.C2385751IKs;
import X.C2385791IKw;
import X.C2385801IKx;
import X.C2385811IKy;
import X.C705910Rfm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes49.dex */
public final class RealMonitor$SuccessProbeMob$mobStepInterrupt$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ C2385801IKx $interactionConfig;
    public final /* synthetic */ C2385751IKs $interactionInfo;
    public final /* synthetic */ C2385811IKy $pathConfig;
    public final /* synthetic */ String $pathInnerErrorMsg;
    public final /* synthetic */ C2385791IKw $pathSuccessProbeInfo;
    public final /* synthetic */ String $pointType;
    public final /* synthetic */ long $timeMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealMonitor$SuccessProbeMob$mobStepInterrupt$1(C2385811IKy c2385811IKy, C2385791IKw c2385791IKw, C2385751IKs c2385751IKs, String str, long j, String str2, C2385801IKx c2385801IKx) {
        super(1);
        this.$pathConfig = c2385811IKy;
        this.$pathSuccessProbeInfo = c2385791IKw;
        this.$interactionInfo = c2385751IKs;
        this.$pointType = str;
        this.$timeMs = j;
        this.$pathInnerErrorMsg = str2;
        this.$interactionConfig = c2385801IKx;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String strRelease;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C2385811IKy c2385811IKy = this.$pathConfig;
        if (c2385811IKy.LJFF) {
            strRelease = "step_success_probe";
        } else {
            strRelease = null;
        }
        if (c2385811IKy.LJ) {
            if (strRelease == null) {
                strRelease = "path_success_probe";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(",path_success_probe");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        creativeMobEvent.appendParam("ipm_mob_type", strRelease);
        creativeMobEvent.appendParam("ipm_path_name", this.$pathConfig.LIZ);
        C1097050eXs c1097050eXsLIZ = this.$pathSuccessProbeInfo.LIZ(this.$interactionInfo);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c1097050eXsLIZ.LIZ);
        sb2.append("_interrupt");
        creativeMobEvent.appendParam("ipm_step_point_name", StringBuilderCache.release(sb2));
        creativeMobEvent.appendParam("ipm_step_event_type", this.$pointType);
        creativeMobEvent.appendParam("ipm_dur_to_last_step", this.$timeMs - c1097050eXsLIZ.LIZIZ);
        creativeMobEvent.appendParam("ipm_dur_to_start_step", this.$timeMs - this.$pathSuccessProbeInfo.LIZIZ(this.$interactionInfo).LIZIZ);
        String str = this.$pathInnerErrorMsg;
        if (str != null) {
            creativeMobEvent.appendParam("ipm_error_msg", str);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.$interactionConfig.LIZ);
        sb3.append(' ');
        sb3.append(this.$pathConfig.LIZ);
        sb3.append(' ');
        sb3.append(this.$pointType);
        StringBuilderCache.release(sb3);
        List<C705910Rfm> list = this.$interactionInfo.LIZIZ;
        C2385801IKx c2385801IKx = this.$interactionConfig;
        C2385811IKy c2385811IKy2 = this.$pathConfig;
        for (C705910Rfm c705910Rfm : list) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(c2385801IKx.LIZ);
            sb4.append(' ');
            sb4.append(c2385811IKy2.LIZ);
            sb4.append(" params key:");
            sb4.append(c705910Rfm.LIZ);
            sb4.append(" value:");
            sb4.append(c705910Rfm.LIZIZ);
            StringBuilderCache.release(sb4);
            creativeMobEvent.appendParam(c705910Rfm.LIZ, c705910Rfm.LIZIZ);
        }
        List<C705910Rfm> list2 = this.$interactionInfo.LIZLLL;
        C2385801IKx c2385801IKx2 = this.$interactionConfig;
        C2385811IKy c2385811IKy3 = this.$pathConfig;
        for (C705910Rfm c705910Rfm2 : list2) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(c2385801IKx2.LIZ);
            sb5.append(' ');
            sb5.append(c2385811IKy3.LIZ);
            sb5.append(" errorInfo type:");
            sb5.append(c705910Rfm2.LIZ);
            sb5.append(" msg:");
            sb5.append(c705910Rfm2.LIZIZ);
            StringBuilderCache.release(sb5);
            creativeMobEvent.appendParam(c705910Rfm2.LIZ, c705910Rfm2.LIZIZ);
        }
        return Unit.INSTANCE;
    }
}
