package com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl;

import X.InterfaceC2250071CvK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lancet.player.SimAudioFocusManagerRequestProxyCall;
import com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService;
import com.ss.android.ugc.aweme.mute.mutecommon.AudioFocusUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class AudioFocusManageServiceImpl implements IAudioFocusManageService {
    public static volatile AudioFocusManageServiceImpl LIZIZ;
    public final /* synthetic */ AudioFocusUtils LIZ = AudioFocusUtils.LIZ;

    public static AudioFocusManageServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (AudioFocusManageServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AudioFocusManageServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService
    public final void LIZ(String msg, String[] channel) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ.LIZ(msg, channel);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService
    public final boolean LIZIZ(InterfaceC2250071CvK interfaceC2250071CvK) {
        return this.LIZ.LIZIZ(null);
    }

    public static IAudioFocusManageService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAudioFocusManageService.class, false);
        if (serviceFromMap != null) {
            return (IAudioFocusManageService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService
    public final void LIZJ(SimAudioFocusManagerRequestProxyCall simAudioFocusManagerRequestProxyCall) {
        this.LIZ.getClass();
        AudioFocusUtils.LIZJ = simAudioFocusManagerRequestProxyCall;
    }
}
