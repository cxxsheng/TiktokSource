package kotlin.jvm.internal;

import X.AbstractC1371610lgi;
import X.C0U1U;
import X.C732290ShE;
import X.C733600SjL;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS22S1210000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1210000_29 aLambdaS22S1210000_29) {
        String str;
        AbstractC1371610lgi abstractC1371610lgiLIZIZ = ((C0U1U) aLambdaS22S1210000_29.l1).LIZIZ();
        if (abstractC1371610lgiLIZIZ != null) {
            str = abstractC1371610lgiLIZIZ.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, aLambdaS22S1210000_29.s0) && aLambdaS22S1210000_29.z3 && aLambdaS22S1210000_29.s0 != null) {
            NleImagePreview nleImagePreview = (NleImagePreview) aLambdaS22S1210000_29.l2;
            nleImagePreview.d.setForeground(nleImagePreview.a.getDrawable(R.drawable.__res_0x7f0816ca));
        } else {
            ((NleImagePreview) aLambdaS22S1210000_29.l2).d.setForeground(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1210000_29 aLambdaS22S1210000_29) {
        String effectID;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        C733600SjL c733600SjL = ((NewCoverTextRootComponent) aLambdaS22S1210000_29.l2).x;
        if (c733600SjL != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            effectID = textTemplateStickerModel.getEffectID();
        } else {
            effectID = null;
        }
        if (Intrinsics.areEqual(effectID, aLambdaS22S1210000_29.s0)) {
            ((NewCoverTextRootComponent) aLambdaS22S1210000_29.l2).u0(aLambdaS22S1210000_29.s0, (List) aLambdaS22S1210000_29.l1, aLambdaS22S1210000_29.z3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS22S1210000_29(NewCoverTextRootComponent newCoverTextRootComponent, NewCoverTextRootComponent newCoverTextRootComponent2, String str, List<Effect> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = newCoverTextRootComponent;
        this.s0 = newCoverTextRootComponent2;
        this.l1 = str;
        this.z3 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1210000_29(C0U1U c0u1u, String str, boolean z, NleImagePreview nleImagePreview, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0u1u;
        this.s0 = str;
        this.z3 = z;
        this.l2 = nleImagePreview;
    }
}
