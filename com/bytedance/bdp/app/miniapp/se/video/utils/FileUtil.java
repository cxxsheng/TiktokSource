package com.bytedance.bdp.app.miniapp.se.video.utils;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.ALambdaS37S1110000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FileUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static Chain LIZ(BdpAppContext context, String filePath, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return Chain.Companion.create().map(new ALambdaS37S1110000_35(filePath, z, context, 1));
    }
}
