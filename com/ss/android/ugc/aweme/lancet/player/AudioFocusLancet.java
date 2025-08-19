package com.ss.android.ugc.aweme.lancet.player;

import X.C01VX;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class AudioFocusLancet {
    public int abandonAudioFocus(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        C01VX.LIZ().getSimAudioFocusManager().LIZJ(onAudioFocusChangeListener, null);
        return ((Integer) Origin.call()).intValue();
    }

    public int abandonAudioFocusRequest(AudioFocusRequest audioFocusRequest) {
        C01VX.LIZ().getSimAudioFocusManager().LIZJ(null, audioFocusRequest);
        return ((Integer) Origin.call()).intValue();
    }

    public int requestAudioFocus(AudioFocusRequest audioFocusRequest) {
        C01VX.LIZ().getSimAudioFocusManager().LIZ(null, audioFocusRequest);
        return ((Integer) Origin.call()).intValue();
    }

    public void setStreamVolume(int i, int i2, int i3) {
        C01VX.LIZ().getSimAudioFocusManager().LIZLLL(i, i2, i3);
        Origin.callVoid();
    }

    public int requestAudioFocus(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i, int i2) {
        C01VX.LIZ().getSimAudioFocusManager().LIZ(onAudioFocusChangeListener, null);
        MuteModeServiceImpl.LJJ().LJIILIIL(new String[]{"app_log"});
        return ((Integer) Origin.call()).intValue();
    }
}
