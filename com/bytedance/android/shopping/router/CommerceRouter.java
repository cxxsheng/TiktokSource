package com.bytedance.android.shopping.router;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.ss.android.common.util.ToolUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommerceRouter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, Activity activity, String str, Function1 jumpAppSuccess) {
        String str2;
        Intrinsics.checkNotNullParameter(jumpAppSuccess, "jumpAppSuccess");
        if (!TextUtils.isEmpty(str) && activity != null) {
            SourceType.Companion companion = SourceType.Companion;
            if (companion.isJDGood(j)) {
                str2 = "com.jingdong.app.mall";
            } else if (companion.isKaolaGood(j)) {
                str2 = "com.kaola";
            } else {
                str2 = "";
            }
            ALambdaS183S1100000_7 aLambdaS183S1100000_7 = new ALambdaS183S1100000_7(activity, str, 30);
            if (ToolUtils.isInstalledApp(activity, str2)) {
                jumpAppSuccess.invoke(Boolean.valueOf(((Boolean) aLambdaS183S1100000_7.invoke()).booleanValue()));
                return;
            } else {
                jumpAppSuccess.invoke(Boolean.FALSE);
                return;
            }
        }
        jumpAppSuccess.invoke(Boolean.FALSE);
    }
}
