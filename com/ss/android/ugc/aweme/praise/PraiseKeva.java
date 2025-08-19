package com.ss.android.ugc.aweme.praise;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PraiseKeva implements IPraiseKeva {
    public static volatile PraiseKeva LJIIIIZZ;
    public boolean LIZ;
    public final Keva LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF;
    public long LJI;
    public boolean LJII;

    public static PraiseKeva LJIILIIL() {
        if (LJIIIIZZ == null) {
            synchronized (PraiseKeva.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new PraiseKeva();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final boolean LIZJ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final long LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final long LJIIIZ() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final boolean LJIIJ() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final String LJIIJJI() {
        return this.LJFF;
    }

    public final String LJIILJJIL() {
        if (this.LIZ) {
            return "ACTIVE";
        }
        return "LIKE";
    }

    public static IPraiseKeva LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPraiseKeva.class, false);
        if (serviceFromMap != null) {
            return (IPraiseKeva) serviceFromMap;
        }
        return LJIILIIL();
    }

    public PraiseKeva() {
        Keva repo = Keva.getRepo("praise_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZIZ = repo;
        this.LJFF = "";
        LJI(repo.getLong("key_app_first_open_time", 0L));
        boolean z = repo.getBoolean("key_debug_open", false);
        this.LJII = z;
        repo.storeBoolean("key_debug_open", z);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final void LIZ(boolean z) {
        this.LIZLLL = z;
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIILJJIL());
        sb.append("key_is_clicked_feedback");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final void LJFF(boolean z) {
        this.LJ = z;
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIILJJIL());
        sb.append("key_is_clicked_submit");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final void LJI(long j) {
        if (this.LJI == 0) {
            this.LJI = j;
            this.LIZIZ.storeLong("key_app_first_open_time", j);
        }
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final void LJII(long j) {
        this.LIZJ = j;
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIILJJIL());
        sb.append("key_last_dialog_show_time");
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final void LIZIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJFF = value;
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIILJJIL());
        sb.append("key_last_show_version");
        keva.storeString(StringBuilderCache.release(sb), value);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseKeva
    public final void LJ(boolean z) {
        this.LIZ = z;
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIILJJIL());
        sb.append("key_last_dialog_show_time");
        LJII(keva.getLong(StringBuilderCache.release(sb), 0L));
        Keva keva2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LJIILJJIL());
        sb2.append("key_is_clicked_feedback");
        LIZ(keva2.getBoolean(StringBuilderCache.release(sb2), false));
        Keva keva3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LJIILJJIL());
        sb3.append("key_is_clicked_submit");
        LJFF(keva3.getBoolean(StringBuilderCache.release(sb3), false));
        Keva keva4 = this.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LJIILJJIL());
        sb4.append("key_last_show_version");
        String string = keva4.getString(StringBuilderCache.release(sb4), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZIZ(string);
    }
}
