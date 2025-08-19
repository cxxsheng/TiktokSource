package com.ss.android.ugc.aweme.projectscreen_api.api;

import X.C094H;
import X.C2264901De9;
import X.InterfaceC23545094i;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.CastInnerService;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public interface ICastInnerService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    boolean LIZ();

    void LIZIZ(Context context, Aweme aweme, List<? extends Aweme> list, HashMap<String, String> map, HashMap<String, String> map2);

    void LIZJ(C2264901De9 c2264901De9);

    void LIZLLL(Aweme aweme, boolean z);

    void LJ(Aweme aweme, Long l, boolean z);

    void LJFF(C2264901De9 c2264901De9, View view);

    InterfaceC23545094i LJI(Context context, ViewGroup viewGroup, String str);

    boolean LJII();

    C094H LJIIIIZZ();

    View LJIIIZ(C2264901De9 c2264901De9);

    void LJIIJ();

    void LJIIJJI(String str);

    void updateCastCtrlViewStatus(View view, boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final ICastInnerService getInstance() {
            ICastInnerService iCastInnerServiceLJIIL;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICastInnerService.class, false);
            if (serviceFromMap != null) {
                iCastInnerServiceLJIIL = (ICastInnerService) serviceFromMap;
            } else {
                iCastInnerServiceLJIIL = CastInnerService.LJIIL();
            }
            Intrinsics.checkNotNullExpressionValue(iCastInnerServiceLJIIL, "getService(...)");
            return iCastInnerServiceLJIIL;
        }
    }
}
