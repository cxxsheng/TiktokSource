package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C0MZ8;
import X.C2234501CQz;
import X.C579910Mi2;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DspMusicContainerUI extends AbsContainerUI {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public View invaildContainer;
    public FrameLayout rootContainer;
    public LinearLayout validContainer;

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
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

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d198a, parent, false, -1);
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
        this.invaildContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.gkk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.gkm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.validContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        DspMusicContent dspMusicContent;
        Intrinsics.checkNotNullParameter(state, "state");
        FrameLayout frameLayout = this.rootContainer;
        LinearLayout linearLayout = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            frameLayout = null;
        }
        frameLayout.setBackgroundResource(MessageCellStyleHelper.LIZ(state.LIZIZ()).LJIIJ);
        getHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        Message messageLIZLLL = state.LIZLLL();
        BaseContent baseContentContent = state.content();
        if (baseContentContent instanceof DspMusicContent) {
            dspMusicContent = (DspMusicContent) baseContentContent;
        } else {
            dspMusicContent = null;
        }
        if (C579910Mi2.LJ(messageLIZLLL, dspMusicContent)) {
            LinearLayout linearLayout2 = this.validContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("validContainer");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(0);
            return;
        }
        LinearLayout linearLayout3 = this.validContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("validContainer");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setVisibility(8);
    }
}
