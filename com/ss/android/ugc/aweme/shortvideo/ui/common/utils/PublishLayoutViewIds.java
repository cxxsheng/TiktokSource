package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0GHI;
import X.InterfaceC1095630eVa;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PublishLayoutViewIds {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(463));

    public static int LIZ(String sceneTag) {
        int layoutId;
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        InterfaceC1095630eVa interfaceC1095630eVa = (InterfaceC1095630eVa) ((Map) LIZ.getValue()).get(sceneTag);
        if (interfaceC1095630eVa != null) {
            layoutId = interfaceC1095630eVa.getLayoutId();
        } else {
            layoutId = -1;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPublishLayoutId, sceneTag=");
        sb.append(sceneTag);
        sb.append(", id=");
        sb.append(layoutId);
        ToolsLogUtil.d(c0ghi, "PublishNitaViewInflater", StringBuilderCache.release(sb));
        return layoutId;
    }
}
