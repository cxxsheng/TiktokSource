package com.bytedance.android.sif.geckox;

import X.InterfaceC1542300q81;
import com.bytedance.android.sif.initializer.depend.global.ResourceLoadType;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GeckoXResourceLoadStrategy implements InterfaceC1542300q81 {
    public static final Lazy<GeckoXDepender> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(88));
    public final GeckoXDepender LIZ = LIZIZ.getValue();

    @Override // X.InterfaceC1542300q81
    public final ResourceLoadType getGeckoType() {
        return ResourceLoadType.GECKOX;
    }

    public final void LIZ(String geckoAccessKey, List<String> channelList) {
        Intrinsics.checkNotNullParameter(geckoAccessKey, "geckoAccessKey");
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        GeckoXDepender geckoXDepender = this.LIZ;
        Intrinsics.checkNotNull(geckoXDepender, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender");
        TaskConfig taskConfig = new TaskConfig(geckoAccessKey);
        taskConfig.setUseInteraction(1);
        taskConfig.setDynamic(2);
        geckoXDepender.geckoUpdateHighPriority(taskConfig, channelList);
    }
}
