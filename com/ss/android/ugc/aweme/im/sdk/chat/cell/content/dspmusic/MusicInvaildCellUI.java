package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelCellLogic;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicInvaildCellUI extends StubCellUI<MusicInvaildCellState> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.gkk;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d171d;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MusicInvaildCellState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(MusicInvaildCellState state, int i, List<? extends Object> payloads) {
        LikePanelCellLogic likePanelCellLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (likePanelCellLogic = (LikePanelCellLogic) cellInteractLIZ.LJIJI(LikePanelCellLogic.class)) != null) {
                likePanelCellLogic.forceHide();
            }
            View mMyView = getMMyView();
            if (mMyView != null) {
                ViewExtensionKt.LJI(mMyView);
                return;
            }
            return;
        }
        View mMyView2 = getMMyView();
        if (mMyView2 == null) {
            return;
        }
        ViewExtensionKt.LJFF(mMyView2);
    }
}
