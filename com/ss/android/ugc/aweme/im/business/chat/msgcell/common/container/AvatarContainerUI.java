package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container;

import X.C1710880uVv;
import X.C1715810uds;
import X.C2234501CQz;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpNormal;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpPrecise;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AvatarContainerUI extends AbsContainerUI {
    public ConstraintLayout parent;
    public FrameLayout rootContainer;

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        return R.id.c9_;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public View getContainerView() {
        FrameLayout frameLayout = this.rootContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return frameLayout;
    }

    private final void resetAvatarToLeftOrRight(InterfaceC581890MlE interfaceC581890MlE) {
        boolean zIsXmlOptOpen;
        ConstraintSet constraintSet = new ConstraintSet();
        ConstraintLayout constraintLayout = this.parent;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            constraintLayout = null;
        }
        constraintSet.clone(constraintLayout);
        if (ABCellViewHolderExpPrecise.LIZIZ()) {
            if ((ABCellViewHolderExpPrecise.LIZ() & 512) == 512) {
                zIsXmlOptOpen = true;
            } else {
                zIsXmlOptOpen = false;
            }
        } else {
            zIsXmlOptOpen = ABCellViewHolderExpNormal.INSTANCE.isXmlOptOpen();
        }
        if (zIsXmlOptOpen) {
            if (interfaceC581890MlE.LIZIZ()) {
                C1715810uds.LIZJ(constraintSet, R.id.qd8, R.id.c9o, 0);
                C1715810uds.LIZIZ(constraintSet, R.id.qd8, R.id.c9_, 0);
                C1715810uds.LIZLLL(constraintSet, R.id.qd8);
                constraintSet.setHorizontalChainStyle(R.id.c9o, 2);
                constraintSet.setGoneMargin(R.id.qd8, 6, (int) UExKt.dp(12));
                constraintSet.setGoneMargin(R.id.qd8, 7, (int) UExKt.dp(12));
                C1715810uds.LIZJ(constraintSet, R.id.c9_, R.id.qd8, 8);
                C1715810uds.LIZ(constraintSet, R.id.c9_, 12);
                C1715810uds.LJ(constraintSet, R.id.c9_, R.id.qd8, 0);
                constraintSet.setHorizontalBias(R.id.c9_, 1.0f);
            } else {
                C1715810uds.LIZJ(constraintSet, R.id.c9_, R.id.c9o, 12);
                C1715810uds.LIZIZ(constraintSet, R.id.c9_, R.id.qd8, 8);
                C1715810uds.LJ(constraintSet, R.id.c9_, R.id.qd8, 0);
                constraintSet.setHorizontalChainStyle(R.id.c9o, 2);
                constraintSet.setHorizontalBias(R.id.c9_, 0.0f);
                constraintSet.setGoneMargin(R.id.qd8, 6, (int) UExKt.dp(12));
                constraintSet.setGoneMargin(R.id.qd8, 7, (int) UExKt.dp(12));
                C1715810uds.LIZJ(constraintSet, R.id.qd8, R.id.c9_, 0);
                C1715810uds.LIZ(constraintSet, R.id.qd8, 0);
                C1715810uds.LIZLLL(constraintSet, R.id.qd8);
            }
        } else if (interfaceC581890MlE.LIZIZ()) {
            constraintSet.connect(R.id.c9o, 6, 0, 6, (int) UExKt.dp(16));
            C1715810uds.LIZIZ(constraintSet, R.id.c9o, R.id.m9q, 0);
            C1715810uds.LJ(constraintSet, R.id.c9o, R.id.m9q, 8);
            constraintSet.setHorizontalChainStyle(R.id.c9o, 2);
            C1715810uds.LIZJ(constraintSet, R.id.m9q, R.id.c9o, 0);
            C1715810uds.LIZIZ(constraintSet, R.id.m9q, R.id.c9_, 0);
            C1715810uds.LIZLLL(constraintSet, R.id.m9q);
            constraintSet.setGoneMargin(R.id.m9q, 6, (int) UExKt.dp(12));
            constraintSet.setGoneMargin(R.id.m9q, 7, (int) UExKt.dp(12));
            C1715810uds.LIZJ(constraintSet, R.id.c9_, R.id.m9q, 8);
            C1715810uds.LIZ(constraintSet, R.id.c9_, 12);
            C1715810uds.LJ(constraintSet, R.id.c9_, R.id.m9q, 0);
        } else {
            constraintSet.connect(R.id.c9o, 6, 0, 6, (int) UExKt.dp(16));
            C1715810uds.LIZIZ(constraintSet, R.id.c9o, R.id.c9_, 0);
            C1715810uds.LJ(constraintSet, R.id.c9o, R.id.m9q, 8);
            constraintSet.setHorizontalChainStyle(R.id.c9o, 2);
            C1715810uds.LIZJ(constraintSet, R.id.c9_, R.id.c9o, 12);
            C1715810uds.LIZIZ(constraintSet, R.id.c9_, R.id.m9q, 8);
            C1715810uds.LJ(constraintSet, R.id.c9_, R.id.m9q, 0);
            C1715810uds.LIZJ(constraintSet, R.id.m9q, R.id.c9_, 0);
            C1715810uds.LIZ(constraintSet, R.id.m9q, 0);
            C1715810uds.LIZLLL(constraintSet, R.id.m9q);
            constraintSet.setGoneMargin(R.id.m9q, 6, (int) UExKt.dp(12));
            constraintSet.setMargin(R.id.m9q, 7, (int) UExKt.dp(12));
        }
        ConstraintLayout constraintLayout2 = this.parent;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parent");
            constraintLayout2 = null;
        }
        constraintSet.applyTo(constraintLayout2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBeforeBind(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        resetAvatarToLeftOrRight(state);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) throws Throwable {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d16c0, parent, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.FrameLayout");
            frameLayout = (FrameLayout) viewLIZIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16c0, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.rootContainer = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        FrameLayout frameLayout = this.rootContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            frameLayout = null;
        }
        ViewParent parent2 = frameLayout.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.parent = (ConstraintLayout) parent2;
    }
}
