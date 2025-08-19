package com.tt.miniapp.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SubPageTitleBarKt {
    public static final BdpTitleBar initLoadingTitleBar(LaunchLoadingView launchLoadingView) {
        int color;
        Intrinsics.checkNotNullParameter(launchLoadingView, "launchLoadingView");
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        Context context = launchLoadingView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "launchLoadingView.context");
        AFLambdaS364S0000000_11 aFLambdaS364S0000000_11 = AFLambdaS364S0000000_11.get$arr$(91);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(context, true, aFLambdaS364S0000000_11);
        bdpTitleBarLIZ.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        bdpTitleBarLIZ.setCapsuleContainerVisibility(((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).isTitleBarMoreMenuVisible());
        bdpTitleBarLIZ.setRightViewFeedbackVisibility(false);
        bdpTitleBarLIZ.setMoreIconClickAble(false);
        ImageView moreIcon = bdpTitleBarLIZ.getMoreIcon();
        if (bdpTitleBarLIZ.getMoreIconClickAble()) {
            color = bdpTitleBarLIZ.LIZ(bdpTitleBarLIZ.isLightBackground());
        } else {
            color = ResUtils.getColor(R.color.__res_0x7f0604f2);
        }
        moreIcon.setColorFilter(color);
        return bdpTitleBarLIZ;
    }

    public static final BdpTitleBar initSubPageTitleBar(Context context, String title, Function1<? super View, Unit> onBackClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(onBackClick, (Function1<? super View, Unit>) 154);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(context, true, aLambdaS895S0100000_11);
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(context, bdpTitleBarLIZ.getRootView(), bdpTitleBarLIZ.getStatusBarContainer());
        bdpTitleBarLIZ.setTitle(title, false);
        bdpTitleBarLIZ.getDrawableStyle().setBackIconDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0809b9));
        bdpTitleBarLIZ.setLeftViewState(BdpTitleBar.LeftViewState.BACK);
        bdpTitleBarLIZ.setTitleBarBackGroundColor(-1);
        bdpTitleBarLIZ.setCapsuleContainerVisibility(false);
        bdpTitleBarLIZ.setFeedbackIconVisibility(false);
        return bdpTitleBarLIZ;
    }
}
