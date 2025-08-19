package com.ss.android.ugc.aweme.lancet.player;

import X.InterfaceC20167513os;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import com.ss.android.ugc.aweme.mute.api.AudioFocusManageBugfixSwitchSettings;
import com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.AudioFocusManageServiceImpl;
import java.util.List;
import me.ele.lancet.base.Origin;

/* loaded from: classes16.dex */
public class MuteBusinessLancet {
    public final String TAG = "SDKAudioFocusLancet";

    public int requestFocus(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        List listLIZ = AudioFocusManageBugfixSwitchSettings.LIZ();
        if (listLIZ != null && listLIZ.contains("lynx")) {
            return ((Integer) Origin.call()).intValue();
        }
        IAudioFocusManageService iAudioFocusManageServiceLIZLLL = AudioFocusManageServiceImpl.LIZLLL();
        if (MuteModeService.LIZIZ.LJIJJLI() && !iAudioFocusManageServiceLIZLLL.LIZIZ(null)) {
            iAudioFocusManageServiceLIZLLL.LIZ("Lynx AudioFocusManager cannot request audio focus called by one business", new String[]{"a_log"});
            iAudioFocusManageServiceLIZLLL.LIZJ(null);
            return 1;
        }
        return ((Integer) Origin.call()).intValue();
    }

    public boolean requestAudioFocus(Context context, boolean z) {
        List listLIZ = AudioFocusManageBugfixSwitchSettings.LIZ();
        if (listLIZ != null && listLIZ.contains("live")) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        IAudioFocusManageService iAudioFocusManageServiceLIZLLL = AudioFocusManageServiceImpl.LIZLLL();
        if (MuteModeService.LIZIZ.LJIJJLI() && !iAudioFocusManageServiceLIZLLL.LIZIZ(null)) {
            iAudioFocusManageServiceLIZLLL.LIZJ(null);
            iAudioFocusManageServiceLIZLLL.LIZ("PlayerAudioFocusController cannot request audio focus called by one business", new String[]{"a_log"});
            return true;
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public void requestAudioFocus(Object obj, InterfaceC20167513os interfaceC20167513os, Handler handler) {
        List listLIZ = AudioFocusManageBugfixSwitchSettings.LIZ();
        if (listLIZ != null && listLIZ.contains("sim_player")) {
            Origin.callVoid();
            return;
        }
        IAudioFocusManageService iAudioFocusManageServiceLIZLLL = AudioFocusManageServiceImpl.LIZLLL();
        if (MuteModeService.LIZIZ.LJIJJLI() && !iAudioFocusManageServiceLIZLLL.LIZIZ(null)) {
            iAudioFocusManageServiceLIZLLL.LIZJ(new SimAudioFocusManagerRequestProxyCall(obj, interfaceC20167513os, handler));
            iAudioFocusManageServiceLIZLLL.LIZ("SimAudioFocusManager cannot request audio focus called by one business", new String[]{"a_log"});
        } else {
            Origin.callVoid();
        }
    }
}
