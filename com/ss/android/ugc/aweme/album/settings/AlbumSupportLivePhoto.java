package com.ss.android.ugc.aweme.album.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("creative_tools_album_support_livephoto")
/* loaded from: classes11.dex */
public final class AlbumSupportLivePhoto {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(21));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(172));

    public static boolean LIZ() {
        boolean z;
        if ((((Number) LIZ.getValue()).intValue() & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        return z & IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().isDeviceSupportLivePhoto(null);
    }
}
