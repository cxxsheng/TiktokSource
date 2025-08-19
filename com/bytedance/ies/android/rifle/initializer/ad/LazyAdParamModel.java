package com.bytedance.ies.android.rifle.initializer.ad;

import X.C1548480qHz;
import X.InterfaceC1515050pQ4;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class LazyAdParamModel implements InterfaceC1515050pQ4 {
    public static final /* synthetic */ KProperty[] LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 148));
    public final ContextProviderFactory LIZIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyAdParamModel.class), "kit", "getKit()Lcom/bytedance/ies/bullet/core/container/IBulletContainer;");
        Reflection.property1(propertyReference1Impl);
        LIZJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1515050pQ4
    public final void LIZ() {
    }

    @Override // X.InterfaceC1515050pQ4
    public final void getAdId() {
    }

    @Override // X.InterfaceC1515050pQ4
    public final String LIZIZ() {
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null) {
            return c1548480qHzLJ.LJIILLIIL();
        }
        return null;
    }

    @Override // X.InterfaceC1515050pQ4
    public final String LIZJ() {
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null) {
            return c1548480qHzLJ.LJIIIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1515050pQ4
    public final String getDownloadAppName() {
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null) {
            return c1548480qHzLJ.LJIIIIZZ();
        }
        return null;
    }

    @Override // X.InterfaceC1515050pQ4
    public final String getDownloadUrl() {
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null) {
            return c1548480qHzLJ.LJIIJ();
        }
        return null;
    }

    @Override // X.InterfaceC1515050pQ4
    public final String getGroupId() {
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null) {
            return c1548480qHzLJ.LJIIJJI();
        }
        return null;
    }

    @Override // X.InterfaceC1515050pQ4
    public final Integer LIZLLL() {
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null) {
            IntegerParam integerParam = c1548480qHzLJ.LJIILIIL;
            if (integerParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSystemOrigin");
                return null;
            }
            return integerParam.getValue();
        }
        return null;
    }

    public final C1548480qHz LJ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZJ;
        IBulletContainer iBulletContainer = (IBulletContainer) lazy.getValue();
        if (iBulletContainer != null) {
            return (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
        }
        return null;
    }

    @Override // X.InterfaceC1515050pQ4
    public final String getCreativeId() {
        String strValueOf;
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null && (strValueOf = String.valueOf(c1548480qHzLJ.LIZLLL())) != null) {
            return strValueOf;
        }
        return "";
    }

    @Override // X.InterfaceC1515050pQ4
    public final String getLogExtra() {
        StringParam stringParamLJIIL;
        C1548480qHz c1548480qHzLJ = LJ();
        if (c1548480qHzLJ != null && (stringParamLJIIL = c1548480qHzLJ.LJIIL()) != null) {
            return stringParamLJIIL.getValue();
        }
        return null;
    }

    public LazyAdParamModel(ContextProviderFactory contextProviderFactory) {
        this.LIZIZ = contextProviderFactory;
    }
}
