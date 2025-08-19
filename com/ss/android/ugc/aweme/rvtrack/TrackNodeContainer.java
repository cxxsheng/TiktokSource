package com.ss.android.ugc.aweme.rvtrack;

import X.C1067440dm7;
import X.C1068810doK;
import X.InterfaceC1067450dm8;
import android.view.View;
import androidx.lifecycle.ViewModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TrackNodeContainer extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final HashMap<Integer, InterfaceC1067450dm8> a = new HashMap<>();

    public final Map<String, String> Yk1(View view) {
        View rootView;
        InterfaceC1067450dm8 interfaceC1067450dm8;
        HashMap map = new HashMap();
        if (view != null && (rootView = view.getRootView()) != null) {
            int i = 0;
            while (view != rootView) {
                if (this.a.containsKey(Integer.valueOf(view.hashCode())) && (interfaceC1067450dm8 = this.a.get(Integer.valueOf(view.hashCode()))) != null) {
                    ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(map, (HashMap<String, Object>) 81);
                    for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZIZ(interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList())).entrySet()) {
                        String str = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (!map.containsKey(str) || C1068810doK.LIZIZ(str)) {
                            aLambdaS941S0100000_4.invoke(str, String.valueOf(value));
                        }
                    }
                }
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
                i++;
                if (view == null || view.getParent() == null || Intrinsics.areEqual(view, view.getParent()) || i > 1000) {
                    break;
                }
            }
            return map;
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
