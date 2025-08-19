package com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea;

import X.C1716810ufU;
import X.C1716840ufX;
import X.C1716850ufY;
import X.C1717040ufr;
import X.C1721260umf;
import X.C568870MCs;
import X.InterfaceC1721300umj;
import X.InterfaceC1728110uxi;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import java.util.List;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class ChatBottomRipsUIKt {
    public static final void LIZ(List<InterfaceC1721300umj> list, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && list != null) {
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext, 187);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
            list.add(new C1721260umf(new RipsNode(aLambdaS865S0100000_34, RefMessageWidgetUI.class, RefMessageWidgetLogic.class, C1716850ufY.class, R.id.tgv), (List<? extends InterfaceC1721300umj>) null));
            ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext, 188);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
            list.add(new C1721260umf(new RipsNode(aLambdaS865S0100000_342, EditingMessageWidgetUI.class, EditingMessageWidgetLogic.class, C1716840ufX.class, R.id.hin), (List<? extends InterfaceC1721300umj>) null));
            ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext, 189);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
            list.add(new C1721260umf(new RipsNode(aLambdaS865S0100000_343, QuickReplyWidgetUI.class, QuickReplyWidgetLogic.class, C1717040ufr.class, R.id.ia__res_0x7f0a39bd), (List<? extends InterfaceC1721300umj>) null));
        }
    }

    public static final void LIZIZ(List<InterfaceC1721300umj> list, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && list != null) {
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext, BuildConfig.VERSION_CODE);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
            list.add(new C1721260umf(new RipsNode(aLambdaS865S0100000_34, RefMessageWidgetUI.class, RefMessageWidgetLogic.class, C1716850ufY.class, R.id.tgv), (List<? extends InterfaceC1721300umj>) null));
            ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext, 191);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
            list.add(new C1721260umf(new RipsNode(aLambdaS865S0100000_342, EditingMessageWidgetUI.class, EditingMessageWidgetLogic.class, C1716840ufX.class, R.id.hin), (List<? extends InterfaceC1721300umj>) null));
            ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext, 192);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
            list.add(new C1721260umf(new RipsNode(aLambdaS865S0100000_343, RecommendQuestionWidgetUI.class, RecommendQuestionWidgetLogic.class, C1716810ufU.class, R.id.vmg), (List<? extends InterfaceC1721300umj>) null));
            ALambdaS865S0100000_34 aLambdaS865S0100000_344 = new ALambdaS865S0100000_34(ripsContext, 193);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_344, 0);
            list.add(new C1721260umf(new RipsNode(aLambdaS865S0100000_344, QuickReplyWidgetUI.class, QuickReplyWidgetLogic.class, C1717040ufr.class, R.id.ia__res_0x7f0a39bd), (List<? extends InterfaceC1721300umj>) null));
        }
    }
}
