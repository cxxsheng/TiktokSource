package com.ss.android.ugc.aweme.effect;

import X.C1I0N;
import X.C1I0P;

/* loaded from: classes49.dex */
public final class EditEffectPreferences_CukaieClosetAdapter extends C1I0P implements EditEffectPreferences {
    public EditEffectPreferences_CukaieClosetAdapter(C1I0N c1i0n) {
        super(c1i0n);
    }

    @Override // com.ss.android.ugc.aweme.effect.EditEffectPreferences
    public int getResourceVersion(int i) {
        return getStore().getInt("fallback_resource_version", i);
    }

    @Override // com.ss.android.ugc.aweme.effect.EditEffectPreferences
    public void setResourceVersion(int i) {
        getStore().saveInt("fallback_resource_version", i);
    }
}
