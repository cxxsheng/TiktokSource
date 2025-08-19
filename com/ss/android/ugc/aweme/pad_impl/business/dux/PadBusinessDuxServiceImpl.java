package com.ss.android.ugc.aweme.pad_impl.business.dux;

import X.C08HR;
import X.C1EI9;
import X.C1EIA;
import X.C1I12;
import X.C2333508yQ;
import X.C407380FrR;
import X.C965250b7I;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService;
import com.ss.android.ugc.aweme.pad_api.experiment.DuxActivityBlackListExperiment;
import com.ss.android.ugc.aweme.pad_impl.business.dux.experiment.DuxPopoverAdaptBreakPointExperiment;
import com.ss.android.ugc.aweme.pad_impl.business.dux.experiment.PadDuxInfoPanelAdaptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenDuxExperiment;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PadBusinessDuxServiceImpl implements IPadBusinessDuxService {
    public static volatile PadBusinessDuxServiceImpl LIZ;

    public static PadBusinessDuxServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (PadBusinessDuxServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessDuxServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final int LIZLLL() {
        boolean z = DuxConfig.LIZ;
        if (!DuxConfig.LIZ && !DuxConfig.LIZIZ) {
            return 0;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final List<String> LJ() {
        C407380FrR c407380FrR = DuxActivityBlackListExperiment.LIZ;
        return ((C407380FrR) DuxActivityBlackListExperiment.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final boolean LIZ() {
        Lazy lazy = PadDuxInfoPanelAdaptExperiment.LIZ;
        if (((Number) PadDuxInfoPanelAdaptExperiment.LIZ.getValue()).intValue() == 1) {
            if (DuxConfig.LIZ || DuxConfig.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final boolean LIZIZ() {
        if (((C965250b7I) LargeScreenDuxExperiment.LIZIZ.getValue()).LIZJ() == 1) {
            if (DuxConfig.LIZ || DuxConfig.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final void LIZJ() {
        C2333508yQ.LIZ = new C08HR() { // from class: X.08HQ
            @Override // X.C08HR
            public final void LIZJ(String eventName, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.ss.android.ugc.aweme.pad_impl.business.dux.PadBusinessDuxServiceImpl", "com.ss.android.ugc.aweme.pad_impl.business.dux.PadBusinessDuxServiceImpl$bindDuxMobAndLogger$1", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        };
        C1EI9.LIZ = new C1EIA() { // from class: X.109n
            @Override // X.C1EIA
            public final void d(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C109X.LIZ(tag, msg);
            }

            @Override // X.C1EIA
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C109X.LIZLLL(tag, msg);
            }

            @Override // X.C1EIA
            public final void e(String tag, String msg, Throwable th) {
                String message;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(msg);
                sb.append(' ');
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                C109X.LIZIZ(tag, StringBuilderCache.release(sb));
            }
        };
        boolean z = true;
        C1I12.LIZ = true;
        C1I12.LIZIZ = 300000;
        C1I12.LIZJ = true;
        Lazy lazy = DuxPopoverAdaptBreakPointExperiment.LIZ;
        if (((Number) DuxPopoverAdaptBreakPointExperiment.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        C1I12.LIZLLL = z;
    }
}
