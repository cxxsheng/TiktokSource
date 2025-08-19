package com.bytedance.android.shopping.anchorv4.dto.adapter;

import X.C0DZH;
import com.bytedance.android.shopping.anchorv4.dto.LynxElement;
import com.google.gson.stream.JsonReader;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxElementTypeAdapterHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static LynxElement LIZ(JsonReader reader, PackTypeAdapterHelper helper) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(helper, "helper");
        return (LynxElement) C0DZH.LJI(reader, new ALambdaS532S0200000_7(reader, helper, 63));
    }
}
