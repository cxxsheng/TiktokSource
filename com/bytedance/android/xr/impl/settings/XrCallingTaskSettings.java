package com.bytedance.android.xr.impl.settings;

import X.C1811280x7r;
import X.C1812280x9T;
import X.C1812290x9U;
import X.C1812310x9W;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("rtv_campaign")
/* loaded from: classes31.dex */
public final class XrCallingTaskSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C1812310x9W LIZ = new C1812310x9W();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(167));

    public static C1812290x9U LJ() {
        return ((C1812310x9W) LIZIZ.getValue()).LIZ();
    }

    public static Integer LIZ() {
        Integer numValueOf;
        C1812280x9T c1812280x9TLIZJ;
        C1812290x9U c1812290x9ULJ = LJ();
        if (c1812290x9ULJ != null && (c1812280x9TLIZJ = c1812290x9ULJ.LIZJ()) != null) {
            numValueOf = Integer.valueOf(c1812280x9TLIZJ.LIZIZ());
        } else {
            numValueOf = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallFeedTaskDuration，ret=");
        sb.append(numValueOf);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
        return numValueOf;
    }

    public static String LIZIZ() {
        String strLIZIZ;
        C1811280x7r c1811280x7rLIZ;
        C1812290x9U c1812290x9ULJ = LJ();
        if (c1812290x9ULJ != null && (c1811280x7rLIZ = c1812290x9ULJ.LIZ()) != null) {
            strLIZIZ = c1811280x7rLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallTaskOverToast，ret=");
        sb.append(strLIZIZ);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
        return strLIZIZ;
    }

    public static int LIZJ() {
        int iLJFF;
        C1812280x9T c1812280x9TLIZJ;
        C1812290x9U c1812290x9ULJ = LJ();
        if (c1812290x9ULJ != null && (c1812280x9TLIZJ = c1812290x9ULJ.LIZJ()) != null && c1812280x9TLIZJ.LIZ()) {
            iLJFF = c1812280x9TLIZJ.LJFF();
        } else {
            iLJFF = -1;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallWidgetBgHeight，ret=");
        sb.append(iLJFF);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
        return iLJFF;
    }

    public static int LIZLLL() {
        int iLJII;
        C1812280x9T c1812280x9TLIZJ;
        C1812290x9U c1812290x9ULJ = LJ();
        if (c1812290x9ULJ != null && (c1812280x9TLIZJ = c1812290x9ULJ.LIZJ()) != null && c1812280x9TLIZJ.LIZ()) {
            iLJII = c1812280x9TLIZJ.LJII();
        } else {
            iLJII = -1;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallWidgetBgWidth，ret=");
        sb.append(iLJII);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
        return iLJII;
    }
}
