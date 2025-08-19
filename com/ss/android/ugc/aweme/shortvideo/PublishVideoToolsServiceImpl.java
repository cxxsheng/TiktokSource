package com.ss.android.ugc.aweme.shortvideo;

import X.C0T9W;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService;

/* loaded from: classes11.dex */
public final class PublishVideoToolsServiceImpl implements IPublishVideoToolsService {
    public static volatile PublishVideoToolsServiceImpl LIZ;

    public static PublishVideoToolsServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PublishVideoToolsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PublishVideoToolsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService
    public final boolean isPublishVideoExperOpen() {
        return C0T9W.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService
    public final boolean isPublishVideoExperOpenAll() {
        if (ABManager.getInstance().getIntValue(true, "publish_video_sync_xigua_step_2", 31744, 2) == 2) {
            return true;
        }
        return false;
    }
}
