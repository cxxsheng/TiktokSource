package com.ss.android.ugc.aweme.im.b2c.tab.ui;

import X.C1708080uRP;
import X.C1721260umf;
import X.C1721290umi;
import X.C1736950vBy;
import X.C1847510y4I;
import X.C1864620yVt;
import X.C559630LqQ;
import X.C579310Mh4;
import X.InterfaceC1721300umj;
import X.InterfaceC1728110uxi;
import X.InterfaceC1866480yYt;
import android.app.Activity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.rips.session.config.TitleBarDefault;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes31.dex */
public final class B2CTitleBarConfig {
    public static final B2CTitleBarConfig LIZ = new B2CTitleBarConfig();

    public static InterfaceC1721300umj LIZIZ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (EnterpriseModeManager.LIZJ()) {
            C1864620yVt c1864620yVt = new C1864620yVt();
            c1864620yVt.LIZIZ(new ALambdaS920S0100000_36(ripsContext, 88));
            InterfaceC1721300umj interfaceC1721300umjLIZJ = c1864620yVt.LIZJ(ripsContext);
            if (interfaceC1721300umjLIZJ == null) {
                C559630LqQ.LJFF("requireLeftConfig failed", false, false, false, 14);
                return C1721290umi.d;
            }
            return interfaceC1721300umjLIZJ;
        }
        TitleBarDefault.LIZ.getClass();
        return TitleBarDefault.LJ(ripsContext);
    }

    public static InterfaceC1721300umj LIZJ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (EnterpriseModeManager.LIZJ()) {
            C1864620yVt c1864620yVt = new C1864620yVt();
            c1864620yVt.LIZIZ(AFLambdaS394S0000000_36.get$arr$(40));
            InterfaceC1721300umj interfaceC1721300umjLIZJ = c1864620yVt.LIZJ(ripsContext);
            if (interfaceC1721300umjLIZJ == null) {
                C559630LqQ.LJFF("requireRightConfig failed", false, false, false, 14);
                return C1721290umi.d;
            }
            return interfaceC1721300umjLIZJ;
        }
        TitleBarDefault.LIZ.getClass();
        return TitleBarDefault.LJFF(ripsContext);
    }

    public static C1721260umf LIZ(B2CTitleBarConfig b2CTitleBarConfig, InterfaceC1728110uxi ripsContext) {
        b2CTitleBarConfig.getClass();
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (IMNewTitleBarRefactorExp.LIZIZ()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
            platformAbility.getPerfOpt().LJJIJIL();
            if (!perfOpt.LJJJJJ("message_page_search_icon") && !platformAbility.getAccount().LJI()) {
                ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 261);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
                return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, SearchUI.class, SearchLogic.class, C1708080uRP.class, R.id.c_8_res_0x7f0a1966), (List<? extends InterfaceC1721300umj>) null);
            }
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity topActivity = ActivityStack.getTopActivity();
        c1736950vByLIZJ.getClass();
        if (!C1736950vBy.LJIIIZ(topActivity)) {
            TitleBarDefault.LIZ.getClass();
            if (TitleBarDefault.LIZLLL() == R.id.c_8_res_0x7f0a1966) {
                ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(ripsContext, 262);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_362, 0);
                return new C1721260umf(new RipsNode(aLambdaS867S0100000_362, IncentiveMessageTabTopUI.class, IncentiveMessageTabTopLogic.class, C1847510y4I.class, R.id.c_8_res_0x7f0a1966), (List<? extends InterfaceC1721300umj>) null);
            }
        }
        return null;
    }
}
