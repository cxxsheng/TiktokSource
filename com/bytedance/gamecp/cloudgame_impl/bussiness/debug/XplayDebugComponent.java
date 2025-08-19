package com.bytedance.gamecp.cloudgame_impl.bussiness.debug;

import X.C12AC;
import X.C197484128h;
import X.C19758012Bz;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.DynamicConfigHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.PerConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class XplayDebugComponent implements C12AC {
    public final WeakReference<C19758012Bz> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public Integer LIZLLL;

    public final C197484128h LIZJ() {
        return (C197484128h) this.LIZIZ.getValue();
    }

    public XplayDebugComponent(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.LIZ = runtime;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 185));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(229));
    }

    @Override // X.C12AC
    public final void LIZIZ(int i) {
        C19758012Bz c19758012Bz;
        PerConfigProvider perConfigProvider;
        if (i > 0 && (c19758012Bz = this.LIZ.get()) != null && (perConfigProvider = (PerConfigProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(PerConfigProvider.class))) != null) {
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() > 0) {
                perConfigProvider.g = numValueOf.intValue();
            }
        }
    }

    @Override // X.C12AC
    public final void LIZ(int i) {
        C19758012Bz c19758012Bz;
        FeatureHelper featureHelper;
        DynamicConfigHelper dynamicConfigHelper;
        if (i > 0 && (c19758012Bz = this.LIZ.get()) != null) {
            CGRuntimeProvider cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class));
            if (cGRuntimeProvider != null && (dynamicConfigHelper = cGRuntimeProvider.LJJIJL().LJIIZILJ) != null) {
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() > 0) {
                    dynamicConfigHelper.g = numValueOf.intValue();
                }
            }
            CGRuntimeProvider cGRuntimeProvider2 = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class));
            if (cGRuntimeProvider2 != null && (featureHelper = cGRuntimeProvider2.LJJIJL().LJIJJ) != null) {
                Integer numValueOf2 = Integer.valueOf(i);
                if (numValueOf2.intValue() > 0) {
                    featureHelper.f = numValueOf2.intValue();
                }
            }
        }
    }
}
