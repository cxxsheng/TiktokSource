package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C0WR7;
import X.C834890WiK;
import Y.ACListenerS21S0300000_20;
import Y.ACListenerS33S0200000_20;
import Y.AObserverS250S0100000_20;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskV2AB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSmartSwitchUIAB;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSmartSwitchIntroductionPanel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DQSSmartModeSwitchModule extends DQSAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DQSSmartModeSwitchModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final void LJJ() {
        DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) LJIJ().vmOfFragment(DanmakuSettingPanelVM.class);
        LJIJJLI().find(R.id.title).text(R.string.__res_0x7f112f8f);
        Query queryFind = LJIJJLI().find(R.id.z4u);
        queryFind.visible();
        queryFind.image(R.drawable.__res_0x7f08300e);
        View viewViewNullable = queryFind.viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS33S0200000_20(this, viewViewNullable, 54));
        }
        Query queryFind2 = LJIJJLI().find(R.id.fn8);
        queryFind2.visible();
        DuxSwitch duxSwitch = (DuxSwitch) queryFind2.viewNullable();
        if (duxSwitch != null) {
            duxSwitch.LIZLLL();
            duxSwitch.setAutoCheck(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxSwitch, new ACListenerS21S0300000_20(duxSwitch, this, danmakuSettingPanelVM, 16));
            boolean zLIZJ = danmakuSettingPanelVM.Zk1().LIZJ();
            DuxSwitch duxSwitch2 = (DuxSwitch) LJIJJLI().find(R.id.fn8).viewNullable();
            if (duxSwitch2 != null) {
                duxSwitch2.setCheckedWithoutFeedback(zLIZJ);
            }
        }
        danmakuSettingPanelVM.Yk1().LIZLLL.observe(LJIJ().lifecycleOwner(), new AObserverS250S0100000_20(this, 18));
        if (ABManager.getInstance().getBooleanValue(true, "danmaku_setting_panel_adapt_big_font", 31744, false)) {
            C834890WiK.LJ((TextView) LJIJJLI().find(R.id.title).viewNullable());
            C834890WiK.LJ((TextView) LJIJJLI().find(R.id.fnz).viewNullable());
            float f = 12;
            C834890WiK.LIZLLL(LJIJJLI().find(R.id.z4u).viewNullable(), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            C834890WiK.LIZLLL(LJIJJLI().find(R.id.fnt).viewNullable(), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final int LJJII(C0WR7 c0wr7) {
        String str;
        if (DanmakuMaskV2AB.LIZ() || DanmakuSmartSwitchUIAB.LIZ()) {
            if (c0wr7 != null) {
                str = c0wr7.b;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "related_video_page")) {
                return 0;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        DanmakuSmartSwitchIntroductionPanel.Companion.getClass();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(DanmakuSmartSwitchIntroductionPanel.IMAGE_URL);
        lightenImageRequestBuilderLoad.callerId("DanmakuSmartSwitchIntroductionPanel");
        lightenImageRequestBuilderLoad.loadBitmap();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(C834890WiK.LIZ(layoutInflaterFrom), R.layout.__res_0x7f0d114b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
