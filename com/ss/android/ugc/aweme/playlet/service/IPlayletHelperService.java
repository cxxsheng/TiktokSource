package com.ss.android.ugc.aweme.playlet.service;

import X.C0XEQ;
import X.C1025120cfr;
import X.InterfaceC1693070u3C;
import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes28.dex */
public interface IPlayletHelperService {
    void LIZ(Long l, Aweme aweme);

    Object LIZIZ(Fragment fragment, C1025120cfr c1025120cfr, VideoItemParams videoItemParams);

    InterfaceC1693070u3C LIZJ(FragmentActivity fragmentActivity);

    void LIZLLL(VideoItemParams videoItemParams);

    boolean LJ(String str);

    Aweme LJFF(FragmentActivity fragmentActivity, String str);

    String LJI(Fragment fragment, String str, Aweme aweme, FeedParam feedParam);

    String LJII(String str);

    void LJIIIIZZ(Aweme aweme, String str, String str2, String str3);

    boolean LJIIIZ(Aweme aweme);

    void LJIIJ();

    QIPresenter LJIIJJI();

    Map<String, String> LJIIL(Aweme aweme, String str);

    void LJIILIIL(VideoItemParams videoItemParams);

    void LJIILJJIL(FragmentActivity fragmentActivity, HashMap<String, String> map);

    boolean LJIILL(String str);

    void LJIILLIIL(C0XEQ c0xeq);

    boolean LJIIZILJ(Aweme aweme);

    boolean LJIJ();

    void LJIJI(C0XEQ c0xeq);

    void LJIJJ(Aweme aweme, Long l, boolean z);

    boolean LJIJJLI(String str);

    void LJIL(Boolean bool, Long l, String str, String str2, String str3);

    void LJJ(int i);

    void LJJI(Context context, Aweme aweme, String str, String str2);

    boolean LJJIFFI();

    void LJJII(View view, Aweme aweme);

    boolean LJJIII();

    Object LJJIIJ();

    String LJJIIJZLJL(Aweme aweme, String str);

    QUIModule LJJIIZ(boolean z);

    boolean LJJIIZI(Aweme aweme, String str);

    boolean LJJIJ(Aweme aweme, String str);

    Map LJJIJIIJI(Aweme aweme, String str);

    void LJJIJIIJIL(Pair<String, Long> pair);

    boolean LJJIJIL(FragmentActivity fragmentActivity);

    boolean LJJIJL(Object obj);

    int LJJIJLIJ();

    Boolean LJJIL(User user);

    boolean LJJIZ();

    void LJJJ(Context context, String str);

    void setPreviousPage(String str);
}
