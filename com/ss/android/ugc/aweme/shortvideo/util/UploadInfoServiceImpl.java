package com.ss.android.ugc.aweme.shortvideo.util;

import com.ss.android.ugc.aweme.shortvideo.edit.IUploadInfoService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadInfoServiceImpl implements IUploadInfoService {
    public static volatile UploadInfoServiceImpl LIZ;

    public static UploadInfoServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (UploadInfoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UploadInfoServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.IUploadInfoService
    public final String LIZIZ(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        return UploadInfoHelper.LJIILJJIL(editModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.IUploadInfoService
    public final String LIZ(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return UploadInfoHelper.LJIILL(creationData, z);
    }
}
