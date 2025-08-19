package com.ss.android.ugc.aweme.search.api.hubble;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class DefaultNewStyleServiceImpl implements IHubbleNewStyleService {
    public static DefaultNewStyleServiceImpl LIZLLL() {
        return new DefaultNewStyleServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.search.api.hubble.IHubbleNewStyleService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.search.api.hubble.IHubbleNewStyleService
    public final void LIZIZ() {
    }

    public static IHubbleNewStyleService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHubbleNewStyleService.class, false);
        if (serviceFromMap != null) {
            return (IHubbleNewStyleService) serviceFromMap;
        }
        return new DefaultNewStyleServiceImpl();
    }
}
