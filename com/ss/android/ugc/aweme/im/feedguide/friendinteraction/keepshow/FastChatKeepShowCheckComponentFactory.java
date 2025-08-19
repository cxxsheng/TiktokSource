package com.ss.android.ugc.aweme.im.feedguide.friendinteraction.keepshow;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FastChatKeepShowCheckComponentFactory implements IBaseListFragmentComponentFactory {
    public static FastChatKeepShowCheckComponentFactory LJJIIJ() {
        return new FastChatKeepShowCheckComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.im.feedguide.friendinteraction.keepshow.FastChatKeepShowCheckComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FastChatKeepShowCheckComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (IMFastChatKeepShowExp.LIZIZ() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") || Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar")) {
            return true;
        }
        return false;
    }
}
