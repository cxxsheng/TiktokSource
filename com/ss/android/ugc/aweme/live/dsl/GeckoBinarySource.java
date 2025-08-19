package com.ss.android.ugc.aweme.live.dsl;

import X.InterfaceC2320781Fm5;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXTemplate;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GeckoBinarySource implements GXRegisterCenterApi.GXIExtensionTemplateSource {
    public static final Lazy<GeckoBinarySource> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(371));
    public final ConcurrentHashMap<String, GXTemplate> LIZ = new ConcurrentHashMap<>();
    public final List<InterfaceC2320781Fm5> LIZIZ = new ArrayList();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(372));

    @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionTemplateSource
    public final GXTemplate getTemplate(GXTemplateItem gxTemplateItem) {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        if (gxTemplateItem.getTemplateVersion().length() == 0) {
            gxTemplateItem.setTemplateVersion(LiveLocalLiveDSLSourceProvider.LIZJ());
        }
        ConcurrentHashMap<String, GXTemplate> concurrentHashMap = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(gxTemplateItem.getTemplateId());
        sb.append(gxTemplateItem.getTemplateVersion());
        return concurrentHashMap.get(StringBuilderCache.release(sb));
    }
}
