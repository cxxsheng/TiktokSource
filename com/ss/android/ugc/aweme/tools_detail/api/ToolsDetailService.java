package com.ss.android.ugc.aweme.tools_detail.api;

import X.AbstractC1023460cdB;
import X.C0LMC;
import X.InterfaceC1326460kVt;
import X.InterfaceC1336340klp;
import X.InterfaceC1668680tPr;
import X.InterfaceC21598119Xs;
import X.InterfaceC414700G7t;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectHideModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectPinModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.model.MatchDonateResult;
import java.util.List;

/* loaded from: classes50.dex */
public interface ToolsDetailService {
    void LIZ();

    void LIZIZ(Context context, Intent intent);

    boolean LIZJ();

    InterfaceC1336340klp LIZLLL();

    void LJ(String str, String str2, boolean z, InterfaceC414700G7t interfaceC414700G7t);

    boolean LJFF(String str);

    InterfaceC1668680tPr LJI(Bundle bundle);

    Object LJII();

    InterfaceC1668680tPr LJIIIIZZ();

    boolean LJIIIZ();

    boolean LJIIJ(InterfaceC21598119Xs interfaceC21598119Xs);

    InterfaceC1326460kVt LJIIJJI();

    boolean LJIIL(InterfaceC21598119Xs interfaceC21598119Xs);

    Object LJIILIIL();

    boolean LJIILJJIL(Context context, String str);

    InterfaceC1668680tPr LJIILL(Bundle bundle);

    Dialog LJIILLIIL(AbsActivity absActivity, String str, MatchDonateResult matchDonateResult);

    BaseFeedsAnchor LJIIZILJ(ViewGroup viewGroup, Activity activity, String str);

    boolean LJIJ(Aweme aweme, String str);

    View LJIJI(View view);

    boolean LJIJJ();

    InterfaceC1668680tPr LJIJJLI(Bundle bundle);

    void LJIL(InterfaceC21598119Xs interfaceC21598119Xs, int i);

    BaseFeedsAnchor LJJ(ViewGroup viewGroup, Activity activity, String str);

    boolean LJJI(Aweme aweme);

    boolean LJJIFFI(User user);

    List<String> LJJII();

    void LJJIII(String str, boolean z, LPPEffectPinModule lPPEffectPinModule);

    void LJJIIJ(String str, boolean z, LPPEffectHideModule lPPEffectHideModule);

    boolean LJJIIJZLJL(C0LMC c0lmc);

    InterfaceC1668680tPr LJJIIZ(FeedParam feedParam, Bundle bundle);

    InterfaceC1668680tPr LJJIIZI(FeedParam feedParam, Bundle bundle);

    void setListModelForMemoryStation(AbstractC1023460cdB<?, ?> abstractC1023460cdB);
}
