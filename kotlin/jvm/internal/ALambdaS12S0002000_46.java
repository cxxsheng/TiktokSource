package kotlin.jvm.internal;

import X.InterfaceC2199061AvF;
import com.bytedance.jedi.arch.JediPairEvent;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerState;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewState;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS12S0002000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0002000_46 aLambdaS12S0002000_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onVideoSizeChanged(aLambdaS12S0002000_46.i1, aLambdaS12S0002000_46.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0002000_46 aLambdaS12S0002000_46, Object obj) {
        EditPreviewStickerState setState = (EditPreviewStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectImage, setState.useSticker, setState.startCutoutSticker, setState.finishCutoutSticker, setState.mediaModel, setState.cutoutError, setState.cancel, setState.cutoutData, setState.cutoutDataV2, new JediPairEvent<>(TuplesKt.to(Integer.valueOf(aLambdaS12S0002000_46.i1), Integer.valueOf(aLambdaS12S0002000_46.i0))), setState.compressOriginalImageSuccess, setState.compressOriginalImageFailed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S0002000_46 aLambdaS12S0002000_46, Object obj) {
        CutVideoPreviewState setState = (CutVideoPreviewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.restartProgress, setState.surfaceEnable, new JediPairEvent<>(new Pair(Integer.valueOf(aLambdaS12S0002000_46.i1), Integer.valueOf(aLambdaS12S0002000_46.i0))), setState.updateBottomMarginEvent, setState.updateVEDisplayEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0002000_46(int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.i0 = i2;
    }
}
