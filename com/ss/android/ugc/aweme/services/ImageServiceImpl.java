package com.ss.android.ugc.aweme.services;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.services.bean.FaceDetectResult;
import com.ss.android.ugc.aweme.services.external.IImageService;
import com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.services.utils.ImageFaceDetectHelper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.AdvancedSettingsEntry;
import com.ss.android.ugc.aweme.shortvideo.util.images.ImagesAdvanceSettingsManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImageServiceImpl implements IImageService {
    public static final Companion Companion = new Companion();
    public static final Lazy<ImageServiceImpl> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(234));
    public final Lazy localStorage$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(LivePhotoEditExperiments.DEFAULT));
    public final String userGuideShownKey = "user_guide_shown";

    public static final class Companion {
        public final ImageServiceImpl getINSTANCE() {
            return ImageServiceImpl.INSTANCE$delegate.getValue();
        }
    }

    private final Keva getLocalStorage() {
        return (Keva) this.localStorage$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public boolean shouldShowPublishImageUserGuide() {
        if (ABManager.getInstance().getBooleanValue(true, "images_mvp_enable_publish_guide", 31744, false)) {
            if ((!StringUtils.equal("MI 6", Build.MODEL) || SettingsManager.getInstance().getBooleanValue("support_MISIX_image_group", true)) && !getLocalStorage().getBoolean(this.userGuideShownKey, false)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public void setPublishImageGuideShown(boolean z) {
        getLocalStorage().storeBoolean(this.userGuideShownKey, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public List<FaceDetectResult> scanPictureFaceDetect(Bitmap bitmap, String str, String str2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return ImageFaceDetectHelper.INSTANCE.detectFace(bitmap, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public IImagesAdvanceSettingsManager createAdvanceSettingsManager(Context context, FragmentManager fragmentManager, BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(model, "model");
        return new ImagesAdvanceSettingsManager(context, fragmentManager, model, AdvancedSettingsEntry.EditPage);
    }
}
