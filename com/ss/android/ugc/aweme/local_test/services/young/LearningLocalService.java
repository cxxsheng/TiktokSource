package com.ss.android.ugc.aweme.local_test.services.young;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LearningLocalService implements ILearningLocalService {
    public static final LearningLocalService INSTANCE = new LearningLocalService();
    public final /* synthetic */ ILearningLocalService $$delegate_0 = (ILearningLocalService) ServiceManager.get().getService(ILearningLocalService.class);

    @Override // com.ss.android.ugc.aweme.local_test.services.young.ILearningLocalService
    public Object createFeedbackItem(Object obj, Context context, Aweme aweme) {
        return this.$$delegate_0.createFeedbackItem(obj, context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.young.ILearningLocalService
    public void feedback(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.feedback(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.young.ILearningLocalService
    public SheetAction getLearningFeedbackAction(Context context, Aweme aweme) {
        return this.$$delegate_0.getLearningFeedbackAction(context, aweme);
    }
}
