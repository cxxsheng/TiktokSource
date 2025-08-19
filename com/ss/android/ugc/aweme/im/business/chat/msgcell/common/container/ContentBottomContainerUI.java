package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container;

import X.C1710880uVv;
import X.C2234501CQz;
import X.C581270MkE;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayoutKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ContentBottomContainerUI extends AbsContainerUI {
    public LinearLayout rootContainer;

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        return R.id.b8b;
    }

    public View getContainerView() {
        LinearLayout linearLayout = this.rootContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }

    private final void bindAlignMergeXML(InterfaceC581890MlE interfaceC581890MlE) {
        float f;
        int i;
        if (interfaceC581890MlE.LIZIZ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        StateHelper stateHelper = StateHelper.LIZ;
        LinearLayout linearLayout = this.rootContainer;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            linearLayout = null;
        }
        stateHelper.getClass();
        StateHelper.LJIL(f, linearLayout);
        LinearLayout linearLayout3 = this.rootContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        } else {
            linearLayout2 = linearLayout3;
        }
        for (View view : CellLayoutKt.LIZLLL(linearLayout2)) {
            if (interfaceC581890MlE.LIZIZ()) {
                i = 8388613;
            } else {
                i = 8388611;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).gravity = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBeforeBind(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        bindAlignMergeXML(state);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        C581270MkE c581270MkEStyleConfigOverlay = state.styleConfigOverlay();
        if (c581270MkEStyleConfigOverlay != null && c581270MkEStyleConfigOverlay.LJ != null) {
            LinearLayout linearLayout = this.rootContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) throws Throwable {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d197b, parent, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
            linearLayout = (LinearLayout) viewLIZIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d197b, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.rootContainer = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }
}
