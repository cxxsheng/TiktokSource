package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C10794043x;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1669160tQd;
import X.C1671290tU4;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayEntranceOptConfig;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBgPlaySettingsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class LPPBgPlaySettingsModule extends LongPressPanelAbsModule {
    public static boolean q;
    public static boolean r;
    public static final int s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public DuxImageView g;
    public DuxSwitch h;
    public LongPressPanelCommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public C10794043x f9901m;
    public int o;
    public final Lazy i = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(411));
    public boolean j = true;
    public boolean k = true;
    public final List<PlaybackMode> n = new ArrayList();
    public final Function1<View, Unit> p = new ALambdaS908S0100000_24(this, 411);

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPBgPlaySettingsModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_BG_PLAY_SETTINGS;
    }

    public final IPadPIPService LJJIL() {
        return (IPadPIPService) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f082b3c);
        String string = context.getResources().getString(R.string.__res_0x7f1119d6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1090720eNfLIZ.L1(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1090720eNfLIZ, new ACListenerS40S0100000_2(this.p, (Function1<? super View, Unit>) 2077));
        return c1090720eNfLIZ;
    }

    public final void LJJJJI(boolean z) {
        LongPressPanelCommonItemView longPressPanelCommonItemView;
        int i;
        LongPressPanelCommonItemView longPressPanelCommonItemView2 = this.l;
        if (longPressPanelCommonItemView2 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            longPressPanelCommonItemView2.setVisibility(i);
        }
        if (!z) {
            BgPlaybackModeHelper.LIZLLL();
            int iIndexOf = ((ArrayList) this.n).indexOf(BgPlaybackModeHelper.LIZIZ());
            this.o = iIndexOf;
            C10794043x c10794043x = this.f9901m;
            if (c10794043x != null) {
                c10794043x.setSelectIndex(iIndexOf);
                return;
            }
            return;
        }
        if (q || r || (longPressPanelCommonItemView = this.l) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(longPressPanelCommonItemView, new Runnable() { // from class: X.0eOy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                Integer numValueOf2;
                LPPBgPlaySettingsModule lPPBgPlaySettingsModule = this.a;
                LongPressPanelCommonItemView longPressPanelCommonItemView3 = lPPBgPlaySettingsModule.l;
                if (longPressPanelCommonItemView3 != null) {
                    int width = longPressPanelCommonItemView3.getWidth();
                    SmartCircleImageView iconImageView = longPressPanelCommonItemView3.getIconImageView();
                    Integer numValueOf3 = null;
                    if (iconImageView != null) {
                        numValueOf = Integer.valueOf(iconImageView.getWidth());
                    } else {
                        numValueOf = null;
                    }
                    TextView titleTextView = longPressPanelCommonItemView3.getTitleTextView();
                    if (titleTextView != null) {
                        numValueOf2 = Integer.valueOf(titleTextView.getWidth());
                    } else {
                        numValueOf2 = null;
                    }
                    FrameLayout frameLayoutQ1 = longPressPanelCommonItemView3.Q1();
                    if (frameLayoutQ1 != null) {
                        numValueOf3 = Integer.valueOf(frameLayoutQ1.getWidth());
                    }
                    if (width != 0 && numValueOf != null && numValueOf2 != null && numValueOf3 != null) {
                        float f = 32;
                        float f2 = 16;
                        int iIntValue = ((((width - numValueOf.intValue()) - numValueOf2.intValue()) - numValueOf3.intValue()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        int i2 = LPPBgPlaySettingsModule.s;
                        if (iIntValue < i2) {
                            TextView titleTextView2 = longPressPanelCommonItemView3.getTitleTextView();
                            if (titleTextView2 != null) {
                                titleTextView2.setText("设置");
                            }
                            LPPBgPlaySettingsModule.q = true;
                            if (((((width - numValueOf.intValue()) - (numValueOf2.intValue() / 2)) - numValueOf3.intValue()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) < i2 && lPPBgPlaySettingsModule.f9901m != null) {
                                Context context = longPressPanelCommonItemView3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                lPPBgPlaySettingsModule.LJJIZ(context, true);
                                LPPBgPlaySettingsModule.r = true;
                            }
                        }
                    }
                }
            }
        });
    }

    public final void LJJJIL(DuxSwitch duxSwitch) {
        if (LJJIL().LIZ()) {
            if (duxSwitch != null) {
                duxSwitch.setChecked(false);
            }
            LJJIL().LJIILLIIL("bg_play_settings", getEnterFrom(), LJIL().f9889J);
        } else if (!C1669160tQd.LIZIZ()) {
            if (duxSwitch != null) {
                duxSwitch.setChecked(false);
            }
            LJJIL().LJIILLIIL("bg_play_settings", getEnterFrom(), LJIL().f9889J);
        } else {
            if (duxSwitch != null) {
                duxSwitch.setChecked(true);
            }
            LJJIL().LJIILLIIL("bg_play_settings", getEnterFrom(), LJIL().f9889J);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle extras = params.getExtras();
        if (extras != null && extras.getInt("hide_pip", 0) == 1) {
            this.k = false;
        }
        if (BgPlayEntranceOptConfig.LIZ()) {
            if (!KeepBgPlayServiceImpl.LJFF().LIZIZ() || !C1671290tU4.LIZIZ(params.getAweme())) {
                this.j = false;
            }
            if (!PadPIPServiceImpl.LIZIZ().LJIJJ() || PadPIPServiceImpl.LIZIZ().LJIJ() || !C1671290tU4.LJIILIIL(getAweme())) {
                this.k = false;
            }
        } else {
            if (!KeepBgPlayServiceImpl.LJFF().LIZIZ() || !C1671290tU4.LJIIZILJ(params.getAweme())) {
                this.j = false;
            }
            if (!PadPIPServiceImpl.LIZIZ().LJIJJ() || PadPIPServiceImpl.LIZIZ().LJIJ() || !C1671290tU4.LJIIL(getAweme())) {
                this.k = false;
            }
        }
        if (this.j || this.k) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082e41;
        } else if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082e42;
        } else {
            i = R.drawable.__res_0x7f082b3c;
        }
        longPressPanelCommonItemViewLIZ.T1(i, false);
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f1119d5);
        longPressPanelCommonItemViewLIZ.P1(new ALambdaS247S0300000_24(context, this, longPressPanelCommonItemViewLIZ, 31));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelCommonItemViewLIZ, new ACListenerS40S0100000_2(this.p, (Function1<? super View, Unit>) 2077));
        return longPressPanelCommonItemViewLIZ;
    }

    public final void LJJIZ(Context context, boolean z) {
        int titleResId;
        C10794043x c10794043x = this.f9901m;
        if (c10794043x != null) {
            List<PlaybackMode> list = this.n;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (PlaybackMode playbackMode : list) {
                if (z) {
                    titleResId = playbackMode.getTitleResIdForLarge();
                } else {
                    titleResId = playbackMode.getTitleResId();
                }
                arrayList.add(context.getString(titleResId));
            }
            c10794043x.LIZ(arrayList, RangesKt___RangesKt.coerceAtLeast(0, this.o), new ALambdaS477S0200000_4(this, context, 25));
        }
    }
}
