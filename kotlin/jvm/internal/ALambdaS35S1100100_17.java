package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyMemoryMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS35S1100100_17 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S1100100_17 aLambdaS35S1100100_17) {
        ((ADVEditorEffectLogicComponent) aLambdaS35S1100100_17.l1).u0().fm().LJJIIZI(aLambdaS35S1100100_17.j2, ((ADVEditorEffectLogicComponent) aLambdaS35S1100100_17.l1).l, EnableEditSlideApplyMemoryMonitor.LIZ());
        ((ADVEditorEffectLogicComponent) aLambdaS35S1100100_17.l1).u0().fm().LJIJ(((ADVEditorEffectLogicComponent) aLambdaS35S1100100_17.l1).l, aLambdaS35S1100100_17.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S1100100_17 aLambdaS35S1100100_17) {
        ((InfiniSlideSlipBottomStickerComponent) aLambdaS35S1100100_17.l1).Q0().LJJIIZI(aLambdaS35S1100100_17.j2, ((InfiniSlideSlipBottomStickerComponent) aLambdaS35S1100100_17.l1).o4, EnableEditSlideApplyMemoryMonitor.LIZ());
        ((InfiniSlideSlipBottomStickerComponent) aLambdaS35S1100100_17.l1).Q0().LJIJ(((InfiniSlideSlipBottomStickerComponent) aLambdaS35S1100100_17.l1).o4, aLambdaS35S1100100_17.s0, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1100100_17(ADVEditorEffectLogicComponent aDVEditorEffectLogicComponent, long j, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = aDVEditorEffectLogicComponent;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1100100_17(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, long j, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniSlideSlipBottomStickerComponent;
        this.j2 = j;
        this.s0 = str;
    }
}
