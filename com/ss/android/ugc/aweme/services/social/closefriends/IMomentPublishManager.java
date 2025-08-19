package com.ss.android.ugc.aweme.services.social.closefriends;

import android.content.Context;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes5.dex */
public interface IMomentPublishManager {
    void commitRetryTask(Context context, IMomentPublishModel iMomentPublishModel);

    boolean deletePendingTask(IMomentPublishModel iMomentPublishModel);

    Observable<IPublishStateChangeEvent> getOnPublishStateChangeEvent();

    MomentPublishState getTaskState(IMomentPublishModel iMomentPublishModel);

    boolean isTaskRunning(IMomentPublishModel iMomentPublishModel);

    Observable<List<IMomentPublishModel>> loadDraft(boolean z);

    Observable<IPublishStateChangeEvent> observePublishFail();

    Observable<IMomentPublishModel> observePublishFakeSuccess();

    Observable<IPublishStateChangeEvent> observePublishSuccess();

    public static final class DefaultImpls {
        public static /* synthetic */ Observable loadDraft$default(IMomentPublishManager iMomentPublishManager, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                return iMomentPublishManager.loadDraft(z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadDraft");
        }
    }
}
