package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1707880uR5;
import X.C562980Lvp;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AvatarIdentityCellUI extends StubCellUI<AvatarIdentityState> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_e_res_0x7f0a1948;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d16c1;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AvatarIdentityState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AvatarIdentityState state, int i, List<? extends Object> payloads) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShowAiIcon()) {
            inflate();
            C1707880uR5.LJFF(getMMyView());
            Context context = getMMyView().getContext();
            View mMyView = getMMyView();
            if (mMyView instanceof ImageView) {
                imageView = (ImageView) mMyView;
            } else {
                imageView = null;
            }
            C562980Lvp.LIZ(context, imageView);
            return;
        }
        C1707880uR5.LIZLLL(getMMyView());
    }
}
