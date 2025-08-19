package com.ss.android.ugc.aweme.marketing.impl.delivery;

import X.InterfaceC595240NGd;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.marketing.api.DeliveryEventApi;
import com.ss.android.ugc.aweme.marketing.api.DeliveryEventManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DeliveryEventServiceImpl implements DeliveryEventApi {
    public static volatile DeliveryEventServiceImpl LIZ;

    public static DeliveryEventServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DeliveryEventServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DeliveryEventServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static DeliveryEventApi LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DeliveryEventApi.class, false);
        if (serviceFromMap != null) {
            return (DeliveryEventApi) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.DeliveryEventApi
    public final void onDismiss(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ReentrantReadWriteLock reentrantReadWriteLock = DeliveryEventManager.LIZ;
        if (DeliveryEventManager.LIZJ) {
            DeliveryEventManager.LIZJ = false;
            ReentrantReadWriteLock.ReadLock lock = DeliveryEventManager.LIZ.readLock();
            lock.lock();
            try {
                List list = CollectionsKt___CollectionsKt.toList((Set) DeliveryEventManager.LIZIZ.getValue());
                lock.unlock();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC595240NGd) it.next()).LIZIZ(sessionId);
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.DeliveryEventApi
    public final void onShow(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ReentrantReadWriteLock reentrantReadWriteLock = DeliveryEventManager.LIZ;
        if (!DeliveryEventManager.LIZJ) {
            DeliveryEventManager.LIZJ = true;
            ReentrantReadWriteLock.ReadLock lock = DeliveryEventManager.LIZ.readLock();
            lock.lock();
            try {
                List list = CollectionsKt___CollectionsKt.toList((Set) DeliveryEventManager.LIZIZ.getValue());
                lock.unlock();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC595240NGd) it.next()).LIZ(sessionId);
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.DeliveryEventApi
    public final void reportDeliveryTti(String sessionId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ReentrantReadWriteLock reentrantReadWriteLock = DeliveryEventManager.LIZ;
        ReentrantReadWriteLock.ReadLock lock = DeliveryEventManager.LIZ.readLock();
        lock.lock();
        try {
            List list = CollectionsKt___CollectionsKt.toList((Set) DeliveryEventManager.LIZIZ.getValue());
            lock.unlock();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC595240NGd) it.next()).reportDeliveryTti(sessionId, map);
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
