package com.ss.android.ugc.aweme.lancet;

import X.C0HAE;
import X.C441980HEr;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class LowMemoryOptLancet {
    public int requestAudioFocus(AudioFocusRequest audioFocusRequest) {
        C441980HEr c441980HEr = C0HAE.LJ;
        if (c441980HEr != null) {
            c441980HEr.b = 0;
        }
        return ((Integer) Origin.call()).intValue();
    }

    public int requestAudioFocus(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i, int i2) {
        C441980HEr c441980HEr = C0HAE.LJ;
        if (c441980HEr != null) {
            c441980HEr.b = 0;
        }
        return ((Integer) Origin.call()).intValue();
    }
}
