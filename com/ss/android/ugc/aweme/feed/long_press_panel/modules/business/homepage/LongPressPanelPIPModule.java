package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelPIPTitleExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelPIPModule extends LongPressPanelAbsModule {
    public static final Lazy<Integer> j = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(417));
    public boolean h;
    public final Lazy g = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(418));
    public final LPPFeedbackAndControlSpace i = LPPFeedbackAndControlSpace.PRIORITY_PIP;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelPIPModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String str;
        if (!this.h) {
            this.h = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIL().b);
            eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
            if (((IPadPIPService) this.g.getValue()).LIZ()) {
                str = "open";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("show_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LongPressPanelPIPModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LongPressPanelPIPModule", "onShow", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IPadPIPService iPadPIPServiceLIZIZ = PadPIPServiceImpl.LIZIZ();
        if (!iPadPIPServiceLIZIZ.LJIJJ() || iPadPIPServiceLIZIZ.LJIJ()) {
            return 8;
        }
        Bundle extras = params.getExtras();
        if (extras != null && extras.getInt("hide_pip", 0) == 1) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJIIJJI = ((IPadPIPService) this.g.getValue()).LJIIJJI();
        if (BgPIPPlayOptConfig.LIZ()) {
            str = "后台小窗播放";
        } else if (zLJIIJJI) {
            str = (String) LongPressPanelPIPTitleExp.LIZ.getValue();
            if (str == null) {
                str = "退出抖音后小窗播放";
            }
        } else {
            str = "小窗播放";
        }
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        LongPressPanelParams longPressPanelParamsLJIL = LJIL();
        BgPIPPlayOptConfig.LIZ();
        longPressPanelUtils.getClass();
        longPressPanelCommonItemViewLIZ.T1(LongPressPanelUtils.LJIIJJI(longPressPanelParamsLJIL), false);
        longPressPanelCommonItemViewLIZ.e2(str);
        longPressPanelCommonItemViewLIZ.a2(((IPadPIPService) this.g.getValue()).LIZ(), new CompoundButton.OnCheckedChangeListener() { // from class: X.0eOz
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.LJJII();
                PadPIPServiceImpl.LIZIZ().LJIILLIIL("long_press", this.a.getEnterFrom(), null);
            }
        });
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 454));
        return longPressPanelCommonItemViewLIZ;
    }
}
