package com.ss.android.ugc.aweme.goldbooster.retain_dialog.impl;

import android.app.Activity;
import com.ss.android.ugc.aweme.goldbooster_api.retain_dialog.IRpRetainDialogStyleService;

/* loaded from: classes12.dex */
public final class RpRetainDialogStyleServiceDefaultImpl implements IRpRetainDialogStyleService {
    public static volatile RpRetainDialogStyleServiceDefaultImpl LIZ;

    public static RpRetainDialogStyleServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (RpRetainDialogStyleServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new RpRetainDialogStyleServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.retain_dialog.IRpRetainDialogStyleService
    public final void showNewInterceptDialog(Activity activity, int i) {
    }
}
