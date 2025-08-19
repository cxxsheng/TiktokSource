package com.ss.android.ugc.aweme.filter.repository.internal.main;

import X.C1I0N;
import X.C1I0P;

/* loaded from: classes49.dex */
public final class AndroidResourceFilterBackupPreferences_CukaieClosetAdapter extends C1I0P implements AndroidResourceFilterBackupPreferences {
    public int getResourcesVersion() {
        return getStore().getInt("resources_version", 0);
    }

    public AndroidResourceFilterBackupPreferences_CukaieClosetAdapter(C1I0N c1i0n) {
        super(c1i0n);
    }

    public void setResourcesVersion(int i) {
        getStore().saveInt("resources_version", i);
    }
}
