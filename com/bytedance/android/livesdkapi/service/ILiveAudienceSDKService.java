package com.bytedance.android.livesdkapi.service;

import X.C282550Ava;
import X.InterfaceC273900Ahd;
import X.InterfaceC282640Avj;
import X.InterfaceC927350a8A;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.ArrayList;
import java.util.List;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.AudienceSDKServiceImpl")
/* loaded from: classes52.dex */
public interface ILiveAudienceSDKService extends IService {
    InterfaceC927350a8A createLiveDistributionController(boolean z, C282550Ava c282550Ava);

    InterfaceC273900Ahd createLivePlayFragment(Bundle bundle);

    InterfaceC282640Avj createLiveRoomFragment(long j, Bundle bundle);

    List<Class<?>> needPreLoadingClasses();

    /* renamed from: com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static List $default$needPreLoadingClasses(ILiveAudienceSDKService iLiveAudienceSDKService) {
            return new ArrayList();
        }
    }
}
