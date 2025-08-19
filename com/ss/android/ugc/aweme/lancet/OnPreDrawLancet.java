package com.ss.android.ugc.aweme.lancet;

import X.C0XNK;
import X.C1077710e2g;
import android.os.Trace;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes19.dex */
public class OnPreDrawLancet {
    public static int cancelCount;
    public static int reportCount;

    public boolean onPreDraw() {
        boolean zBooleanValue = ((Boolean) Origin.call()).booleanValue();
        if (!zBooleanValue) {
            String strCheckClassName = checkClassName(This.get().getClass().getName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("predraw false ");
            sb.append(strCheckClassName);
            Trace.beginSection(StringBuilderCache.release(sb));
            cancelCount++;
            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("predraw false ");
            sb2.append(strCheckClassName);
            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
            if (C1077710e2g.LIZ() && cancelCount >= C1077710e2g.LIZ) {
                cancelCount = 0;
                int i = reportCount;
                reportCount = i + 1;
                if (i % ReportExperiment.MASK_REPORT == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OnPreDrawLancet ");
                    sb3.append(strCheckClassName);
                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                }
            }
            Trace.endSection();
            return zBooleanValue;
        }
        cancelCount = 0;
        return zBooleanValue;
    }

    public static String checkClassName(String str) {
        if (str != null && str.length() > 100) {
            return str.substring(str.lastIndexOf(46) + 1);
        }
        return str;
    }
}
