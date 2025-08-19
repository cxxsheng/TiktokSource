package com.ss.android.ugc.aweme.services.publish;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.story.shootvideo.friends.model.KnowFriendList;

/* loaded from: classes42.dex */
public interface IPublishService {

    /* loaded from: classes11.dex */
    public interface OnGetRecoverDraftCallback {
        void onFail();

        void onSuccess(AwemeDraft awemeDraft);
    }

    public interface OnPublishCallback {
        void onStartPublish();

        void onStopPublish();
    }

    public interface profileLivePublishCallback {
        void onPublish(String str);
    }

    void cancelSynthetise(Context context);

    boolean checkIsAlreadyPublished(Context context);

    void getRecoverDraftIfHave(Context context, OnGetRecoverDraftCallback onGetRecoverDraftCallback);

    Class<? extends Service> getShortVideoPublishServiceClass();

    void hideUploadRecoverWindow(Context context, boolean z);

    boolean inPublishPage(Context context);

    boolean isPublishServiceRunning(Context context);

    boolean isVideoPublishPreviewActivity(Context context);

    boolean processPublish(FragmentActivity fragmentActivity, Intent intent);

    void publishFromDraft(FragmentActivity fragmentActivity, AwemeDraft awemeDraft);

    KnowFriendList queryKnowFriends(int i, int i2);

    void setUploadRecoverPath(String str);

    void showUploadRecoverIfNeed(boolean z, FragmentActivity fragmentActivity);

    void startPublish(FragmentActivity fragmentActivity, Bundle bundle);

    void uploadRecoverPopViewSetVisibility(boolean z);
}
