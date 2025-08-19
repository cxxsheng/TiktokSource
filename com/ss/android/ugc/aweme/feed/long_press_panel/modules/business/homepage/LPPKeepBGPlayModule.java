package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C2301708tI;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPKeepBGPlayModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LPPKeepBGPlayModule extends LongPressPanelAbsModule {
    public LongPressPanelCommonItemView g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPKeepBGPlayModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_BG_PLAY_AUDIO;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String str;
        EventMapBuilder eventMapBuilderLIZ = C2301708tI.LIZ(getAweme(), 1, LJIL().b, "long_press", "portrait");
        if (KeepBgPlayServiceImpl.LJFF().LIZJ()) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderLIZ.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_entrance_show", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPKeepBGPlayModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPKeepBGPlayModule", "mobKeepBGPlaySwitchShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (KeepBgPlayServiceImpl.LJFF().LIZIZ()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(final Context context, ViewGroup viewGroup) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        this.g = longPressPanelCommonItemViewLIZ;
        if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082e34;
        } else if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082e35;
        } else {
            i = R.drawable.__res_0x7f082b3c;
        }
        longPressPanelCommonItemViewLIZ.T1(i, false);
        if (BgAudioPlayOptConfig.LIZIZ()) {
            i2 = R.string.__res_0x7f111abe;
        } else {
            i2 = R.string.__res_0x7f111ac1;
        }
        longPressPanelCommonItemViewLIZ.d2(i2);
        longPressPanelCommonItemViewLIZ.a2(KeepBgPlayServiceImpl.LJFF().LIZJ(), new CompoundButton.OnCheckedChangeListener() { // from class: X.0eOw
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws Resources.NotFoundException {
                String str;
                int i3;
                String string;
                int i4;
                LPPKeepBGPlayModule lPPKeepBGPlayModule = this.a;
                lPPKeepBGPlayModule.getClass();
                EventMapBuilder eventMapBuilderLIZ = C2301708tI.LIZ(lPPKeepBGPlayModule.getAweme(), 1, lPPKeepBGPlayModule.LJIL().b, "long_press", "portrait");
                if (z) {
                    str = "on";
                } else {
                    str = "off";
                }
                eventMapBuilderLIZ.appendParam("to_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_entrance_click", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPKeepBGPlayModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPKeepBGPlayModule", "mobKeepBGPlaySwitchChange", "(Z)V", "0");
                KeepBgPlayServiceImpl.LJFF().LIZ(z);
                try {
                    if (z) {
                        Resources resources = context.getResources();
                        if (BgAudioPlayOptConfig.LIZIZ()) {
                            i3 = R.string.__res_0x7f111ac0;
                        } else {
                            i3 = R.string.__res_0x7f111ac3;
                        }
                        string = resources.getString(i3);
                    } else {
                        Resources resources2 = context.getResources();
                        if (BgAudioPlayOptConfig.LIZIZ()) {
                            i4 = R.string.__res_0x7f111abf;
                        } else {
                            i4 = R.string.__res_0x7f111ac2;
                        }
                        string = resources2.getString(i4);
                    }
                    Intrinsics.checkNotNull(string);
                    if (BgAudioPlayOptConfig.LIZIZ()) {
                        DuxToast.showText(context, string);
                    } else {
                        DuxToast.showText(context, string, 48, 0, iRoundToInt);
                    }
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.ho.LPPKeepBGPlayModule$onCreateViewNormal$1$1", "onCheckedChanged", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    ALog.e("LPPKeepBGPlayModule", "resources not found");
                }
                if (!BgAudioPlayOptConfig.LIZIZ()) {
                    this.a.LJJII();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelCommonItemViewLIZ, new ACListenerS42S0100000_4(longPressPanelCommonItemViewLIZ, 264));
        LongPressPanelCommonItemView longPressPanelCommonItemView = this.g;
        if (longPressPanelCommonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPlaySwitcher");
            return null;
        }
        return longPressPanelCommonItemView;
    }
}
