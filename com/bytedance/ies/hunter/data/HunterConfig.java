package com.bytedance.ies.hunter.data;

import X.C1678790tgA;
import X.C1EH0;
import X.InterfaceC2322921FpX;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public final class HunterConfig {
    public final Integer LIZ;
    public C1EH0 LIZIZ;
    public C1678790tgA LIZJ;
    public final HunterCachePool LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public int LJII;
    public InterfaceC2322921FpX LJIIIIZZ;
    public List<IHunterLifecycle> LJIIIZ;
    public List<? extends IHunterAbility> LJIIJ;
    public boolean LJIIJJI;
    public Lifecycle LJIIL;

    public HunterConfig() {
        this(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL);
    }

    public HunterConfig(Integer num, C1EH0 c1eh0, C1678790tgA c1678790tgA, HunterCachePool hunterCachePool, boolean z, String str, String str2, int i) {
        num = (i & 1) != 0 ? 0 : num;
        c1eh0 = (i & 2) != 0 ? null : c1eh0;
        c1678790tgA = (i & 4) != 0 ? null : c1678790tgA;
        hunterCachePool = (i & 8) != 0 ? null : hunterCachePool;
        z = (i & 16) != 0 ? false : z;
        str = (i & 32) != 0 ? null : str;
        str2 = (i & 64) != 0 ? null : str2;
        this.LIZ = num;
        this.LIZIZ = c1eh0;
        this.LIZJ = c1678790tgA;
        this.LIZLLL = hunterCachePool;
        this.LJ = z;
        this.LJFF = str;
        this.LJI = str2;
        this.LJIIIZ = new ArrayList();
    }
}
