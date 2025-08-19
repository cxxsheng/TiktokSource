package com.ss.android.ugc.aweme.feed.precisefuse;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes19.dex */
public final class IFeedPreciseFuseTimeUtilsDefaultImpl implements IFeedPreciseFuseTimeUtils {
    public static volatile IFeedPreciseFuseTimeUtilsDefaultImpl LIZIZ;
    public final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    public static IFeedPreciseFuseTimeUtilsDefaultImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (IFeedPreciseFuseTimeUtilsDefaultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IFeedPreciseFuseTimeUtilsDefaultImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.precisefuse.IFeedPreciseFuseTimeUtils
    public final String LIZ() {
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        try {
            return this.LIZ.format(new Date(currentTimeStamp));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre89.IFeedPreciseFuseTimeUtilsDefaultImpl", "gcur1ti", "java/lang/Throwable", ProfileManager.VERSION);
            return String.valueOf(currentTimeStamp);
        }
    }
}
