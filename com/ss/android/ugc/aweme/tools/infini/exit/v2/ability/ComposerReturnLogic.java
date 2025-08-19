package com.ss.android.ugc.aweme.tools.infini.exit.v2.ability;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.ReCreateConfig;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class ComposerReturnLogic {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Activity activity, CreationData creationData, final Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        final Creation creation = creationData.getCreation();
        if (creation == null) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("composer return", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.ComposerReturnLogic$reopenComposerRecord$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                BizDataCompat bizDataCompat;
                ReCreateConfig reCreateCreationConfig;
                CameraComposer cameraComposerCamera;
                CameraComposerDraftModel cameraComposerDraftModel;
                InfiniEditorComposerDraftModel infiniEditorComposerDraftModel;
                PublishComposerDraftModel publishComposerDraftModel;
                AlbumComposerDraftModel albumComposerDraftModel;
                BizDataComposerDraftModel bizDataComposerDraftModel;
                DataConfigComposerDraftModel dataConfigComposerDraftModel;
                FeatureConfigDraftModel featureConfigDraftModel;
                String content;
                String content2;
                String content3;
                String content4;
                String content5;
                String content6;
                String content7;
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().recordService().setAllowCameraReopen(true);
                BizData bizData = creation.getBizData();
                FlowConfigDraftModel flowConfigDraftModel = null;
                String content8 = null;
                flowConfigDraftModel = null;
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (reCreateCreationConfig = bizDataCompat.getReCreateCreationConfig()) != null) {
                    String cameraConfigTag = reCreateCreationConfig.getCameraConfigTag();
                    IComposerService iComposerServiceComposerService = service.uiService().composerService();
                    if (cameraConfigTag != null) {
                        cameraComposerCamera = null;
                        CameraComposerDraftModel cameraComposerDraftModel2 = creation.getCameraComposerDraftModel();
                        if (cameraComposerDraftModel2 != null) {
                            content7 = cameraComposerDraftModel2.getContent();
                        } else {
                            content7 = null;
                        }
                        cameraComposerDraftModel = new CameraComposerDraftModel(cameraConfigTag, content7);
                    } else {
                        cameraComposerCamera = CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(877));
                        cameraComposerDraftModel = null;
                    }
                    String editConfigTag = reCreateCreationConfig.getEditConfigTag();
                    if (editConfigTag != null && !StringsKt__StringsKt.isBlank(editConfigTag)) {
                        InfiniEditorComposerDraftModel infiniEditorComposerDraftModel2 = creation.getInfiniEditorComposerDraftModel();
                        if (infiniEditorComposerDraftModel2 != null) {
                            content6 = infiniEditorComposerDraftModel2.getContent();
                        } else {
                            content6 = null;
                        }
                        infiniEditorComposerDraftModel = new InfiniEditorComposerDraftModel(editConfigTag, content6);
                    } else {
                        infiniEditorComposerDraftModel = null;
                    }
                    String publishConfigTag = reCreateCreationConfig.getPublishConfigTag();
                    if (publishConfigTag != null && !StringsKt__StringsKt.isBlank(publishConfigTag)) {
                        PublishComposerDraftModel publishComposerDraftModel2 = creation.getPublishComposerDraftModel();
                        if (publishComposerDraftModel2 != null) {
                            content5 = publishComposerDraftModel2.getContent();
                        } else {
                            content5 = null;
                        }
                        publishComposerDraftModel = new PublishComposerDraftModel(publishConfigTag, content5);
                    } else {
                        publishComposerDraftModel = null;
                    }
                    String albumConfigTag = reCreateCreationConfig.getAlbumConfigTag();
                    if (albumConfigTag != null && !StringsKt__StringsKt.isBlank(albumConfigTag)) {
                        AlbumComposerDraftModel albumComposerDraftModel2 = creation.getAlbumComposerDraftModel();
                        if (albumComposerDraftModel2 != null) {
                            content4 = albumComposerDraftModel2.getContent();
                        } else {
                            content4 = null;
                        }
                        albumComposerDraftModel = new AlbumComposerDraftModel(albumConfigTag, content4);
                    } else {
                        albumComposerDraftModel = null;
                    }
                    String bizDataConfigTag = reCreateCreationConfig.getBizDataConfigTag();
                    if (bizDataConfigTag != null && !StringsKt__StringsKt.isBlank(bizDataConfigTag)) {
                        BizDataComposerDraftModel bizDataComposerDraftModel2 = creation.getBizDataComposerDraftModel();
                        if (bizDataComposerDraftModel2 != null) {
                            content3 = bizDataComposerDraftModel2.getContent();
                        } else {
                            content3 = null;
                        }
                        bizDataComposerDraftModel = new BizDataComposerDraftModel(bizDataConfigTag, content3);
                    } else {
                        bizDataComposerDraftModel = null;
                    }
                    String dataConfigTag = reCreateCreationConfig.getDataConfigTag();
                    if (dataConfigTag != null && !StringsKt__StringsKt.isBlank(dataConfigTag)) {
                        DataConfigComposerDraftModel dataConfigComposerDraftModel2 = creation.getDataConfigComposerDraftModel();
                        if (dataConfigComposerDraftModel2 != null) {
                            content2 = dataConfigComposerDraftModel2.getContent();
                        } else {
                            content2 = null;
                        }
                        dataConfigComposerDraftModel = new DataConfigComposerDraftModel(dataConfigTag, content2);
                    } else {
                        dataConfigComposerDraftModel = null;
                    }
                    String featureConfigTag = reCreateCreationConfig.getFeatureConfigTag();
                    if (featureConfigTag != null && !StringsKt__StringsKt.isBlank(featureConfigTag)) {
                        FeatureConfigDraftModel featureConfigDraftModel2 = creation.getFeatureConfigDraftModel();
                        if (featureConfigDraftModel2 != null) {
                            content = featureConfigDraftModel2.getContent();
                        } else {
                            content = null;
                        }
                        featureConfigDraftModel = new FeatureConfigDraftModel(featureConfigTag, content);
                    } else {
                        featureConfigDraftModel = null;
                    }
                    String flowConfigTag = reCreateCreationConfig.getFlowConfigTag();
                    if (flowConfigTag != null && !StringsKt__StringsKt.isBlank(flowConfigTag)) {
                        FlowConfigDraftModel flowConfigDraftModel2 = creation.getFlowConfigDraftModel();
                        if (flowConfigDraftModel2 != null) {
                            content8 = flowConfigDraftModel2.getContent();
                        }
                        flowConfigDraftModel = new FlowConfigDraftModel(flowConfigTag, content8);
                    }
                    iComposerServiceComposerService.startCamera(activity, cameraComposerCamera, cameraComposerDraftModel, infiniEditorComposerDraftModel, publishComposerDraftModel, bizDataComposerDraftModel, dataConfigComposerDraftModel, featureConfigDraftModel, flowConfigDraftModel, albumComposerDraftModel, CreationDslKt.callback(new ALambdaS485S0200000_12(service, (AsyncAVService) function1, (Function1<? super Boolean, Unit>) 375)));
                    return;
                }
                IComposerService iComposerServiceComposerService2 = service.uiService().composerService();
                CameraComposer camera = creation.getCamera();
                if (camera == null) {
                    camera = CreationDslKt.camera(AFLambdaS365S0000000_12.get$arr$(876));
                }
                iComposerServiceComposerService2.startCamera(activity, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfigDraftModel(), creation.getFlowConfigDraftModel(), creation.getAlbum(), CreationDslKt.callback(new ALambdaS485S0200000_12(service, (AsyncAVService) function1, (Function1<? super Boolean, Unit>) 377)));
            }
        });
    }
}
