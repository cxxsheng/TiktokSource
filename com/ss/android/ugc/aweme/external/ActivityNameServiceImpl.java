package com.ss.android.ugc.aweme.external;

import android.app.Activity;
import com.ss.android.ugc.aweme.album.MvChoosePhotoActivity;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreateActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCCameraActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationCreateLoraActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraPortraitManageActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationMultiLoraChooseActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxActivity;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class ActivityNameServiceImpl implements IActivityNameService {
    public static final Lazy<ActivityNameServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(106));

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getAICreationCreateActivity() {
        return AICreationCreateActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getAICreationCreateLoraActivity() {
        return AICreationCreateLoraActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getAICreationLoraCameraActivity() {
        return AIGCCameraActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getAICreationLoraPortraitActivity() {
        return AICreationLoraPortraitManageActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getAICreationLoraPortraitSwitchPanelActivity() {
        return LoraMultiPortraitSwitchPanelActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getAICreationLoraUploadResultActivity() {
        return AICreationLoraUploadResultActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getAICreationMultiLoraChooseActivity() {
        return AICreationMultiLoraChooseActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getDraftBoxActivity() {
        return DraftBoxActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getImageEditActivityClass() {
        return ImageEditingActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getImagePublishActivityClass() {
        return ImagesPublishActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getInfiniEditActivity() {
        return InfiniEditActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getMvChoosePhotoActivityClass() {
        return MvChoosePhotoActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getMvDetailActivityClass() {
        return MvDetailActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getVideoEditActivityClass() {
        return VEVideoPublishEditActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getVideoPublishActivityClass() {
        return VideoPublishActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getVideoPublishPreviewActivityClass() {
        return VEVideoPublishPreviewActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getVideoRecordActivityClass() {
        return VideoRecordNewActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public final Class<? extends Activity> getVideoRecordPermissionActivityClass() {
        return VideoRecordPermissionActivity.class;
    }
}
