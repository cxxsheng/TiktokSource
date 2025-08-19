package com.ss.android.ugc.aweme.tools.draft.service2;

import X.C426520GhD;
import X.C426540GhF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService;
import com.ss.android.ugc.aweme.services.external.draft.model.DeleteRequest;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.EcgTraceSpans;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftDeleteService implements IDraftDeleteService {
    public static final DraftDeleteService LIZ = new DraftDeleteService();

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService
    public final boolean cleanAll(DeleteRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService
    public final boolean clean(String primaryKey, DeleteRequest request) {
        Intrinsics.checkNotNullParameter(primaryKey, "primaryKey");
        Intrinsics.checkNotNullParameter(request, "request");
        AwemeDraft awemeDraftQueryDraft = DraftQueryComponent.LJFF.queryDraft(primaryKey);
        if (awemeDraftQueryDraft != null) {
            return LIZ.clean(awemeDraftQueryDraft, request);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService
    public final boolean clean(BriefAwemeDraft target, DeleteRequest request) {
        Object objCreateFailure;
        Object objLIZJ;
        Throwable thM1869exceptionOrNullimpl;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            C426540GhF c426540GhF = new C426540GhF(new C426520GhD(target, request.getDeleteFrom()));
            c426540GhF.LIZLLL("First. clean data in database", AFLambdaS305S0000000_9.get$arr$(679));
            c426540GhF.LIZLLL("Second. clean related resources", AFLambdaS305S0000000_9.get$arr$(680));
            objLIZJ = c426540GhF.LIZJ();
            Result.m1873isSuccessimpl(objLIZJ);
            thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.ser16.dra77", "cle1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (thM1869exceptionOrNullimpl == null) {
            objCreateFailure = Result.m1865boximpl(objLIZJ);
            Result.m1866constructorimpl(objCreateFailure);
            return Result.m1873isSuccessimpl(objCreateFailure);
        }
        EcgTraceSpans.LIZ.LIZJ(target.LIZIZ(), "数据库v2", "清理草稿", thM1869exceptionOrNullimpl);
        throw thM1869exceptionOrNullimpl;
    }
}
