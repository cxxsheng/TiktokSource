package com.ss.android.ugc.aweme.homepage.cta.ui;

import X.C1BGJ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.cta.ui.TopCornerEntranceNitaView;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TopCornerEntranceNitaView extends C1BGJ {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(345));

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{0};
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "TopCornerEntranceNitaView";
    }

    @Override // X.C1BGJ, com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return new NitaViewFactory() { // from class: X.14VY
            @Override // com.bytedance.nita.view.NitaViewFactory
            public final String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public final View inflate(Context context, ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                TopCornerEntranceNitaView topCornerEntranceNitaView = (TopCornerEntranceNitaView) Nita.INSTANCE.getNitaView("TopCornerEntranceNitaView");
                topCornerEntranceNitaView.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inflate, context: ");
                sb.append(context);
                Log.i("TopCornerEntranceNitaView", StringBuilderCache.release(sb));
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && Intrinsics.areEqual(topTabAbility.getViewModel().a.getValue(), Boolean.TRUE)) {
                    Log.i("TopCornerEntranceNitaView", "has create in main thread, abort nita inflate.");
                } else {
                    C14VR c14vr = C14VR.LIZ;
                    ALambdaS514S0200000_41 aLambdaS514S0200000_41 = new ALambdaS514S0200000_41(topCornerEntranceNitaView, context, 6);
                    List<C966080b8d> listLIZIZ = C14VR.LIZJ;
                    if (listLIZIZ == null) {
                        listLIZIZ = c14vr.LIZIZ();
                    }
                    Iterator<C966080b8d> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        aLambdaS514S0200000_41.invoke(it.next());
                    }
                    List<C966080b8d> listLIZ = C14VR.LIZIZ;
                    if (listLIZ == null) {
                        listLIZ = c14vr.LIZ();
                    }
                    Iterator<T> it2 = listLIZ.iterator();
                    while (it2.hasNext()) {
                        aLambdaS514S0200000_41.invoke(it2.next());
                    }
                }
                return new View(context);
            }
        };
    }
}
