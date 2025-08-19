package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.C1I0N;
import X.C1I0P;

/* loaded from: classes49.dex */
public final class AudioEffectPreferences_CukaieClosetAdapter extends C1I0P implements AudioEffectPreferences {
    public AudioEffectPreferences_CukaieClosetAdapter(C1I0N c1i0n) {
        super(c1i0n);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectPreferences
    public int getResourceVersion(int i) {
        return getStore().getInt("resource_version", i);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectPreferences
    public void setResourceVersion(int i) {
        getStore().saveInt("resource_version", i);
    }
}
