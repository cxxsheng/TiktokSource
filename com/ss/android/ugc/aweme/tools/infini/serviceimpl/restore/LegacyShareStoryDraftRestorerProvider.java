package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import X.C751770TUe;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ReportModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LegacyShareStoryDraftRestorerProvider implements IDraftRestorerProvider {
    public static LegacyShareStoryDraftRestorerProvider LIZJ() {
        return new LegacyShareStoryDraftRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "LegacyShareStoryDraftRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new LegacyShareStoryDraftRestorer(params);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final boolean LIZIZ(C0GJR params) {
        String contentType;
        ReportModel report;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.LIZIZ.LLJILLL()) {
            AwemeDraftModel awemeDraftModelLJJIJ = params.LIZIZ.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (report = awemeDraftModelLJJIJ.getReport()) != null) {
                contentType = report.getContentType();
            } else {
                contentType = null;
            }
            if (Intrinsics.areEqual("share", contentType) && C751770TUe.LIZ(params)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
