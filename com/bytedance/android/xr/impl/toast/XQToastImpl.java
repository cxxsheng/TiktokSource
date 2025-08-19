package com.bytedance.android.xr.impl.toast;

import X.C1827630xYE;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.toast.IXQToast;
import com.bytedance.android.xferrari.toast.IXQToastApi;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQToastImpl implements IXQToastApi {
    public static volatile XQToastImpl LIZ;

    public static XQToastImpl LIZJ() {
        if (LIZ == null) {
            synchronized (XQToastImpl.class) {
                if (LIZ == null) {
                    LIZ = new XQToastImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToastApi
    public final IXQToast LIZIZ(Activity activity) {
        if (activity == null && (activity = ActivityStack.getTopActivity()) == null) {
            return null;
        }
        return new C1827630xYE(activity);
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToastApi
    public final void LIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = XQContext.INSTANCE.getContext();
        if (context == null) {
            return;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, text, null, null, 0, false, null, false, 252, null);
    }
}
