package com.bytedance.android.sdk.bdticketguard;

import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class TicketGuardApiKt {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;

    public static final Gson LIZ() {
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (Gson) lazy.getValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(TicketGuardApiKt.class, "bd_ticket_guard_api_release"), "gson", "getGson()Lcom/google/gson/Gson;");
        Reflection.property0(propertyReference0Impl);
        LIZ = new KProperty[]{propertyReference0Impl};
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(94));
    }
}
