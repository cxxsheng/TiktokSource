package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("record_album_icon_load_opti")
/* loaded from: classes9.dex */
public final class RecordAlbumIconLoadOpti {
    public static final RecordAlbumIconLoadOpti LIZ = new RecordAlbumIconLoadOpti();
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;

    static {
        ABManager.getInstance().getIntValue(true, "record_album_icon_load_opti", 31744, 0);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(327));
        LIZJ = LIZ(1);
        LIZLLL = LIZ(2);
        LJ = LIZ(4);
        LJFF = LIZ(8);
        LJI = LIZ(16);
        LJII = LIZ(32);
        LJIIIIZZ = LIZ(64);
    }

    @JvmStatic
    public static final boolean LIZ(int i) {
        LIZ.getClass();
        if ((i & ((Number) LIZIZ.getValue()).intValue()) != 0) {
            return true;
        }
        return false;
    }
}
