package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanoerecell;

import X.C05I4;
import X.C559610LqO;
import Y.AObjectS151S0100000_13;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemState;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanOeRecallCellUI extends SystemCellUI {
    public final Observer<ChatRoomState> chatRoomObserver;
    public final InterceptTouchLinearLayout interceptLinearLayout;

    public XPlanOeRecallCellUI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.interceptLinearLayout = (InterceptTouchLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.chatRoomObserver = new AObjectS151S0100000_13(this, 65);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((SystemState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI
    public void onBindState(SystemState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState(state, i, payloads);
        Set<String> set = C559610LqO.LIZ;
        C559610LqO.LIZJ(getCurrentMessage());
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIILLIIL(this.chatRoomObserver);
        }
    }
}
