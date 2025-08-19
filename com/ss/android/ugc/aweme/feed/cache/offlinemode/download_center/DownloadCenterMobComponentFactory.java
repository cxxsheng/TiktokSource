package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center;

import X.C793202wZ;
import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DownloadCenterMobComponentFactory implements IBaseListFragmentComponentFactory {
    public static DownloadCenterMobComponentFactory LJJIIJ() {
        return new DownloadCenterMobComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownloadCenterMobComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DownloadCenterMobComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (TextUtils.equals(feedParam.getEventType(), "offline_mode")) {
            boolean z = C793202wZ.LIZ;
            if (C793202wZ.LIZ) {
                return true;
            }
            return false;
        }
        return false;
    }
}
