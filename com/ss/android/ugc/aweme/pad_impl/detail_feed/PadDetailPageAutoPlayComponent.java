package com.ss.android.ugc.aweme.pad_impl.detail_feed;

import X.InterfaceC1659530tB6;
import Y.ACListenerS7S1200000_13;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ToolsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS83S1300000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class PadDetailPageAutoPlayComponent extends AbsDetailFeedComponent<FeedParam> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadDetailPageAutoPlayComponent(DetailFeedContext detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(final View view, Bundle bundle) {
        IDetailFeedContext<FeedParam> detailFeedContext;
        InterfaceC1659530tB6 feedContextNullable;
        Context contextP;
        String eventType;
        Fragment fragmentP;
        Intrinsics.checkNotNullParameter(view, "view");
        super.afterOnViewCreated(view, bundle);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bat);
        if (viewStub != null) {
            viewStub.setVisibility(8);
        }
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bay);
        if (relativeLayout != null && (detailFeedContext = getDetailFeedContext()) != null && (feedContextNullable = detailFeedContext.getFeedContextNullable()) != null && (contextP = feedContextNullable.getContextP()) != null) {
            FeedParam feedParamLJJIL = getDetailFeedContext().LJJIL();
            if (feedParamLJJIL == null || (eventType = feedParamLJJIL.getEventType()) == null) {
                eventType = "";
            }
            ToolsExtKt.runInUIThread(new ALambdaS83S1300000_13(this, relativeLayout, contextP, eventType, 1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS7S1200000_13(this, contextP, eventType, 1));
            ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
            InterfaceC1659530tB6 feedContextNullable2 = getDetailFeedContext().getFeedContextNullable();
            if (feedContextNullable2 != null) {
                fragmentP = feedContextNullable2.getFragmentP();
            } else {
                fragmentP = null;
            }
            iCleanModeExecutorLJJIIJ.observeNonHolderClean(fragmentP, eventType, new AObjectS151S0100000_13(relativeLayout, 101));
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0cgJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    if (view2 != null) {
                        C807040VeV c807040VeV = C807040VeV.LIZ;
                        FeedRightMenu feedRightMenu = FeedRightMenu.AUTO_PLAY;
                        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL(this.getDetailFeedContext().getActivity());
                        c807040VeV.getClass();
                        C807040VeV.LIZ(feedRightMenu, view2, null, c807250VeqLIZLLL);
                    }
                }
            });
        }
    }
}
