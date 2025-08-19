package kotlin.jvm.internal;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S0900000_9 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0900000_9 aLambdaS1S0900000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera((CameraComposer) aLambdaS1S0900000_9.l3);
        creation.setInfiniEditor((EditorComposer) aLambdaS1S0900000_9.l5);
        creation.setPublish((PublishComposer) aLambdaS1S0900000_9.l8);
        creation.setBizData((BizData) aLambdaS1S0900000_9.l1);
        creation.setDataConfig((DataConfig) aLambdaS1S0900000_9.l4);
        creation.setCallback((Callback) aLambdaS1S0900000_9.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(726)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS1S0900000_9.l6);
        creation.setFlowConfig((FlowConfig) aLambdaS1S0900000_9.l7);
        creation.setAlbum((AlbumComposer) aLambdaS1S0900000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0900000_9 aLambdaS1S0900000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((EditorComposer) aLambdaS1S0900000_9.l7) == null && ((DataConfig) aLambdaS1S0900000_9.l4) == null) {
            execute.composerService().startAlbum((Activity) aLambdaS1S0900000_9.l0, (AlbumComposer) aLambdaS1S0900000_9.l1, (EditComposerCompat) aLambdaS1S0900000_9.l5, (PublishComposer) aLambdaS1S0900000_9.l8, (BizData) aLambdaS1S0900000_9.l2, (FeatureConfig) aLambdaS1S0900000_9.l6, (FlowConfig) null, (Callback) aLambdaS1S0900000_9.l3);
        } else {
            execute.composerService().startAlbum((Activity) aLambdaS1S0900000_9.l0, (AlbumComposer) aLambdaS1S0900000_9.l1, (EditorComposer) aLambdaS1S0900000_9.l7, (PublishComposer) aLambdaS1S0900000_9.l8, (BizData) aLambdaS1S0900000_9.l2, (DataConfig) aLambdaS1S0900000_9.l4, (FeatureConfig) aLambdaS1S0900000_9.l6, (FlowConfig) null, (Callback) aLambdaS1S0900000_9.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0900000_9 aLambdaS1S0900000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera((CameraComposer) aLambdaS1S0900000_9.l3);
        creation.setInfiniEditor((EditorComposer) aLambdaS1S0900000_9.l7);
        creation.setPublish((PublishComposer) aLambdaS1S0900000_9.l8);
        creation.setAlbum((AlbumComposer) aLambdaS1S0900000_9.l0);
        creation.setDataConfig((DataConfig) aLambdaS1S0900000_9.l4);
        creation.setBizData((BizData) aLambdaS1S0900000_9.l1);
        creation.setFeatureConfig((FeatureConfig) aLambdaS1S0900000_9.l5);
        creation.setFlowConfig((FlowConfig) aLambdaS1S0900000_9.l6);
        creation.setCallback((Callback) aLambdaS1S0900000_9.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0900000_9(CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, int i) {
        super(1);
        this.$t = i;
        this.l3 = cameraComposer;
        this.l5 = editorComposer;
        this.l8 = publishComposer;
        this.l1 = bizData;
        this.l4 = dataConfig;
        this.l2 = callback;
        this.l6 = featureConfig;
        this.l7 = flowConfig;
        this.l0 = albumComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0900000_9(CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, DataConfig dataConfig, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l3 = cameraComposer;
        this.l7 = editorComposer;
        this.l8 = publishComposer;
        this.l0 = albumComposer;
        this.l4 = dataConfig;
        this.l1 = bizData;
        this.l5 = featureConfig;
        this.l6 = flowConfig;
        this.l2 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0900000_9(EditorComposer editorComposer, DataConfig dataConfig, Activity activity, AlbumComposer albumComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, Callback callback, EditComposerCompat editComposerCompat, int i) {
        super(1);
        this.$t = i;
        this.l7 = editorComposer;
        this.l4 = dataConfig;
        this.l0 = activity;
        this.l1 = albumComposer;
        this.l8 = publishComposer;
        this.l2 = bizData;
        this.l6 = featureConfig;
        this.l3 = callback;
        this.l5 = editComposerCompat;
    }
}
