package com.ss.android.ugc.aweme.service;

import X.C0XL3;
import X.C1025120cfr;
import X.C1090570eNQ;
import X.C775940UPd;
import X.C960100ayz;
import X.InterfaceC1021850caa;
import X.InterfaceC1023720cdb;
import X.InterfaceC20107513fC;
import X.InterfaceC205147159a;
import X.InterfaceC205148159b;
import X.InterfaceC927240a7z;
import X.InterfaceC937550aOc;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* loaded from: classes50.dex */
public interface IFollowFeedService {
    void LIZ();

    Class<?> LIZIZ();

    void LIZJ(GsonBuilder gsonBuilder);

    void LIZLLL();

    boolean LJIIIIZZ(int i);

    int LJIIJ();

    C960100ayz LJIIJJI(String str);

    boolean LJIIL();

    LegoTask LJIILIIL();

    void LJIILJJIL(Aweme aweme, String str);

    void LJIILL(Activity activity);

    boolean LJIILLIIL();

    void LJIIZILJ(FragmentActivity fragmentActivity);

    void LJIJ(Fragment fragment, String str, boolean z);

    int LJIJI();

    boolean LJIJJ(FragmentActivity fragmentActivity);

    void LJIJJLI(Fragment fragment);

    boolean LJIL();

    QUIModule LJJ();

    InterfaceC1021850caa LJJI();

    void LJJIFFI(Aweme aweme, String str, Function2 function2);

    QIPresenter LJJII();

    InterfaceC205148159b LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL(String str);

    BaseComponentGroup<? extends ViewModel> LJJIIZ();

    Long LJJIIZI(String str);

    LiveData<Pair<Boolean, Boolean>> LJJIJ(FragmentActivity fragmentActivity);

    Boolean LJJIJIIJI(String str);

    boolean LJJIJIIJIL();

    List<BaseComponent<ViewModel>> LJJIJIL();

    IPlayerManager LJJIJL(String str);

    String LJJIJLIJ(C1025120cfr c1025120cfr);

    InterfaceC205147159a LJJIL();

    View LJJIZ(Context context);

    void LJJJ(FragmentActivity fragmentActivity);

    boolean LJJJI();

    void LJJJIL();

    boolean LJJJJ(Fragment fragment);

    boolean LJJJJI();

    C775940UPd LJJJJIZL(FragmentActivity fragmentActivity, Aweme aweme, String str);

    List<C1090570eNQ> LJJJJJ();

    int LJJJJJL(FragmentActivity fragmentActivity, Aweme aweme, String str);

    void LJJJJL(FragmentActivity fragmentActivity, int i, int i2, float f, int i3);

    boolean LJJJJLI(Aweme aweme);

    InterfaceC927240a7z LJJJJLL();

    List<LegoComponent> LJJJJZ();

    void LJJJJZI(Fragment fragment);

    List<C1090570eNQ> LJJJLIIL();

    InterfaceC20107513fC LJJJLL();

    void LJJJLZIJ(int i, FragmentActivity fragmentActivity);

    List<CommentEmoji> LJJJZ();

    void LJJL(IPlayerManager iPlayerManager, String str);

    boolean LJJLI(String str);

    InterfaceC205147159a LJJLIIIIJ();

    Boolean LJJLIIIJ(FragmentActivity fragmentActivity);

    InterfaceC1023720cdb LJJLIIIJILLIZJL();

    List<Aweme> LJJLIIIJJI(List<? extends FollowFeed> list);

    View LJJLIIIJJIZ(int i, ViewGroup viewGroup, boolean z);

    View LJJLIIIJL(int i);

    C0XL3 LJJLIIIJLJLI();

    List<BaseComponent<ViewModel>> LJJLIIIJLLLLLLLZ();

    InterfaceC937550aOc LJJLIIJ();

    boolean LJJLIL(Aweme aweme);

    void pullUnReadSocialCount(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z, int i);
}
