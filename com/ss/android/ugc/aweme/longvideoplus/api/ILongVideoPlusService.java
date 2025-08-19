package com.ss.android.ugc.aweme.longvideoplus.api;

import X.AbstractC20793016Ib;
import X.C1025120cfr;
import X.C2337208z1;
import X.InterfaceC1366170lXw;
import X.InterfaceC1681470tkU;
import X.InterfaceC1682180tld;
import X.InterfaceC816090Vt6;
import Y.AObjectS181S0100000_44;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes28.dex */
public interface ILongVideoPlusService {
    public static final Companion LIZ = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService$-CC, reason: invalid class name */
    /* loaded from: classes45.dex */
    public final /* synthetic */ class CC {
        static {
            Companion companion = ILongVideoPlusService.LIZ;
        }

        @JvmStatic
        public static ILongVideoPlusService get() {
            ILongVideoPlusService.LIZ.getClass();
            return Companion.LIZ();
        }
    }

    Class<? extends QUIModule> LIZ();

    boolean LIZIZ(Aweme aweme);

    QUIModule LIZJ(String str, FeedParam feedParam);

    boolean LIZLLL(Aweme aweme);

    InterfaceC1682180tld LJ();

    boolean LJFF(Aweme aweme);

    boolean LJI(FragmentActivity fragmentActivity);

    int LJII(Aweme aweme);

    QUIModule LJIIIIZZ();

    InterfaceC1681470tkU LJIIIZ(FragmentActivity fragmentActivity, RecyclerView recyclerView);

    boolean LJIIJ();

    void LJIIJJI(Fragment fragment);

    QUIModule LJIIL(View view);

    boolean LJIILIIL(Aweme aweme);

    QIPresenter LJIILJJIL();

    boolean LJIILL(Aweme aweme);

    boolean LJIILLIIL(Aweme aweme, C1025120cfr c1025120cfr);

    void LJIIZILJ(String str);

    QIPresenter LJIJ();

    QUIModule LJIJI();

    Map LJIJJ(FragmentActivity fragmentActivity, Aweme aweme, String str);

    boolean LJIJJLI(Aweme aweme);

    Drawable LJIL(FragmentActivity fragmentActivity);

    boolean LJJ(Aweme aweme);

    void LJJI(C1025120cfr c1025120cfr, AObjectS181S0100000_44 aObjectS181S0100000_44);

    Object LJJIFFI(Object obj);

    boolean LJJII(Aweme aweme);

    Object LJJIII();

    Fragment LJJIIJ(LandscapeActivityVM landscapeActivityVM);

    void LJJIIJZLJL(Fragment fragment, boolean z);

    QUIModule LJJIIZ(ViewGroup.LayoutParams layoutParams, Object obj);

    boolean LJJIIZI();

    void LJJIJ(FragmentActivity fragmentActivity, Function0<Unit> function0);

    void LJJIJIIJI(Aweme aweme, AbstractC20793016Ib abstractC20793016Ib, String str);

    InterfaceC1366170lXw LJJIJIIJIL(OSeekBar oSeekBar, FragmentActivity fragmentActivity, OSeekbarBean oSeekbarBean, C2337208z1 c2337208z1);

    QUIModule LJJIJIL(int i);

    InterfaceC816090Vt6 LJJIJL();

    void LJJIJLIJ(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, int i, String str3, String str4, String str5, Fragment fragment, Map<String, String> map);

    boolean LJJIL();

    QUIModule LJJIZ();

    void LJJJ(CustomizedUISeekBar customizedUISeekBar);

    QUIModule LJJJI();

    boolean LJJJIL(Aweme aweme, Map map, QContext qContext, VideoItemParams videoItemParams, Boolean bool);

    boolean LJJJJ();

    QUIModule LJJJJI(boolean z, FeedParam feedParam, View view, View view2);

    Object LJJJJIZL(CustomizedUISeekBar customizedUISeekBar, FragmentActivity fragmentActivity);

    void onReportHighlightPlayEvent(String str, Aweme aweme);

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ILongVideoPlusService> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(654));

        @JvmStatic
        public static ILongVideoPlusService LIZ() {
            return LIZIZ.getValue();
        }
    }
}
