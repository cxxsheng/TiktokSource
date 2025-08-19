package com.ss.android.ugc.aweme.tools.draft.database.core;

import X.C0TSZ;
import X.C751410TSu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.api.IDraftSaveComponent;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.database.tables.DraftEntity;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.EcgTraceSpans;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftSaveComponent extends C0TSZ<DraftEntity> implements IDraftSaveComponent {
    public static final DraftSaveComponent LJFF = new DraftSaveComponent();

    public DraftSaveComponent() {
        super(DraftEntity.class);
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftSaveComponent
    public final boolean saveDraft(String primaryKey, Function1<? super AwemeDraft, Unit> data) {
        Intrinsics.checkNotNullParameter(primaryKey, "primaryKey");
        Intrinsics.checkNotNullParameter(data, "data");
        return ((Boolean) LIZLLL(new ALambdaS135S1100000_9(primaryKey, (String) data, (Function1<? super AwemeDraft, Unit>) 51))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftSaveComponent
    public final boolean saveDraft(AwemeDraft draft, DraftVisibility draftVisibility) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(draft, "draft");
        try {
            objCreateFailure = Boolean.valueOf(LJFF.LIZ(new ALambdaS491S0200000_18(draft, draftVisibility, 109)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.dra75", "sadr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            ((Boolean) objCreateFailure).booleanValue();
            C751410TSu.LIZ(draft);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EcgTraceSpans ecgTraceSpans = EcgTraceSpans.LIZ;
            String strLJJIJIIJI = draft.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            ecgTraceSpans.LIZJ(strLJJIJIIJI, "数据库v2", "保存", thM1869exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
