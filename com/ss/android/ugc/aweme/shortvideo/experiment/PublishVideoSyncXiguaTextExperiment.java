package com.ss.android.ugc.aweme.shortvideo.experiment;

import X.C0T9G;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("publish_main_video_sync_config_dx")
/* loaded from: classes11.dex */
public final class PublishVideoSyncXiguaTextExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C0T9G LIZ = new C0T9G("发布至今日头条", "及今日头条系列产品懂车帝、幸福里等。节假日等高峰时段，同步可能会有延迟。", "作品将同时发布到今日头条，抖音内的部分操作（如删除、开启私密账号等）将不会在今日头条生效。", "作品将同时发布到今日头条，抖音内的部分操作（如删除、修改权限、开启私密账号等）将不会在今日头条生效。");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS316S0000000_18.get$arr$(433));
}
