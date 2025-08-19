package kotlin.jvm.internal;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS0S01100000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l10;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S01100000_12 aLambdaS0S01100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((EditorComposer) aLambdaS0S01100000_12.l9) == null && ((DataConfig) aLambdaS0S01100000_12.l5) == null) {
            execute.composerService().startCamera((Activity) aLambdaS0S01100000_12.l0, (CameraComposer) aLambdaS0S01100000_12.l4, (EditComposerCompat) aLambdaS0S01100000_12.l6, (PublishComposer) aLambdaS0S01100000_12.l10, (BizData) aLambdaS0S01100000_12.l2, (FeatureConfig) aLambdaS0S01100000_12.l7, (FlowConfig) aLambdaS0S01100000_12.l8, (AlbumComposer) aLambdaS0S01100000_12.l1, (Callback) aLambdaS0S01100000_12.l3);
        } else {
            execute.composerService().startCamera((Activity) aLambdaS0S01100000_12.l0, (CameraComposer) aLambdaS0S01100000_12.l4, (EditorComposer) aLambdaS0S01100000_12.l9, (PublishComposer) aLambdaS0S01100000_12.l10, (BizData) aLambdaS0S01100000_12.l2, (DataConfig) aLambdaS0S01100000_12.l5, (FeatureConfig) aLambdaS0S01100000_12.l7, (FlowConfig) aLambdaS0S01100000_12.l8, (AlbumComposer) aLambdaS0S01100000_12.l1, (Callback) aLambdaS0S01100000_12.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S01100000_12 aLambdaS0S01100000_12, Object obj) {
        String tag;
        EditorComposer editorComposer;
        String tag2;
        PublishComposer publishComposer;
        String tag3;
        BizData bizData;
        String tag4;
        DataConfig dataConfig;
        String tag5;
        FeatureConfig featureConfig;
        String tag6;
        FlowConfig flowConfig;
        String tag7;
        String tag8;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        CameraComposer cameraComposer = (CameraComposer) aLambdaS0S01100000_12.l3;
        AlbumComposer albumComposer = null;
        if (cameraComposer == null) {
            ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
            ComposerType.CameraType cameraType = ComposerType.CameraType.INSTANCE;
            CameraComposerDraftModel cameraComposerDraftModel = (CameraComposerDraftModel) aLambdaS0S01100000_12.l4;
            if (cameraComposerDraftModel != null) {
                tag8 = cameraComposerDraftModel.getTag();
            } else {
                tag8 = null;
            }
            Function1 function1FindConfigBuilder = composerServiceImpl.findConfigBuilder(cameraType, tag8);
            if (function1FindConfigBuilder != null) {
                cameraComposer = (CameraComposer) function1FindConfigBuilder.invoke((CameraComposerDraftModel) aLambdaS0S01100000_12.l4);
            } else {
                cameraComposer = null;
            }
        }
        creation.setCamera(cameraComposer);
        ComposerServiceImpl composerServiceImpl2 = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
        ComposerType.EditorType editorType = ComposerType.EditorType.INSTANCE;
        InfiniEditorComposerDraftModel infiniEditorComposerDraftModel = (InfiniEditorComposerDraftModel) aLambdaS0S01100000_12.l6;
        if (infiniEditorComposerDraftModel != null) {
            tag = infiniEditorComposerDraftModel.getTag();
        } else {
            tag = null;
        }
        Function1 function1FindConfigBuilder2 = composerServiceImpl2.findConfigBuilder(editorType, tag);
        if (function1FindConfigBuilder2 != null) {
            editorComposer = (EditorComposer) function1FindConfigBuilder2.invoke((InfiniEditorComposerDraftModel) aLambdaS0S01100000_12.l6);
        } else {
            editorComposer = null;
        }
        creation.setInfiniEditor(editorComposer);
        ComposerServiceImpl composerServiceImpl3 = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
        ComposerType.PublishType publishType = ComposerType.PublishType.INSTANCE;
        PublishComposerDraftModel publishComposerDraftModel = (PublishComposerDraftModel) aLambdaS0S01100000_12.l9;
        if (publishComposerDraftModel != null) {
            tag2 = publishComposerDraftModel.getTag();
        } else {
            tag2 = null;
        }
        Function1 function1FindConfigBuilder3 = composerServiceImpl3.findConfigBuilder(publishType, tag2);
        if (function1FindConfigBuilder3 != null) {
            publishComposer = (PublishComposer) function1FindConfigBuilder3.invoke((PublishComposerDraftModel) aLambdaS0S01100000_12.l9);
        } else {
            publishComposer = null;
        }
        creation.setPublish(publishComposer);
        ComposerServiceImpl composerServiceImpl4 = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
        ComposerType.BizDataType bizDataType = ComposerType.BizDataType.INSTANCE;
        BizDataComposerDraftModel bizDataComposerDraftModel = (BizDataComposerDraftModel) aLambdaS0S01100000_12.l1;
        if (bizDataComposerDraftModel != null) {
            tag3 = bizDataComposerDraftModel.getTag();
        } else {
            tag3 = null;
        }
        Function1 function1FindConfigBuilder4 = composerServiceImpl4.findConfigBuilder(bizDataType, tag3);
        if (function1FindConfigBuilder4 != null) {
            bizData = (BizData) function1FindConfigBuilder4.invoke((BizDataComposerDraftModel) aLambdaS0S01100000_12.l1);
        } else {
            bizData = null;
        }
        creation.setBizData(bizData);
        ComposerServiceImpl composerServiceImpl5 = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
        ComposerType.DataConfigType dataConfigType = ComposerType.DataConfigType.INSTANCE;
        DataConfigComposerDraftModel dataConfigComposerDraftModel = (DataConfigComposerDraftModel) aLambdaS0S01100000_12.l5;
        if (dataConfigComposerDraftModel != null) {
            tag4 = dataConfigComposerDraftModel.getTag();
        } else {
            tag4 = null;
        }
        Function1 function1FindConfigBuilder5 = composerServiceImpl5.findConfigBuilder(dataConfigType, tag4);
        if (function1FindConfigBuilder5 != null) {
            dataConfig = (DataConfig) function1FindConfigBuilder5.invoke((DataConfigComposerDraftModel) aLambdaS0S01100000_12.l5);
        } else {
            dataConfig = null;
        }
        creation.setDataConfig(dataConfig);
        creation.setCallback((Callback) aLambdaS0S01100000_12.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(728)));
        ComposerServiceImpl composerServiceImpl6 = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
        ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
        FeatureConfigDraftModel featureConfigDraftModel = (FeatureConfigDraftModel) aLambdaS0S01100000_12.l7;
        if (featureConfigDraftModel != null) {
            tag5 = featureConfigDraftModel.getTag();
        } else {
            tag5 = null;
        }
        Function1 function1FindConfigBuilder6 = composerServiceImpl6.findConfigBuilder(featureConfigType, tag5);
        if (function1FindConfigBuilder6 != null) {
            featureConfig = (FeatureConfig) function1FindConfigBuilder6.invoke((FeatureConfigDraftModel) aLambdaS0S01100000_12.l7);
        } else {
            featureConfig = null;
        }
        creation.setFeatureConfig(featureConfig);
        ComposerServiceImpl composerServiceImpl7 = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
        ComposerType.FlowConfigType flowConfigType = ComposerType.FlowConfigType.INSTANCE;
        FlowConfigDraftModel flowConfigDraftModel = (FlowConfigDraftModel) aLambdaS0S01100000_12.l8;
        if (flowConfigDraftModel != null) {
            tag6 = flowConfigDraftModel.getTag();
        } else {
            tag6 = null;
        }
        Function1 function1FindConfigBuilder7 = composerServiceImpl7.findConfigBuilder(flowConfigType, tag6);
        if (function1FindConfigBuilder7 != null) {
            flowConfig = (FlowConfig) function1FindConfigBuilder7.invoke((FlowConfigDraftModel) aLambdaS0S01100000_12.l8);
        } else {
            flowConfig = null;
        }
        creation.setFlowConfig(flowConfig);
        ComposerServiceImpl composerServiceImpl8 = (ComposerServiceImpl) aLambdaS0S01100000_12.l10;
        ComposerType.AlbumType albumType = ComposerType.AlbumType.INSTANCE;
        AlbumComposerDraftModel albumComposerDraftModel = (AlbumComposerDraftModel) aLambdaS0S01100000_12.l0;
        if (albumComposerDraftModel != null) {
            tag7 = albumComposerDraftModel.getTag();
        } else {
            tag7 = null;
        }
        Function1 function1FindConfigBuilder8 = composerServiceImpl8.findConfigBuilder(albumType, tag7);
        if (function1FindConfigBuilder8 != null) {
            albumComposer = (AlbumComposer) function1FindConfigBuilder8.invoke((AlbumComposerDraftModel) aLambdaS0S01100000_12.l0);
        }
        creation.setAlbum(albumComposer);
        creation.setAlbumComposerDraftModel((AlbumComposerDraftModel) aLambdaS0S01100000_12.l0);
        creation.setBizDataComposerDraftModel((BizDataComposerDraftModel) aLambdaS0S01100000_12.l1);
        creation.setCameraComposerDraftModel((CameraComposerDraftModel) aLambdaS0S01100000_12.l4);
        creation.setDataConfigComposerDraftModel((DataConfigComposerDraftModel) aLambdaS0S01100000_12.l5);
        creation.setInfiniEditorComposerDraftModel((InfiniEditorComposerDraftModel) aLambdaS0S01100000_12.l6);
        creation.setPublishComposerDraftModel((PublishComposerDraftModel) aLambdaS0S01100000_12.l9);
        creation.setFeatureConfigDraftModel((FeatureConfigDraftModel) aLambdaS0S01100000_12.l7);
        creation.setFlowConfigDraftModel((FlowConfigDraftModel) aLambdaS0S01100000_12.l8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S01100000_12(EditorComposer editorComposer, DataConfig dataConfig, Activity activity, CameraComposer cameraComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback, EditComposerCompat editComposerCompat, int i) {
        super(1);
        this.$t = i;
        this.l9 = editorComposer;
        this.l5 = dataConfig;
        this.l0 = activity;
        this.l4 = cameraComposer;
        this.l10 = publishComposer;
        this.l2 = bizData;
        this.l7 = featureConfig;
        this.l8 = flowConfig;
        this.l1 = albumComposer;
        this.l3 = callback;
        this.l6 = editComposerCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S01100000_12(CameraComposer cameraComposer, ComposerServiceImpl composerServiceImpl, CameraComposerDraftModel cameraComposerDraftModel, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, Callback callback, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposerDraftModel albumComposerDraftModel, int i) {
        super(1);
        this.$t = i;
        this.l3 = cameraComposer;
        this.l10 = composerServiceImpl;
        this.l4 = cameraComposerDraftModel;
        this.l6 = infiniEditorComposerDraftModel;
        this.l9 = publishComposerDraftModel;
        this.l1 = bizDataComposerDraftModel;
        this.l5 = dataConfigComposerDraftModel;
        this.l2 = callback;
        this.l7 = featureConfigDraftModel;
        this.l8 = flowConfigDraftModel;
        this.l0 = albumComposerDraftModel;
    }
}
