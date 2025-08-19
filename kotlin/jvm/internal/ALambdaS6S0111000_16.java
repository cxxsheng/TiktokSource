package kotlin.jvm.internal;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS6S0111000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0111000_16 aLambdaS6S0111000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", aLambdaS6S0111000_16.z1 ? 1 : 0);
        creativeMobEvent.appendParam("errorType", ((AwemeLivePhotoComponent) aLambdaS6S0111000_16.l0).s);
        creativeMobEvent.appendParam("retry_count", aLambdaS6S0111000_16.i2);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "live");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0111000_16 aLambdaS6S0111000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.getChangeSlotLivePhotoState().copy((MyMediaModel) aLambdaS6S0111000_16.l0, 1 + setState.getChangeSlotLivePhotoState().getValue(), Integer.valueOf(aLambdaS6S0111000_16.i2), aLambdaS6S0111000_16.z1), setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0111000_16(MyMediaModel myMediaModel, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = myMediaModel;
        this.i2 = i;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0111000_16(boolean z, AwemeLivePhotoComponent awemeLivePhotoComponent, int i, int i2) {
        super(1);
        this.$t = i2;
        this.z1 = z;
        this.l0 = awemeLivePhotoComponent;
        this.i2 = i;
    }
}
