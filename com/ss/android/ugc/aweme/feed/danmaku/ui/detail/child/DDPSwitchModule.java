package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child;

import X.C829050WXk;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DanmakuDetailPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DDPSwitchModule extends DDPAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DDPSwitchModule";
    }

    public DDPSwitchModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule
    public final void LJIJJLI() {
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemView = (DanmakuDetailPanelCommonItemView) LJIIZILJ().viewNullable();
        if (danmakuDetailPanelCommonItemView != null) {
            DanmakuDetailPanelCommonItemView.E1(danmakuDetailPanelCommonItemView, R.drawable.__res_0x7f082bd3);
            danmakuDetailPanelCommonItemView.H1("弹幕开关");
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: X.0WXl
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    IDanmakuController iDanmakuController;
                    C0XAI c0xaiLIZIZ;
                    Aweme aweme;
                    C829080WXn c829080WXn = this.a.b;
                    if (c829080WXn == null || (iDanmakuController = c829080WXn.a) == null || (c0xaiLIZIZ = iDanmakuController.LIZIZ()) == null || (aweme = c0xaiLIZIZ.getAweme()) == null) {
                        return;
                    }
                    String eventType = c0xaiLIZIZ.getEventType();
                    IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                    iDanmakuServiceLIZ.X(aweme, iDanmakuController.LIZ(), eventType, "danmaku_interact_more_panel", null, false, true);
                    IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                    iDanmakuServiceLIZ2.s0(aweme, eventType);
                    this.a.LJIJ();
                }
            };
            View arrowTailImageView = danmakuDetailPanelCommonItemView.getArrowTailImageView();
            if (arrowTailImageView != null) {
                arrowTailImageView.setVisibility(8);
            }
            DuxSwitch switchTail = danmakuDetailPanelCommonItemView.getSwitchTail();
            if (switchTail != null) {
                switchTail.setVisibility(0);
                switchTail.setChecked(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchTail, onCheckedChangeListener);
                switchTail.setClickable(true);
            }
            FrameLayout customTailContainer = danmakuDetailPanelCommonItemView.getCustomTailContainer();
            if (customTailContainer != null) {
                customTailContainer.setVisibility(8);
            }
            danmakuDetailPanelCommonItemView.h = false;
            danmakuDetailPanelCommonItemView.setForeground(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = DanmakuDetailPanelCommonItemView.i;
        return C829050WXk.LIZ(context);
    }
}
