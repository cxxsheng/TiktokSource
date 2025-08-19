package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("im_camera_album_sp_lp_opt_key")
/* loaded from: classes33.dex */
public final class ImAlbumSupportLivePhotoExperiment {

    @Group("线上")
    public static final int DEFAULT = 0;
    public static final ImAlbumSupportLivePhotoExperiment INSTANCE = new ImAlbumSupportLivePhotoExperiment();

    @Group(isDefault = true, value = "支持")
    public static final int V1 = 1;
    public static final Lazy isOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(663));

    public final boolean isOpt() {
        return ((Boolean) isOpt$delegate.getValue()).booleanValue();
    }
}
