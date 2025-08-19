package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import X.C1740710vI2;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.WaitCollShootView;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoWaitDuetCellUi extends AbsCellUI<StoryVideoWaitDuetState> {
    public View rootView;
    public WaitCollShootView waitCollShootView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.yod;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.waitCollShootView = new WaitCollShootView(this.rootView);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19d8, itemView, false, -1);
        this.rootView = viewLIZIZ;
        Intrinsics.checkNotNull(viewLIZIZ);
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StoryVideoWaitDuetState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(StoryVideoWaitDuetState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        WaitCollShootView waitCollShootView = this.waitCollShootView;
        if (waitCollShootView != null) {
            float fDip2Px = UIUtils.dip2Px(C1740710vI2.LIZJ(), 42.0f);
            Message message = state.getMessage();
            Intrinsics.checkNotNull(message);
            waitCollShootView.LJ(fDip2Px, message, state.getBaseContent(), new ALambdaS897S0100000_13(state, 362));
        }
    }
}
