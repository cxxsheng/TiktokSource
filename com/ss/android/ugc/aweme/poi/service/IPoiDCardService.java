package com.ss.android.ugc.aweme.poi.service;

import X.C1011340cJd;
import X.C1011360cJf;
import X.C1011510cJu;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.Map;

/* loaded from: classes17.dex */
public interface IPoiDCardService {
    boolean LIZ(Aweme aweme);

    Object LIZIZ(DCardProvideParam dCardProvideParam, boolean z);

    int LIZJ(QContext qContext);

    void LIZLLL(String str, String str2);

    void LJ(int i);

    void LJFF(C1011340cJd c1011340cJd);

    void LJI(C1011360cJf c1011360cJf);

    void LJII(LifeServiceCardStatus lifeServiceCardStatus, Aweme aweme, String str, LifeServiceCardLinkType lifeServiceCardLinkType, String str2);

    int LJIIIIZZ();

    void LJIIIZ(Aweme aweme, Integer num, String str, String str2, String str3);

    void LJIIJ(int i, Context context, Aweme aweme, Integer num, String str, String str2, String str3);

    void LJIIJJI(Aweme aweme, String str);

    void LJIIL();

    void LJIILIIL(String str, C1011510cJu c1011510cJu);

    Map LJIILJJIL(String str);

    void LJIILL(Aweme aweme, String str);

    boolean LJIILLIIL(FragmentActivity fragmentActivity);

    boolean LJIIZILJ(int i);
}
