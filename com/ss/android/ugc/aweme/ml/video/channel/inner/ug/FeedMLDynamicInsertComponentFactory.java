package com.ss.android.ugc.aweme.ml.video.channel.inner.ug;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedMLDynamicInsertComponentFactory implements IBaseListFragmentComponentFactory {
    public static FeedMLDynamicInsertComponentFactory LJJIIJ() {
        return new FeedMLDynamicInsertComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.ml.video.channel.inner.ug.FeedMLDynamicInsertComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MLVInnerUgDynamicInsertComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        MLLocalForceInsertExp.LIZ.getClass();
        if (MLLocalForceInsertExp.LIZ() && feedParam.enableMLChannelBackInsert()) {
            return true;
        }
        return false;
    }
}
