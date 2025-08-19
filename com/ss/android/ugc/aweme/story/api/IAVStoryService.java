package com.ss.android.ugc.aweme.story.api;

import X.C085P;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;

/* loaded from: classes45.dex */
public interface IAVStoryService {
    void cancelPublish(String str);

    MutableLiveData<Object> getPublishState();

    boolean isStoryPublishing(Context context);

    boolean isStoryRecording();

    void launchRecord(Context context, Intent intent);

    boolean processPublish(FragmentActivity fragmentActivity, Intent intent);

    void rePublishStory(FragmentActivity fragmentActivity, String str, C085P<Object> c085p);

    void reset();

    void startPublish(FragmentActivity fragmentActivity, Bundle bundle);

    void updatePublishStartTime(long j);

    void updateStoryActivityRemainTime();
}
