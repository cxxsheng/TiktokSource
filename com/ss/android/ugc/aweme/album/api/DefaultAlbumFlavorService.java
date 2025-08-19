package com.ss.android.ugc.aweme.album.api;

import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultAlbumFlavorService implements IAlbumFlavorService {
    public static volatile DefaultAlbumFlavorService LIZ;

    public static DefaultAlbumFlavorService LJFF() {
        if (LIZ == null) {
            synchronized (DefaultAlbumFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultAlbumFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumFlavorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumFlavorService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumFlavorService
    public final void LIZLLL() {
    }

    public static IAlbumFlavorService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAlbumFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IAlbumFlavorService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumFlavorService
    public final boolean LIZIZ(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "default");
        return function0.invoke().booleanValue();
    }
}
