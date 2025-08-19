package com.bytedance.timon.scenecontext.util;

import X.C1254720ieB;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* loaded from: classes52.dex */
public final class SceneContextHookUtil {
    static {
        new SceneContextHookUtil();
    }

    @JvmStatic
    public static final void setViewInvokePoint(View view, String str) {
        if (C1254720ieB.LIZIZ && view != null) {
            view.setTag(R.id._0ka_res_0x7f0aad06, str);
        }
    }
}
