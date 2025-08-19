package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar;

import X.InterfaceC581890MlE;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.bigcard.BigCardTypeOneContainerUI;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewStyleContainerUI extends BigCardTypeOneContainerUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.bigcard.BigCardTypeOneContainerUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        View containerView = getContainerView();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(containerView.getContext(), R.color.__res_0x7f060116));
        Intrinsics.checkNotNullExpressionValue(containerView.getContext(), "getContext(...)");
        gradientDrawable.setCornerRadius(ZoomUtils.LJI(r1, 12));
        containerView.setBackground(gradientDrawable);
    }
}
