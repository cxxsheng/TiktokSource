package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity;

import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class r implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MiniAppLandingPageActivity a;

    public r(MiniAppLandingPageActivity miniAppLandingPageActivity) {
        this.a = miniAppLandingPageActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        NormalTitleBar normalTitleBar = this.a.b;
        if (normalTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalTitleBar");
            normalTitleBar = null;
        }
        normalTitleBar.getGlobalVisibleRect(rect);
        this.a.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getGlobalVisibleRect(this.a.r);
    }
}
