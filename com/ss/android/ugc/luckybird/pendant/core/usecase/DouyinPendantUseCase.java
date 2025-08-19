package com.ss.android.ugc.luckybird.pendant.core.usecase;

import X.AbstractC1136190fZ0;
import X.C1036203uf;
import X.C1135780fYL;
import X.C1135790fYM;
import X.C1137170faa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;

/* loaded from: classes19.dex */
public final class DouyinPendantUseCase extends AbstractC1136190fZ0 {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(575));

    public final boolean LIZ() {
        String str;
        Boolean boolLIZ;
        Map<String, Object> map;
        IncentivePendantPresenter.LIZ.getClass();
        boolean z = false;
        if (IncentivePendantPresenter.LJFF) {
            return false;
        }
        C1135790fYM.LIZIZ.activePendant(AFLambdaS383S0000000_25.get$arr$(624));
        C1135780fYL c1135780fYL = this.LIZIZ;
        Object obj = null;
        if (c1135780fYL != null && (map = c1135780fYL.LJFF) != null) {
            obj = map.get("dy_extra");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return false;
        }
        try {
            C1036203uf c1036203uf = (C1036203uf) GsonUtil.fromJson(str, C1036203uf.class);
            if (c1036203uf != null && (boolLIZ = c1036203uf.LIZ()) != null) {
                boolLIZ.booleanValue();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.use3.DouyinPendantUseCase", "beforePendantClick", "java/lang/Exception", ProfileManager.VERSION);
            C1137170faa.LIZ(4, "DouyinPendantUseCase", "exception:" + e);
            z = true;
        }
        return !z;
    }
}
