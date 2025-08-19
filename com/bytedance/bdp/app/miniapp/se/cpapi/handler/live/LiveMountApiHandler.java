package com.bytedance.bdp.app.miniapp.se.cpapi.handler.live;

import X.AbstractC488390Iyo;
import X.C1807180x1F;
import X.C488400Iyp;
import X.C488430Iys;
import X.RunnableC1807220x1J;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.business.ui.BdpTitleBarState;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveMountApiHandler extends AbstractC488390Iyo {
    public final /* synthetic */ C488430Iys LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public Flow LJ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void onCallbackData(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        super.onCallbackData(apiCallbackData);
        C1807180x1F c1807180x1F = (C1807180x1F) this.LIZJ.getValue();
        c1807180x1F.getClass();
        BdpThreadUtil.runOnUIThread(new RunnableC1807220x1J(c1807180x1F));
    }

    public final void LIZIZ(boolean z) {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            currentPage.getTitleBar().setCapsuleContainerVisibility(z);
            currentPage.getTitleBar().setFeedbackIconVisibility(z);
            BdpTitleBarService bdpTitleBarService = (BdpTitleBarService) this.LIZ.getService(BdpTitleBarService.class);
            BdpTitleBarState state = ((BdpTitleBarService) this.LIZ.getService(BdpTitleBarService.class)).getState();
            bdpTitleBarService.setState(state.copy(state.isShowStatusBar, z, state.isForceWhiteResourceStatusBar, state.isRadius, state.canAutoRestore));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMountApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = new C488430Iys();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 215));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 214));
    }

    @Override // X.AbstractC488390Iyo
    public final void LIZ(C488400Iyp paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((C1807180x1F) this.LIZJ.getValue()).LIZIZ();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("liveMount");
        Chain map = chainCreate.map(new ALambdaS587S0200000_11(this, paramParser, 67)).asMulti().appendJoin(new ALambdaS948S0100000_11(this, 152)).appendJoin(new ALambdaS948S0100000_11(this, 153)).combine(AFLambdaS424S0000000_11.get$arr$(69)).map(new ALambdaS948S0100000_11(this, 154)).map(new ALambdaS948S0100000_11(this, 155));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 156);
        this.LJ = map.catchJava(Exception.class, new ICnCall() { // from class: X.0HoT
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }
}
