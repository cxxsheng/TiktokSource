package com.ss.android.ugc.aweme.bullet.business;

import X.InterfaceC1555200qSp;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.ss.android.ugc.aweme.zhima.IBulletBusinessServiceApi;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletBusinessServiceApiImpl implements IBulletBusinessServiceApi {
    public static volatile BulletBusinessServiceApiImpl LIZ;

    public static BulletBusinessServiceApiImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (BulletBusinessServiceApiImpl.class) {
                if (LIZ == null) {
                    LIZ = new BulletBusinessServiceApiImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusinessServiceApi
    public final <T> BulletBusinessService.Business LIZ(Class<T> cls, IBulletBusiness bulletBusiness) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        if (Intrinsics.areEqual(cls, InterfaceC1555200qSp.class)) {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).createShareBusiness(bulletBusiness);
            return null;
        }
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(IBulletBusiness.class);
        Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
        declaredConstructor.setAccessible(true);
        T tNewInstance = declaredConstructor.newInstance(bulletBusiness);
        if (!(tNewInstance instanceof BulletBusinessService.Business)) {
            return null;
        }
        return (BulletBusinessService.Business) tNewInstance;
    }
}
