package org.greenrobot.eventbus;

import java.util.List;
import org.greenrobot.opt.SubscriberMethodFactory;

/* loaded from: classes46.dex */
public class EventbusPreloadFacade {
    public static final SubscriberMethodFinder sSubscriberMethodFinder = new SubscriberMethodFinder(null, null, false, false);

    public static Class<?> tryGetClassByName(String str) {
        return null;
    }

    public static void tryPreloadRegisterInfoWithReflect(Class<?> cls) {
        List<SubscriberMethod> listFindUsingReflection;
        if (!SubscriberMethodFinder.hasCache(cls) && (listFindUsingReflection = sSubscriberMethodFinder.findUsingReflection(cls)) != null && !listFindUsingReflection.isEmpty()) {
            SubscriberMethodFinder.addCache(cls, listFindUsingReflection);
        }
    }

    public static void tryPreloadRegisterInfoByName(String str, boolean z) {
        List<SubscriberMethod> subscriberMethodList;
        Class<?> clsTryGetClassByName = tryGetClassByName(str);
        if (clsTryGetClassByName == null) {
            return;
        }
        if (z) {
            tryPreloadRegisterInfoWithReflect(clsTryGetClassByName);
        } else {
            if (SubscriberMethodFinder.hasCache(clsTryGetClassByName) || (subscriberMethodList = SubscriberMethodFactory.getSubscriberMethodList(str)) == null || subscriberMethodList.isEmpty()) {
                return;
            }
            SubscriberMethodFinder.addCache(clsTryGetClassByName, subscriberMethodList);
        }
    }
}
