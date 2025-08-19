package kotlin.jvm.internal;

import X.InterfaceC1378110lrC;
import Y.AObjectS19S0200100_29;
import androidx.lifecycle.MutableLiveData;
import cn.everphoto.template_panel.fragment.CutSameTemplateFragment;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS36S0300100_29 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0300100_29 aLambdaS36S0300100_29) {
        CutSameTemplateFragment cutSameTemplateFragment = (CutSameTemplateFragment) aLambdaS36S0300100_29.l2;
        if (cutSameTemplateFragment.n && cutSameTemplateFragment.getView() != null) {
            ((MutableLiveData) aLambdaS36S0300100_29.l0).observe(((CutSameTemplateFragment) aLambdaS36S0300100_29.l2).getViewLifecycleOwner(), new AObjectS19S0200100_29((CutSameTemplateFragment) aLambdaS36S0300100_29.l2, (NLETemplateModel) aLambdaS36S0300100_29.l1, aLambdaS36S0300100_29.j3, 0));
        } else {
            InterfaceC1378110lrC interfaceC1378110lrC = ((CutSameTemplateFragment) aLambdaS36S0300100_29.l2).BV().c;
            if (interfaceC1378110lrC != null) {
                interfaceC1378110lrC.e("getView == null, return");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0300100_29 aLambdaS36S0300100_29) {
        CutSameTemplateFragment cutSameTemplateFragment = (CutSameTemplateFragment) aLambdaS36S0300100_29.l2;
        if (cutSameTemplateFragment.n && cutSameTemplateFragment.getView() != null) {
            ((MutableLiveData) aLambdaS36S0300100_29.l0).observe(((CutSameTemplateFragment) aLambdaS36S0300100_29.l2).getViewLifecycleOwner(), new AObjectS19S0200100_29((CutSameTemplateFragment) aLambdaS36S0300100_29.l2, (TemplateModel) aLambdaS36S0300100_29.l1, aLambdaS36S0300100_29.j3, 1));
        } else {
            InterfaceC1378110lrC interfaceC1378110lrC = ((CutSameTemplateFragment) aLambdaS36S0300100_29.l2).BV().c;
            if (interfaceC1378110lrC != null) {
                interfaceC1378110lrC.e("getView == null, return");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS36S0300100_29) (LINE:84017152) kotlin.jvm.internal.ALambdaS36S0300100_29.$t int, block:B:2:0x0000 */
    public ALambdaS36S0300100_29(CutSameTemplateFragment cutSameTemplateFragment, CutSameTemplateFragment cutSameTemplateFragment2, MutableLiveData<Boolean> mutableLiveData, TemplateModel templateModel, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l2 = cutSameTemplateFragment;
        this.l0 = cutSameTemplateFragment2;
        this.l1 = mutableLiveData;
        this.j3 = templateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0000: IPUT (r8 I:int), (r2 I:kotlin.jvm.internal.ALambdaS36S0300100_29) (LINE:84082688) kotlin.jvm.internal.ALambdaS36S0300100_29.$t int, block:B:2:0x0000 */
    public ALambdaS36S0300100_29(CutSameTemplateFragment cutSameTemplateFragment, CutSameTemplateFragment cutSameTemplateFragment2, MutableLiveData<Boolean> mutableLiveData, NLETemplateModel nLETemplateModel, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l2 = cutSameTemplateFragment;
        this.l0 = cutSameTemplateFragment2;
        this.l1 = mutableLiveData;
        this.j3 = nLETemplateModel;
    }
}
