package com.ss.android.ugc.aweme.shortvideo.util.composer;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RecordComposerHelperKt {
    public static final void LIZ(Activity activity, Intent intent, Creation creation) {
        BizDataCompat bizDataCompat;
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (activity != null && intent != null) {
            IExternalService.Companion companion = IExternalService.Companion;
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService();
            if (creation.getFeatureConfigDraftModel() == null && creation.getFlowConfigDraftModel() == null) {
                IComposerService iComposerServiceComposerService2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService();
                CameraComposer camera = creation.getCamera();
                if (camera == null) {
                    camera = CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(710));
                }
                EditorComposer infiniEditor = creation.getInfiniEditor();
                PublishComposer publish = creation.getPublish();
                BizData bizData = creation.getBizData();
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                    bizDataCompat.setInitialIntent(intent);
                }
                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService2, activity, camera, infiniEditor, publish, bizData, creation.getDataConfig(), creation.getFeatureConfig(), null, null, creation.getCallback(), 256, null);
                return;
            }
            CameraComposer camera2 = creation.getCamera();
            if (camera2 == null) {
                camera2 = CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(709));
            }
            iComposerServiceComposerService.startCamera(activity, camera2, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfigDraftModel(), creation.getFlowConfigDraftModel(), creation.getAlbum(), creation.getCallback());
        }
    }
}
