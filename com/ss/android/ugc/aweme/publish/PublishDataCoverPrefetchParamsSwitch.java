package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("publish_data_cover_prefetch_params_config")
/* loaded from: classes2.dex */
public final class PublishDataCoverPrefetchParamsSwitch {

    @Group(isDefault = true, value = "默认配置")
    public static final CoverPrefetchParams LIZ = new CoverPrefetchParams(0, 1, 80, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(454));

    public static CoverPrefetchParams LIZ() {
        return (CoverPrefetchParams) LIZIZ.getValue();
    }
}
