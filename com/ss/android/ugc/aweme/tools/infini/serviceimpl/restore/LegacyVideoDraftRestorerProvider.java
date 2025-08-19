package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.C0GJR;
import X.C0GJT;
import X.C431970Gq0;
import X.C751770TUe;
import X.C751780TUf;
import com.ss.android.ugc.aweme.property.EnterInfiniSafeSwitch;
import com.ss.android.ugc.aweme.setting.EnableVideoOldDraftToInfiniEdit;
import com.ss.android.ugc.aweme.setting.LegacyDraftEnterInfiniConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ReportModel;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LegacyVideoDraftRestorerProvider implements IDraftRestorerProvider {
    public static LegacyVideoDraftRestorerProvider LIZJ() {
        return new LegacyVideoDraftRestorerProvider();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final String scene() {
        return "LegacyVideoDraftRestorerProvider";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final C0GJT LIZ(C0GJR params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new LegacyVideoDraftRestorer(params);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.draft.IDraftRestorerProvider
    public final boolean LIZIZ(C0GJR params) {
        String contentType;
        ReportModel report;
        Intrinsics.checkNotNullParameter(params, "params");
        if ((params.LIZJ.getRestoreFrom().getEditDraftFrom() == 21 || EnableVideoOldDraftToInfiniEdit.INSTANCE.isEnable()) && !params.LIZIZ.LLJILLL() && !params.LIZIZ.LLJILJILJ() && C751770TUe.LIZ(params) && ((!params.LIZIZ.LLJI() || (params.LIZIZ.LLJI() && (EnterInfiniSafeSwitch.LIZ() & 128) != 0)) && (!params.LIZIZ.LLJJJ() || (params.LIZIZ.LLJJJ() && LegacyDraftEnterInfiniConfig.INSTANCE.enableMv())))) {
            AwemeDraftModel awemeDraftModelLJJIJ = params.LIZIZ.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (report = awemeDraftModelLJJIJ.getReport()) != null) {
                contentType = report.getContentType();
            } else {
                contentType = null;
            }
            if (!Intrinsics.areEqual("share", contentType) && !LegacyDraftEnterInfiniConfig.INSTANCE.blockContentType(params.LIZIZ.LJJI())) {
                return true;
            }
        }
        if (params.LIZIZ.LLJILLL() || params.LIZIZ.LLJILJILJ()) {
            return false;
        }
        C431970Gq0.LIZ(params.LIZIZ, "conditionFilter not match!", C751780TUf.LIZIZ, AFLambdaS375S0000000_18.get$arr$(353));
        return false;
    }
}
