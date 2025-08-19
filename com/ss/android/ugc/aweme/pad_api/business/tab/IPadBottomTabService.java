package com.ss.android.ugc.aweme.pad_api.business.tab;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_impl.business.tab.PadBottomTabService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public interface IPadBottomTabService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    int LIZ(FragmentActivity fragmentActivity);

    boolean LIZIZ();

    Object LIZJ();

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IPadBottomTabService getInstance() {
            IPadBottomTabService iPadBottomTabServiceLIZLLL;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBottomTabService.class, false);
            if (serviceFromMap != null) {
                iPadBottomTabServiceLIZLLL = (IPadBottomTabService) serviceFromMap;
            } else {
                iPadBottomTabServiceLIZLLL = PadBottomTabService.LIZLLL();
            }
            Intrinsics.checkNotNullExpressionValue(iPadBottomTabServiceLIZLLL, "getService(...)");
            return iPadBottomTabServiceLIZLLL;
        }
    }
}
