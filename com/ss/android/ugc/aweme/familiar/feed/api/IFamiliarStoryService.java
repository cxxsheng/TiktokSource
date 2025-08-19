package com.ss.android.ugc.aweme.familiar.feed.api;

import X.AbstractC1979207iN;
import X.C1025120cfr;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658440t9L;
import X.InterfaceC1658660t9h;
import X.InterfaceC392101Xo;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask$run$1$1;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes28.dex */
public interface IFamiliarStoryService {
    void LIZLLL(boolean z);

    boolean LJ();

    boolean LJFF(String str);

    void LJI();

    boolean LJII(Aweme aweme, FeedParam feedParam);

    boolean LJIIIIZZ(String str);

    InterfaceC1658440t9L LJIIIZ(AbstractC1979207iN abstractC1979207iN);

    QUIModule LJIIJ();

    boolean LJIIJJI();

    @Deprecated(message = "需要在调用时提前判断 Fragment.isAdded,建议使用下面方法")
    InterfaceC1657860t8P LJIIL(Fragment fragment, ViewModelStoreOwner viewModelStoreOwner, String str);

    QUIModule LJIILIIL(int i, boolean z);

    View LJIILJJIL(C1025120cfr c1025120cfr);

    boolean LJIILL(Aweme aweme);

    InterfaceC1657860t8P LJIILLIIL(Fragment fragment, String str);

    boolean LJIIZILJ(Aweme aweme);

    int LJIJ();

    List<QIPresenter> LJIJI();

    void LJIJJ(boolean z);

    InterfaceC1658660t9h LJIJJLI();

    boolean LJIL(int i, Aweme aweme);

    boolean LJJ(Aweme aweme);

    boolean LJJI(Aweme aweme);

    InterfaceC392101Xo LJJIFFI();

    ImageView LJJII(Fragment fragment);

    boolean LJJIII(String str);

    Observable LJJIIJ(FamiliarStoryTask$run$1$1 familiarStoryTask$run$1$1);

    boolean showStoryProgressStyleInPinchView(Aweme aweme);
}
