package com.ss.android.ugc.aweme.listen.guide.action;

import X.C1348600l5b;
import X.C20193013sz;
import X.C20193413t3;
import X.InterfaceC20193313t2;
import com.bytedance.dux.tools.ToolsExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FavouriteGuide extends C20193013sz<C1348600l5b> {
    public static final FavouriteGuide b = new FavouriteGuide();

    @Override // X.C20193013sz, X.InterfaceC20193113t0
    public final List<InterfaceC20193313t2> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(C20193413t3.LIZ);
    }

    public static void LIZIZ(C1348600l5b params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ToolsExtKt.runInUIThread(new ALambdaS871S0100000_40(params, 168));
    }
}
