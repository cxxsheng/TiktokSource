package com.bytedance.android.ui.ec.widget.tools;

import android.content.Context;
import android.widget.Toast;
import com.bytedance.android.ui.ec.widget.toast.ECToast;

/* loaded from: classes53.dex */
public final class ECToastUtils {
    public static final ECToastUtils INSTANCE = new ECToastUtils();
    public static Toast LIZ;

    public final void showToast(Context context, CharSequence charSequence, Boolean bool) {
        Context applicationContext;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            Toast toast = LIZ;
            if (toast != null) {
                toast.cancel();
            }
            LIZ = ECToast.INSTANCE.showToast(applicationContext, charSequence, bool);
        }
    }
}
