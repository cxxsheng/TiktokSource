package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child;

import X.C829050WXk;
import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DanmakuDetailPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DDPSettingModule extends DDPAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DDPSettingModule";
    }

    public DDPSettingModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule
    public final void LJIJJLI() {
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemView = (DanmakuDetailPanelCommonItemView) LJIIZILJ().viewNullable();
        if (danmakuDetailPanelCommonItemView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(danmakuDetailPanelCommonItemView, new ACListenerS33S0200000_20(this, danmakuDetailPanelCommonItemView, 50));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = DanmakuDetailPanelCommonItemView.i;
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemViewLIZ = C829050WXk.LIZ(context);
        DanmakuDetailPanelCommonItemView.E1(danmakuDetailPanelCommonItemViewLIZ, R.drawable.__res_0x7f082bd5);
        danmakuDetailPanelCommonItemViewLIZ.H1("弹幕设置");
        danmakuDetailPanelCommonItemViewLIZ.D1();
        return danmakuDetailPanelCommonItemViewLIZ;
    }
}
