package com.ss.android.ugc.aweme.feed.recommend.service;

import X.C1D34;
import X.C2253531D2e;
import X.C827630WRy;
import X.InterfaceC922270Zzy;
import Y.ACListenerS2S3200000_48;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.Map;

/* loaded from: classes44.dex */
public interface IFamiliarRecommendService {
    List<RelationLabelUser> LIZIZ(List<User> list);

    C827630WRy LIZJ(Context context);

    boolean LJI();

    void LJII(Aweme aweme);

    void LJIIIIZZ(String str);

    String LJIIIZ(Aweme aweme, boolean z);

    void LJIIJ(C2253531D2e c2253531D2e);

    boolean LJIIJJI();

    boolean LJIIL();

    boolean LJIILIIL(Aweme aweme);

    void LJIILJJIL(Aweme aweme, Map map);

    void LJIILL(Aweme aweme, String str, String str2, Map map);

    void LJIILLIIL(Aweme aweme, String str);

    double LJIIZILJ();

    boolean LJIJ(Aweme aweme, String str);

    boolean LJIJI(Aweme aweme, String str, String str2);

    void LJIJJ(String str, boolean z);

    boolean LJIJJLI(Aweme aweme, String str);

    IFamiliarRecommendTagHandler LJIL(Context context, ViewGroup viewGroup);

    View LJJ(TemplateTagView templateTagView, ACListenerS2S3200000_48 aCListenerS2S3200000_48);

    void LJJI();

    boolean LJJIFFI(Aweme aweme);

    View LJJII(Aweme aweme, ViewGroup viewGroup, String str, ACListenerS2S3200000_48 aCListenerS2S3200000_48);

    String LJJIII();

    void LJJIIJ(Aweme aweme, String str, String str2, String str3);

    boolean LJJIIJZLJL();

    void LJJIIZ(C2253531D2e c2253531D2e, String str);

    boolean LJJIIZI(Aweme aweme, String str);

    String LJJIJ(Aweme aweme);

    IRenameManager LJJIJIIJI();

    void LJJIJIIJIL(C2253531D2e c2253531D2e);

    C2253531D2e LJJIJIL(Aweme aweme, String str, String str2, Map map);

    boolean LJJIJL(Aweme aweme);

    void LJJIJLIJ(String str, String str2, String str3);

    boolean LJJIL(Aweme aweme);

    boolean LJJIZ(Aweme aweme, String str);

    void LJJJ(Aweme aweme, String str);

    void LJJJI(Aweme aweme, String str, String str2);

    void LJJJIL(View view);

    Pair LJJJJ(int i, Aweme aweme);

    void LJJJJI(Aweme aweme);

    void LJJJJIZL(C2253531D2e c2253531D2e);

    boolean LJJJJJ(Aweme aweme);

    void LJJJJJL(String str, String str2, String str3, boolean z);

    InterfaceC922270Zzy LJJJJL();

    void LJJJJLI(Context context, Aweme aweme, String str, String str2, Map map, boolean z);

    void LJJJJLL(Aweme aweme, QContext qContext, String str, String str2);

    void LJJJJZ(Aweme aweme, String str, String str2, String str3);

    void LJJJJZI(Aweme aweme, User user);

    boolean LJJJLIIL();

    boolean LJJJLL(Aweme aweme);

    int LJJJLZIJ(Aweme aweme);

    boolean LJJJZ(Aweme aweme, String str);

    boolean LJJL(Aweme aweme);

    void LJJLI(C1D34 c1d34, boolean z);

    boolean LJJLIIIIJ(long j);

    boolean LJJLIIIJ(Aweme aweme, String str);

    void LJJLIIIJILLIZJL(String str, String str2);

    boolean LJJLIIIJJI(Aweme aweme, String str);

    void LJJLIIIJJIZ(String str, String str2, String str3);

    boolean LJJLIIIJL();

    void LJJLIIIJLJLI(Aweme aweme);

    void LJJLIIIJLLLLLLLZ(Aweme aweme, String str, String str2, String str3);

    void LJJLIIJ(Context context, Aweme aweme, String str, String str2, String str3);

    void LJJLIL(C2253531D2e c2253531D2e);

    void LJJLJ(Aweme aweme);

    boolean LJJLJLI();

    boolean LJJLL(Aweme aweme);

    String LJJZ(Aweme aweme);

    boolean LJJZZI(Aweme aweme, String str);

    void LJJZZIII(Aweme aweme, String str, QContext qContext);

    boolean LJL(Aweme aweme);

    void setAwemeRead(Aweme aweme, String str);
}
