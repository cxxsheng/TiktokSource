package com.ss.android.ugc.aweme.projectscreen_api.api;

import X.C094F;
import X.C1092160ePz;
import X.C2264901De9;
import X.InterfaceC23545094i;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.XiGuaLandscapeVideoCastSourceUIDependImpl;
import com.ss.android.ugc.aweme.projectscreen_impl.service.CastService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface ICastService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    void LIZ();

    void LIZIZ();

    void LIZJ();

    void LIZLLL(C2264901De9 c2264901De9);

    InterfaceC23545094i LJ(Context context, ViewGroup viewGroup);

    void LJFF();

    int LJI(Aweme aweme);

    void LJII(Aweme aweme, XiGuaLandscapeVideoCastSourceUIDependImpl.AnonymousClass1 anonymousClass1);

    boolean LJIIIIZZ(Aweme aweme);

    boolean LJIIIZ(Aweme aweme, String str, boolean z);

    boolean LJIIJ(Aweme aweme, String str, boolean z);

    void LJIIJJI(List<String> list);

    boolean LJIIL(String str);

    void LJIILIIL(View view, FragmentActivity fragmentActivity, C1092160ePz c1092160ePz);

    void LJIILJJIL(C2264901De9 c2264901De9);

    View LJIILL(C2264901De9 c2264901De9);

    boolean LJIILLIIL(Aweme aweme);

    void LJIIZILJ(C2264901De9 c2264901De9);

    boolean LJIJ();

    int LJIJI();

    void LJIJJ(C2264901De9 c2264901De9);

    void LJIJJLI(JSONObject jSONObject, C2264901De9 c2264901De9);

    C094F getViewModel();

    void init();

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final ICastService getInstance() {
            ICastService iCastServiceLJIL;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICastService.class, false);
            if (serviceFromMap != null) {
                iCastServiceLJIL = (ICastService) serviceFromMap;
            } else {
                iCastServiceLJIL = CastService.LJIL();
            }
            Intrinsics.checkNotNullExpressionValue(iCastServiceLJIL, "getService(...)");
            return iCastServiceLJIL;
        }
    }
}
