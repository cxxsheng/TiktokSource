package com.ss.android.ugc.aweme.services.closefriends;

import X.InterfaceC1404450mXg;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;

/* loaded from: classes24.dex */
public interface ICloseFriendsConvertor {
    Aweme convert2Aweme(InterfaceC1404450mXg interfaceC1404450mXg);

    IMomentPublishModel convert2MomentModel(AwemeDraft awemeDraft);

    IMomentPublishModel convert2StoryModel(AwemeDraft awemeDraft);
}
