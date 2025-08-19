package com.ss.android.ugc.aweme.teen.launch;

import X.C1305680jyN;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenLaunchSession {
    public static int LJIIIZ;
    public static boolean LJIIJ;
    public final boolean LIZ;
    public final long LIZIZ = System.currentTimeMillis();
    public TeenLaunchType LIZJ = TeenLaunchType.COLD;
    public long LIZLLL = -1;
    public long LJ = -1;
    public final HashMap<String, C1305680jyN> LJFF = new HashMap<>();
    public final HashMap<String, Long> LJI = new HashMap<>();
    public final HashMap<String, Object> LJII = new HashMap<>();
    public long LJIIIIZZ = -1;

    public final boolean isChange() {
        return this.LIZ;
    }

    public final Object LIZIZ() {
        return this.LJII.get("recommend_type");
    }

    public final C1305680jyN LIZLLL(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        return this.LJFF.get(sectionName);
    }

    public final long LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l = this.LJI.get(key);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public TeenLaunchSession(boolean z) {
        this.LIZ = z;
    }

    public final void LIZ(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJII.put(key, value);
    }
}
