package kotlin.jvm.internal;

import X.C736890Soe;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.ss.android.ugc.aweme.teen.creation.edit.gesture.EditGestureState;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerState;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS0S0000003_17 extends Lambda implements Function1 {
    public final int $t;
    public float f0;
    public float f1;
    public float f2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0000003_17 aLambdaS0S0000003_17, Object obj) {
        EditGestureState setState = (EditGestureState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.gestureEnable, setState.gestureAnimEvent, new JediTripeEvent<>(new Triple(Float.valueOf(aLambdaS0S0000003_17.f0), Float.valueOf(aLambdaS0S0000003_17.f1), Float.valueOf(aLambdaS0S0000003_17.f2))), setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0000003_17 aLambdaS0S0000003_17, Object obj) {
        com.ss.android.ugc.gamora.editor.gesture.EditGestureState setState = (com.ss.android.ugc.gamora.editor.gesture.EditGestureState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.gestureEnable, setState.gestureAnimEvent, new JediTripeEvent<>(new Triple(Float.valueOf(aLambdaS0S0000003_17.f0), Float.valueOf(aLambdaS0S0000003_17.f1), Float.valueOf(aLambdaS0S0000003_17.f2))), setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0000003_17 aLambdaS0S0000003_17, Object obj) {
        C736890Soe setState = (C736890Soe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C736890Soe.LIZ(setState, null, new Triple(Float.valueOf(aLambdaS0S0000003_17.f0), Float.valueOf(aLambdaS0S0000003_17.f1), Float.valueOf(aLambdaS0S0000003_17.f2)), 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0000003_17 aLambdaS0S0000003_17, Object obj) {
        EditInfoStickerState setState = (EditInfoStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.hideHelpBoxEvent, setState.resetVideoLengthEvent, setState.updateVideoLengthEvent, setState.clickStickerItemEvent, setState.editStickerItemEvent, setState.effectStickerDoubleClickEvent, setState.removeStickerItemEvent, setState.editViewAnimEvent, new JediTripeEvent<>(new Triple(Float.valueOf(aLambdaS0S0000003_17.f0), Float.valueOf(aLambdaS0S0000003_17.f1), Float.valueOf(aLambdaS0S0000003_17.f2))), setState.viewAlpha, setState.rearrangeStickerLayerEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0000003_17(float f, float f2, float f3, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
        this.f1 = f2;
        this.f2 = f3;
    }
}
