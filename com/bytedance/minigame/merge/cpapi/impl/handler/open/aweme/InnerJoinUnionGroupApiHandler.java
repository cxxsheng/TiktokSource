package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import X.AbstractC1808470x3K;
import X.C0J50;
import X.C1808460x3J;
import X.C492770JEa;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerJoinUnionGroupApiHandler extends AbstractC1808470x3K {
    public final C492770JEa turnToPortrait() {
        C0J50 miniAppContainerView = ((MiniAppStatusService) getContext().getService(MiniAppStatusService.class)).getMiniAppContainerView();
        if (getContext().getAppInfo().isLandScape()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(getContext().getCurrentActivity(), 1);
            Intrinsics.checkNotNull(miniAppContainerView);
            Context context = miniAppContainerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "containerView!!.context");
            C492770JEa c492770JEa = new C492770JEa(context, getContext().getAppInfo().getAppName(), getContext().getAppInfo().getIcon());
            c492770JEa.setOnClickListener(new ALambdaS309S0300000_35(miniAppContainerView, c492770JEa, this, 8));
            miniAppContainerView.addView(c492770JEa);
            return c492770JEa;
        }
        return null;
    }

    public final void tryReverseOrientation(C492770JEa c492770JEa) {
        if (c492770JEa != null) {
            C0J50 miniAppContainerView = ((MiniAppStatusService) getContext().getService(MiniAppStatusService.class)).getMiniAppContainerView();
            Intrinsics.checkNotNull(miniAppContainerView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(miniAppContainerView, c492770JEa);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(getContext().getCurrentActivity(), 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerJoinUnionGroupApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1808470x3K
    public void handleApi(C1808460x3J paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.runOnMain(new ALambdaS560S0200000_35(this, paramParser, 30));
    }
}
