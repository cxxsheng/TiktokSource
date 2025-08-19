package com.bytedance.android.sdk.bdticketguard.key.attestation;

import X.AbstractC813420Von;
import X.C813350Vog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AttestationBrandUtils {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final AttestationBrandUtils LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AttestationBrandUtils.class), "adapters", "getAdapters()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AttestationBrandUtils.class), "adapterNameMap", "getAdapterNameMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LIZLLL = new AttestationBrandUtils();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(105));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(104));
    }

    public static AbstractC813420Von LIZ(String str) {
        if (str != null && str.length() != 0) {
            Lazy lazy = LIZJ;
            KProperty[] kPropertyArr = LIZ;
            AbstractC813420Von abstractC813420Von = (AbstractC813420Von) ((Map) lazy.getValue()).get(str);
            if (abstractC813420Von == null) {
                return C813350Vog.LIZ;
            }
            return abstractC813420Von;
        }
        return C813350Vog.LIZ;
    }
}
