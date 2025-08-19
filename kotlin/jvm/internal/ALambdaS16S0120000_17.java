package kotlin.jvm.internal;

import X.C2274291DtI;
import X.RunnableC740130Sts;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.aitext.InfiniAiTextComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS16S0120000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0120000_17 aLambdaS16S0120000_17) {
        if (aLambdaS16S0120000_17.z1) {
            ((InfiniMusicPanelComponent) aLambdaS16S0120000_17.l0).vd0().LIZ(aLambdaS16S0120000_17.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S0120000_17 aLambdaS16S0120000_17) {
        if (aLambdaS16S0120000_17.z2) {
            ((InfiniEditStickerAdaptComponent) aLambdaS16S0120000_17.l0).vd0().LIZ(aLambdaS16S0120000_17.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0120000_17 aLambdaS16S0120000_17) {
        InfiniAiTextComponent infiniAiTextComponent = (InfiniAiTextComponent) aLambdaS16S0120000_17.l0;
        infiniAiTextComponent.getClass();
        ThreadUtils.LIZIZ(new RunnableC740130Sts(infiniAiTextComponent));
        if (!aLambdaS16S0120000_17.z1 && aLambdaS16S0120000_17.z2) {
            String string = C2274291DtI.LJ((InfiniAiTextComponent) aLambdaS16S0120000_17.l0).getString(R.string.__res_0x7f1104c0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ((InfiniAiTextComponent) aLambdaS16S0120000_17.l0), string);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0120000_17(boolean z, InfiniMusicPanelComponent infiniMusicPanelComponent, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniMusicPanelComponent;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0120000_17(boolean z, InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = infiniEditStickerAdaptComponent;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0120000_17(InfiniAiTextComponent infiniAiTextComponent, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniAiTextComponent;
        this.z1 = z;
        this.z2 = z2;
    }
}
