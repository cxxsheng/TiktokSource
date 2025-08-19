package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif;

import X.C1730850v28;
import Y.ACListenerS26S0200000_13;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollectBtnViewStub extends ExViewStub {
    public static final /* synthetic */ int c = 0;
    public C1730850v28 a;
    public final Lazy b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d17c9;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(parentView, new ACListenerS26S0200000_13(parentView, this, 39));
    }

    public CollectBtnViewStub(ViewStub viewStub) {
        super(viewStub);
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(592));
    }
}
