package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B8J;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.DiversionComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DiversionComponent extends C1B8J {
    public static Intent b;

    @Override // X.C1B8J
    public final void onResume() {
        Activity activityLIZ;
        Bundle extras;
        String string;
        Bundle extras2;
        final Context context = LJIILIIL().getContext();
        if (context == null || (activityLIZ = ContextExtKt.LIZ(context)) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        Intent intent = b;
        if (intent != null) {
            extras = intent.getExtras();
        } else {
            extras = null;
        }
        sb.append(extras);
        Logger.d("WatchLaterDiversionUtils", StringBuilderCache.release(sb));
        Intent intent2 = b;
        if (intent2 != null && (extras2 = intent2.getExtras()) != null) {
            string = extras2.getString("ug_source_bizid");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "yumme_watch_later_anchor") && !AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(activityLIZ, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0i0H
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    Bundle bundle;
                    C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
                    Context context2 = context;
                    Intent intent3 = DiversionComponent.b;
                    if (intent3 == null || (bundle = intent3.getExtras()) == null) {
                        bundle = new Bundle();
                    }
                    c2199921Awd.LJII(context2, bundle, null, false);
                    DiversionComponent.b = null;
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    DiversionComponent.b = null;
                }
            });
        }
    }
}
