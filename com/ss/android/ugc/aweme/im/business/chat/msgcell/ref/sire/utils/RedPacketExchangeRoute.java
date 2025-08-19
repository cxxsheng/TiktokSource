package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.utils;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RedPacketExchangeRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context != null) {
            DuxToast.showText(context, "活动已结束");
        }
        return Boolean.FALSE;
    }
}
