package com.ss.android.ugc.aweme.service.defaultimpl;

import android.app.Activity;
import com.ss.android.ugc.aweme.service.IDuoshanLoginService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DuoshanLoginServiceDefaultmpl implements IDuoshanLoginService {
    public static volatile DuoshanLoginServiceDefaultmpl LIZ;

    public static DuoshanLoginServiceDefaultmpl LIZJ() {
        if (LIZ == null) {
            synchronized (DuoshanLoginServiceDefaultmpl.class) {
                if (LIZ == null) {
                    LIZ = new DuoshanLoginServiceDefaultmpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanLoginService
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanLoginService
    public final void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
