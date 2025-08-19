package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.external.ui.IAVDraftBoxService;
import com.ss.android.ugc.aweme.services.external.ui.IEditService;
import com.ss.android.ugc.aweme.services.external.ui.IPublishPageService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.IScanService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.ITestActivityService;

/* loaded from: classes22.dex */
public interface IUIService {
    IComposerService composerService();

    IAVDraftBoxService draftBoxService();

    IEditService editService();

    IPublishPageService publishService();

    IRecordService recordService();

    IScanService scanService();

    ITestActivityService schemaTestService();

    IStoryService storyService();
}
