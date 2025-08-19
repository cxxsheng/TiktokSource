package com.tt.miniapp.feedback;

import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class FeedbackService extends ContextService<BdpAppContext> {
    public abstract Intent createFeedBackActivityIntent(Context context);

    public abstract boolean getFeedbackLogSwitch();

    public abstract boolean isReportOpen();

    public abstract void setFeedbackLogSwitch(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
