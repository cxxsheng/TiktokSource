package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.groupinvatie;

import X.C0MZ8;
import X.C2234501CQz;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupInviteContianerHolper extends AbsContainerUI {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public View rootContainer;

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    public View getContainerView() {
        View view = this.rootContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return view;
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1982, parent, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        this.rootContainer = viewLIZIZ;
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        View view = this.rootContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            view = null;
        }
        view.setBackgroundResource(MessageCellStyleHelper.LIZ(state.LIZIZ()).LJIIJ);
        getHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }
}
