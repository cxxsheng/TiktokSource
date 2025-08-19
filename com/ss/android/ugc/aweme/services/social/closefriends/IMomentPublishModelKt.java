package com.ss.android.ugc.aweme.services.social.closefriends;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class IMomentPublishModelKt {
    public static final String backFilePath(IMomentPublishModel iMomentPublishModel) {
        Intrinsics.checkNotNullParameter(iMomentPublishModel, "<this>");
        if (iMomentPublishModel.getCameraFacing().isBack()) {
            return iMomentPublishModel.getFilePath();
        }
        return iMomentPublishModel.getFilePathSecondary();
    }

    public static final String frontFilePath(IMomentPublishModel iMomentPublishModel) {
        Intrinsics.checkNotNullParameter(iMomentPublishModel, "<this>");
        if (iMomentPublishModel.getCameraFacing().isBack()) {
            return iMomentPublishModel.getFilePathSecondary();
        }
        return iMomentPublishModel.getFilePath();
    }
}
