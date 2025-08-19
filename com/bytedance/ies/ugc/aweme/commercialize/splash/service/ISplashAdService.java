package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import X.InterfaceC1271930j5w;
import X.InterfaceC19810412Wd;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.ss.android.ad.splash.api.SplashLiveEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Map;

/* loaded from: classes40.dex */
public interface ISplashAdService {
    void LIZ(String str);

    boolean LIZIZ();

    boolean LIZJ();

    int LJFF();

    void LJI();

    int LJII();

    boolean LJIIIIZZ(Aweme aweme);

    boolean LJIIIZ(Aweme aweme);

    void LJIIJ(Aweme aweme, String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    BaseComponentGroup<? extends ViewModel> LJIIJJI();

    void LJIIL(Uri uri);

    boolean LJIILIIL(Aweme aweme);

    long LJIILJJIL();

    boolean LJIILL(Aweme aweme);

    void LJIILLIIL();

    BaseComponentGroup<? extends ViewModel> LJIIZILJ();

    SplashLiveEnum LJIJ(Aweme aweme);

    void LJIJI(Context context);

    void LJIJJ();

    void LJIJJLI(Context context, Aweme aweme, long j, int i);

    long LJIL();

    boolean LJJ(AwemeRawAd awemeRawAd);

    boolean LJJI(FragmentActivity fragmentActivity, Aweme aweme, String str, boolean z);

    String LJJIFFI();

    boolean LJJII(Aweme aweme);

    boolean LJJIII(Aweme aweme);

    void LJJIIJ(boolean z);

    InterfaceC19810412Wd LJJIIJZLJL();

    void LJJIIZ(AwemeRawAd awemeRawAd, String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    boolean LJJIIZI(Intent intent);

    BehaviorSubject<TopViewSlideType> LJJIJ();

    InterfaceC1271930j5w getPreloadManager();

    boolean isSplashAdActivity(Activity activity);
}
