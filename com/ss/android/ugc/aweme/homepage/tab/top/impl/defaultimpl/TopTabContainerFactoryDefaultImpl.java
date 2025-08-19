package com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl;

import X.C2210071BVa;
import com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerFactory;
import com.ss.android.ugc.aweme.homepage.tab.top.PadMultiTabsContainer;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;

/* loaded from: classes42.dex */
public final class TopTabContainerFactoryDefaultImpl implements ITopTabContainerFactory {
    public static volatile TopTabContainerFactoryDefaultImpl LIZ;

    public static TopTabContainerFactoryDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (TopTabContainerFactoryDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new TopTabContainerFactoryDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerFactory
    public final C2210071BVa create() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return new C2210071BVa();
        }
        return new PadMultiTabsContainer();
    }
}
