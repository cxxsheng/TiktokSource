package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt;

/* loaded from: classes45.dex */
public interface IBaseListFragmentComponentFactory extends IFeedExt {
    boolean LIZ(FeedParam feedParam);

    IFeedComponent LIZIZ(InterfaceC1659530tB6 interfaceC1659530tB6);

    ComponentCreateType createType();

    /* loaded from: classes12.dex */
    public static final class DefaultImpls {
        public static ComponentCreateType createType(IBaseListFragmentComponentFactory iBaseListFragmentComponentFactory) {
            return ComponentCreateType.BOOT_START;
        }
    }
}
