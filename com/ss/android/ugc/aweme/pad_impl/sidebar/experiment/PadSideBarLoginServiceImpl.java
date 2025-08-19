package com.ss.android.ugc.aweme.pad_impl.sidebar.experiment;

import X.C108E;
import X.C109X;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadSlideBarLoginMultiAppsExperiment;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadSideBarLoginServiceImpl implements IPadSideBarLoginService {
    public static volatile PadSideBarLoginServiceImpl LIZ;

    public static PadSideBarLoginServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (PadSideBarLoginServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadSideBarLoginServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final boolean LIZ() {
        return PadSlideBarLoginMultiAppsExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final void LIZLLL() {
        if (!PadSlideBarLoginMultiAppsExperiment.LIZ()) {
            return;
        }
        PadSideBarLoginExperiment.LIZ().clear();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final boolean LJ() {
        if (!PadSlideBarLoginMultiAppsExperiment.LIZ()) {
            return false;
        }
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final void LJI() {
        if (!PadSlideBarLoginMultiAppsExperiment.LIZ()) {
            return;
        }
        Lazy lazy = PadSideBarLoginExperiment.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final void LIZJ() {
        if (!PadSlideBarLoginMultiAppsExperiment.LIZ()) {
            return;
        }
        PadSideBarLoginExperiment.LIZ().storeLong("last_cancel_login_time", SpecActUtilImpl.LIZIZ().getServerTime());
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final Integer getStyle() {
        C108E c108e;
        if (!PadSlideBarLoginMultiAppsExperiment.LIZ() || (c108e = PadSideBarLoginExperiment.LIZIZ) == null) {
            return null;
        }
        return c108e.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.experiment.IPadSideBarLoginService
    public final boolean LIZIZ() {
        Integer numLIZJ;
        int iIntValue;
        int iIntValue2;
        if (!PadSlideBarLoginMultiAppsExperiment.LIZ()) {
            return false;
        }
        Lazy lazy = PadSideBarLoginExperiment.LIZ;
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() || !PadSlideBarLoginMultiAppsExperiment.LIZ() || AccountProxyService.userService().isLogin()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDayNum=");
        C108E c108e = PadSideBarLoginExperiment.LIZIZ;
        Integer numLIZIZ = null;
        if (c108e != null) {
            numLIZJ = c108e.LIZJ();
        } else {
            numLIZJ = null;
        }
        sb.append(numLIZJ);
        sb.append(", disappearDayNum=");
        if (c108e != null) {
            numLIZIZ = c108e.LIZIZ();
        }
        sb.append(numLIZIZ);
        C109X.LIZLLL("PadSideBarLoginExperiment", StringBuilderCache.release(sb));
        if (c108e.LIZJ() == null || c108e.LIZIZ() == null) {
            return false;
        }
        long j = PadSideBarLoginExperiment.LIZ().getLong("last_unlogin_day", -1L);
        long j2 = PadSideBarLoginExperiment.LIZ().getLong("last_cancel_login_time", -1L);
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        }
        if (serverTime <= 0) {
            serverTime = System.currentTimeMillis() / 1000;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lastUnLoginTimeStamp=");
        sb2.append(j);
        sb2.append(", lastCancelLoginTime=");
        sb2.append(j2);
        sb2.append(", nowTimeStamp=");
        sb2.append(serverTime);
        C109X.LIZLLL("PadSideBarLoginExperiment", StringBuilderCache.release(sb2));
        if (j == -1) {
            PadSideBarLoginExperiment.LIZ().storeLong("last_unlogin_day", serverTime);
        } else {
            if (j2 != -1 && (serverTime - j2) / 86400 < 1.0f) {
                C109X.LIZLLL("PadSideBarLoginExperiment", "has click login today");
                return false;
            }
            Integer numLIZJ2 = c108e.LIZJ();
            if (numLIZJ2 != null) {
                iIntValue = numLIZJ2.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLIZIZ2 = c108e.LIZIZ();
            if (numLIZIZ2 != null) {
                iIntValue2 = numLIZIZ2.intValue();
            } else {
                iIntValue2 = 0;
            }
            float f = ((serverTime - j) / 86400) % (iIntValue + iIntValue2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("daysSinceLastLogin=");
            sb3.append(f);
            C109X.LIZLLL("PadSideBarLoginExperiment", StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(c108e.LIZJ());
            if (f >= r0.intValue()) {
                Integer numLIZJ3 = c108e.LIZJ();
                if (numLIZJ3 == null) {
                    return false;
                }
                numLIZJ3.intValue();
                return false;
            }
        }
        return true;
    }
}
