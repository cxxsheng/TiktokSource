package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelVideoQuaLowSortExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPVideoQualityLowModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoquality.VideoQualityRepo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoquality.VideoQualityViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LPPVideoQualityLowModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_VIDEO_QUALITY_LOW_LATER;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPVideoQualityLowModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        VideoQualityViewModel videoQualityViewModel;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f111c7d);
        boolean z = false;
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082eba, false);
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if ((fragmentActivityLIZIZ instanceof FragmentActivity) && (videoQualityViewModel = (VideoQualityViewModel) ViewModelProviders.of(fragmentActivityLIZIZ).get(VideoQualityViewModel.class)) != null && Intrinsics.areEqual(((QLiveData) videoQualityViewModel.a.getValue()).getValue(), Boolean.TRUE)) {
            z = true;
        }
        longPressPanelCommonItemViewLIZ.a2(z, new CompoundButton.OnCheckedChangeListener() { // from class: X.0X3C
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                VideoQualityViewModel videoQualityViewModel2;
                if (LongPressPanelVideoQuaLowSortExp.LIZ() >= 1) {
                    if (z2) {
                        if (LongPressPanelVideoQuaLowSortExp.LIZ() > 1) {
                            C01VX.LIZ().setBitrateQuality(3);
                            Keva.getRepo("video_quality_keva").storeInt("video_quality_type", 3);
                        }
                        Lazy lazy2 = VideoQualityRepo.LIZ;
                        Object value = VideoQualityRepo.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((Keva) value).storeBoolean("auto_play_key", true);
                    } else {
                        if (LongPressPanelVideoQuaLowSortExp.LIZ() > 1) {
                            C01VX.LIZ().setBitrateQuality(1);
                            Keva.getRepo("video_quality_keva").storeInt("video_quality_type", 1);
                        }
                        Lazy lazy3 = VideoQualityRepo.LIZ;
                        Object value2 = VideoQualityRepo.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        ((Keva) value2).storeBoolean("auto_play_key", false);
                    }
                    LPPVideoQualityLowModule lPPVideoQualityLowModule = this.a;
                    lPPVideoQualityLowModule.getClass();
                    FragmentActivity fragmentActivityLIZIZ2 = lPPVideoQualityLowModule.LJIJ().LIZIZ();
                    String aid = null;
                    if ((fragmentActivityLIZIZ2 instanceof FragmentActivity) && (videoQualityViewModel2 = (VideoQualityViewModel) ViewModelProviders.of(fragmentActivityLIZIZ2).get(VideoQualityViewModel.class)) != null) {
                        ((QLiveData) videoQualityViewModel2.a.getValue()).postValue(Boolean.valueOf(z2));
                    }
                    LPPVideoQualityLowModule lPPVideoQualityLowModule2 = this.a;
                    lPPVideoQualityLowModule2.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                    eventMapBuilderNewBuilder.appendParam("open_action", z2 ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("enter_from", lPPVideoQualityLowModule2.LJIL().b);
                    Aweme aweme = lPPVideoQualityLowModule2.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("save_data_mode_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPVideoQualityLowModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPVideoQualityLowModule", "reportVideoQualitySaveChange", "(Z)V", "0");
                }
            }
        });
        return longPressPanelCommonItemViewLIZ;
    }
}
