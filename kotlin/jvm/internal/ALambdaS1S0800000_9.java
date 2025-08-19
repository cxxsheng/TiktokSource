package kotlin.jvm.internal;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S0800000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0800000_9 aLambdaS1S0800000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS1S0800000_9.l0);
        creation.setCamera((CameraComposer) aLambdaS1S0800000_9.l3);
        creation.setInfiniEditor((EditorComposer) aLambdaS1S0800000_9.l4);
        creation.setPublish((PublishComposer) aLambdaS1S0800000_9.l7);
        creation.setBizData((BizData) aLambdaS1S0800000_9.l1);
        creation.setCallback((Callback) aLambdaS1S0800000_9.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(716)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS1S0800000_9.l5);
        creation.setFlowConfig((FlowConfig) aLambdaS1S0800000_9.l6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0800000_9 aLambdaS1S0800000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS1S0800000_9.l0);
        creation.setInfiniEditor((EditorComposer) aLambdaS1S0800000_9.l4);
        creation.setPublish((PublishComposer) aLambdaS1S0800000_9.l7);
        creation.setBizData((BizData) aLambdaS1S0800000_9.l1);
        creation.setDataConfig((DataConfig) aLambdaS1S0800000_9.l3);
        creation.setCallback((Callback) aLambdaS1S0800000_9.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS1S0800000_9.l5);
        creation.setFlowConfig((FlowConfig) aLambdaS1S0800000_9.l6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0800000_9 aLambdaS1S0800000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS1S0800000_9.l0);
        creation.setInfiniEditor((EditorComposer) aLambdaS1S0800000_9.l4);
        creation.setPublish((PublishComposer) aLambdaS1S0800000_9.l7);
        creation.setBizData((BizData) aLambdaS1S0800000_9.l1);
        creation.setDataConfig((DataConfig) aLambdaS1S0800000_9.l3);
        creation.setCallback((Callback) aLambdaS1S0800000_9.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(721)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS1S0800000_9.l5);
        creation.setFlowConfig((FlowConfig) aLambdaS1S0800000_9.l6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S0800000_9 aLambdaS1S0800000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera((CameraComposer) aLambdaS1S0800000_9.l3);
        creation.setEditor((EditComposerCompat) aLambdaS1S0800000_9.l4);
        creation.setPublish((PublishComposer) aLambdaS1S0800000_9.l7);
        creation.setAlbum((AlbumComposer) aLambdaS1S0800000_9.l0);
        creation.setBizData((BizData) aLambdaS1S0800000_9.l1);
        creation.setCallback((Callback) aLambdaS1S0800000_9.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(725)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS1S0800000_9.l5);
        creation.setFlowConfig((FlowConfig) aLambdaS1S0800000_9.l6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S0800000_9 aLambdaS1S0800000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((EditorComposer) aLambdaS1S0800000_9.l6) != null) {
            IComposerService.DefaultImpls.startEditor$default(execute.composerService(), (Activity) aLambdaS1S0800000_9.l0, (EditorComposer) aLambdaS1S0800000_9.l6, (PublishComposer) aLambdaS1S0800000_9.l7, (BizData) aLambdaS1S0800000_9.l1, (DataConfig) aLambdaS1S0800000_9.l3, (FeatureConfig) aLambdaS1S0800000_9.l5, null, (Callback) aLambdaS1S0800000_9.l2, null, 256, null);
        } else {
            execute.composerService().startEditor((Activity) aLambdaS1S0800000_9.l0, (EditComposerCompat) aLambdaS1S0800000_9.l4, (PublishComposer) aLambdaS1S0800000_9.l7, (BizData) aLambdaS1S0800000_9.l1, (FeatureConfig) aLambdaS1S0800000_9.l5, null, (Callback) aLambdaS1S0800000_9.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0800000_9(AlbumComposer albumComposer, CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, Callback callback, FeatureConfig featureConfig, FlowConfig flowConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumComposer;
        this.l3 = cameraComposer;
        this.l4 = editorComposer;
        this.l7 = publishComposer;
        this.l1 = bizData;
        this.l2 = callback;
        this.l5 = featureConfig;
        this.l6 = flowConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0800000_9(CameraComposer cameraComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, Callback callback, FeatureConfig featureConfig, FlowConfig flowConfig, int i) {
        super(1);
        this.$t = i;
        this.l3 = cameraComposer;
        this.l4 = editComposerCompat;
        this.l7 = publishComposer;
        this.l0 = albumComposer;
        this.l1 = bizData;
        this.l2 = callback;
        this.l5 = featureConfig;
        this.l6 = flowConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0800000_9(EditorComposer editorComposer, Activity activity, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, Callback callback, EditComposerCompat editComposerCompat, int i) {
        super(1);
        this.$t = i;
        this.l6 = editorComposer;
        this.l0 = activity;
        this.l7 = publishComposer;
        this.l1 = bizData;
        this.l3 = dataConfig;
        this.l5 = featureConfig;
        this.l2 = callback;
        this.l4 = editComposerCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0800000_9(AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, FeatureConfig featureConfig, FlowConfig flowConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumComposer;
        this.l4 = editorComposer;
        this.l7 = publishComposer;
        this.l1 = bizData;
        this.l3 = dataConfig;
        this.l2 = callback;
        this.l5 = featureConfig;
        this.l6 = flowConfig;
    }
}
