package com.ss.android.ugc.aweme.video.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("publish_image_cache_file_exists_check_switch")
/* loaded from: classes44.dex */
public final class PublishImageCacheFileExistsCheckSwitch {
    public static final PublishImageCacheFileExistsCheckSwitch INSTANCE = new PublishImageCacheFileExistsCheckSwitch();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(695));

    public final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
