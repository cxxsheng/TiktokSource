package kotlin.jvm.internal;

import X.C1870610yfY;
import X.C1870640yfb;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.BuildViewTreeTaskKt;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.node.StretchNode;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes32.dex */
public class ALambdaS182S0400000_37 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS182S0400000_37 aLambdaS182S0400000_37, Object obj, Object obj2) {
        SlcTemplateLoadResult slcTemplateLoadResult = (SlcTemplateLoadResult) obj;
        SlcTemplateViewInfo slcTemplateViewInfo = (SlcTemplateViewInfo) obj2;
        if (slcTemplateLoadResult.getRootElement() == null && slcTemplateViewInfo == null) {
            ((SlcGeckoTemplatePageLoader) aLambdaS182S0400000_37.l3).LIZIZ((SlcCreateViewInfo) aLambdaS182S0400000_37.l2, (Map) aLambdaS182S0400000_37.l0, (Function2) aLambdaS182S0400000_37.l1);
        } else {
            ((Function2) aLambdaS182S0400000_37.l1).invoke(slcTemplateLoadResult, slcTemplateViewInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS182S0400000_37 aLambdaS182S0400000_37, Object obj, Object obj2) {
        NodeHolder nodeHolderH2;
        NodeHolder nodeHolderH22;
        EvilStretchNode parentNode = (EvilStretchNode) obj;
        EvilStretchNode currentNode = (EvilStretchNode) obj2;
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        Intrinsics.checkNotNullParameter(currentNode, "currentNode");
        boolean zAreEqual = Intrinsics.areEqual(currentNode, (EvilStretchNode) aLambdaS182S0400000_37.l2);
        C1870640yfb c1870640yfb = (C1870640yfb) aLambdaS182S0400000_37.l3;
        if (zAreEqual) {
            nodeHolderH2 = c1870640yfb.b;
        } else {
            nodeHolderH2 = c1870640yfb.h2(currentNode, (EvilEngine) aLambdaS182S0400000_37.l1);
        }
        if (nodeHolderH2 != null) {
            if (zAreEqual) {
                nodeHolderH22 = ((C1870640yfb) aLambdaS182S0400000_37.l3).d;
            } else if (Intrinsics.areEqual(parentNode, (EvilStretchNode) aLambdaS182S0400000_37.l2)) {
                nodeHolderH22 = ((C1870640yfb) aLambdaS182S0400000_37.l3).b;
            } else {
                nodeHolderH22 = ((C1870640yfb) aLambdaS182S0400000_37.l3).h2(parentNode, (EvilEngine) aLambdaS182S0400000_37.l1);
            }
            BuildViewTreeTaskKt.LIZ((Card) aLambdaS182S0400000_37.l0, currentNode, nodeHolderH2, nodeHolderH22);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS182S0400000_37 aLambdaS182S0400000_37, Object obj, Object obj2) {
        com.bytedance.locallife.tempo2.view.holder.NodeHolder nodeHolderH2;
        com.bytedance.locallife.tempo2.view.holder.NodeHolder nodeHolderH22;
        StretchNode parentNode = (StretchNode) obj;
        StretchNode currentNode = (StretchNode) obj2;
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        Intrinsics.checkNotNullParameter(currentNode, "currentNode");
        boolean zAreEqual = Intrinsics.areEqual(currentNode, (StretchNode) aLambdaS182S0400000_37.l1);
        C1870610yfY c1870610yfY = (C1870610yfY) aLambdaS182S0400000_37.l3;
        if (zAreEqual) {
            nodeHolderH2 = c1870610yfY.a;
        } else {
            nodeHolderH2 = c1870610yfY.h2(currentNode, (TempoEngine) aLambdaS182S0400000_37.l0);
        }
        if (nodeHolderH2 != null) {
            if (zAreEqual) {
                nodeHolderH22 = ((C1870610yfY) aLambdaS182S0400000_37.l3).c;
            } else if (Intrinsics.areEqual(parentNode, (StretchNode) aLambdaS182S0400000_37.l1)) {
                nodeHolderH22 = ((C1870610yfY) aLambdaS182S0400000_37.l3).a;
            } else {
                nodeHolderH22 = ((C1870610yfY) aLambdaS182S0400000_37.l3).h2(parentNode, (TempoEngine) aLambdaS182S0400000_37.l0);
            }
            com.bytedance.locallife.tempo2.pipeline.task.BuildViewTreeTaskKt.LIZJ((TempoTemplateCard) aLambdaS182S0400000_37.l2, currentNode, nodeHolderH2, nodeHolderH22, ((C1870610yfY) aLambdaS182S0400000_37.l3).c.LJIILIIL, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S0400000_37(SlcGeckoTemplatePageLoader slcGeckoTemplatePageLoader, SlcCreateViewInfo slcCreateViewInfo, Map map, Function2 function2, int i) {
        super(2);
        this.$t = i;
        this.l3 = slcGeckoTemplatePageLoader;
        this.l2 = slcCreateViewInfo;
        this.l0 = map;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S0400000_37(StretchNode stretchNode, C1870610yfY c1870610yfY, TempoEngine tempoEngine, TempoTemplateCard tempoTemplateCard, int i) {
        super(2);
        this.$t = i;
        this.l1 = stretchNode;
        this.l3 = c1870610yfY;
        this.l0 = tempoEngine;
        this.l2 = tempoTemplateCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S0400000_37(C1870640yfb c1870640yfb, EvilStretchNode evilStretchNode, EvilEngine evilEngine, Card card, int i) {
        super(2);
        this.$t = i;
        this.l3 = c1870640yfb;
        this.l2 = evilStretchNode;
        this.l1 = evilEngine;
        this.l0 = card;
    }
}
