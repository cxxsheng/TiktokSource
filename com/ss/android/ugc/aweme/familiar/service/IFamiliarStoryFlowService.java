package com.ss.android.ugc.aweme.familiar.service;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes33.dex */
public interface IFamiliarStoryFlowService {
    void forceSyncFocusItem();

    String getAnchoredPlayAid();

    DuxPopupNotice getPublishSnackBar(Context context, Aweme aweme);

    String getStoryFlowDetailCommentHint(FragmentActivity fragmentActivity);

    boolean isNewStoryFlowEnable();

    boolean isStoryFlowDetailPage(FragmentActivity fragmentActivity);

    void putInteractiveInfoInDisk(String str, InteractiveInfo interactiveInfo);

    String storyFlowDetailPageMob(FragmentActivity fragmentActivity, Boolean bool);

    boolean storyFlowPageMob(FragmentActivity fragmentActivity, Boolean bool);
}
