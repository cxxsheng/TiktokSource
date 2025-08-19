package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C08XM;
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
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSFontSizeModule;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DQSFontSizeModule extends DQSAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DQSFontSizeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final void LJJIFFI() {
        DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) LJIJ().vmOfFragment(DanmakuSettingPanelVM.class);
        Integer numLIZ = C08XM.LIZ();
        Integer numValueOf = null;
        if (numLIZ == null) {
            ConfigContentBean configContentBean = danmakuSettingPanelVM.n;
            if (configContentBean != null) {
                numLIZ = Integer.valueOf(configContentBean.getFontSize());
            } else {
                numLIZ = null;
            }
        }
        ConfigContentBean configContentBean2 = danmakuSettingPanelVM.l;
        if (configContentBean2 != null) {
            numValueOf = Integer.valueOf(configContentBean2.getFontSize());
        }
        if (Intrinsics.areEqual(numLIZ, numValueOf)) {
            return;
        }
        float fLJJ = danmakuSettingPanelVM.Yk1().LJIIJ.LIZ / danmakuSettingPanelVM.Zk1().LJJ();
        String str = LJIIZILJ().b;
        Aweme aweme = LJIIZILJ().a;
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fLJJ)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        TrackUtils.LJFF(aweme, str, false, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule
    public final void LJJ() {
        final DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) LJIJ().vmOfFragment(DanmakuSettingPanelVM.class);
        LJIJJLI().find(R.id.title).text(R.string.__res_0x7f112f90);
        DanmakuSettingSeekbar danmakuSettingSeekbar = (DanmakuSettingSeekbar) LJIJJLI().find(R.id.fny).viewNullable();
        if (danmakuSettingSeekbar != null) {
            danmakuSettingSeekbar.setCallback(new InterfaceC830280Wat(this) { // from class: X.0Wau
                public final /* synthetic */ DQSFontSizeModule LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // X.InterfaceC830280Wat
                public final void LJJIJLIJ(float f, int i) {
                    danmakuSettingPanelVM.Zk1().LJIILIIL(i);
                    this.LIZIZ.LJJIII(danmakuSettingPanelVM, true);
                }
            });
        }
        danmakuSettingPanelVM.Yk1().LJI().observe(LJIJ().lifecycleOwner(), new AObserverS390S0200000_20(this, danmakuSettingPanelVM, 0), true);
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
        int iLJIILJJIL = danmakuSettingPanelVM.Zk1().LJIILJJIL();
        LJIJJLI().find(R.id.fmy).text(danmakuSettingPanelVM.Zk1().LJJIFFI(iLJIILJJIL));
        Query queryLJIJJLI = LJIJJLI();
        if (!z && queryLJIJJLI != null && (queryFind = queryLJIJJLI.find(R.id.fny)) != null && (danmakuSettingSeekbar = (DanmakuSettingSeekbar) queryFind.viewNullable()) != null) {
            danmakuSettingSeekbar.LIZJ(danmakuSettingPanelVM.Zk1().LJJII() - 2, iLJIILJJIL);
        }
    }
}
