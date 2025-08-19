package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C21629519e6;
import X.C405640Fod;
import X.C530200Kk3;
import X.InterfaceC2360561HLv;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.service.ImAwemeDetailService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class LPPScanQrCodeModule extends LongPressPanelAbsModule {
    public InterfaceC2360561HLv g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPScanQrCodeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_SCAN_QR_CODE;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScanQrCodeResultEvent(C405640Fod event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = LJIL().getAweme();
        if (aweme == null) {
            IMLog.LIZJ("aweme null");
            return;
        }
        if (!C21629519e6.LJJIZ(aweme)) {
            IMLog.LIZJ("isMsgFakeAweme false");
            return;
        }
        if (!Intrinsics.areEqual(aweme.getAid(), String.valueOf(event.LIZ))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid ");
            sb.append(aweme.getAid());
            sb.append(", msgIndex ");
            sb.append(event.LIZ);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        LJJIL(getView(), true);
    }

    public static void LJJIL(View view, boolean z) {
        if (view == null) {
            CrashlyticsWrapper.catchException(new IllegalStateException("view is null"));
            return;
        }
        if (!(view instanceof LongPressPanelExpandableCommonItemView)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("view is ");
            sb.append(view.getClass().getName());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        ((LongPressPanelExpandableCommonItemView) view).h2(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = LongPressPanelExpandableCommonItemView.A;
        LongPressPanelParams params = LJIL();
        Intrinsics.checkNotNullParameter(params, "params");
        LongPressPanelExpandableCommonItemView longPressPanelExpandableCommonItemView = new LongPressPanelExpandableCommonItemView(context, params.LIZ(), params.H0);
        longPressPanelExpandableCommonItemView.d2(R.string.__res_0x7f111c17);
        longPressPanelExpandableCommonItemView.T1(R.drawable.__res_0x7f082e6a, false);
        longPressPanelExpandableCommonItemView.f2();
        LJJIJL(longPressPanelExpandableCommonItemView, new ALambdaS935S0100000_51(this, 199));
        Aweme aweme = getAweme();
        if (aweme == null) {
            IMLog.LIZJ("aweme null");
            return longPressPanelExpandableCommonItemView;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            IMLog.LIZJ("aid null");
            return longPressPanelExpandableCommonItemView;
        }
        if (!C21629519e6.LJJIZ(aweme)) {
            IMLog.LIZJ("isMsgFakeAweme false");
            return longPressPanelExpandableCommonItemView;
        }
        C530200Kk3 c530200Kk3LIZIZ = ((ImAwemeDetailService) IMProxy.get().getAwemeDetailService()).LIZIZ();
        if (c530200Kk3LIZIZ != null && c530200Kk3LIZIZ.LIZ.containsKey(aid)) {
            LJJIL(longPressPanelExpandableCommonItemView, false);
            return longPressPanelExpandableCommonItemView;
        }
        longPressPanelExpandableCommonItemView.g2(false);
        return longPressPanelExpandableCommonItemView;
    }
}
