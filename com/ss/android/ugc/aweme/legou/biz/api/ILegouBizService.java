package com.ss.android.ugc.aweme.legou.biz.api;

import X.AbstractC1022410cbU;
import X.C0N8X;
import X.C1790490waK;
import X.C1BKW;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface ILegouBizService {
    public static final C0N8X LIZ = C0N8X.LIZ;

    Map<String, Object> LIZ(String str);

    void LIZIZ();

    void LIZJ(Context context, AbstractC1022410cbU abstractC1022410cbU);

    void LIZLLL(Aweme aweme, String str);

    void LJ();

    void LJFF();

    List<C1790490waK> LJI();

    void LJII();

    void LJIIIIZZ();

    void LJIIIZ();

    void LJIIJ();

    void LJIIJJI(String str);

    void LJIIL();

    void LJIILIIL(Map map);

    void LJIILJJIL();

    void LJIILL();

    void LJIILLIIL();

    void LJIIZILJ();

    void LJIJ(Function1 function1);

    void LJIJI();

    void LJIJJ(String str);

    void LJIJJLI();

    void LJIL();

    void LJJ();

    void LJJI();

    void LJJIFFI();

    void LJJII();

    void LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL(View view, Object obj);

    void LJJIIZ();

    void LJJIIZI();

    void LJJIJ();

    void LJJIJIIJI();

    void LJJIJIIJIL();

    void LJJIJIL();

    void LJJIJL();

    Map<String, String> getExtraMobParams(String str, MainPageMobEvent mainPageMobEvent, C1BKW c1bkw);

    void shouldShowInnerPush(InnerPushMessage innerPushMessage);

    /* renamed from: com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService$-CC, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ILegouBizService get() {
            ILegouBizService.LIZ.getClass();
            ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
            Intrinsics.checkNotNullExpressionValue(iLegouBizServiceLJJIJLIJ, "getService(...)");
            return iLegouBizServiceLJJIJLIJ;
        }
    }
}
