package com.ss.android.ugc.aweme.im.business.huolongguo.actionbar;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HuolongguoTaskRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113a43);
        return Boolean.TRUE;
    }
}
