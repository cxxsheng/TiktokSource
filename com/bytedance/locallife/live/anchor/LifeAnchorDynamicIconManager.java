package com.bytedance.locallife.live.anchor;

import X.C2341131Gdo;
import X.C2341151Gdq;
import X.C406050FpI;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

/* loaded from: classes48.dex */
public final class LifeAnchorDynamicIconManager {
    public static final /* synthetic */ int LJFF = 0;
    public C406050FpI LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public final List<C2341131Gdo> LIZ = new ArrayList();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(140));

    public static void LIZIZ(C406050FpI c406050FpI) {
        String uid = HostServiceUtilsKt.LJI().getUid();
        if (c406050FpI != null) {
            Keva repo = Keva.getRepo("live_local_life");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("localLifeIconAlienationAnimationPlayedRecond-");
            sb.append(uid);
            repo.storeString(StringBuilderCache.release(sb), GsonProtectorUtils.toJson(LiveLifeSaaSUtil.LIZJ(), c406050FpI));
        }
    }

    public final long LIZ(C2341151Gdq c2341151Gdq) {
        long jLongValue;
        Long lLIZIZ = c2341151Gdq.LIZIZ();
        if (lLIZIZ != null) {
            lLIZIZ.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (c2341151Gdq.LIZLLL() == 1) {
                ((Calendar) this.LJ.getValue()).setTimeInMillis(jCurrentTimeMillis);
                int i = ((Calendar) this.LJ.getValue()).get(11);
                int i2 = ((Calendar) this.LJ.getValue()).get(12);
                jCurrentTimeMillis -= (((i * 60) + i2) * 60) + ((Calendar) this.LJ.getValue()).get(13);
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = lLIZIZ.longValue();
            }
            return jCurrentTimeMillis + jLongValue;
        }
        return 0L;
    }
}
