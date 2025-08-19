package com.ss.android.ugc.aweme.feed.utils;

import X.C1289590jYQ;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.impl.CommercializeOptImpl;
import com.ss.android.ugc.aweme.interfaces.ICommercializeOptService;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RealAdFeedFpsMonitor {
    public final String LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public final AtomicBoolean LIZLLL;

    public final FpsMonitor LIZJ() {
        return (FpsMonitor) this.LIZIZ.getValue();
    }

    public RealAdFeedFpsMonitor(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 150));
        this.LIZLLL = new AtomicBoolean(false);
    }

    public final void LIZ(int i, int i2, Aweme aweme) {
        ICommercializeOptService iCommercializeOptServiceLIZ;
        if (aweme == null) {
            return;
        }
        String strLJFF = C1289590jYQ.LJFF(aweme);
        LIZJ().putExtra("launch_vv", Integer.valueOf(i2));
        if (i != -1) {
            if (i != 0) {
                if (i == 1) {
                    FpsMonitor fpsMonitorLIZJ = LIZJ();
                    Intrinsics.checkNotNull(strLJFF);
                    fpsMonitorLIZJ.putExtra("next_video", strLJFF);
                }
            } else {
                FpsMonitor fpsMonitorLIZJ2 = LIZJ();
                Intrinsics.checkNotNull(strLJFF);
                fpsMonitorLIZJ2.putExtra("current_video", strLJFF);
            }
        } else {
            FpsMonitor fpsMonitorLIZJ3 = LIZJ();
            Intrinsics.checkNotNull(strLJFF);
            fpsMonitorLIZJ3.putExtra("pre_video", strLJFF);
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeOptService.class, false);
        if (serviceFromMap != null) {
            iCommercializeOptServiceLIZ = (ICommercializeOptService) serviceFromMap;
        } else {
            iCommercializeOptServiceLIZ = CommercializeOptImpl.LIZ();
        }
        JSONObject adFpsMonitorInfo = iCommercializeOptServiceLIZ.getAdFpsMonitorInfo(aweme);
        if (adFpsMonitorInfo != null) {
            LIZJ().LIZ(adFpsMonitorInfo, "ad_info");
        }
    }

    public static Aweme LIZIZ(AbstractFeedAdapter abstractFeedAdapter, boolean z, int i, int i2) {
        int i3;
        if (z) {
            i3 = i + i2;
        } else {
            i3 = i - i2;
        }
        if (i3 >= 0 && i3 < abstractFeedAdapter.getCount()) {
            return abstractFeedAdapter.getItem(i3);
        }
        return null;
    }
}
