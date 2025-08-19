package com.ss.android.ugc.aweme.mix.service;

import X.AbstractC1353760lDv;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerActivity;

/* loaded from: classes28.dex */
public final class MixHelperService implements IMixHelperService {
    public static volatile MixHelperService LIZ;

    public static MixHelperService LIZJ() {
        if (LIZ == null) {
            synchronized (MixHelperService.class) {
                if (LIZ == null) {
                    LIZ = new MixHelperService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixHelperService
    public final boolean LIZ(Activity activity) {
        return activity instanceof CompilationInnerActivity;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixHelperService
    public final boolean LIZIZ(Fragment fragment) {
        return fragment instanceof AbstractC1353760lDv;
    }
}
