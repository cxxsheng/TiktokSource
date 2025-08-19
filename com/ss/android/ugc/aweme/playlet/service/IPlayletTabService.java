package com.ss.android.ugc.aweme.playlet.service;

import X.C1023160cch;
import X.C1B22;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabContainerFragment;
import com.ss.android.ugc.aweme.playlet.tab.landing.MPFPlayletTabLandingComponent;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes42.dex */
public interface IPlayletTabService {
    public static final C1023160cch LIZ = C1023160cch.LIZ;

    void LIZ(Map<String, String> map);

    C1B22 LIZIZ(int i);

    int LIZJ();

    boolean LIZLLL();

    void LJ(String str);

    void LJFF(Map<String, String> map);

    Observable<PlayletTabPopupResponse> LJI(String str, String str2);

    MPFPlayletTabLandingComponent LJII();

    String LJIIIIZZ();

    void LJIIIZ(View view);

    void LJIIJ(String str);

    Observable LJIIJJI(int i, int i2, long j, int i3);

    void LJIIL(boolean z);

    long LJIILIIL(Context context, String str, String str2);

    void LJIILJJIL(int i);

    boolean LJIILL();

    void LJIILLIIL(PlayletTabLandingParam playletTabLandingParam);

    void LJIIZILJ();

    String LJIJ();

    void LJIJI(int i);

    boolean LJIJJ(Fragment fragment);

    boolean LJIJJLI();

    void LJIL(Context context, Aweme aweme, String str);

    PlayletTabContainerFragment LJJ(int i);

    PlayletTabLandingParam LJJI();

    void LJJIFFI();

    Aweme LJJII();

    View LJJIII(FragmentActivity fragmentActivity);

    void LJJIIJ();

    void LJJIIJZLJL();

    void LJJIIZ(long j, String str);

    void LJJIIZI();

    String LJJIJ();

    Map<String, String> getCommonLogParams();
}
