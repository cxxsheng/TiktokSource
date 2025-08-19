package com.ss.android.ugc.aweme.feed.cache.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("unconsumed_network_video_download_config")
/* loaded from: classes21.dex */
public final class UnconsumedVideoDownloadConfigExp {

    @Group(isDefault = true, value = "默认状态")
    public static final UnconsumedVideoDownloadConfig LIZ = new UnconsumedVideoDownloadConfig(false, false, 60000, 3, 4, 2, "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(826));

    public static UnconsumedVideoDownloadConfig LIZ() {
        return (UnconsumedVideoDownloadConfig) LIZIZ.getValue();
    }
}
