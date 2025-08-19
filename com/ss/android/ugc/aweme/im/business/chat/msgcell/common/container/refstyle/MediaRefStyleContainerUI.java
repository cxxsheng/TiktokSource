package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.refstyle;

import X.C1707880uR5;
import X.C1865790yXm;
import X.C2234501CQz;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaRefStyleContainerUI extends AbsContainerUI {
    public View leftLineView;
    public View rightLineView;
    public LinearLayout rootContainer;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    public View getContainerView() {
        LinearLayout linearLayout = this.rootContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }

    private final void updateOuterLineColor(InterfaceC581890MlE interfaceC581890MlE, View view) {
        int i;
        if (interfaceC581890MlE.isWallpaperFinalSet()) {
            i = R.drawable.im_bg_ref_msg_line_has_wallpaper;
        } else if (C1865790yXm.LJIILJJIL()) {
            i = R.drawable.im_bg_ref_msg_line_night;
        } else {
            i = R.drawable.im_bg_ref_msg_line_opt;
        }
        if (view != null) {
            view.setBackgroundResource(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19a4, parent, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewLIZIZ;
        this.rootContainer = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qn__res_0x7f0a6e96);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.leftLineView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.qn__res_0x7f0a6e97);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.rightLineView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBeforeBind(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        View view = null;
        if (state.LIZIZ()) {
            View view2 = this.leftLineView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftLineView");
                view2 = null;
            }
            ViewExtensionKt.LJFF(view2);
            View view3 = this.rightLineView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightLineView");
                view3 = null;
            }
            C1707880uR5.LJFF(view3);
            View view4 = this.rightLineView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightLineView");
            } else {
                view = view4;
            }
            updateOuterLineColor(state, view);
            return;
        }
        View view5 = this.leftLineView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftLineView");
            view5 = null;
        }
        C1707880uR5.LJFF(view5);
        View view6 = this.rightLineView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightLineView");
            view6 = null;
        }
        ViewExtensionKt.LJFF(view6);
        View view7 = this.leftLineView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftLineView");
        } else {
            view = view7;
        }
        updateOuterLineColor(state, view);
    }
}
