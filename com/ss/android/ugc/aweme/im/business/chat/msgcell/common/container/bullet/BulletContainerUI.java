package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.bullet;

import X.C0MZ8;
import X.C579270Mh0;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BulletContainerUI extends AbsContainerUI {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public View itemView;
    public View leftFuncContainer;
    public View rightFuncContainer;
    public View rootContainer;

    private final void resetContentView(InterfaceC581890MlE interfaceC581890MlE) {
    }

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
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        resetContentView(state);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.rightFuncContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.r5__res_0x7f0a77b1);
        this.leftFuncContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.lnf);
        this.itemView = parent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBeforeBind(InterfaceC581890MlE state, int i) {
        ViewParent parent;
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!C579270Mh0.LIZ()) {
            return;
        }
        View mContainerView = getMContainerView();
        ViewParent parent2 = null;
        if (mContainerView != null) {
            parent2 = mContainerView.getParent();
        }
        if ((parent2 instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) parent2) != null) {
            fixWidthFrameLayout.setNoWidthLimit(true);
        }
        View mContainerView2 = getMContainerView();
        if (mContainerView2 != null && (parent = mContainerView2.getParent()) != null) {
            parent.requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C579270Mh0.LIZ()) {
            i = R.layout.__res_0x7f0d197d;
        } else {
            i = R.layout.__res_0x7f0d197c;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.rootContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
