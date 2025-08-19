package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "live_audience_list_opt_type")
/* loaded from: classes.dex */
public final class LiveAudienceListOpt {

    @Group(isDefault = true, value = "对照组 iOS有缓存 Android无缓存")
    public static final int NORMAL = 0;

    @Group("图片+主文档压缩+codecache")
    public static final int V1 = 1;

    @Group("图片+主文档压缩+codecache、Latch")
    public static final int V2 = 2;

    @Group("图片+主文档压缩+codecache、Latch 首屏直出（无骨架屏）")
    public static final int V3 = 3;

    @Group("图片+主文档压缩+codecache、Latch 首屏直出（有骨架屏）")
    public static final int V4 = 4;
    public static final LiveAudienceListOpt INSTANCE = new LiveAudienceListOpt();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LiveAudienceListOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LiveAudienceListOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(false, "live_audience_list_opt_type", 31744, 0));
        }
    });

    public final int type() {
        return getValue();
    }

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
