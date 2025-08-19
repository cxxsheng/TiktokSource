package com.bytedance.android.shopping.buynow.yata.abilities;

import X.C350510Dhu;
import X.HandlerC361100Dyz;
import X.InterfaceC363180E5p;
import android.content.Context;
import android.text.TextUtils;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowYataToastImpl implements InterfaceC363180E5p {
    @Override // X.InterfaceC363180E5p
    public final void toast(Context context, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (context == null || TextUtils.isEmpty(content)) {
            return;
        }
        HandlerC361100Dyz handlerC361100Dyz = C350510Dhu.LIZ;
        C350510Dhu.LIZ(new ALambdaS183S1100000_7(context, content, 15));
    }
}
