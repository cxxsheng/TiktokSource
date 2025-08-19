package com.ss.android.ugc.aweme.feed.component;

import X.InterfaceC1659530tB6;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendFeedAbilityComponentFactory implements IBaseListFragmentComponentFactory {
    public static RecommendFeedAbilityComponentFactory LJJIIJ() {
        return new RecommendFeedAbilityComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.component.RecommendFeedAbilityComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_START;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RecommendFeedAbilityComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMeetCondition ");
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") && !feedParam.isInFsMode() && (ActivityStack.getTopActivity() instanceof IMainActivity)) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        sb.append(feedParam.getEventType());
        sb.append(' ');
        sb.append(!feedParam.isInFsMode());
        sb.append(' ');
        log.d("CommonFeedAbility", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || feedParam.isInFsMode()) {
            return false;
        }
        return true;
    }
}
