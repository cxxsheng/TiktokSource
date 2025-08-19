package com.ss.android.ugc.aweme.services.external;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.services.bean.FaceDetectResult;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.List;

/* loaded from: classes5.dex */
public interface IImageService {

    public static final class DefaultImpls {
    }

    IImagesAdvanceSettingsManager createAdvanceSettingsManager(Context context, FragmentManager fragmentManager, BaseShortVideoContext baseShortVideoContext);

    List<FaceDetectResult> scanPictureFaceDetect(Bitmap bitmap, String str, String str2);

    void setPublishImageGuideShown(boolean z);

    boolean shouldShowPublishImageUserGuide();
}
