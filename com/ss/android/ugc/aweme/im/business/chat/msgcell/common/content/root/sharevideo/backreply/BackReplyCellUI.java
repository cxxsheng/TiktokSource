package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply;

import X.C05I4;
import X.C1707340uQD;
import X.C1710880uVv;
import X.C2234501CQz;
import X.C571770MNw;
import X.C579270Mh0;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BackReplyCellUI extends AbsCellUI<BackReplyState> implements InterfaceC1702450uIK {
    public C1707340uQD backReplyMsgViewManager;
    public View mView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        if (C579270Mh0.LIZ()) {
            return R.id.lax;
        }
        return R.id.e5k;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.k5g, false, true, 2);
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(BackReplyCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d16c2, itemView, false, -1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16c2, itemView, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BackReplyState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(BackReplyState state, int i, List<? extends Object> payloads) {
        SessionInfo sessionInfo;
        C1707340uQD c1707340uQD;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (this.backReplyMsgViewManager == null && state.getShowBackReply()) {
            this.backReplyMsgViewManager = new C1707340uQD();
        }
        if (state.getMsg() != null && (sessionInfo = getSessionInfo()) != null && (c1707340uQD = this.backReplyMsgViewManager) != null) {
            c1707340uQD.LIZJ(sessionInfo, state.getMsg(), getMMyView(), state.isWallpaperSet(), new ALambdaS844S0100000_13(state, 409));
        }
    }
}
