package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS2S0700000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0700000_9 aLambdaS2S0700000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera((CameraComposer) aLambdaS2S0700000_9.l2);
        creation.setEditor((EditComposerCompat) aLambdaS2S0700000_9.l4);
        creation.setInfiniEditor((EditorComposerCompat) aLambdaS2S0700000_9.l5);
        creation.setPublish((PublishComposerCompat) aLambdaS2S0700000_9.l6);
        creation.setBizData((BizDataCompat) aLambdaS2S0700000_9.l1);
        creation.setAlbum((AlbumComposerCompat) aLambdaS2S0700000_9.l0);
        creation.setDataConfig((DataConfig) aLambdaS2S0700000_9.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0700000_9 aLambdaS2S0700000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS2S0700000_9.l0);
        creation.setEditor((EditComposerCompat) aLambdaS2S0700000_9.l3);
        creation.setPublish((PublishComposer) aLambdaS2S0700000_9.l6);
        creation.setBizData((BizData) aLambdaS2S0700000_9.l1);
        creation.setCallback((Callback) aLambdaS2S0700000_9.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(718)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS2S0700000_9.l4);
        creation.setFlowConfig((FlowConfig) aLambdaS2S0700000_9.l5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0700000_9 aLambdaS2S0700000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum((AlbumComposer) aLambdaS2S0700000_9.l0);
        creation.setEditor((EditComposerCompat) aLambdaS2S0700000_9.l3);
        creation.setPublish((PublishComposer) aLambdaS2S0700000_9.l6);
        creation.setBizData((BizData) aLambdaS2S0700000_9.l1);
        creation.setCallback((Callback) aLambdaS2S0700000_9.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(719)));
        creation.setFeatureConfig((FeatureConfig) aLambdaS2S0700000_9.l4);
        creation.setFlowConfig((FlowConfig) aLambdaS2S0700000_9.l5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0700000_9(CameraComposer cameraComposer, EditComposerCompat editComposerCompat, EditorComposerCompat editorComposerCompat, PublishComposerCompat publishComposerCompat, BizDataCompat bizDataCompat, AlbumComposerCompat albumComposerCompat, DataConfig dataConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = cameraComposer;
        this.l4 = editComposerCompat;
        this.l5 = editorComposerCompat;
        this.l6 = publishComposerCompat;
        this.l1 = bizDataCompat;
        this.l0 = albumComposerCompat;
        this.l3 = dataConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0700000_9(AlbumComposer albumComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, FeatureConfig featureConfig, FlowConfig flowConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumComposer;
        this.l3 = editComposerCompat;
        this.l6 = publishComposer;
        this.l1 = bizData;
        this.l2 = callback;
        this.l4 = featureConfig;
        this.l5 = flowConfig;
    }
}
