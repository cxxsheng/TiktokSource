package com.ss.android.ugc.aweme.commercialize.utils.adrouter;

import X.C1554520qRj;
import X.C1558860qYj;
import X.InterfaceC1565110qio;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAdRouterHandlerDepend {
    boolean LIZ(Aweme aweme);

    AbsAdRouterHandler LIZIZ();

    AbsAdRouterHandler LIZJ();

    AbsAdRouterHandler LIZLLL();

    AbsAdRouterHandler LJ(Function1<? super Boolean, Unit> function1);

    AbsAdRouterHandler LJFF();

    String LJI(Aweme aweme, String str);

    AbsAdRouterHandler LJII();

    String LJIIIIZZ(String str, String str2);

    AbsAdRouterHandler LJIIIZ(Function1<? super Boolean, Unit> function1);

    void LJIIJ(Aweme aweme);

    List<AbsAdRouterHandler> LJIIJJI();

    AbsAdRouterHandler LJIIL();

    AbsAdRouterHandler LJIILIIL();

    void LJIILJJIL(Aweme aweme);

    AbsAdRouterHandler LJIILL(Function1<? super Boolean, Unit> function1);

    AbsAdRouterHandler LJIILLIIL();

    AbsAdRouterHandler LJIIZILJ();

    AbsAdRouterHandler LJIJ();

    boolean LJIJI(C1554520qRj c1554520qRj, Activity activity);

    AbsAdRouterHandler LJIJJ();

    List<AbsAdRouterHandler> LJIJJLI();

    String LJIL();

    List<AbsAdRouterHandler> LJJ();

    AbsAdRouterHandler LJJI();

    AbsAdRouterHandler LJJIFFI();

    AbsAdRouterHandler LJJII();

    List<AbsAdRouterHandler> LJJIII();

    void LJJIIJ(String str);

    boolean LJJIIJZLJL(C1554520qRj c1554520qRj, Context context);

    AbsAdRouterHandler LJJIIZ();

    AbsAdRouterHandler LJJIIZI();

    void LJJIJ(Context context, JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio);

    boolean LJJIJIIJI(Context context, String str, Uri uri, C1554520qRj c1554520qRj);

    String LJJIJIIJIL(Aweme aweme, String str);

    boolean LJJIJIL(String str);

    AbsAdRouterHandler LJJIJL();

    String LJJIJLIJ(C1558860qYj c1558860qYj);

    boolean LJJIL(int i, Context context, Aweme aweme);

    AbsAdRouterHandler LJJIZ();

    boolean LJJJ(Context context, Bundle bundle, String str);

    String handleQianchuanGoodsDetailOpenUrl(String str, String str2, String str3);

    boolean open(Context context, String str);

    boolean startAdsAppActivity(Context context, String str);
}
