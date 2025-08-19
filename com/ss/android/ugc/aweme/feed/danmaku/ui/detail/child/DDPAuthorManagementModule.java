package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child;

import X.C0XAI;
import X.C829050WXk;
import X.C829080WXn;
import X.C855850Xb2;
import Y.ACListenerS21S0300000_20;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DanmakuDetailPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DDPAuthorManagementModule extends DDPAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DDPAuthorManagementModule";
    }

    public DDPAuthorManagementModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule
    public final void LJIJJLI() {
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemView = (DanmakuDetailPanelCommonItemView) LJIIZILJ().viewNullable();
        if (danmakuDetailPanelCommonItemView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(danmakuDetailPanelCommonItemView, new ACListenerS21S0300000_20(danmakuDetailPanelCommonItemView, this, danmakuDetailPanelCommonItemView, 12));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C829080WXn c829080WXn;
        C0XAI c0xaiLIZ;
        Aweme aweme;
        if ((qModel instanceof C829080WXn) && (c829080WXn = (C829080WXn) qModel) != null && (c0xaiLIZ = c829080WXn.LIZ()) != null && (aweme = c0xaiLIZ.getAweme()) != null) {
            C855850Xb2.LIZ.getClass();
            if (C855850Xb2.LIZIZ(aweme)) {
                return 0;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = DanmakuDetailPanelCommonItemView.i;
        DanmakuDetailPanelCommonItemView danmakuDetailPanelCommonItemViewLIZ = C829050WXk.LIZ(context);
        DanmakuDetailPanelCommonItemView.E1(danmakuDetailPanelCommonItemViewLIZ, R.drawable.__res_0x7f082cda);
        danmakuDetailPanelCommonItemViewLIZ.H1("弹幕管理");
        danmakuDetailPanelCommonItemViewLIZ.D1();
        return danmakuDetailPanelCommonItemViewLIZ;
    }
}
