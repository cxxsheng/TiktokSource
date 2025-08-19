package com.bytedance.live.livelink.kmp.impl.core.instance;

import X.C0P4K;
import X.C0P9S;
import X.C642450P1s;
import X.InterfaceC630700Ohl;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.live.livelink.kmp.api.IAndroidLiveLinkService;
import com.ss.avframework.livestreamv2.core.LiveCore;

/* loaded from: classes8.dex */
public final class AndroidLiveLinkService implements IAndroidLiveLinkService {
    public static final C0P4K Companion = new Object() { // from class: X.0P4K
    };

    public AndroidLiveLinkService() {
        ServiceManager.registerService(IAndroidLiveLinkService.class, this);
    }

    @Override // com.bytedance.live.livelink.kmp.api.IAndroidLiveLinkService
    public InterfaceC630700Ohl createInteractEngine(LiveCore liveCore) {
        C0P9S.LIZ("AndroidLiveLinkService", "createInteractEngine");
        return new C642450P1s(new LiveLinkService(), liveCore);
    }
}
