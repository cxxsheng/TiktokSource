package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1516505pw;
import X.C1680260tiX;
import X.C2207391BKs;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService;
import com.ss.android.ugc.aweme.feed.avatar_entrance.impl.FeedAvatarEntranceImpl;
import com.ss.android.ugc.aweme.feed.experiment.C2RecommendEntryLongPressPanelSettingExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPC2RecommendEntrySettingModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LPPC2RecommendEntrySettingModule extends LongPressPanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPC2RecommendEntrySettingModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_HOMEPAGE_HOT_SHORT_CUT;
    }

    public static void LJJIL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
        C2207391BKs.LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("square_interected_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPC2RecommendEntrySettingModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPC2RecommendEntrySettingModule", "mobInterectedSettingClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final Map<String, String> LJIIZILJ(LongPressPanelParams params) {
        VideoItemParams videoItemParamsLJII;
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentifyLJFF;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1680260tiX.LIZ(params) && (videoItemParamsLJII = params.LJII()) != null && (feedAvatarEntranceIdentifyLJFF = videoItemParamsLJII.LJFF()) != null) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("bussiness_type", feedAvatarEntranceIdentifyLJFF.getBussinessType()));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1680260tiX.LIZ(params)) {
            VideoItemParams videoItemParamsLJII = params.LJII();
            if (videoItemParamsLJII != null && videoItemParamsLJII.LJFF() != null) {
                return 0;
            }
            return 8;
        }
        if (C2RecommendEntryLongPressPanelSettingExp.LIZ() && C2RecommendFeedNewEntryExp.LJFF() && Intrinsics.areEqual(params.b, "homepage_hot")) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(final Context context, ViewGroup viewGroup) {
        final FeedAvatarEntranceIdentify feedAvatarEntranceIdentifyLJFF;
        final IFeedAvatarEntranceService iFeedAvatarEntranceServiceLJII;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1680260tiX.LIZ(LJIL())) {
            LongPressPanelParams params = LJIL();
            Intrinsics.checkNotNullParameter(params, "params");
            VideoItemParams videoItemParamsLJII = params.LJII();
            if (videoItemParamsLJII != null && (feedAvatarEntranceIdentifyLJFF = videoItemParamsLJII.LJFF()) != null && (iFeedAvatarEntranceServiceLJII = FeedAvatarEntranceImpl.LJII()) != null) {
                IFeedAvatarEntranceFactory iFeedAvatarEntranceFactoryLJFF = iFeedAvatarEntranceServiceLJII.LJFF(feedAvatarEntranceIdentifyLJFF);
                if (iFeedAvatarEntranceFactoryLJFF == null) {
                    return new View(context);
                }
                Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
                LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, params);
                longPressPanelCommonItemViewLIZ.e2(iFeedAvatarEntranceFactoryLJFF.LJIIIIZZ());
                longPressPanelCommonItemViewLIZ.T1(iFeedAvatarEntranceFactoryLJFF.LJ(), false);
                longPressPanelCommonItemViewLIZ.a2(iFeedAvatarEntranceServiceLJII.LIZIZ(feedAvatarEntranceIdentifyLJFF), new CompoundButton.OnCheckedChangeListener() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAvatarEntranceSettingModuleDelegate$onCreateViewNormal$1$1
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        iFeedAvatarEntranceServiceLJII.LJ(feedAvatarEntranceIdentifyLJFF, z);
                        if (z) {
                            PopupToast popupToastLIZLLL = DuxToastV2.INSTANCE.LIZLLL(context, "已开启", true, AFLambdaS405S0000000_46.get$arr$(155));
                            if (popupToastLIZLLL != null) {
                                popupToastLIZLLL.makeShow(3000, 17);
                                return;
                            }
                            return;
                        }
                        PopupToast popupToastLIZLLL2 = DuxToastV2.INSTANCE.LIZLLL(context, "已关闭", true, AFLambdaS405S0000000_46.get$arr$(156));
                        if (popupToastLIZLLL2 == null) {
                            return;
                        }
                        popupToastLIZLLL2.makeShow(3000, 17);
                    }
                });
                return longPressPanelCommonItemViewLIZ;
            }
        }
        Lazy<Integer> lazy2 = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ2 = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ2.e2("首页双列快捷入口");
        longPressPanelCommonItemViewLIZ2.T1(R.drawable.__res_0x7f081364, false);
        longPressPanelCommonItemViewLIZ2.a2(C1516505pw.LIZ(), new CompoundButton.OnCheckedChangeListener() { // from class: X.1BMA
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    EventBusWrapper.post(new C1BLU(true));
                    C1516505pw.LIZIZ(true);
                    this.a.getClass();
                    LPPC2RecommendEntrySettingModule.LJJIL("on");
                    DuxToast.showText(context, "已开启");
                    return;
                }
                EventBusWrapper.post(new C1BLU(false));
                C1516505pw.LIZIZ(false);
                this.a.getClass();
                LPPC2RecommendEntrySettingModule.LJJIL("off");
                DuxToast.showText(context, "已关闭");
            }
        });
        return longPressPanelCommonItemViewLIZ2;
    }
}
