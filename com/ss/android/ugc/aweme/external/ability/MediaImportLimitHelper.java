package com.ss.android.ugc.aweme.external.ability;

import com.ss.android.ugc.aweme.album.AlbumImportConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class MediaImportLimitHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(131));
    public static final float LIZIZ = LIZ().getImageRatio();
    public static final int LIZJ = LIZ().getMaxItemCount();
    public static final int LIZLLL = LIZ().getMinItemCount();
    public static final boolean LJ = LIZ().getEnableImageRatio();
    public static final long LJFF = LIZ().getVideoMinDuration();
    public static final long LJI = LIZ().getVideoMaxDuration();

    public static AlbumImportConfig LIZ() {
        return (AlbumImportConfig) LIZ.getValue();
    }
}
