package com.ss.android.ugc.aweme.bullet;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.api.IBulletBridgeProvider;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import com.ss.android.ugc.aweme.bullet.module.DefaultBridges;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BulletHostProxy implements IBulletHostProxy {
    public static volatile BulletHostProxy LIZ;

    public static BulletHostProxy LIZIZ() {
        if (LIZ == null) {
            synchronized (BulletHostProxy.class) {
                if (LIZ == null) {
                    LIZ = new BulletHostProxy();
                }
            }
        }
        return LIZ;
    }

    public static IBulletHostProxy LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBulletHostProxy.class, false);
        if (serviceFromMap != null) {
            return (IBulletHostProxy) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy
    public final List<IGenericBridgeMethod> createIDLBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(DefaultBridges.LJ(contextFactory));
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy
    public final List<IBridgeMethod> createBridges(ContextProviderFactory contextFactory) {
        Intrinsics.checkNotNullParameter(contextFactory, "contextFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(DefaultBridges.LIZ(contextFactory));
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_bullet_api_IBulletBridgeProvider = MonsterSingleTon.com_ss_android_ugc_aweme_bullet_api_IBulletBridgeProvider(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_bullet_api_IBulletBridgeProvider, "ServiceManager.get().getServices(T::class.java)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_bullet_api_IBulletBridgeProvider, 10));
        Iterator it = setCom_ss_android_ugc_aweme_bullet_api_IBulletBridgeProvider.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IBulletBridgeProvider) it.next()).createBridges(contextFactory));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = CollectionsKt___CollectionsKt.plus((Collection) next, (Iterable) it2.next());
            }
            arrayList.addAll((List) next);
            return arrayList;
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cf  */
    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject getAllABValues(java.lang.String r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.BulletHostProxy.getAllABValues(java.lang.String):org.json.JSONObject");
    }
}
