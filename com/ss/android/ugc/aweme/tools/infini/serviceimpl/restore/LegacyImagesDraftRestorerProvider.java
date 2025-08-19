package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import X.C751770TUe;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LegacyImagesDraftRestorerProvider implements IDraftRestorerProvider {
    public static LegacyImagesDraftRestorerProvider LIZJ() {
        return new LegacyImagesDraftRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "LegacyImagesDraftRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new LegacyImagesDraftRestorer(params);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final boolean LIZIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.LIZIZ.LLJILLL() && params.LIZIZ.LLJILJILJ() && C751770TUe.LIZ(params)) {
            return true;
        }
        return false;
    }
}
