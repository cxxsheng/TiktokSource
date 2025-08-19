package com.ss.android.ugc.aweme.cache.processor.factory;

import X.C1241140iIH;
import X.C1GEA;
import X.C1GEP;
import X.C2333011GDw;
import X.InterfaceC2333021GDx;
import com.ss.android.ugc.aweme.cache.store.FileDataDepository;
import com.ss.android.ugc.aweme.exp.FeedDisasterRecoveryExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class DisasterFactoryCreator {
    public final Set<String> LIZ = new LinkedHashSet();
    public final C1GEP LIZIZ = new C1GEA() { // from class: X.1GEP
        public final AtomicBoolean LIZ = new AtomicBoolean(false);

        @Override // X.C1GEA
        public final void unlock() {
            this.LIZ.compareAndSet(true, false);
        }

        @Override // X.C1GEA
        public final boolean lock() {
            return this.LIZ.compareAndSet(false, true);
        }
    };
    public final FileDataDepository LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GEP] */
    public DisasterFactoryCreator() {
        C1241140iIH c1241140iIH = new C1241140iIH(FeedDisasterRecoveryExperiment.LIZLLL * 60 * 60 * 1000);
        this.LIZJ = new FileDataDepository("disaster", c1241140iIH, c1241140iIH, false, false, 100, 48);
    }

    public final List<InterfaceC2333021GDx> LIZ() {
        C2333011GDw c2333011GDw = new C2333011GDw("disaster:clearById", new ALambdaS881S0100000_50(this, NitaOptAB.OPEN_ALL));
        C2333011GDw.LIZIZ(c2333011GDw, "videoPlay:removeDup");
        C2333011GDw.LIZIZ(c2333011GDw, "safeCheck:clearById");
        C2333011GDw c2333011GDw2 = new C2333011GDw("disaster:clearAll", new ALambdaS881S0100000_50(this, 128));
        C2333011GDw.LIZIZ(c2333011GDw2, "userChange:clearAll");
        C2333011GDw c2333011GDw3 = new C2333011GDw("disaster:availableIds", new ALambdaS881S0100000_50(this, 130));
        C2333011GDw.LIZIZ(c2333011GDw3, "safeCheck:availableIds");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C2333011GDw[]{new C2333011GDw("disaster:loadCache", new ALambdaS881S0100000_50(this, 125)), new C2333011GDw("disaster:update", new ALambdaS881S0100000_50(this, 126)), c2333011GDw, c2333011GDw2, new C2333011GDw("background:clearAll", new ALambdaS881S0100000_50(this, 129)), c2333011GDw3});
    }
}
