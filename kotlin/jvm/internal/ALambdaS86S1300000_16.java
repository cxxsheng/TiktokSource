package kotlin.jvm.internal;

import X.C0R8K;
import X.C0RBG;
import X.C1DRD;
import X.C700330RSi;
import X.InterfaceC1357850lKW;
import Y.ACListenerS543S0100000_16;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeTabLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherFlowControl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.toolbar.util.CheckStoragePermissionKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS541S0200000_16;

/* loaded from: classes9.dex */
public class ALambdaS86S1300000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S1300000_16 aLambdaS86S1300000_16) {
        ((RecordStickerLogicComponent) aLambdaS86S1300000_16.l3).d1((Effect) aLambdaS86S1300000_16.l2, aLambdaS86S1300000_16.s0, (MediaData) aLambdaS86S1300000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S1300000_16 aLambdaS86S1300000_16) {
        String effectId = ((C700330RSi) ((C0R8K) aLambdaS86S1300000_16.l1)).LIZ.getEffectId();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        C0RBG.LIZ.put(effectId, null);
        ThemeTabLogicComponent themeTabLogicComponent = (ThemeTabLogicComponent) aLambdaS86S1300000_16.l3;
        InterfaceC1357850lKW interfaceC1357850lKW = (InterfaceC1357850lKW) aLambdaS86S1300000_16.l2;
        Intrinsics.checkNotNull(interfaceC1357850lKW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.AVMusic");
        themeTabLogicComponent.A0(false, false, (AVMusic) interfaceC1357850lKW, aLambdaS86S1300000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS86S1300000_16 aLambdaS86S1300000_16) {
        FragmentActivity activity = ((IMShootTogetherFlowControl) aLambdaS86S1300000_16.l3).c.getActivity();
        C1DRD c1drd = new C1DRD();
        String str = aLambdaS86S1300000_16.s0;
        Triple triple = (Triple) aLambdaS86S1300000_16.l2;
        final IMShootTogetherFlowControl iMShootTogetherFlowControl = (IMShootTogetherFlowControl) aLambdaS86S1300000_16.l3;
        final ShootTogetherEntryData shootTogetherEntryData = (ShootTogetherEntryData) aLambdaS86S1300000_16.l1;
        c1drd.LIZ.LIZ = str;
        c1drd.LIZ.LIZIZ = (String) triple.getFirst();
        c1drd.LIZIZ((String) triple.getThird(), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherFlowControl$onShootTogetherBusy$1$1$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CheckStoragePermissionKt.LIZ(iMShootTogetherFlowControl.c.getActivity(), new ALambdaS541S0200000_16(iMShootTogetherFlowControl, shootTogetherEntryData, 105), new ALambdaS541S0200000_16(iMShootTogetherFlowControl, shootTogetherEntryData, 106), new ALambdaS541S0200000_16(iMShootTogetherFlowControl, shootTogetherEntryData, 107));
            }
        });
        c1drd.LIZ((String) triple.getSecond(), new ACListenerS543S0100000_16(iMShootTogetherFlowControl, 16));
        CreativeStyleDialogFactory.LIZ(activity, 1435, c1drd).show();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S1300000_16(RecordStickerLogicComponent recordStickerLogicComponent, String str, MediaData mediaData, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l3 = recordStickerLogicComponent;
        this.s0 = str;
        this.l1 = mediaData;
        this.l2 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S1300000_16(IMShootTogetherFlowControl iMShootTogetherFlowControl, IMShootTogetherFlowControl iMShootTogetherFlowControl2, String str, Triple<String, String, String> triple, ShootTogetherEntryData shootTogetherEntryData) {
        super(0);
        this.$t = shootTogetherEntryData;
        this.l3 = iMShootTogetherFlowControl;
        this.s0 = iMShootTogetherFlowControl2;
        this.l2 = str;
        this.l1 = triple;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S1300000_16(C0R8K c0r8k, ThemeTabLogicComponent themeTabLogicComponent, InterfaceC1357850lKW interfaceC1357850lKW, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0r8k;
        this.l3 = themeTabLogicComponent;
        this.l2 = interfaceC1357850lKW;
        this.s0 = str;
    }
}
