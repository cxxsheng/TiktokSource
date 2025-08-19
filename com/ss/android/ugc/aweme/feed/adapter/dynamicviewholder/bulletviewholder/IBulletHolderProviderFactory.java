package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder;

import X.C1677340tdp;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import android.os.Bundle;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* loaded from: classes28.dex */
public interface IBulletHolderProviderFactory {
    C1677340tdp LIZ();

    Map LIZIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6);

    int LIZJ(Aweme aweme);

    String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6);

    boolean LJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6);

    String LJFF();

    Boolean LJI(HunterContext hunterContext, HunterContext hunterContext2);

    boolean LJII();

    boolean LJIIIIZZ(Aweme aweme);

    HunterCachePool LJIIIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6);

    Map LJIIJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6);

    void LJIIJJI();

    String LJIIL(Aweme aweme);

    InterfaceC1677110tdS LJIILIIL();

    void LJIILJJIL();

    Bundle LJIILL(Aweme aweme);

    int getAwemeType();

    InterfaceC1653600t1X getCallback();

    void getScene();
}
