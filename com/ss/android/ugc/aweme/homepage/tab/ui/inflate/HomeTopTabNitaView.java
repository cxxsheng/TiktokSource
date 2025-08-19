package com.ss.android.ugc.aweme.homepage.tab.ui.inflate;

import X.C1BGJ;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.Nita;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.tab.ui.inflate.HomeTopTabNitaView;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeTopTabNitaView extends C1BGJ {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(534));

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{0};
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "HomeTopTabNitaView";
    }

    @Override // X.C1BGJ, com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return new NitaViewFactory() { // from class: X.1BQA
            @Override // com.bytedance.nita.view.NitaViewFactory
            public final String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public final View inflate(Context context, ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                HomeTopTabNitaView homeTopTabNitaView = (HomeTopTabNitaView) Nita.INSTANCE.getNitaView("HomeTopTabNitaView");
                homeTopTabNitaView.getClass();
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility == null || !Intrinsics.areEqual(topTabAbility.getViewModel().a.getValue(), Boolean.TRUE)) {
                    SystemClock.elapsedRealtime();
                    C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                    for (String tabId : C2208461BOv.LIZIZ().LIZLLL()) {
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) homeTopTabNitaView.a.getValue();
                        C1BVU tabViewDelegate = new C1FJ3(context).getTabViewDelegate();
                        tabViewDelegate.C4(tabId);
                        if (C1BTA.LIZIZ.LJIILLIIL(tabId)) {
                            tabViewDelegate.o4(1);
                        } else {
                            Intrinsics.checkNotNullParameter(tabId, "tabId");
                            Integer num = (Integer) ((LinkedHashMap) C1BOT.LIZ).get(tabId);
                            if (num != null) {
                                if (num.intValue() == 1) {
                                    tabViewDelegate.o4(1);
                                } else if (num.intValue() == 4) {
                                    tabViewDelegate.o4(4);
                                } else if (num.intValue() == 3) {
                                    tabViewDelegate.o4(3);
                                }
                            }
                        }
                        concurrentHashMap.put(tabId, tabViewDelegate);
                    }
                }
                return new View(context);
            }
        };
    }
}
