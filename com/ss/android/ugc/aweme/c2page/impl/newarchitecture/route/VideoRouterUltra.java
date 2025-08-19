package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route;

import X.C0M1X;
import X.C1230970i1s;
import X.C13S7;
import X.C1693360u3f;
import X.C20073913Zm;
import X.C20123413hl;
import X.C431860Gpp;
import X.C551550LdO;
import X.C569080MDn;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.exp.C2ExitBackOptExp;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.ui.ClickPreloadExp;
import com.ss.android.ugc.aweme.detail.c2recommend.C2RecommendService;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptConfig;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2EnterVideoAnimOptimizeExp;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.ugc.aweme.FallCardStruct;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoRouterUltra {
    public static void LIZ(C2CardContext cardContext) {
        Aweme aweme;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        FragmentActivity activity = cardContext.c.getFragment().getActivity();
        if (activity == null || (aweme = cardContext.l) == null) {
            return;
        }
        View view = cardContext.k;
        if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cw__res_0x7f0a1738)) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) cardContext.LIZIZ("anim_view");
        }
        View view2 = cardContext.k;
        if (view2 == null) {
            view2 = (View) cardContext.LIZIZ("anim_view");
        }
        if (C2AnimCardReplaceCoverExp.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = view2;
        }
        if (!NetworkUtils.isNetworkAvailable(activity)) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
            return;
        }
        if (ClickPreloadExp.LIZ()) {
            ClickVideoPreOptConfig clickVideoPreOptConfig = ClickVideoPreOptExperiment.LIZ;
            if (!ClickVideoPreOptExperiment.LIZIZ(C569080MDn.LIZ(cardContext.c))) {
                C13S7.LJIIJJI(aweme);
            }
        }
        if (C2EnterVideoAnimOptimizeExp.LIZJ()) {
            C431860Gpp.LIZ(aweme, cardContext.c.getScene().getValue());
        }
        C20123413hl.LJ(C569080MDn.LIZ(cardContext.c));
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String strLIZ = C569080MDn.LIZ(cardContext.c);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct != null) {
            boolValueOf = Boolean.valueOf(fallCardStruct.isTidy);
        } else {
            boolValueOf = null;
        }
        c2VariableStore.getClass();
        C2VariableStore.LJIJJ(boolValueOf, strLIZ, aid);
        C0M1X c0m1xLJI = RouterUtils.LJI(activity, aweme);
        Class<? extends FragmentActivity> c2RecommendDetailActivity = C2RecommendService.LIZ().getC2RecommendDetailActivity();
        if (c2RecommendDetailActivity != null) {
            C1230970i1s.LIZ(activity, c2RecommendDetailActivity);
        }
        Long l = (Long) cardContext.LIZIZ("video_position");
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                C1693360u3f.LJIIJ(C569080MDn.LIZ(cardContext.c), aweme, null, jLongValue);
            }
        }
        C20073913Zm.LIZLLL(aweme, C569080MDn.LIZ(cardContext.c), null);
        if (C2ExitBackOptExp.LIZ()) {
            C2VariableStore.LJIIIZ("homepage_square").LJIL = true;
        }
        C551550LdO.LIZ(DetailFeedScene.HOMEPAGE_SQUARE, C2Scene.HOMEPAGE_SQUARE.getValue(), new ALambdaS236S0300000_13(c0m1xLJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aweme, 8));
    }
}
