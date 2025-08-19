package com.ss.android.ugc.aweme.commercialize.crash.recorder;

import X.AbstractC21379218ep;
import X.C193I;
import X.C21379118eo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeDoubleFeedDataRecorder extends AbstractC21379218ep {
    public int LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeDoubleFeedDataRecorder(String pageType) {
        super(pageType);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataRecorder
    public final void LIZ(int i, Object obj) {
        long jLongValue;
        String logExtra;
        Object objCreateFailure;
        long jValueOf;
        AwemeSplashInfo splashInfo;
        Long creativeId;
        if (obj != null && (obj instanceof Aweme)) {
            Aweme aweme = (Aweme) obj;
            if (C193I.LJFF(aweme)) {
                boolean z = true;
                if (i != 1) {
                    if (i == 2) {
                        this.LIZJ--;
                    }
                } else {
                    C21379118eo c21379118eo = this.LIZIZ;
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    c21379118eo.LIZIZ = jLongValue;
                    C21379118eo c21379118eo2 = this.LIZIZ;
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null) {
                        logExtra = awemeRawAdLIZIZ2.getLogExtra();
                    } else {
                        logExtra = null;
                    }
                    c21379118eo2.LIZJ = logExtra;
                    this.LIZJ++;
                    try {
                        C21379118eo c21379118eo3 = this.LIZIZ;
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ((Aweme) obj);
                        if (awemeRawAdLIZIZ3 != null && (splashInfo = awemeRawAdLIZIZ3.getSplashInfo()) != null) {
                            jValueOf = Long.valueOf(splashInfo.splashCreateId);
                        } else {
                            jValueOf = -1L;
                        }
                        c21379118eo3.LJ = jValueOf;
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.cr.rec1.awe104", "rec", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        this.LIZIZ.LJ = -1L;
                    }
                }
                C21379118eo c21379118eo4 = this.LIZIZ;
                if (this.LIZJ == 0) {
                    z = false;
                }
                c21379118eo4.LIZLLL = z;
            }
        }
    }
}
