package com.bytedance.android.window.shop;

import X.C0NP7;
import X.C1G3B;
import X.C1G3D;
import X.C1G3F;
import X.C1G3G;
import X.C1G3J;
import X.C1G3K;
import X.C1G3O;
import X.C1G3P;
import X.C1G3R;
import X.C1G3W;
import X.C1G3Y;
import com.bytedance.android.ec.window.base.common.taskgraph.collector.stub.TimePointProcessorNode;
import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.vo.ShopComponentResponseVO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes47.dex */
public final class WindowLaunchTask {
    public static final C1G3K<Unit, Unit> LIZ = new C1G3K<>("window_source");
    public static final C1G3J<Unit, Unit> LIZIZ = new C1G3K<IN, OUT>("window_create") { // from class: X.1G3J
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    };
    public static final C1G3K<Unit, Unit> LIZJ = new C1G3K<>("window_create_done");
    public static final C1G3J<Unit, WindowTabInfoProvider> LIZLLL = new C1G3K<IN, OUT>("window_tab") { // from class: X.1G3J
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    };
    public static final C1G3J<Unit, C0NP7> LJ = new C1G3K<IN, OUT>("window_header") { // from class: X.1G3J
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    };
    public static final C1G3J<Unit, ShopComponentResponseVO> LJFF = new C1G3K<IN, OUT>("window_component") { // from class: X.1G3J
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    };
    public static final C1G3J<WindowTabInfoProvider, Unit> LJI = new C1G3K<IN, OUT>("tab_render") { // from class: X.1G3J
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    };
    public static final C1G3J<C0NP7, Unit> LJII = new C1G3K<IN, OUT>("header_render") { // from class: X.1G3J
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    };
    public static final C1G3J<ShopComponentResponseVO, Unit> LJIIIIZZ = new C1G3K<IN, OUT>("component_render") { // from class: X.1G3J
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    };
    public static final C1G3K<Unit, Unit> LJIIIZ = new C1G3K<>("tab_render_done");
    public static final C1G3K<Unit, Unit> LJIIJ = new C1G3K<>("header_render_done");
    public static final C1G3K<Unit, Unit> LJIIJJI = new C1G3K<>("component_render_done");
    public static final C1G3K<Unit, Unit> LJIIL = new C1G3K<>("window_done");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.1G3D, X.1G3E] */
    public static C1G3B LIZ(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        C1G3B c1g3b = new C1G3B(new C1G3O(0));
        C1G3Y c1g3y = new C1G3Y();
        List processors = CollectionsKt__CollectionsJVMKt.listOf(c1g3y);
        Intrinsics.checkNotNullParameter(processors, "processors");
        C1G3O c1g3o = c1g3b.LIZ;
        c1g3o.getClass();
        C1G3W c1g3w = c1g3o.LIZ;
        c1g3w.getClass();
        c1g3w.LIZ.addAll(processors);
        final C1G3K<Unit, Unit> c1g3k = LIZ;
        final AFLambdaS410S0000000_50 aFLambdaS410S0000000_50 = AFLambdaS410S0000000_50.get$arr$(27);
        ?? r10 = new C1G3D<IN, OUT>(c1g3k, aFLambdaS410S0000000_50) { // from class: X.1G3E
            @Override // X.C1G3F
            public final NodeType LIZJ() {
                return NodeType.SOURCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1g3k, aFLambdaS410S0000000_50, null);
                Intrinsics.checkNotNullParameter(c1g3k, "nodeId");
                Intrinsics.checkNotNullParameter(aFLambdaS410S0000000_50, "taskAction");
            }

            @Override // X.C1G3D, X.C1G3F
            public final Object LIZ(C1G3F<?, IN> c1g3f, IN in, C1G3O c1g3o2, Continuation<? super OUT> continuation) {
                if (c1g3f == null) {
                    return C1G3D.LJ(c1g3o2, this, c1g3f, in, continuation);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SourceNode should not have previous node, current preNode is ");
                sb.append(c1g3f);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        };
        TimePointProcessorNode timePointProcessorNode = new TimePointProcessorNode(LIZIZ);
        C1G3G c1g3g = new C1G3G(LIZJ, AFLambdaS410S0000000_50.get$arr$(26), null);
        TimePointProcessorNode timePointProcessorNode2 = new TimePointProcessorNode(LIZLLL);
        TimePointProcessorNode timePointProcessorNode3 = new TimePointProcessorNode(LJ);
        TimePointProcessorNode timePointProcessorNode4 = new TimePointProcessorNode(LJFF);
        TimePointProcessorNode timePointProcessorNode5 = new TimePointProcessorNode(LJII);
        TimePointProcessorNode timePointProcessorNode6 = new TimePointProcessorNode(LJI);
        TimePointProcessorNode timePointProcessorNode7 = new TimePointProcessorNode(LJIIIIZZ);
        C1G3G c1g3g2 = new C1G3G(LJIIIZ, AFLambdaS410S0000000_50.get$arr$(25), null);
        C1G3G c1g3g3 = new C1G3G(LJIIJ, AFLambdaS410S0000000_50.get$arr$(24), null);
        C1G3G c1g3g4 = new C1G3G(LJIIJJI, AFLambdaS410S0000000_50.get$arr$(23), null);
        final C1G3K<Unit, Unit> c1g3k2 = LJIIL;
        final ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(c1g3y, 32);
        C1G3F c1g3f = new C1G3G<IN, OUT>(c1g3k2, aLambdaS931S0100000_47) { // from class: X.1G3H
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1g3k2, aLambdaS931S0100000_47, null);
                Intrinsics.checkNotNullParameter(c1g3k2, "nodeId");
                Intrinsics.checkNotNullParameter(aLambdaS931S0100000_47, "taskAction");
            }
        };
        r10.LIZLLL(timePointProcessorNode);
        timePointProcessorNode.LJFF(c1g3g);
        r10.LIZLLL(timePointProcessorNode3);
        timePointProcessorNode3.LIZLLL(timePointProcessorNode5);
        timePointProcessorNode5.LJFF(c1g3g3);
        r10.LIZLLL(timePointProcessorNode2);
        r10.LIZLLL(timePointProcessorNode4);
        C1G3R.LIZ(timePointProcessorNode3, timePointProcessorNode2, AFLambdaS427S0000000_14.get$arr$(8)).LIZLLL(timePointProcessorNode6);
        timePointProcessorNode6.LJFF(c1g3g2);
        C1G3R.LIZ(timePointProcessorNode2, timePointProcessorNode4, AFLambdaS427S0000000_14.get$arr$(9)).LIZLLL(timePointProcessorNode7);
        timePointProcessorNode7.LJFF(c1g3g4);
        WindowLaunchTask$makeWindowPipeline$7 transformer = (WindowLaunchTask$makeWindowPipeline$7) new Function3<Unit, Unit, Unit, Unit>() { // from class: com.bytedance.android.window.shop.WindowLaunchTask$makeWindowPipeline$7
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit, Unit unit2, Unit unit3) {
                Intrinsics.checkNotNullParameter(unit, "<unused var>");
                Intrinsics.checkNotNullParameter(unit2, "<unused var>");
                Intrinsics.checkNotNullParameter(unit3, "<unused var>");
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        C1G3P c1g3p = new C1G3P(new C1G3K(C1G3R.LIZIZ(timePointProcessorNode5, timePointProcessorNode6, timePointProcessorNode7)), transformer);
        timePointProcessorNode5.LIZLLL((C1G3F) c1g3p.LJIIJ.LIZ);
        timePointProcessorNode6.LIZLLL((C1G3F) c1g3p.LJIIJ.LIZIZ);
        timePointProcessorNode7.LIZLLL((C1G3F) c1g3p.LJIIJ.LIZJ);
        c1g3p.LJFF(c1g3f);
        c1g3b.LIZ(r10, Unit.INSTANCE, coroutineScope);
        return c1g3b;
    }
}
