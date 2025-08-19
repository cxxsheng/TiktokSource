package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.AbstractC2339708zQ;
import X.C095Q;
import X.C0XAI;
import X.InterfaceC831630Wd4;
import Y.ACListenerS6S0300000_4;
import Y.AObserverS384S0200000_4;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DanFeedPlayerModeViewPresenter extends AbstractC2339708zQ {
    public C095Q b;
    public Aweme c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(175));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(342));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.b = null;
        super.onUnBind();
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        String aid;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.getAweme();
        if (aweme == null) {
            return;
        }
        this.c = aweme;
        IDanmakuService iDanmakuService = (IDanmakuService) this.e.getValue();
        String str = (String) this.d.getValue();
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        U(iDanmakuService.T(str, aid));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS6S0300000_4(aweme, this, model, 30));
    }

    public final void U(boolean z) {
        if (z) {
            getQuery().find(R.id.fmd).image(R.drawable.__res_0x7f081ef1);
        } else {
            getQuery().find(R.id.fmd).image(R.drawable.__res_0x7f081edb);
        }
    }

    @Override // X.AbstractC2339708zQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC831630Wd4 interfaceC831630Wd4B0 = ((IDanmakuService) this.e.getValue()).b0((String) this.d.getValue());
        if (interfaceC831630Wd4B0 != null) {
            interfaceC831630Wd4B0.LJIIIZ(getQContext().lifecycleOwner(), new AObserverS384S0200000_4(interfaceC831630Wd4B0, this, 3), true);
        }
    }
}
