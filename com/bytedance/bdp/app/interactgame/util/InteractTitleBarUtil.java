package com.bytedance.bdp.app.interactgame.util;

import android.content.Context;
import android.view.View;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractTitleBarUtil {
    @JvmStatic
    public static final BdpTitleBar LIZ(Context context, String title, Function1<? super View, Unit> onBackClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(onBackClick, (Function1<? super View, Unit>) 13);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(context, false, aLambdaS895S0100000_11);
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
