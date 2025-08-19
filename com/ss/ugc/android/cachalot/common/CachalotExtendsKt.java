package com.ss.ugc.android.cachalot.common;

import X.C0ZET;
import X.C0ZF3;
import X.C0ZFP;
import android.content.Context;
import com.google.gson.GsonBuilder;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CachalotExtendsKt {
    public static final C0ZF3 LIZ(C0ZET c0zet, CachalotContext cachalotContext) {
        Intrinsics.checkNotNullParameter(c0zet, "<this>");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        ContainerCore containerCoreLIZ = c0zet.LIZ(cachalotContext, null, "cachalot.container.standard");
        Intrinsics.checkNotNull(containerCoreLIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.StandardContainer");
        return (C0ZF3) containerCoreLIZ;
    }

    public static final void buildGson(C0ZFP c0zfp, GsonBuilder builder) {
        Intrinsics.checkNotNullParameter(c0zfp, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.registerTypeAdapterFactory(new CachalotBusinessDataItemTypeAdapterFactory());
    }

    public static final C0ZF3 LIZIZ(C0ZET c0zet, String containerName, Context context) {
        Intrinsics.checkNotNullParameter(c0zet, "<this>");
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        Intrinsics.checkNotNullParameter(context, "context");
        ContainerCore containerCoreLIZIZ = C0ZET.LIZIZ(c0zet, containerName, "cachalot.container.standard", context);
        Intrinsics.checkNotNull(containerCoreLIZIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.StandardContainer");
        return (C0ZF3) containerCoreLIZIZ;
    }
}
