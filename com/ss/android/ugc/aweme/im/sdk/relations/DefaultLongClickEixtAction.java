package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1754050vdY;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DefaultLongClickEixtAction extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m919doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m919doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param = getParam("version_id");
        String param2 = getParam("type");
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(param2);
        sb.append(param);
        sb.append("key_skylight_default_long_click_exit");
        c1754050vdYLJ.LIZ.storeBoolean(StringBuilderCache.release(sb), true);
        EventBusWrapper.post(new Object() { // from class: X.0KJc
        });
    }
}
