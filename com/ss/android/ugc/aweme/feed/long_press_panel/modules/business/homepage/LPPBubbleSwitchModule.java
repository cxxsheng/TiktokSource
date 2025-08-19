package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1087900eJ7;
import X.C19452010wl;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPBubbleSwitchModule extends LongPressPanelAbsModule {
    public final LPPConfigSpace g = LPPConfigSpace.PRIORITY_BUBBLE_SWITCH;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPBubbleSwitchModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (PhotosService.LIZIZ.LJJJ().isSlides(params.getAweme())) {
            return 8;
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (!c19452010wl.LIZLLL().LJII(Integer.valueOf(C1087900eJ7.LIZ(LJIJJLI().LIZ.getContext())), params.b, params.getAweme(), null) || !c19452010wl.LIZLLL().LJ() || FeedPinchService.INSTANCE.isFromPinchStableView(LJIJJLI().LIZ.getContext(), params.b, params.getAweme()) == 1) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJFF = C19452010wl.LIZIZ.LIZLLL().LJFF();
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082efc, false);
        longPressPanelCommonItemViewLIZ.e2("气泡开关");
        longPressPanelCommonItemViewLIZ.a2(zLJFF, new CompoundButton.OnCheckedChangeListener() { // from class: X.0ePC
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String str;
                InterfaceC1384310m1C interfaceC1384310m1CLIZLLL = C19452010wl.LIZIZ.LIZLLL();
                Aweme aweme = this.a.getAweme();
                if (aweme != null) {
                    aweme.getAid();
                }
                interfaceC1384310m1CLIZLLL.LJIIIIZZ(z);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_method", this.a.LJIL().LIZJ());
                if (z) {
                    str = "turn_on";
                } else {
                    str = "turn_off";
                }
                eventMapBuilderNewBuilder.appendParam("click_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("bullet_chatting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBubbleSwitchModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBubbleSwitchModule$onCreateViewNormal$1$1", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "0");
                EventBusWrapper.post(new C1353540lDZ(z, this.a.LJIL().b, 2));
                this.a.LJJII();
            }
        });
        return longPressPanelCommonItemViewLIZ;
    }
}
