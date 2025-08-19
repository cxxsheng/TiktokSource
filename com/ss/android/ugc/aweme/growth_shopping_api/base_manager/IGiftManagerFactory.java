package com.ss.android.ugc.aweme.growth_shopping_api.base_manager;

import X.C2414451JXc;
import X.InterfaceC2414441JXb;

/* loaded from: classes50.dex */
public interface IGiftManagerFactory {
    InterfaceC2414441JXb createGiftManager(C2414451JXc c2414451JXc, String str);

    InterfaceC2414441JXb createInnerGiftManager(String str);

    InterfaceC2414441JXb getGiftManagerImpl(String str);

    InterfaceC2414441JXb getInnerGiftManagerImpl();

    void removeInnerGiftManagerImpl();
}
