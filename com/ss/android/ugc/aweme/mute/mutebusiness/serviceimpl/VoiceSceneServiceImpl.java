package com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl;

import X.InterfaceC2250071CvK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import com.ss.android.ugc.aweme.mute.mutecommon.VoiceSceneUtils;

/* loaded from: classes44.dex */
public final class VoiceSceneServiceImpl implements IVoiceSceneService {
    public static volatile VoiceSceneServiceImpl LIZIZ;
    public final /* synthetic */ VoiceSceneUtils LIZ = VoiceSceneUtils.LIZ;

    public static VoiceSceneServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (VoiceSceneServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new VoiceSceneServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IVoiceSceneService
    public final void LIZ(InterfaceC2250071CvK interfaceC2250071CvK) {
        this.LIZ.LIZ(interfaceC2250071CvK);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IVoiceSceneService
    public final void LIZIZ(InterfaceC2250071CvK interfaceC2250071CvK) {
        this.LIZ.LIZIZ(interfaceC2250071CvK);
    }

    public static IVoiceSceneService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVoiceSceneService.class, false);
        if (serviceFromMap != null) {
            return (IVoiceSceneService) serviceFromMap;
        }
        return LIZLLL();
    }
}
