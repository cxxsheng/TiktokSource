package kotlin.jvm.internal;

import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class ALambdaS2S1500100_42 extends Lambda implements Function0 {
    public final int $t;
    public long j6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1500100_42 aLambdaS2S1500100_42) throws JSONException {
        long version;
        ResourceInfo resourceInfo = ((IPoiLynxKitDelegate) aLambdaS2S1500100_42.l3).getCubeContext().LJIILLIIL;
        if (resourceInfo != null) {
            version = resourceInfo.getVersion();
        } else {
            version = -1;
        }
        LynxViewPriorityLoaderOld lynxViewPriorityLoaderOld = (LynxViewPriorityLoaderOld) aLambdaS2S1500100_42.l5;
        LynxDitoModel lynxDitoModel = (LynxDitoModel) aLambdaS2S1500100_42.l2;
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS2S1500100_42.l1;
        BaseDitoView baseDitoView = (BaseDitoView) aLambdaS2S1500100_42.l4;
        long j = aLambdaS2S1500100_42.j6;
        String str = aLambdaS2S1500100_42.s0;
        lynxViewPriorityLoaderOld.getClass();
        LynxViewPriorityLoaderOld.LJIIIZ(lynxDitoModel, ditoViewModel, baseDitoView, true, j, str, version);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1500100_42 aLambdaS2S1500100_42) throws JSONException {
        long version;
        ResourceInfo resourceInfo = ((com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate) aLambdaS2S1500100_42.l3).getCubeContext().LJIILLIIL;
        if (resourceInfo != null) {
            version = resourceInfo.getVersion();
        } else {
            version = -1;
        }
        com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld lynxViewPriorityLoaderOld = (com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld) aLambdaS2S1500100_42.l5;
        com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel lynxDitoModel = (com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel) aLambdaS2S1500100_42.l2;
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel ditoViewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) aLambdaS2S1500100_42.l1;
        com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView baseDitoView = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aLambdaS2S1500100_42.l4;
        long j = aLambdaS2S1500100_42.j6;
        String str = aLambdaS2S1500100_42.s0;
        lynxViewPriorityLoaderOld.getClass();
        com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld.LJIIIZ(lynxDitoModel, ditoViewModel, baseDitoView, true, j, str, version);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000f: IPUT (r10 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS2S1500100_42) (LINE:134414351) kotlin.jvm.internal.ALambdaS2S1500100_42.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS2S1500100_42(com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegate, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegate2, com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld lynxViewPriorityLoaderOld, com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel lynxDitoModel, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel ditoViewModel, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> baseDitoView, long j, String str) {
        String str2;
        super(0);
        this.$t = str;
        this.l3 = iPoiLynxKitDelegate;
        this.l5 = iPoiLynxKitDelegate2;
        this.l2 = lynxViewPriorityLoaderOld;
        this.l1 = lynxDitoModel;
        this.l4 = ditoViewModel;
        this.j6 = baseDitoView;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000f: IPUT (r10 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS2S1500100_42) (LINE:134479887) kotlin.jvm.internal.ALambdaS2S1500100_42.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS2S1500100_42(IPoiLynxKitDelegate iPoiLynxKitDelegate, IPoiLynxKitDelegate iPoiLynxKitDelegate2, LynxViewPriorityLoaderOld lynxViewPriorityLoaderOld, LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel, BaseDitoView<?> baseDitoView, long j, String str) {
        String str2;
        super(0);
        this.$t = str;
        this.l3 = iPoiLynxKitDelegate;
        this.l5 = iPoiLynxKitDelegate2;
        this.l2 = lynxViewPriorityLoaderOld;
        this.l1 = lynxDitoModel;
        this.l4 = ditoViewModel;
        this.j6 = baseDitoView;
        this.s0 = str2;
    }
}
