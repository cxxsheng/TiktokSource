package com.ss.android.ugc.aweme.notice.api.bean;

import X.InterfaceC1750510vXq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import java.util.HashMap;

/* loaded from: classes37.dex */
public class NotificationIndicator {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final HashMap<Integer, Integer> LJ;
    public Long LJFF;
    public final String LJI;

    public final Long LIZIZ() {
        Long l = this.LJFF;
        if (l == null || l.longValue() < 0) {
            this.LJFF = Long.valueOf(System.currentTimeMillis());
        }
        return this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationIndicator{from=");
        sb.append(this.LJI);
        sb.append(", group=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(", opId=");
        sb.append(LIZIZ());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ(int i) {
        try {
            return this.LJ.get(Integer.valueOf(i)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.api.be.not59", "gcou", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public NotificationIndicator(String str, int i) {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJFF = -1L;
        this.LJI = "";
        this.LJI = str;
        this.LIZ = i;
        InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationIndicator create3 from=");
        sb.append(str);
        logger.log(4, "ImLog_UnRead", StringBuilderCache.release(sb));
    }

    public NotificationIndicator(String str, int i, int i2) {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJFF = -1L;
        this.LJI = "";
        this.LJI = str;
        this.LIZ = i;
        this.LIZIZ = i2;
        InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationIndicator create4 from=");
        sb.append(str);
        logger.log(4, "ImLog_UnRead", StringBuilderCache.release(sb));
    }

    public NotificationIndicator(HashMap map, int i, int i2) {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJFF = -1L;
        this.LJI = "";
        this.LJI = "NoticePreferenceMonitor_delayColdLaunch";
        this.LJ = map;
        this.LIZJ = i;
        this.LIZLLL = i2;
        InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationIndicator create2 from=");
        sb.append("NoticePreferenceMonitor_delayColdLaunch");
        logger.log(4, "ImLog_UnRead", StringBuilderCache.release(sb));
    }

    public NotificationIndicator(String str, int i, int i2, int i3, Long l) {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJFF = -1L;
        this.LJI = "";
        this.LJI = str;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = i3;
        if (l != null && l.longValue() > 0) {
            this.LJFF = l;
        }
        InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationIndicator create5 from=");
        sb.append(str);
        sb.append(" opId=");
        sb.append(l);
        logger.log(4, "ImLog_UnRead", StringBuilderCache.release(sb));
    }
}
