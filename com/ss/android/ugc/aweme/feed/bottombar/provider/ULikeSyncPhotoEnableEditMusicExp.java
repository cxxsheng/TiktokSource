package com.ss.android.ugc.aweme.feed.bottombar.provider;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("ulike_photos_change_music_config")
/* loaded from: classes17.dex */
public final class ULikeSyncPhotoEnableEditMusicExp {
    public static final ULikeSyncPhotoEnableEditMusicExp LIZ = new ULikeSyncPhotoEnableEditMusicExp();

    @Group(isDefault = true, value = "线上样式")
    public static final ULikeSyncPhotoEnableEditMusicConfig LIZIZ = new ULikeSyncPhotoEnableEditMusicConfig(true, 3);
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;
    public static final int LJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(485));
        LIZJ = lazy;
        LIZLLL = ((ULikeSyncPhotoEnableEditMusicConfig) lazy.getValue()).getEnable();
        LJ = ((ULikeSyncPhotoEnableEditMusicConfig) lazy.getValue()).getMaxShowTimes();
    }
}
