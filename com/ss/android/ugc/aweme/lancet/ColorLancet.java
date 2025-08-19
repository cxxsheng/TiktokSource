package com.ss.android.ugc.aweme.lancet;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ColorLancet {
    public static volatile ParseColorOptParam sParam = ParseColorOptExperiment.param;

    @ABKey("parse_color_opt")
    public interface ParseColorOptExperiment {

        @Group(isDefault = true, value = "default do nothing")
        public static final ParseColorOptParam param = new ParseColorOptParam();
    }

    public static class ParseColorOptParam {

        @SerializedName("colorString")
        public String colorString;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("enableTest")
        public boolean enableTest;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParseColorOptParam{enable=");
            sb.append(this.enable);
            sb.append(", enableTest=");
            sb.append(this.enableTest);
            sb.append(", colorString='");
            sb.append(this.colorString);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static void onError(Throwable th) {
        ALog.e("ColorLancet", "parseColor: ", th);
        Ensure.ensureNotReachHereWithLogType("TYPE_CRASH_PROTECT", th, "parseColorIllegalArgument");
    }

    public static int parseColor(String str) {
        if (!sParam.enable) {
            return ((Integer) Origin.call()).intValue();
        }
        try {
            return ((Integer) Origin.call()).intValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.col45", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
            onError(new Throwable(O.C("colorString=", str), th));
            throw th;
        }
    }
}
