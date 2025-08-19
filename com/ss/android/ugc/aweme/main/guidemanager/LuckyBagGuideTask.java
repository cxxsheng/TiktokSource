package com.ss.android.ugc.aweme.main.guidemanager;

import X.C039T;
import X.C03HC;
import X.C112J;
import X.C21337418Vl;
import X.C856600XcF;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LuckyBagGuideTask extends SimpleCustomPopViewTask {
    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
            if (value != null && value.LIZ) {
                ALog.i("LuckyBagGuideTask", "正式展示top view");
            } else if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
                ALog.i("LuckyBagGuideTask", "首次安装用户，不展示动画");
            } else if (HomePageDLiteTabServiceDummy.LIZ().hasShowLuckyEntranceGuide()) {
                ALog.i("LuckyBagGuideTask", "已经展示过了");
            } else {
                ALog.i("LuckyBagGuideTask", "没有命中实验");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowBySync is called, shouldShow = ");
        sb.append(false);
        ALog.i("LuckyBagGuideTask", StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        ALog.i("LuckyBagGuideTask", "showPopView is called.");
        HomePageDLiteTabServiceDummy.LIZ().showPopViewCallBack(new ALambdaS856S0100000_25(wrapper, 230), new ALambdaS856S0100000_25(wrapper, 231));
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            EventBusWrapper.post(new C039T());
        } else {
            wrapper.LIZIZ();
        }
    }
}
