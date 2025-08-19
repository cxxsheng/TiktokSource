package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import X.C417460GIj;
import X.C751730TUa;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniDraftRestorerProvider implements IDraftRestorerProvider {
    public static InfiniDraftRestorerProvider LIZJ() {
        return new InfiniDraftRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "InfiniDraftRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C751730TUa(params);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final boolean LIZIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ.LLJILLL() && !CreationReviewerExtKt.LLLLZLL(params.LIZIZ) && !CreationReviewerExtKt.LLJLIL(params.LIZIZ) && params.LIZJ.getRestoreFrom().getEditDraftFrom() != 22 && !C417460GIj.LIZ(params.LIZIZ)) {
            return true;
        }
        return false;
    }
}
