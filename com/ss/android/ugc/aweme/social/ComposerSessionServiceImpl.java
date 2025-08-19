package com.ss.android.ugc.aweme.social;

import X.C02ZG;
import X.C1IUS;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.services.composer.IComposerSessionService;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class ComposerSessionServiceImpl implements IComposerSessionService {
    public static volatile ComposerSessionServiceImpl LIZ;

    public static ComposerSessionServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ComposerSessionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ComposerSessionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSessionService
    public final void restoreUiConfigAsSessionReference(EditUiConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C1IUS.LIZ(config, null);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSessionService
    public final EditUiConfig getUiConfigDelegatedBySessionReference(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        EditUiConfigSessionReference editUiConfigSessionReference = (EditUiConfigSessionReference) C02ZG.LIZ(str, EditUiConfigSessionReference.class);
        if (!Intrinsics.areEqual(editUiConfigSessionReference.getSessionId(), str)) {
            return null;
        }
        return new EditUiConfigWrapper(editUiConfigSessionReference);
    }
}
