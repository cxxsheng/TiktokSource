package com.bytedance.timon.log.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class TimonLog {
    public final int[] LIZ;
    public final Lazy LIZIZ;
    public LogType LIZJ;
    public long LIZLLL;
    public int LJ;
    public String LJFF;
    public boolean LJI;
    public Map<String, String> LJII;
    public final int LJIIIIZZ;
    public final Action LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public int LJIIL;

    public enum Action {
        Unknown,
        EnterForeground,
        EnterBackground
    }

    public enum LogType {
        Unknown,
        ApiCall,
        AppLaunch,
        PageSwitch,
        AppSwitch,
        RequestPermissionResult,
        Group,
        ShieldFilter
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public TimonLog() {
        Object[] objArr = 0 == true ? 1 : 0;
        this(null, 0L, 0, 0 == true ? 1 : 0, objArr, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2047);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZJ, Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, Boolean.valueOf(this.LJI), this.LJII, Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ, Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL)};
    }

    public final List<Long> LIZJ() {
        return (List) this.LIZIZ.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TimonLog) {
            return CheckNpe.checkEqual(((TimonLog) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimonLog:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static TimonLog LIZ(TimonLog timonLog, int i, int i2) {
        LogType logType;
        long j;
        int i3;
        String str;
        boolean z;
        Map<String, String> map;
        Action action;
        int i4;
        int i5;
        int i6 = i;
        String str2 = null;
        if ((i2 & 1) != 0) {
            logType = timonLog.LIZJ;
        } else {
            logType = null;
        }
        if ((i2 & 2) != 0) {
            j = timonLog.LIZLLL;
        } else {
            j = 0;
        }
        if ((i2 & 4) != 0) {
            i3 = timonLog.LJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            str = timonLog.LJFF;
        } else {
            str = null;
        }
        if ((i2 & 16) != 0) {
            z = timonLog.LJI;
        } else {
            z = false;
        }
        if ((i2 & 32) != 0) {
            map = timonLog.LJII;
        } else {
            map = null;
        }
        if ((i2 & 64) != 0) {
            i6 = timonLog.LJIIIIZZ;
        }
        if ((i2 & 128) != 0) {
            action = timonLog.LJIIIZ;
        } else {
            action = null;
        }
        if ((i2 & 256) != 0) {
            str2 = timonLog.LJIIJ;
        }
        if ((i2 & 512) != 0) {
            i4 = timonLog.LJIIJJI;
        } else {
            i4 = 0;
        }
        if ((i2 & 1024) != 0) {
            i5 = timonLog.LJIIL;
        } else {
            i5 = 0;
        }
        return new TimonLog(logType, j, i3, str, z, map, i6, action, str2, i4, i5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TimonLog(LogType logType, long j, int i, boolean z, Map map, int i2, int i3, int i4, int i5) {
        Action action;
        int i6 = i4;
        int i7 = i3;
        int i8 = i2;
        Map mapEmptyMap = map;
        boolean z2 = z;
        int i9 = i;
        long j2 = j;
        LogType logType2 = (i5 & 1) != 0 ? LogType.Unknown : logType;
        j2 = (i5 & 2) != 0 ? 0L : j2;
        i9 = (i5 & 4) != 0 ? 0 : i9;
        z2 = (i5 & 16) != 0 ? false : z2;
        mapEmptyMap = (i5 & 32) != 0 ? MapsKt__MapsKt.emptyMap() : mapEmptyMap;
        i8 = (i5 & 64) != 0 ? 0 : i8;
        if ((i5 & 128) != 0) {
            action = Action.Unknown;
        } else {
            action = null;
        }
        this(logType2, j2, i9, null, z2, mapEmptyMap, i8, action, null, (i5 & 512) != 0 ? 0 : i7, (i5 & 1024) != 0 ? -1 : i6);
    }

    public TimonLog(LogType logType, long j, int i, String str, boolean z, Map<String, String> map, int i2, Action action, String str2, int i3, int i4) {
        this.LIZJ = logType;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = str;
        this.LJI = z;
        this.LJII = map;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = action;
        this.LJIIJ = str2;
        this.LJIIJJI = i3;
        this.LJIIL = i4;
        this.LIZ = new int[0];
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 95));
    }
}
