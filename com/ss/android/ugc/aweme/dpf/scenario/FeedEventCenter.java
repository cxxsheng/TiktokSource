package com.ss.android.ugc.aweme.dpf.scenario;

import X.InterfaceC1276680jDb;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedEventCenter {
    public static final FeedEventCenter LIZ = new FeedEventCenter();
    public static final ConcurrentHashSet<InterfaceC1276680jDb> LIZIZ = new ConcurrentHashSet<>();
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public final void LIZ(int i) {
        LIZJ = true;
        Iterator<InterfaceC1276680jDb> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ(i);
        }
        MapModeKtxKt.runOnUiThread(this, ((Number) FeedLoadMoreDuration.LIZ.getValue()).intValue(), AFLambdaS325S0000000_27.get$arr$(567));
    }

    public final void LIZIZ(final String tabId, final String refreshType, final Map map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        LIZLLL = true;
        Iterator<InterfaceC1276680jDb> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIJJLI(tabId, refreshType);
        }
        MapModeKtxKt.runOnUiThread(this, ((Number) FeedLoadMoreDuration.LIZ.getValue()).intValue(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.dpf.scenario.FeedEventCenter$onRefresh$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                FeedEventCenter feedEventCenter = FeedEventCenter.LIZ;
                String str = tabId;
                String str2 = refreshType;
                if (FeedEventCenter.LIZLLL) {
                    Iterator<InterfaceC1276680jDb> it2 = FeedEventCenter.LIZIZ.iterator();
                    while (it2.hasNext()) {
                        it2.next().LJIIL(str, str2);
                    }
                    FeedEventCenter.LIZLLL = false;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
