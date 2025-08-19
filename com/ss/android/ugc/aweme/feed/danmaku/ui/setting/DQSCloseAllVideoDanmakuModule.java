package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C0WR7;
import X.C0WZ0;
import X.C829100WXp;
import X.C834890WiK;
import Y.ACListenerS21S0300000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSingleVideoCloseAb;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DQSCloseAllVideoDanmakuModule extends DQSAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DQSCloseAllVideoDanmakuModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final void LJJ() {
        DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) LJIJ().vmOfFragment(DanmakuSettingPanelVM.class);
        if (Intrinsics.areEqual(danmakuSettingPanelVM.d, "close_all_danmaku_guide_tag_click")) {
            danmakuSettingPanelVM.h.setValue(getView());
            Keva keva = C829100WXp.LIZ;
            if (!keva.getBoolean("close_all_video_danmaku_high_light", false)) {
                keva.storeBoolean("close_all_video_danmaku_high_light", true);
                View view = getView();
                if (view != null) {
                    view.setBackgroundResource(R.color.__res_0x7f0602aa);
                }
                View view2 = getView();
                if (view2 != null) {
                    TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0WXq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view3 = this.a.getView();
                            if (view3 != null) {
                                view3.setBackground(null);
                            }
                        }
                    }, 2000L);
                }
            }
        }
        LJIJJLI().find(R.id.title).text(R.string.__res_0x7f112f7b);
        Query queryFind = LJIJJLI().find(R.id.fn8);
        queryFind.visible();
        DuxSwitch duxSwitch = (DuxSwitch) queryFind.viewNullable();
        if (duxSwitch != null) {
            duxSwitch.LIZLLL();
            duxSwitch.setCheckedWithoutFeedback(C0WZ0.LIZJ);
            duxSwitch.setAutoCheck(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxSwitch, new ACListenerS21S0300000_20(duxSwitch, danmakuSettingPanelVM, this, 15));
        }
        if (ABManager.getInstance().getBooleanValue(true, "danmaku_setting_panel_adapt_big_font", 31744, false)) {
            C834890WiK.LJ((TextView) LJIJJLI().find(R.id.title).viewNullable());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final int LJJII(C0WR7 c0wr7) {
        if (AppContextManager.INSTANCE.isJingXuan() && DanmakuSingleVideoCloseAb.LIZ()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(C834890WiK.LIZ(layoutInflaterFrom), R.layout.__res_0x7f0d114b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
