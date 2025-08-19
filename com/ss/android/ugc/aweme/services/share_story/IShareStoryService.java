package com.ss.android.ugc.aweme.services.share_story;

import com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService;
import com.ss.android.ugc.aweme.services.share_story.services.IPublishNetService;
import com.ss.android.ugc.aweme.services.share_story.services.IShareStoryMobService;

/* loaded from: classes5.dex */
public interface IShareStoryService {
    IDynamicLayoutService dynamicLayoutService();

    IShareStoryMobService mobLogService();

    IPublishNetService publishNetService();
}
