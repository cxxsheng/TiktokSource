package kotlin.jvm.internal;

import X.C1237680iCh;
import X.C1869250ydM;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1869480ydj;
import X.C1869690ye4;
import X.C1869810yeG;
import X.C996070bv0;
import X.InterfaceC1869510ydm;
import android.content.Context;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.debug.api.ITempoTagShowService;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController;
import com.bytedance.locallife.tempo2.pipeline.task.BuildViewTreeTaskKt;
import com.bytedance.locallife.tempo2.pipeline.task.CreateFrom;
import com.bytedance.locallife.tempo2.pipeline.task.NotificationsTaskKt;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS1S01000000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0yf3] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S01000000_37 aLambdaS1S01000000_37, Object obj) {
        final StretchNode currentStretchNode = (StretchNode) obj;
        Intrinsics.checkNotNullParameter(currentStretchNode, "currentStretchNode");
        final C1869320ydT c1869320ydT = (C1869320ydT) aLambdaS1S01000000_37.l3;
        final ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS1S01000000_37.l2;
        final ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) aLambdaS1S01000000_37.l5;
        final Context context = (Context) aLambdaS1S01000000_37.l0;
        final Function1 function1 = (Function1) aLambdaS1S01000000_37.l1;
        final HashMap map = (HashMap) aLambdaS1S01000000_37.l9;
        final TempoTemplateCard tempoTemplateCard = (TempoTemplateCard) aLambdaS1S01000000_37.l7;
        final TempoView tempoView = (TempoView) aLambdaS1S01000000_37.l8;
        final Map map2 = (Map) aLambdaS1S01000000_37.l6;
        ((C1237680iCh) aLambdaS1S01000000_37.l4).LIZ(new Runnable() { // from class: X.0yf3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1870310yf4 abstractC1870310yf4LIZLLL;
                NodeHolder nodeHolderLJ;
                StretchNode stretchNode;
                String id = currentStretchNode.getId();
                if (currentStretchNode.getLazyBuildView() || (abstractC1870310yf4LIZLLL = c1869320ydT.LIZ.LIZLLL(currentStretchNode.getTagName())) == null || (nodeHolderLJ = BuildViewTreeTaskKt.LJ(c1869320ydT, concurrentHashMap, concurrentHashMap2, currentStretchNode, abstractC1870310yf4LIZLLL, context, function1)) == null) {
                    return;
                }
                concurrentHashMap.put(id, nodeHolderLJ);
                HashMap<String, Boolean> map3 = map;
                synchronized (map3) {
                    map3.put(id, Boolean.TRUE);
                }
                String parentId = currentStretchNode.getParentId();
                NodeHolder nodeHolder = null;
                if (parentId != null && (stretchNode = map2.get(parentId)) != null) {
                    AbstractC1870310yf4 abstractC1870310yf4LIZLLL2 = c1869320ydT.LIZ.LIZLLL(stretchNode.getTagName());
                    if (abstractC1870310yf4LIZLLL2 == null) {
                        return;
                    }
                    NodeHolder nodeHolderLJ2 = BuildViewTreeTaskKt.LJ(c1869320ydT, concurrentHashMap, concurrentHashMap2, stretchNode, abstractC1870310yf4LIZLLL2, context, function1);
                    if (nodeHolderLJ2 != null) {
                        C1869320ydT c1869320ydT2 = c1869320ydT;
                        TempoView tempoView2 = tempoView;
                        ConcurrentHashMap<String, NodeHolder> concurrentHashMap3 = concurrentHashMap;
                        nodeHolderLJ2.LIZJ(c1869320ydT2, tempoView2);
                        concurrentHashMap3.put(stretchNode.getId(), nodeHolderLJ2);
                        nodeHolder = nodeHolderLJ2;
                    }
                }
                BuildViewTreeTaskKt.LIZJ(tempoTemplateCard, currentStretchNode, nodeHolderLJ, nodeHolder, tempoView, false);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S01000000_37 aLambdaS1S01000000_37, Object obj) {
        C1869250ydM c1869250ydM;
        String str = (String) obj;
        if (!DefaultPipeLineController.LIZIZ("beforeApplyView", (InterfaceC1869510ydm) aLambdaS1S01000000_37.l4, (C1869320ydT) aLambdaS1S01000000_37.l3, (TempoView) aLambdaS1S01000000_37.l5, (Function3) aLambdaS1S01000000_37.l2, (C1869810yeG) aLambdaS1S01000000_37.l6)) {
            ((C1869320ydT) aLambdaS1S01000000_37.l3).LJIILJJIL.set(Boolean.TRUE);
            ((C1869320ydT) aLambdaS1S01000000_37.l3).LJFF.LJ(System.currentTimeMillis(), "main_thread_start_timestamps");
            ((C1869320ydT) aLambdaS1S01000000_37.l3).LJFF.LJ(System.currentTimeMillis(), "addview_start_timestamps");
            C1869480ydj.LIZ((C1869320ydT) aLambdaS1S01000000_37.l3, (TempoView) aLambdaS1S01000000_37.l5, (ConcurrentHashMap) aLambdaS1S01000000_37.l9, (TempoTemplateCard) ((Ref.ObjectRef) aLambdaS1S01000000_37.l0).element);
            C1869390yda.LIZ("TempoLoad", new ALambdaS868S0100000_37((C1869320ydT) aLambdaS1S01000000_37.l3, 247));
            NotificationsTaskKt.LIZ((C1869320ydT) aLambdaS1S01000000_37.l3, (TempoView) aLambdaS1S01000000_37.l5, (TempoTemplateCard) ((Ref.ObjectRef) aLambdaS1S01000000_37.l0).element);
            C1869320ydT c1869320ydT = (C1869320ydT) aLambdaS1S01000000_37.l3;
            TempoView rootView = (TempoView) aLambdaS1S01000000_37.l5;
            Map data = (Map) aLambdaS1S01000000_37.l1;
            C996070bv0 viewLoadConfig = (C996070bv0) aLambdaS1S01000000_37.l8;
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(viewLoadConfig, "viewLoadConfig");
            if (c1869320ydT != null && (c1869250ydM = c1869320ydT.LJI) != null) {
                c1869320ydT.LIZ.getClass();
                ITempoTagShowService iTempoTagShowService = (ITempoTagShowService) ServiceManager.get().getServiceForReal(ITempoTagShowService.class);
                if (iTempoTagShowService != null) {
                    iTempoTagShowService.LIZIZ(c1869250ydM);
                }
            }
            C1869320ydT c1869320ydT2 = (C1869320ydT) aLambdaS1S01000000_37.l3;
            Function3 function3 = (Function3) aLambdaS1S01000000_37.l2;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S01000000_37.l7;
            if (function3 != null) {
                function3.invoke(c1869320ydT2, objectRef.element, str);
            }
            ((C1869320ydT) aLambdaS1S01000000_37.l3).LJIILJJIL.set(Boolean.FALSE);
            C1869810yeG c1869810yeG = (C1869810yeG) aLambdaS1S01000000_37.l6;
            if (c1869810yeG != null) {
                c1869810yeG.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S01000000_37(C1237680iCh c1237680iCh, C1237680iCh c1237680iCh2, C1869320ydT c1869320ydT, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, ConcurrentHashMap<String, NodeHolder> concurrentHashMap2, Context context, Function1<? super CreateFrom, Unit> function1, HashMap<String, Boolean> map, TempoTemplateCard tempoTemplateCard, TempoView tempoView, Map<String, StretchNode> map2) {
        super(1);
        this.$t = map2;
        this.l4 = c1237680iCh;
        this.l3 = c1237680iCh2;
        this.l2 = c1869320ydT;
        this.l5 = concurrentHashMap;
        this.l0 = concurrentHashMap2;
        this.l1 = context;
        this.l9 = function1;
        this.l7 = map;
        this.l8 = tempoTemplateCard;
        this.l6 = tempoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S01000000_37(InterfaceC1869510ydm interfaceC1869510ydm, InterfaceC1869510ydm interfaceC1869510ydm2, C1869320ydT c1869320ydT, TempoView tempoView, Function3<? super C1869320ydT, ? super List<C1869690ye4>, ? super String, Unit> function3, C1869810yeG c1869810yeG, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, Ref.ObjectRef<TempoTemplateCard> objectRef, Map<String, ? extends Object> map, C996070bv0 c996070bv0, Ref.ObjectRef<List<C1869690ye4>> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l4 = interfaceC1869510ydm;
        this.l3 = interfaceC1869510ydm2;
        this.l5 = c1869320ydT;
        this.l2 = tempoView;
        this.l6 = function3;
        this.l9 = c1869810yeG;
        this.l0 = concurrentHashMap;
        this.l1 = objectRef;
        this.l8 = map;
        this.l7 = c996070bv0;
    }
}
