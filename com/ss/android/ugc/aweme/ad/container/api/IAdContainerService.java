package com.ss.android.ugc.aweme.ad.container.api;

import X.AbstractC1550400qL5;
import X.C1508580pFd;
import X.C1521150pZu;
import X.C1554280qRL;
import X.C1554370qRU;
import X.C1554480qRf;
import X.C1554520qRj;
import X.C1569610qq4;
import X.C18YM;
import X.InterfaceC1553080qPP;
import X.InterfaceC1569490qps;
import X.ViewOnTouchListenerC1550940qLx;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.SearchXScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.XScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IAdContainerService {
    boolean LIZ(Context context, Bundle bundle, AwemeRawAd awemeRawAd);

    boolean LIZIZ(String str);

    InterfaceC1569490qps LIZJ(String str);

    boolean LIZLLL(Context context, String str, AwemeRawAd awemeRawAd);

    void LJ(Context context, String str);

    View LJFF(AbstractC1550400qL5 abstractC1550400qL5);

    boolean LJI(Context context, String str, C1554520qRj c1554520qRj);

    boolean LJII(Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2, C1554370qRU c1554370qRU, boolean z3);

    Bundle LJIIIIZZ(Context context, Aweme aweme, String str);

    String LJIIIZ(Context context, Bundle bundle, C1554480qRf c1554480qRf);

    String LJIIJ(String str);

    C1521150pZu LJIIJJI();

    boolean LJIIL(C1554280qRL c1554280qRL);

    boolean LJIILIIL(C1554280qRL c1554280qRL);

    boolean LJIILJJIL(C1554520qRj c1554520qRj, Context context);

    XScreenLandPageDialogFragment LJIILL(Aweme aweme, String str, String str2);

    boolean LJIILLIIL(Context context, AwemeRawAd awemeRawAd, Bundle bundle, Bundle bundle2);

    ViewOnTouchListenerC1550940qLx LJIIZILJ(Context context, Bundle bundle, boolean z, C1508580pFd c1508580pFd);

    C1569610qq4 LJIJ();

    SearchXScreenLandPageDialogFragment LJIJI(Bundle bundle, Aweme aweme);

    boolean LJIJJ(Context context, String str, C18YM c18ym, long j, String str2, int i);

    IRifleContainerHandler LJIJJLI(AbstractC1550400qL5 abstractC1550400qL5);

    InterfaceC1553080qPP getDepend();
}
