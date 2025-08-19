package kotlin.jvm.internal;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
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
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS0S01000000_12 extends Lambda implements Function1 {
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
    public Object l9;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S01000000_12 aLambdaS0S01000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((EditorComposer) aLambdaS0S01000000_12.l8) != null) {
            IComposerService iComposerServiceComposerService = execute.composerService();
            Activity activity = (Activity) aLambdaS0S01000000_12.l0;
            CameraComposer cameraComposer = (CameraComposer) aLambdaS0S01000000_12.l3;
            EditorComposer editorComposer = (EditorComposer) aLambdaS0S01000000_12.l8;
            PublishComposer publishComposer = (PublishComposer) aLambdaS0S01000000_12.l9;
            BizData bizData = (BizData) aLambdaS0S01000000_12.l2;
            DataConfig dataConfig = (DataConfig) aLambdaS0S01000000_12.l4;
            FeatureConfig featureConfig = (FeatureConfig) aLambdaS0S01000000_12.l6;
            FlowConfig flowConfig = (FlowConfig) aLambdaS0S01000000_12.l7;
            AlbumComposer albumComposer = (AlbumComposer) aLambdaS0S01000000_12.l1;
            ComposerSchemaServiceImpl composerSchemaServiceImpl = ComposerSchemaServiceImpl.LIZ;
            iComposerServiceComposerService.startCamera(activity, cameraComposer, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, albumComposer, ComposerSchemaServiceImpl.LIZLLL);
        } else {
            IComposerService iComposerServiceComposerService2 = execute.composerService();
            Activity activity2 = (Activity) aLambdaS0S01000000_12.l0;
            CameraComposer cameraComposer2 = (CameraComposer) aLambdaS0S01000000_12.l3;
            EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS0S01000000_12.l5;
            PublishComposer publishComposer2 = (PublishComposer) aLambdaS0S01000000_12.l9;
            BizData bizData2 = (BizData) aLambdaS0S01000000_12.l2;
            FeatureConfig featureConfig2 = (FeatureConfig) aLambdaS0S01000000_12.l6;
            FlowConfig flowConfig2 = (FlowConfig) aLambdaS0S01000000_12.l7;
            AlbumComposer albumComposer2 = (AlbumComposer) aLambdaS0S01000000_12.l1;
            ComposerSchemaServiceImpl composerSchemaServiceImpl2 = ComposerSchemaServiceImpl.LIZ;
            iComposerServiceComposerService2.startCamera(activity2, cameraComposer2, editComposerCompat, publishComposer2, bizData2, featureConfig2, flowConfig2, albumComposer2, ComposerSchemaServiceImpl.LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S01000000_12 aLambdaS0S01000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS0S01000000_12.l0);
        creation.setInfiniEditor((EditorComposer) aLambdaS0S01000000_12.l4);
        creation.setPublish((PublishComposer) aLambdaS0S01000000_12.l9);
        creation.setBizData((BizData) aLambdaS0S01000000_12.l1);
        creation.setDataConfig((DataConfig) aLambdaS0S01000000_12.l3);
        creation.setCallback((Callback) aLambdaS0S01000000_12.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(723)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS0S01000000_12.l5);
        creation.setFlowConfig((FlowConfig) aLambdaS0S01000000_12.l7);
        creation.setFeatureConfigDraftModel((FeatureConfigDraftModel) aLambdaS0S01000000_12.l6);
        creation.setFlowConfigDraftModel((FlowConfigDraftModel) aLambdaS0S01000000_12.l8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S01000000_12 aLambdaS0S01000000_12, Object obj) {
        String tag;
        FeatureConfig featureConfig;
        String tag2;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera((CameraComposer) aLambdaS0S01000000_12.l3);
        creation.setInfiniEditor((EditorComposer) aLambdaS0S01000000_12.l5);
        creation.setPublish((PublishComposer) aLambdaS0S01000000_12.l8);
        creation.setBizData((BizData) aLambdaS0S01000000_12.l1);
        creation.setDataConfig((DataConfig) aLambdaS0S01000000_12.l4);
        creation.setCallback((Callback) aLambdaS0S01000000_12.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(727)));
        ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS0S01000000_12.l9;
        ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
        FeatureConfigDraftModel featureConfigDraftModel = (FeatureConfigDraftModel) aLambdaS0S01000000_12.l6;
        FlowConfig flowConfig = null;
        if (featureConfigDraftModel != null) {
            tag = featureConfigDraftModel.getTag();
        } else {
            tag = null;
        }
        Function1 function1FindConfigBuilder = composerServiceImpl.findConfigBuilder(featureConfigType, tag);
        if (function1FindConfigBuilder != null) {
            featureConfig = (FeatureConfig) function1FindConfigBuilder.invoke((FeatureConfigDraftModel) aLambdaS0S01000000_12.l6);
        } else {
            featureConfig = null;
        }
        creation.setFeatureConfig(featureConfig);
        ComposerServiceImpl composerServiceImpl2 = (ComposerServiceImpl) aLambdaS0S01000000_12.l9;
        ComposerType.FlowConfigType flowConfigType = ComposerType.FlowConfigType.INSTANCE;
        FlowConfigDraftModel flowConfigDraftModel = (FlowConfigDraftModel) aLambdaS0S01000000_12.l7;
        if (flowConfigDraftModel != null) {
            tag2 = flowConfigDraftModel.getTag();
        } else {
            tag2 = null;
        }
        Function1 function1FindConfigBuilder2 = composerServiceImpl2.findConfigBuilder(flowConfigType, tag2);
        if (function1FindConfigBuilder2 != null) {
            flowConfig = (FlowConfig) function1FindConfigBuilder2.invoke((FlowConfigDraftModel) aLambdaS0S01000000_12.l7);
        }
        creation.setFlowConfig(flowConfig);
        creation.setAlbum((AlbumComposer) aLambdaS0S01000000_12.l0);
        creation.setFeatureConfigDraftModel((FeatureConfigDraftModel) aLambdaS0S01000000_12.l6);
        creation.setFlowConfigDraftModel((FlowConfigDraftModel) aLambdaS0S01000000_12.l7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S01000000_12(CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, ComposerServiceImpl composerServiceImpl, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposer albumComposer, int i) {
        super(1);
        this.$t = i;
        this.l3 = cameraComposer;
        this.l5 = editorComposer;
        this.l8 = publishComposer;
        this.l1 = bizData;
        this.l4 = dataConfig;
        this.l2 = callback;
        this.l9 = composerServiceImpl;
        this.l6 = featureConfigDraftModel;
        this.l7 = flowConfigDraftModel;
        this.l0 = albumComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S01000000_12(EditorComposer editorComposer, Activity activity, CameraComposer cameraComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, EditComposerCompat editComposerCompat, int i) {
        super(1);
        this.$t = i;
        this.l8 = editorComposer;
        this.l0 = activity;
        this.l3 = cameraComposer;
        this.l9 = publishComposer;
        this.l2 = bizData;
        this.l4 = dataConfig;
        this.l6 = featureConfig;
        this.l7 = flowConfig;
        this.l1 = albumComposer;
        this.l5 = editComposerCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S01000000_12(AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, FeatureConfig featureConfig, FlowConfig flowConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumComposer;
        this.l4 = editorComposer;
        this.l9 = publishComposer;
        this.l1 = bizData;
        this.l3 = dataConfig;
        this.l2 = callback;
        this.l5 = featureConfig;
        this.l7 = flowConfig;
        this.l6 = featureConfigDraftModel;
        this.l8 = flowConfigDraftModel;
    }
}
