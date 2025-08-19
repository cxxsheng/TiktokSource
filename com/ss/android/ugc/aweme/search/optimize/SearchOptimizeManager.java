package com.ss.android.ugc.aweme.search.optimize;

import X.C0Z8B;
import X.C898710Z7i;
import X.C898740Z7l;
import X.C898760Z7n;
import X.InterfaceC898840Z7v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS72S1000000_21;
import kotlin.jvm.internal.ALambdaS91S0110000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchOptimizeManager {
    public final HashMap<String, C898740Z7l> LIZ = new HashMap<>();

    public final class EventDispatcher implements InterfaceC898840Z7v {
        public final ArrayList<C0Z8B> LIZ;

        @Override // X.InterfaceC898840Z7v
        public final void LIZIZ(String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            LIZLLL(new ALambdaS72S1000000_21(scene, 7));
        }

        public final void LIZLLL(Function1<? super C0Z8B, Unit> function1) {
            Iterator<C0Z8B> it = this.LIZ.iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
        }

        public EventDispatcher(String pageName, ArrayList currentPageOptimizeList) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(currentPageOptimizeList, "currentPageOptimizeList");
            this.LIZ = currentPageOptimizeList;
        }

        @Override // X.InterfaceC898840Z7v
        public final void LIZ(ResponseStatus responseStatus, C898710Z7i c898710Z7i) {
            Intrinsics.checkNotNullParameter(responseStatus, "responseStatus");
            LIZLLL(new ALambdaS494S0200000_21(responseStatus, c898710Z7i, 63));
        }

        @Override // X.InterfaceC898840Z7v
        public final void LIZJ(boolean z, C898760Z7n c898760Z7n) {
            LIZLLL(new ALambdaS91S0110000_21(z, c898760Z7n, 1));
        }

        @Override // X.InterfaceC898840Z7v
        public final void LJJJIL(Object model, C898760Z7n c898760Z7n) {
            Intrinsics.checkNotNullParameter(model, "model");
            LIZLLL(new ALambdaS494S0200000_21(model, c898760Z7n, 62));
        }
    }
}
