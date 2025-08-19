package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C0W2T;
import X.C1754050vdY;
import X.C1856430yIg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.SimplePriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class EnableImGuideLogic extends SimplePriorityLogic<C1856430yIg> {
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        requestCheckPriority();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS394S0000000_36.get$arr$(BuildConfig.VERSION_CODE));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS394S0000000_36.get$arr$(122));
    }

    @Override // com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        boolean zLJI = C1754050vdY.LJ().LJIIIIZZ().LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check chatPermission got: ");
        sb.append(zLJI);
        IMLog.i(StringBuilderCache.release(sb));
        return zLJI;
    }

    @Subscribe
    public final void onEnableImBannerDismissEvent(C0W2T c0w2t) {
        requestCheckPriority();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnableImGuideLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
