package com.ss.android.ugc.aweme.live.anchor;

import X.C2341141Gdp;
import X.C2341161Gdr;
import X.C406060FpJ;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

/* loaded from: classes48.dex */
public final class LifeAnchorDynamicIconManager {
    public static final /* synthetic */ int LJI = 0;
    public C406060FpJ LIZJ;
    public String LIZLLL;
    public int LJ;
    public final List<C2341141Gdp> LIZ = new ArrayList();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(436));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(BuildConfig.VERSION_CODE));

    public final void LIZIZ(C406060FpJ c406060FpJ) {
        String curUserId;
        IAccountUserService iAccountUserService = (IAccountUserService) this.LIZIZ.getValue();
        if (iAccountUserService == null || (curUserId = iAccountUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        if (c406060FpJ != null) {
            Keva repo = Keva.getRepo("live_local_life");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("localLifeIconAlienationAnimationPlayedRecond-");
            sb.append(curUserId);
            repo.storeString(StringBuilderCache.release(sb), GsonUtil.toJson(c406060FpJ));
        }
    }

    public final long LIZ(C2341161Gdr c2341161Gdr) {
        long jLongValue;
        Long lLIZIZ = c2341161Gdr.LIZIZ();
        if (lLIZIZ != null) {
            lLIZIZ.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (c2341161Gdr.LIZLLL() == 1) {
                ((Calendar) this.LJFF.getValue()).setTimeInMillis(jCurrentTimeMillis);
                int i = ((Calendar) this.LJFF.getValue()).get(11);
                int i2 = ((Calendar) this.LJFF.getValue()).get(12);
                jCurrentTimeMillis -= (((i * 60) + i2) * 60) + ((Calendar) this.LJFF.getValue()).get(13);
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = lLIZIZ.longValue();
            }
            return jCurrentTimeMillis + jLongValue;
        }
        return 0L;
    }
}
