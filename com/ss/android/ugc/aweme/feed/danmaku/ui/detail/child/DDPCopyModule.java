package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child;

import X.C0XAI;
import X.C527380KfV;
import X.C829050WXk;
import X.C829080WXn;
import X.InterfaceC830620WbR;
import Y.ACListenerS21S0300000_20;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DanmakuDetailPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DDPCopyModule extends DDPAbsModule {
    public final /* synthetic */ C527380KfV c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DDPCopyModule";
    }

    public DDPCopyModule() {
        super(0, 3);
        this.c = new C527380KfV("ddp");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule
    public final void LJIJJLI() {
        InterfaceC830620WbR interfaceC830620WbR;
        C0XAI c0xaiLIZ;
        C829080WXn c829080WXn;
        C0XAI c0xaiLIZ2;
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemView;
        C829080WXn c829080WXn2 = this.b;
        if (c829080WXn2 != null && (interfaceC830620WbR = c829080WXn2.b) != null && (c0xaiLIZ = c829080WXn2.LIZ()) != null && c0xaiLIZ.getEventType() != null && (c829080WXn = this.b) != null && (c0xaiLIZ2 = c829080WXn.LIZ()) != null && c0xaiLIZ2.getAweme() != null && (danmakuDetailPanelCommonItemView = (DanmakuDetailPanelCommonItemView) LJIIZILJ().viewNullable()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(danmakuDetailPanelCommonItemView, new ACListenerS21S0300000_20(danmakuDetailPanelCommonItemView, this, interfaceC830620WbR, 13));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = DanmakuDetailPanelCommonItemView.i;
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemViewLIZ = C829050WXk.LIZ(context);
        danmakuDetailPanelCommonItemViewLIZ.H1("复制该弹幕");
        DanmakuDetailPanelCommonItemView.E1(danmakuDetailPanelCommonItemViewLIZ, R.drawable.__res_0x7f082bc3);
        View arrowTailImageView = danmakuDetailPanelCommonItemViewLIZ.getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(8);
        }
        DuxSwitch switchTail = danmakuDetailPanelCommonItemViewLIZ.getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(8);
        }
        return danmakuDetailPanelCommonItemViewLIZ;
    }
}
