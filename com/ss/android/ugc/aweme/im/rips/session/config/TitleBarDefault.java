package com.ss.android.ugc.aweme.im.rips.session.config;

import X.C1708080uRP;
import X.C1721260umf;
import X.C1721290umi;
import X.C1736950vBy;
import X.C1847510y4I;
import X.C1864620yVt;
import X.C1864790yWA;
import X.C1865420yXB;
import X.C559630LqQ;
import X.C579310Mh4;
import X.InterfaceC1721300umj;
import X.InterfaceC1728110uxi;
import X.InterfaceC1866480yYt;
import android.app.Activity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupImageUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.leftback.MessagePageLeftBackLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.leftback.MessagePageLeftBackUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleUI;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS67S0010000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes31.dex */
public final class TitleBarDefault {
    public static final TitleBarDefault LIZ = new TitleBarDefault();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(408));

    public static int LIZLLL() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static InterfaceC1721300umj LJ(InterfaceC1728110uxi ripsContext) {
        C1721260umf c1721260umfO0;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity topActivity = ActivityStack.getTopActivity();
        c1736950vByLIZJ.getClass();
        if (C1736950vBy.LJIIIZ(topActivity)) {
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 429);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
            return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, MessagePageLeftBackUI.class, MessagePageLeftBackLogic.class, C1708080uRP.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) null);
        }
        if (C1864790yWA.LIZ()) {
            c1721260umfO0 = PlatformAbility.LIZIZ.getAwemeMain().o0(ripsContext);
            Intrinsics.checkNotNull(c1721260umfO0, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.rips.priority.config.INodeConfig");
        } else {
            if (LIZLLL() == R.id.lnf) {
                ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(ripsContext, 430);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_362, 0);
                return new C1721260umf(new RipsNode(aLambdaS867S0100000_362, IncentiveMessageTabTopUI.class, IncentiveMessageTabTopLogic.class, C1847510y4I.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) null);
            }
            if (!IMNewTitleBarRefactorExp.LIZIZ()) {
                ALambdaS867S0100000_36 aLambdaS867S0100000_363 = new ALambdaS867S0100000_36(ripsContext, 431);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_363, 0);
                return new C1721260umf(new RipsNode(aLambdaS867S0100000_363, CreateGroupImageUI.class, CreateGroupLogic.class, C1708080uRP.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) null);
            }
            c1721260umfO0 = C1721290umi.d;
        }
        if (c1721260umfO0 != null) {
            return c1721260umfO0;
        }
        throw new RuntimeException("createLeftConfig failed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Boolean] */
    public static InterfaceC1721300umj LJFF(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        C1864620yVt c1864620yVt = new C1864620yVt();
        c1864620yVt.LIZ(AFLambdaS334S0000000_36.get$arr$(405), AFLambdaS394S0000000_36.get$arr$(79));
        c1864620yVt.LIZ(AFLambdaS334S0000000_36.get$arr$(406), AFLambdaS394S0000000_36.get$arr$(80));
        c1864620yVt.LIZ(new ALambdaS67S0010000_36(zBooleanValue, 1), AFLambdaS394S0000000_36.get$arr$(81));
        c1864620yVt.LIZ(new ALambdaS67S0010000_36(zBooleanValue, 2), AFLambdaS394S0000000_36.get$arr$(82));
        c1864620yVt.LIZ(AFLambdaS334S0000000_36.get$arr$(407), AFLambdaS394S0000000_36.get$arr$(78));
        c1864620yVt.LIZIZ(AFLambdaS392S0000000_34.get$arr$(236));
        InterfaceC1721300umj interfaceC1721300umjLIZJ = c1864620yVt.LIZJ(ripsContext);
        if (interfaceC1721300umjLIZJ == null) {
            C559630LqQ.LJFF("createRightConfig failed", false, false, false, 14);
            return C1721290umi.d;
        }
        return interfaceC1721300umjLIZJ;
    }

    public static C1721260umf LIZ(TitleBarDefault titleBarDefault, InterfaceC1728110uxi ripsContext) {
        titleBarDefault.getClass();
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 424);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, SessionTitleUI.class, SessionTitleLogic.class, C1865420yXB.class, R.id.bz8), (List<? extends InterfaceC1721300umj>) null);
    }

    public static C1721260umf LIZIZ(TitleBarDefault titleBarDefault, InterfaceC1728110uxi ripsContext) {
        titleBarDefault.getClass();
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (LIZLLL() == R.id.c_4_res_0x7f0a1962) {
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 425);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
            return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, IncentiveMessageTabTopUI.class, IncentiveMessageTabTopLogic.class, C1847510y4I.class, R.id.c_4_res_0x7f0a1962), (List<? extends InterfaceC1721300umj>) null);
        }
        return C1721290umi.d;
    }

    public static C1721260umf LIZJ(TitleBarDefault titleBarDefault, InterfaceC1728110uxi ripsContext) {
        titleBarDefault.getClass();
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity topActivity = ActivityStack.getTopActivity();
        c1736950vByLIZJ.getClass();
        if (C1736950vBy.LJIIIZ(topActivity)) {
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 426);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
            return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, CreateGroupImageUI.class, CreateGroupLogic.class, C1708080uRP.class, R.id.c_8_res_0x7f0a1966), (List<? extends InterfaceC1721300umj>) null);
        }
        if (IMNewTitleBarRefactorExp.LIZIZ()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
            platformAbility.getPerfOpt().LJJIJIL();
            if (!perfOpt.LJJJJJ("message_page_search_icon") && !platformAbility.getAccount().LJI()) {
                ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(ripsContext, 427);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_362, 0);
                return new C1721260umf(new RipsNode(aLambdaS867S0100000_362, SearchUI.class, SearchLogic.class, C1708080uRP.class, R.id.c_8_res_0x7f0a1966), (List<? extends InterfaceC1721300umj>) null);
            }
        }
        if (LIZLLL() == R.id.c_8_res_0x7f0a1966) {
            ALambdaS867S0100000_36 aLambdaS867S0100000_363 = new ALambdaS867S0100000_36(ripsContext, 428);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_363, 0);
            return new C1721260umf(new RipsNode(aLambdaS867S0100000_363, IncentiveMessageTabTopUI.class, IncentiveMessageTabTopLogic.class, C1847510y4I.class, R.id.c_8_res_0x7f0a1966), (List<? extends InterfaceC1721300umj>) null);
        }
        return C1721290umi.d;
    }
}
