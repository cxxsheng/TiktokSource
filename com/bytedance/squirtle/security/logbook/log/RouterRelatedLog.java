package com.bytedance.squirtle.security.logbook.log;

import X.AnonymousClass0268;
import X.C447801hx;
import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RouterRelatedLog extends AnonymousClass0268<RouterRelatedLog> {
    public final Set<TrafficType> LJFF;
    public final Map<String, Set<String>> LJI;
    public final Set<String> LJII;
    public final Set<String> LJIIIIZZ;
    public final Map<String, Set<String>> LJIIIZ;
    public int LJIIJ;
    public final String LJIIJJI;

    public RouterRelatedLog() {
        throw null;
    }

    /* loaded from: classes21.dex */
    public enum TrafficType {
        Web("Web"),
        Internal("Router"),
        External("Deeplink"),
        Empty("");

        public final String desc;

        public final String getDesc() {
            return this.desc;
        }

        TrafficType(String str) {
            this.desc = str;
        }
    }

    @Override // X.AnonymousClass0268
    public final boolean LIZ(AnonymousClass0268 anonymousClass0268) {
        if (Intrinsics.areEqual(this.LJ, anonymousClass0268.LJ) && this.LIZJ == anonymousClass0268.LIZJ) {
            return true;
        }
        return false;
    }

    @Override // X.AnonymousClass0268
    public final void LIZIZ(AnonymousClass0268 anonymousClass0268) {
        RouterRelatedLog routerRelatedLog = (RouterRelatedLog) anonymousClass0268;
        this.LJFF.addAll(routerRelatedLog.LJFF);
        this.LJIIIIZZ.addAll(routerRelatedLog.LJIIIIZZ);
        this.LJII.addAll(routerRelatedLog.LJII);
        C447801hx.LIZIZ(this.LJI, routerRelatedLog.LJI);
        C447801hx.LIZIZ(this.LJIIIZ, routerRelatedLog.LJIIIZ);
        this.LJIIJ = Math.max(this.LJIIJ, routerRelatedLog.LJIIJ);
    }

    public RouterRelatedLog(String str, Uri uri, String str2, long j, long j2, TrafficType trafficType, String str3, Map map, String str4) {
        super(str, j, j2, uri, str2);
        this.LJIIIZ = map;
        this.LJIIJ = -1;
        this.LJIIJJI = str4;
        this.LJFF = SetsKt__SetsKt.mutableSetOf(trafficType);
        this.LJI = new LinkedHashMap();
        this.LJII = SetsKt__SetsKt.mutableSetOf(str3);
        this.LJIIIIZZ = new LinkedHashSet();
    }
}
