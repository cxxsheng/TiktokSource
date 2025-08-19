package com.ss.android.ugc.aweme.bullet.bridge.framework;

import X.AbstractC20673315oG;
import X.C1280360jJX;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareMethodImpl$JsbShareImChannel extends ForwardChannel {
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = C1280360jJX.LIZIZ(context);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(null, "sharePackage");
        AccountProxyService.userService().isLogin();
        AccountProxyService.showLogin(activity, "", "click_shareim_button");
        return true;
    }
}
