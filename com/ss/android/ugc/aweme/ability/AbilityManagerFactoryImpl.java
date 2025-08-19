package com.ss.android.ugc.aweme.ability;

import X.C799702xc;
import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityManagerFactory;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AbilityManagerFactoryImpl implements IAbilityManagerFactory {
    public static final Lazy<Set<IAbilityFactory>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(110));
    public static volatile AbilityManagerFactoryImpl LIZJ;

    public static AbilityManagerFactoryImpl LIZIZ() {
        if (LIZJ == null) {
            synchronized (AbilityManagerFactoryImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new AbilityManagerFactoryImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityManagerFactory
    public final InterfaceC1190660gyr LIZ(C799702xc abilityConfig) {
        Object next;
        Intrinsics.checkNotNullParameter(abilityConfig, "abilityConfig");
        Set<IAbilityFactory> value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "access$getAbilityFactories(...)");
        Iterator<T> it = value.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IAbilityFactory) next).id().getId(), abilityConfig.LIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IAbilityFactory iAbilityFactory = (IAbilityFactory) next;
        if (iAbilityFactory == null) {
            return null;
        }
        return iAbilityFactory.create(abilityConfig.LIZIZ);
    }
}
