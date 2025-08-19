package com.ss.android.ugc.aweme.modeo;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ModeoImitDefaultImpl implements IModeoInit {
    @Override // com.ss.android.ugc.aweme.modeo.IModeoInit
    public final void LIZJ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.ss.android.ugc.aweme.modeo.IModeoInit
    public final MutableLiveData LIZ() {
        return new MutableLiveData(null);
    }

    @Override // com.ss.android.ugc.aweme.modeo.IModeoInit
    public final MutableLiveData LIZIZ() {
        return new MutableLiveData(null);
    }
}
