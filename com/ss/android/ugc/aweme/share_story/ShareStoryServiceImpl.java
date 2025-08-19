package com.ss.android.ugc.aweme.share_story;

import X.C0LAB;
import X.C0U08;
import X.C430030Gms;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService;
import com.ss.android.ugc.aweme.services.share_story.services.IPublishNetService;
import com.ss.android.ugc.aweme.services.share_story.services.IShareStoryMobService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class ShareStoryServiceImpl implements IShareStoryService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(415));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(416));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(556));

    @Override // com.ss.android.ugc.aweme.services.share_story.IShareStoryService
    public final IDynamicLayoutService dynamicLayoutService() {
        return (C0U08) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.IShareStoryService
    public final IShareStoryMobService mobLogService() {
        return (C430030Gms) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.IShareStoryService
    public final IPublishNetService publishNetService() {
        return (C0LAB) this.LIZIZ.getValue();
    }
}
