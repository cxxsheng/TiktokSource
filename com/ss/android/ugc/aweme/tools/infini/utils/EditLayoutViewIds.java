package com.ss.android.ugc.aweme.tools.infini.utils;

import X.C1776250wDM;
import X.InterfaceC765600Ttr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditLayoutViewIds {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(688));

    public static int LIZ(String sceneTag) {
        int layoutId;
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        InterfaceC765600Ttr interfaceC765600Ttr = (InterfaceC765600Ttr) ((Map) LIZ.getValue()).get(sceneTag);
        if (interfaceC765600Ttr != null) {
            layoutId = interfaceC765600Ttr.getLayoutId();
        } else {
            layoutId = -1;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEditLayoutId, sceneTag=");
        sb.append(sceneTag);
        sb.append(", id=");
        sb.append(layoutId);
        ToolsLogUtil.d(c1776250wDM, "EditNitaViewInflater", StringBuilderCache.release(sb));
        return layoutId;
    }
}
