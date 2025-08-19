package kotlin.jvm.internal;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S0900000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S0900000_12 aLambdaS2S0900000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((EditorComposer) aLambdaS2S0900000_12.l7) != null) {
            execute.composerService().startAIGCAlbum((Activity) aLambdaS2S0900000_12.l0, (CameraComposer) aLambdaS2S0900000_12.l4, (AlbumComposer) aLambdaS2S0900000_12.l1, (EditorComposer) aLambdaS2S0900000_12.l7, (PublishComposer) aLambdaS2S0900000_12.l8, (BizData) aLambdaS2S0900000_12.l2, (FeatureConfig) aLambdaS2S0900000_12.l5, (FlowConfig) aLambdaS2S0900000_12.l6, (Callback) aLambdaS2S0900000_12.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0900000_12 aLambdaS2S0900000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((EditorComposer) aLambdaS2S0900000_12.l7) != null) {
            IComposerService iComposerServiceComposerService = execute.composerService();
            Activity activity = (Activity) aLambdaS2S0900000_12.l0;
            AlbumComposer albumComposer = (AlbumComposer) aLambdaS2S0900000_12.l1;
            EditorComposer editorComposer = (EditorComposer) aLambdaS2S0900000_12.l7;
            PublishComposer publishComposer = (PublishComposer) aLambdaS2S0900000_12.l8;
            BizDataSchemaCompat bizDataSchemaCompat = (BizDataSchemaCompat) aLambdaS2S0900000_12.l2;
            DataConfig dataConfig = (DataConfig) aLambdaS2S0900000_12.l3;
            FeatureConfig featureConfig = (FeatureConfig) aLambdaS2S0900000_12.l5;
            FlowConfig flowConfig = (FlowConfig) aLambdaS2S0900000_12.l6;
            ComposerSchemaServiceImpl composerSchemaServiceImpl = ComposerSchemaServiceImpl.LIZ;
            iComposerServiceComposerService.startAlbum(activity, albumComposer, editorComposer, publishComposer, bizDataSchemaCompat, dataConfig, featureConfig, flowConfig, ComposerSchemaServiceImpl.LIZLLL);
        } else {
            IComposerService iComposerServiceComposerService2 = execute.composerService();
            Activity activity2 = (Activity) aLambdaS2S0900000_12.l0;
            AlbumComposer albumComposer2 = (AlbumComposer) aLambdaS2S0900000_12.l1;
            EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS2S0900000_12.l4;
            PublishComposer publishComposer2 = (PublishComposer) aLambdaS2S0900000_12.l8;
            BizDataSchemaCompat bizDataSchemaCompat2 = (BizDataSchemaCompat) aLambdaS2S0900000_12.l2;
            FeatureConfig featureConfig2 = (FeatureConfig) aLambdaS2S0900000_12.l5;
            FlowConfig flowConfig2 = (FlowConfig) aLambdaS2S0900000_12.l6;
            ComposerSchemaServiceImpl composerSchemaServiceImpl2 = ComposerSchemaServiceImpl.LIZ;
            iComposerServiceComposerService2.startAlbum(activity2, albumComposer2, editComposerCompat, publishComposer2, bizDataSchemaCompat2, featureConfig2, flowConfig2, ComposerSchemaServiceImpl.LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0900000_12 aLambdaS2S0900000_12, Object obj) {
        String tag;
        FeatureConfig featureConfig;
        String tag2;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS2S0900000_12.l0);
        creation.setCamera((CameraComposer) aLambdaS2S0900000_12.l3);
        creation.setInfiniEditor((EditorComposer) aLambdaS2S0900000_12.l4);
        creation.setPublish((PublishComposer) aLambdaS2S0900000_12.l7);
        creation.setBizData((BizData) aLambdaS2S0900000_12.l1);
        creation.setCallback((Callback) aLambdaS2S0900000_12.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(717)));
        ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS2S0900000_12.l8;
        ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
        FeatureConfigDraftModel featureConfigDraftModel = (FeatureConfigDraftModel) aLambdaS2S0900000_12.l5;
        FlowConfig flowConfig = null;
        if (featureConfigDraftModel != null) {
            tag = featureConfigDraftModel.getTag();
        } else {
            tag = null;
        }
        Function1 function1FindConfigBuilder = composerServiceImpl.findConfigBuilder(featureConfigType, tag);
        if (function1FindConfigBuilder != null) {
            featureConfig = (FeatureConfig) function1FindConfigBuilder.invoke((FeatureConfigDraftModel) aLambdaS2S0900000_12.l5);
        } else {
            featureConfig = null;
        }
        creation.setFeatureConfig(featureConfig);
        ComposerServiceImpl composerServiceImpl2 = (ComposerServiceImpl) aLambdaS2S0900000_12.l8;
        ComposerType.FlowConfigType flowConfigType = ComposerType.FlowConfigType.INSTANCE;
        FlowConfigDraftModel flowConfigDraftModel = (FlowConfigDraftModel) aLambdaS2S0900000_12.l6;
        if (flowConfigDraftModel != null) {
            tag2 = flowConfigDraftModel.getTag();
        } else {
            tag2 = null;
        }
        Function1 function1FindConfigBuilder2 = composerServiceImpl2.findConfigBuilder(flowConfigType, tag2);
        if (function1FindConfigBuilder2 != null) {
            flowConfig = (FlowConfig) function1FindConfigBuilder2.invoke((FlowConfigDraftModel) aLambdaS2S0900000_12.l6);
        }
        creation.setFlowConfig(flowConfig);
        creation.setFeatureConfigDraftModel((FeatureConfigDraftModel) aLambdaS2S0900000_12.l5);
        creation.setFlowConfigDraftModel((FlowConfigDraftModel) aLambdaS2S0900000_12.l6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0900000_12 aLambdaS2S0900000_12, Object obj) {
        String tag;
        FeatureConfig featureConfig;
        String tag2;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS2S0900000_12.l0);
        creation.setInfiniEditor((EditorComposer) aLambdaS2S0900000_12.l4);
        creation.setPublish((PublishComposer) aLambdaS2S0900000_12.l7);
        creation.setBizData((BizData) aLambdaS2S0900000_12.l1);
        creation.setDataConfig((DataConfig) aLambdaS2S0900000_12.l3);
        creation.setCallback((Callback) aLambdaS2S0900000_12.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(722)));
        ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS2S0900000_12.l8;
        ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
        FeatureConfigDraftModel featureConfigDraftModel = (FeatureConfigDraftModel) aLambdaS2S0900000_12.l5;
        FlowConfig flowConfig = null;
        if (featureConfigDraftModel != null) {
            tag = featureConfigDraftModel.getTag();
        } else {
            tag = null;
        }
        Function1 function1FindConfigBuilder = composerServiceImpl.findConfigBuilder(featureConfigType, tag);
        if (function1FindConfigBuilder != null) {
            featureConfig = (FeatureConfig) function1FindConfigBuilder.invoke((FeatureConfigDraftModel) aLambdaS2S0900000_12.l5);
        } else {
            featureConfig = null;
        }
        creation.setFeatureConfig(featureConfig);
        ComposerServiceImpl composerServiceImpl2 = (ComposerServiceImpl) aLambdaS2S0900000_12.l8;
        ComposerType.FlowConfigType flowConfigType = ComposerType.FlowConfigType.INSTANCE;
        FlowConfigDraftModel flowConfigDraftModel = (FlowConfigDraftModel) aLambdaS2S0900000_12.l6;
        if (flowConfigDraftModel != null) {
            tag2 = flowConfigDraftModel.getTag();
        } else {
            tag2 = null;
        }
        Function1 function1FindConfigBuilder2 = composerServiceImpl2.findConfigBuilder(flowConfigType, tag2);
        if (function1FindConfigBuilder2 != null) {
            flowConfig = (FlowConfig) function1FindConfigBuilder2.invoke((FlowConfigDraftModel) aLambdaS2S0900000_12.l6);
        }
        creation.setFlowConfig(flowConfig);
        creation.setFeatureConfigDraftModel((FeatureConfigDraftModel) aLambdaS2S0900000_12.l5);
        creation.setFlowConfigDraftModel((FlowConfigDraftModel) aLambdaS2S0900000_12.l6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S0900000_12 aLambdaS2S0900000_12, Object obj) {
        String tag;
        FeatureConfig featureConfig;
        String tag2;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor((EditorComposer) aLambdaS2S0900000_12.l6);
        creation.setPublish((PublishComposer) aLambdaS2S0900000_12.l7);
        creation.setBizData((BizData) aLambdaS2S0900000_12.l0);
        creation.setDataConfig((DataConfig) aLambdaS2S0900000_12.l3);
        creation.setCallback((Callback) aLambdaS2S0900000_12.l1);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(731)));
        ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS2S0900000_12.l8;
        ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
        FeatureConfigDraftModel featureConfigDraftModel = (FeatureConfigDraftModel) aLambdaS2S0900000_12.l4;
        FlowConfig flowConfig = null;
        if (featureConfigDraftModel != null) {
            tag = featureConfigDraftModel.getTag();
        } else {
            tag = null;
        }
        Function1 function1FindConfigBuilder = composerServiceImpl.findConfigBuilder(featureConfigType, tag);
        if (function1FindConfigBuilder != null) {
            featureConfig = (FeatureConfig) function1FindConfigBuilder.invoke((FeatureConfigDraftModel) aLambdaS2S0900000_12.l4);
        } else {
            featureConfig = null;
        }
        creation.setFeatureConfig(featureConfig);
        ComposerServiceImpl composerServiceImpl2 = (ComposerServiceImpl) aLambdaS2S0900000_12.l8;
        ComposerType.FlowConfigType flowConfigType = ComposerType.FlowConfigType.INSTANCE;
        FlowConfigDraftModel flowConfigDraftModel = (FlowConfigDraftModel) aLambdaS2S0900000_12.l5;
        if (flowConfigDraftModel != null) {
            tag2 = flowConfigDraftModel.getTag();
        } else {
            tag2 = null;
        }
        Function1 function1FindConfigBuilder2 = composerServiceImpl2.findConfigBuilder(flowConfigType, tag2);
        if (function1FindConfigBuilder2 != null) {
            flowConfig = (FlowConfig) function1FindConfigBuilder2.invoke((FlowConfigDraftModel) aLambdaS2S0900000_12.l5);
        }
        creation.setFlowConfig(flowConfig);
        creation.setComposerFeature((ComposerFeature) aLambdaS2S0900000_12.l2);
        creation.setFeatureConfigDraftModel((FeatureConfigDraftModel) aLambdaS2S0900000_12.l4);
        creation.setFlowConfigDraftModel((FlowConfigDraftModel) aLambdaS2S0900000_12.l5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0900000_12(AlbumComposer albumComposer, CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, Callback callback, ComposerServiceImpl composerServiceImpl, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumComposer;
        this.l3 = cameraComposer;
        this.l4 = editorComposer;
        this.l7 = publishComposer;
        this.l1 = bizData;
        this.l2 = callback;
        this.l8 = composerServiceImpl;
        this.l5 = featureConfigDraftModel;
        this.l6 = flowConfigDraftModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0900000_12(EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, ComposerServiceImpl composerServiceImpl, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, ComposerFeature composerFeature, int i) {
        super(1);
        this.$t = i;
        this.l6 = editorComposer;
        this.l7 = publishComposer;
        this.l0 = bizData;
        this.l3 = dataConfig;
        this.l1 = callback;
        this.l8 = composerServiceImpl;
        this.l4 = featureConfigDraftModel;
        this.l5 = flowConfigDraftModel;
        this.l2 = composerFeature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0900000_12(EditorComposer editorComposer, Activity activity, CameraComposer cameraComposer, AlbumComposer albumComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l7 = editorComposer;
        this.l0 = activity;
        this.l4 = cameraComposer;
        this.l1 = albumComposer;
        this.l8 = publishComposer;
        this.l2 = bizData;
        this.l5 = featureConfig;
        this.l6 = flowConfig;
        this.l3 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0900000_12(AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, ComposerServiceImpl composerServiceImpl, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumComposer;
        this.l4 = editorComposer;
        this.l7 = publishComposer;
        this.l1 = bizData;
        this.l3 = dataConfig;
        this.l2 = callback;
        this.l8 = composerServiceImpl;
        this.l5 = featureConfigDraftModel;
        this.l6 = flowConfigDraftModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0900000_12(EditorComposer editorComposer, Activity activity, AlbumComposer albumComposer, PublishComposer publishComposer, BizDataSchemaCompat bizDataSchemaCompat, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, EditComposerCompat editComposerCompat, int i) {
        super(1);
        this.$t = i;
        this.l7 = editorComposer;
        this.l0 = activity;
        this.l1 = albumComposer;
        this.l8 = publishComposer;
        this.l2 = bizDataSchemaCompat;
        this.l3 = dataConfig;
        this.l5 = featureConfig;
        this.l6 = flowConfig;
        this.l4 = editComposerCompat;
    }
}
