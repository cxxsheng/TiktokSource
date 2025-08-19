package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition;

import X.AbstractC2313241FZv;
import android.content.Context;
import com.ss.android.ugc.aweme.setting.CameraPositionConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CameraPositionPageJumper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, AbstractC2313241FZv params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String detailPageSchema = CameraPositionConfig.INSTANCE.getConfig().getDetailPageSchema();
        if (detailPageSchema != null && detailPageSchema.length() != 0) {
            ThreadExtensionKt.LIZIZ(new ALambdaS575S0200000_50(context, params, 70));
        }
    }
}
