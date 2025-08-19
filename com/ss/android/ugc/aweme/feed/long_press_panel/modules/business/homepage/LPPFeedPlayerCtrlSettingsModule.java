package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlSettingsConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPFeedPlayerCtrlSettingsModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_PLAYER_CTRL;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPFeedPlayerCtrlSettingsModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIL().b);
        Aweme aweme = getAweme();
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pause_mode_switch_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedPlayerCtrlSettingsModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedPlayerCtrlSettingsModule", "onShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!FeedVideoPlayerCtrlSettingsConfig.LIZ() || FeedVideoPlayerCtrlModeConfig.LIZ().LJFF() == 0 || FeedVideoPlayerCtrlModeManager.LJ(getAweme(), params.b)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f111c40);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08155a);
        if (drawable != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        if (drawableMutate != null) {
            longPressPanelCommonItemViewLIZ.V1(drawableMutate, false);
        }
        longPressPanelCommonItemViewLIZ.a2(((Keva) FeedVideoPlayerCtrlModeManager.LIZ.getValue()).getBoolean("key_has_switched_settings", false), new CompoundButton.OnCheckedChangeListener() { // from class: X.0ePB
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String str;
                String authorUid;
                String str2;
                BaseListFragmentPanel baseListFragmentPanel;
                FragmentActivity fragmentActivityLIZIZ = this.a.LJIJ().LIZIZ();
                if (z) {
                    str = "已开启单击清屏";
                } else {
                    str = "已关闭单击清屏";
                }
                DuxToast.showText(fragmentActivityLIZIZ, str, 17, 0, 0, -1, 0);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.a.LJIL().b);
                Aweme aweme = this.a.getAweme();
                String aid = null;
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                Aweme aweme2 = this.a.getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (z) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                eventMapBuilderNewBuilder.appendParam("to_status", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_pause_mode_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedPlayerCtrlSettingsModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedPlayerCtrlSettingsModule$onCreateViewNormal$1$2", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "0");
                ((Keva) FeedVideoPlayerCtrlModeManager.LIZ.getValue()).storeBoolean("key_has_switched_settings", z);
                if (!z) {
                    InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.a.LJIL().C;
                    if ((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null) {
                        baseListFragmentPanel.getFeedContext();
                        if (FeedVideoPlayerCtrlModeManager.LIZLLL(baseListFragmentPanel)) {
                            FeedVideoPlayerCtrlModeManager.LIZIZ(FeedVideoPlayerCtrlModeManager.ExitPlayerCtrlModeType.OTHER, baseListFragmentPanel);
                        }
                    }
                }
                this.a.LJJII();
            }
        });
        LJJIJL(longPressPanelCommonItemViewLIZ, AFLambdaS382S0000000_24.get$arr$(81));
        return longPressPanelCommonItemViewLIZ;
    }
}
