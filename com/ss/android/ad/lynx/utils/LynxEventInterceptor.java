package com.ss.android.ad.lynx.utils;

import X.InterfaceC778120UXn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LynxEventInterceptor {
    public static final LynxEventInterceptor INSTANCE = new LynxEventInterceptor();
    public static final List<InterfaceC778120UXn> LIZ = new ArrayList();

    public final void process(String name, JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC778120UXn> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(name, params);
        }
    }
}
