package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.sharelive;

import X.C2234501CQz;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareLiveContainerUI extends AbsContainerUI {
    public FrameLayout rootContainer;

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
        FrameLayout frameLayout = this.rootContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1981, parent, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewLIZIZ;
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
        super.onViewCreated(context, parent);
        FrameLayout frameLayout = this.rootContainer;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            frameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = ZoomUtils.LJI(context, 264);
            layoutParams.width = ZoomUtils.LJI(context, 168);
        }
        FrameLayout frameLayout3 = this.rootContainer;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        } else {
            frameLayout2 = frameLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
    }
}
