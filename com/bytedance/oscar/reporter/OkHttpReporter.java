package com.bytedance.oscar.reporter;

import X.AbstractC810620VkH;
import X.C0G0J;
import com.bytedance.oscar.common.reporter.DeliveryStatus;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public abstract class OkHttpReporter extends AbstractC810620VkH {
    public static final /* synthetic */ KProperty[] LIZIZ;
    public final Lazy LIZ = C0G0J.LIZ(new ALambdaS851S0100000_20(this, 216));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OkHttpReporter.class), "mOkHttpClient", "getMOkHttpClient()Lokhttp3/OkHttpClient;");
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractC810620VkH
    public final DeliveryStatus LIZ() {
        return DeliveryStatus.UNDELIVERED;
    }
}
