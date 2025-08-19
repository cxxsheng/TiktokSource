package com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.answer.route;

import X.C0KJY;
import X.C1740710vI2;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GroupQuestionCreateRoute extends BaseActionbarRoute {
    public static final C0KJY Companion = new Object() { // from class: X.0KJY
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f113aea);
        return Boolean.TRUE;
    }
}
