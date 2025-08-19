package com.ss.android.ugc.aweme.serviceimpl;

import android.content.Context;
import com.ss.android.ugc.aweme.services.IPublishEditService;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;

/* loaded from: classes12.dex */
public final class PublishEditServiceImpl implements IPublishEditService {
    public static volatile PublishEditServiceImpl LIZ;

    public static PublishEditServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PublishEditServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PublishEditServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IPublishEditService
    public final boolean isPublishEditActivity(Context context) {
        return context instanceof VEVideoPublishEditActivity;
    }
}
