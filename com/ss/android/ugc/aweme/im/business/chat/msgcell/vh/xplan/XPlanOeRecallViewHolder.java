package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan;

import X.C0MU0;
import X.C0MU1;
import X.C559610LqO;
import X.C577440Me3;
import Y.AObjectS151S0100000_13;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanOeRecallViewHolder extends C577440Me3<C0MU1, C0MU0> {
    public final InterceptTouchLinearLayout O4;
    public final AObjectS151S0100000_13 P4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPlanOeRecallViewHolder(View itemView, Function0<SystemViewHolder> delegateProvider) {
        super(itemView, delegateProvider, AFLambdaS367S0000000_13.get$arr$(118));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(delegateProvider, "delegateProvider");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.O4 = (InterceptTouchLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.P4 = new AObjectS151S0100000_13(this, 74);
    }

    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Set<String> set = C559610LqO.LIZ;
        C559610LqO.LIZJ(Z2());
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this.P4);
        }
    }
}
