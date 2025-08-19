package com.ss.android.ugc.aweme.feed.service;

import X.C1091280eOZ;
import X.C1091310eOc;
import X.C21629419e5;
import X.InterfaceC1036180cxh;
import X.InterfaceC2238708j8;
import Y.AObjectS743S0100000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LongPressPanelServiceImpl implements ILongPressPanelService {
    public static volatile LongPressPanelServiceImpl LIZ;

    public static LongPressPanelServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (LongPressPanelServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LongPressPanelServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final void LJI() {
        Lazy lazy = LPPConfigManager.LIZ;
        LPPConfigManager.LJI = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final boolean LIZJ(String aid) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Lazy lazy = LPPConfigManager.LIZ;
        Map<String, Boolean> map = LPPConfigManager.LJI;
        if (map != null && (bool = map.get(aid)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final boolean LJ(String str) {
        if (str == null || !LPPFunctionConfig.LIZ(str) || !LPPConfigManager.LIZ().LJIILIIL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final boolean LIZLLL(Aweme aweme, String str) {
        return LongPressPanelLauncher.LIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final void LJFF(Aweme aweme, String str, AObjectS743S0100000_24 appendParamsFunction) {
        Boolean bool;
        String aid;
        Intrinsics.checkNotNullParameter(appendParamsFunction, "appendParamsFunction");
        LPPFunctionConfig.LPPFunctionConfigData lPPFunctionConfigData = LPPFunctionConfig.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!LPPFunctionConfig.LIZ(str)) {
            return;
        }
        Lazy lazy = LPPConfigManager.LIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str2 = aid;
        }
        Map<String, Boolean> map = LPPConfigManager.LJI;
        if (map != null && (bool = map.get(str2)) != null && bool.booleanValue()) {
            appendParamsFunction.invoke("enter_method", "long_press_toast");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final boolean LJII(View view, FragmentActivity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (view == null) {
            return false;
        }
        Lazy lazy = LPPConfigManager.LIZ;
        if (str2 != null && Intrinsics.areEqual(LPPConfigManager.LJII, str2)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LPPConfigManager.LIZ().LIZJ().getLong("lpp_sp_feed_guide_last_time", 0L);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldShowSharePanelFeedGuide, curInterval:");
            sb.append(jCurrentTimeMillis);
            sb.append(" ms, limitInterval:");
            sb.append(86400000);
            sb.append(" ms");
            C1091280eOZ.LIZ(StringBuilderCache.release(sb));
            if (jCurrentTimeMillis <= 86400000 || FeedPinchService.INSTANCE.getPinchService().isPinchingOrStableView(activity, str)) {
                return false;
            }
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setUseDefaultView(true);
            builder.LJFF = false;
            builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
            builder.setBubbleText("下次分享可直接点这里");
            builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0eOe
                @Override // X.InterfaceC1036180cxh
                public final void bubbleShow() {
                    LPPConfigManager.LJFF();
                }
            };
            builder.LJJIJLIJ = true;
            builder.build().show(view, 3, true);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService
    public final boolean LIZIZ(Context context, Aweme aweme, String enterFrom, String enterMethod, C1091310eOc longPressPanelInitParams) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(longPressPanelInitParams, "longPressPanelInitParams");
        LongPressPanelParams longPressPanelParams = new LongPressPanelParams();
        longPressPanelParams.setAweme(aweme);
        longPressPanelParams.setEnterFrom(enterFrom);
        longPressPanelParams.setOriginEnterMethod(enterMethod);
        longPressPanelParams.F = longPressPanelInitParams.LIZ;
        longPressPanelParams.H = longPressPanelInitParams.LIZIZ;
        longPressPanelParams.k = longPressPanelInitParams.LIZJ;
        longPressPanelParams.l = longPressPanelInitParams.LIZLLL;
        longPressPanelParams.E = Boolean.TRUE;
        longPressPanelParams.G = Boolean.valueOf(longPressPanelInitParams.LJFF);
        longPressPanelParams.setExtras(longPressPanelInitParams.LJ);
        return LongPressPanelLauncher.launch(context, longPressPanelParams, (InterfaceC2238708j8<C21629419e5>) null);
    }
}
