package kotlin.jvm.internal;

import X.InterfaceC730540SeP;
import android.content.res.Resources;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.sticker.channel.location.EffectPOIResolver;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.tools.infini.nativetext.SelectNativeTextTemplateBridgeScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public class ALambdaS192S0101000_50 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS192S0101000_50 aLambdaS192S0101000_50) {
        ((ICastSourceUIPluginCallback) aLambdaS192S0101000_50.l0).onFailed(String.valueOf(aLambdaS192S0101000_50.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS192S0101000_50 aLambdaS192S0101000_50) {
        final EffectPOIResolver effectPOIResolver = (EffectPOIResolver) aLambdaS192S0101000_50.l0;
        final int i = aLambdaS192S0101000_50.i1;
        effectPOIResolver.d.LJIIIIZZ(new InterfaceC730540SeP() { // from class: X.1GAG
            @Override // X.InterfaceC730540SeP
            public final void LIZ(PoiStruct poiStruct) {
                EffectPOIResolver effectPOIResolver2 = effectPOIResolver;
                int i2 = i;
                effectPOIResolver2.getClass();
                effectPOIResolver2.LIZJ(i2, EffectPOIResolver.LIZLLL("POKERChange", poiStruct));
            }
        }, effectPOIResolver.c, false, effectPOIResolver.b.F);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS192S0101000_50 aLambdaS192S0101000_50) {
        SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
        if (selectNativeTextTemplateBridgeScene.isAdded(selectNativeTextTemplateBridgeScene.LLJJIJIIJIL())) {
            if (aLambdaS192S0101000_50.i1 != 0) {
                SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene2 = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
                selectNativeTextTemplateBridgeScene2.hide(selectNativeTextTemplateBridgeScene2.LLJJIJIIJIL(), aLambdaS192S0101000_50.i1);
            } else {
                SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene3 = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
                selectNativeTextTemplateBridgeScene3.hide(selectNativeTextTemplateBridgeScene3.LLJJIJIIJIL());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS192S0101000_50 aLambdaS192S0101000_50) throws Resources.NotFoundException {
        SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
        if (!selectNativeTextTemplateBridgeScene.isAdded(selectNativeTextTemplateBridgeScene.LLJJIJIIJIL())) {
            if (aLambdaS192S0101000_50.i1 != 0) {
                SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene2 = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
                selectNativeTextTemplateBridgeScene2.getClass();
                selectNativeTextTemplateBridgeScene2.add(R.id.i6s, ((SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0).LLJJIJIIJIL(), "SelectNativeTextTemplateBridgeScene", aLambdaS192S0101000_50.i1);
            } else {
                SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene3 = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
                selectNativeTextTemplateBridgeScene3.getClass();
                selectNativeTextTemplateBridgeScene3.add(R.id.i6s, ((SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0).LLJJIJIIJIL(), "SelectNativeTextTemplateBridgeScene");
            }
        } else {
            SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene4 = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
            if (!selectNativeTextTemplateBridgeScene4.isShowing(selectNativeTextTemplateBridgeScene4.LLJJIJIIJIL())) {
                if (aLambdaS192S0101000_50.i1 != 0) {
                    SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene5 = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
                    selectNativeTextTemplateBridgeScene5.show(selectNativeTextTemplateBridgeScene5.LLJJIJIIJIL(), aLambdaS192S0101000_50.i1);
                } else {
                    SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene6 = (SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0;
                    selectNativeTextTemplateBridgeScene6.show(selectNativeTextTemplateBridgeScene6.LLJJIJIIJIL());
                }
            }
        }
        ((SelectNativeTextTemplateBridgeScene) aLambdaS192S0101000_50.l0).LLJJIJIIJIL().showSlideSlip(false, 1, SlipBottomStatus.HORIZONTAL, false, true, AFLambdaS305S0000000_9.get$arr$(630));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S0101000_50(SelectNativeTextTemplateBridgeScene selectNativeTextTemplateBridgeScene, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = selectNativeTextTemplateBridgeScene;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S0101000_50(ICastSourceUIPluginCallback iCastSourceUIPluginCallback, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iCastSourceUIPluginCallback;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS192S0101000_50(EffectPOIResolver effectPOIResolver, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = effectPOIResolver;
        this.i1 = i;
    }
}
