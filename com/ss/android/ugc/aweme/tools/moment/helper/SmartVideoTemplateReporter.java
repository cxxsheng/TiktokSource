package com.ss.android.ugc.aweme.tools.moment.helper;

import X.BinderC1113630eyc;
import X.C1113830eyw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS3S4100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SmartVideoTemplateReporter extends BinderC1113630eyc {
    public final String c;
    public final String d;
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartVideoTemplateReporter(String templateId, boolean z) {
        super("Smart_Video_CutSame");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        this.c = "Smart_Video_CutSame";
        this.d = templateId;
        this.e = z;
    }

    @Override // X.BinderC1113630eyc, com.ss.android.ugc.cut_reportor_interface.ICutReporter
    public final void report(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        String str7 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" : ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(str6);
        C1113830eyw.LIZLLL(str7, StringBuilderCache.release(sb));
        if (i != 3) {
            if (i == 6 && str2 != null) {
                try {
                    if (Integer.parseInt(str2) >= 0) {
                        CreativeMonitorExperiment.LJII("smart_video_download_template_source", new ALambdaS3S4100000_25(this, str2, str3, str4, str6, 1));
                        return;
                    }
                    return;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mom.h.sma29", "r", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        if (str2 != null) {
            try {
                if (Integer.parseInt(str2) >= 0) {
                    CreativeMonitorExperiment.LJII("smart_video_download_template_model", new ALambdaS3S4100000_25(this, str2, str3, str4, str6, 0));
                }
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.mom.h.sma29", "r", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
    }
}
