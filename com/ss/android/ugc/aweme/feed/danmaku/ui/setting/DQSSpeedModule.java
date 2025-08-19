package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C834890WiK;
import X.InterfaceC830280Wat;
import Y.AObserverS390S0200000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSSpeedModule;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DQSSpeedModule extends DQSAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DQSSpeedModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final void LJJIFFI() {
        Integer numValueOf;
        DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) LJIJ().vmOfFragment(DanmakuSettingPanelVM.class);
        ConfigContentBean configContentBean = danmakuSettingPanelVM.l;
        Integer numValueOf2 = null;
        if (configContentBean != null) {
            numValueOf = Integer.valueOf(configContentBean.getSpeed());
        } else {
            numValueOf = null;
        }
        ConfigContentBean configContentBean2 = danmakuSettingPanelVM.n;
        if (configContentBean2 != null) {
            numValueOf2 = Integer.valueOf(configContentBean2.getSpeed());
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2) && danmakuSettingPanelVM.n != null) {
            TrackUtils.LJIIIZ(LJIIZILJ().a, LJIIZILJ().b, false, String.valueOf(danmakuSettingPanelVM.Yk1().LJII.LJ / danmakuSettingPanelVM.Zk1().LJIIL()));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final void LJJ() {
        final DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) LJIJ().vmOfFragment(DanmakuSettingPanelVM.class);
        LJIJJLI().find(R.id.title).text(R.string.__res_0x7f112f93);
        DanmakuSettingSeekbar danmakuSettingSeekbar = (DanmakuSettingSeekbar) LJIJJLI().find(R.id.fny).viewNullable();
        if (danmakuSettingSeekbar != null) {
            danmakuSettingSeekbar.setCallback(new InterfaceC830280Wat(this) { // from class: X.0Wav
                public final /* synthetic */ DQSSpeedModule LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // X.InterfaceC830280Wat
                public final void LJJIJLIJ(float f, int i) {
                    danmakuSettingPanelVM.Zk1().LJJIIZI(i);
                    this.LIZIZ.LJJIII(danmakuSettingPanelVM, true);
                }
            });
        }
        danmakuSettingPanelVM.Yk1().LJI().observe(LJIJ().lifecycleOwner(), new AObserverS390S0200000_20(this, danmakuSettingPanelVM, 2), true);
        if (ABManager.getInstance().getBooleanValue(true, "danmaku_setting_panel_adapt_big_font", 31744, false)) {
            C834890WiK.LJ((TextView) LJIJJLI().find(R.id.title).viewNullable());
            C834890WiK.LJ((TextView) LJIJJLI().find(R.id.fmy).viewNullable());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(C834890WiK.LIZ(layoutInflaterFrom), R.layout.__res_0x7f0d114f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJJIII(DanmakuSettingPanelVM danmakuSettingPanelVM, boolean z) {
        Query queryFind;
        DanmakuSettingSeekbar danmakuSettingSeekbar;
        int iLJIIJJI = danmakuSettingPanelVM.Zk1().LJIIJJI();
        LJIJJLI().find(R.id.fmy).text(danmakuSettingPanelVM.Zk1().LJJIIJZLJL(iLJIIJJI));
        Query queryLJIJJLI = LJIJJLI();
        if (!z && queryLJIJJLI != null && (queryFind = queryLJIJJLI.find(R.id.fny)) != null && (danmakuSettingSeekbar = (DanmakuSettingSeekbar) queryFind.viewNullable()) != null) {
            danmakuSettingSeekbar.LIZJ(danmakuSettingPanelVM.Zk1().LJIJJ() - 2, iLJIIJJI);
        }
    }
}
