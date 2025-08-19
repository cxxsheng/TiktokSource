package com.bytedance.bdp.app.miniapp.se.feedback;

import X.C0JEF;
import X.C489210J0i;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.feedback.FeedbackService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FeedbackServiceImpl extends FeedbackService {
    @Override // com.tt.miniapp.feedback.FeedbackService
    public boolean isReportOpen() {
        if (C489210J0i.LIZ == null) {
            C489210J0i.LIZIZ();
        }
        return C489210J0i.LIZ.LIZ;
    }

    @Override // com.tt.miniapp.feedback.FeedbackService
    public boolean getFeedbackLogSwitch() {
        return ((FeedbackLogHandler) getAppContext().getService(FeedbackLogHandler.class)).getSwitch();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }

    @Override // com.tt.miniapp.feedback.FeedbackService
    public void setFeedbackLogSwitch(boolean z) {
        ((FeedbackLogHandler) getAppContext().getService(FeedbackLogHandler.class)).setSwitchOn(z);
    }

    @Override // com.tt.miniapp.feedback.FeedbackService
    public Intent createFeedBackActivityIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentLIZ = C0JEF.LIZ(context, getAppContext(), true);
        Intrinsics.checkNotNullExpressionValue(intentLIZ, "createFeedBackIntent(context, appContext, true)");
        return intentLIZ;
    }
}
