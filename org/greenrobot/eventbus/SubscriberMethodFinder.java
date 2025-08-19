package org.greenrobot.eventbus;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;
import org.greenrobot.eventbus.util.ListUtil;

/* loaded from: classes46.dex */
public class SubscriberMethodFinder {
    public final EventBus eventBus;
    public final boolean ignoreGeneratedIndex;
    public final boolean strictMethodVerification;
    public List<SubscriberInfoIndex> subscriberInfoIndexes;
    public static final Map<Class<?>, List<SubscriberMethod>> METHOD_CACHE = new ConcurrentHashMap();
    public static final FindState[] FIND_STATE_POOL = new FindState[4];

    public static void clearCaches() {
        METHOD_CACHE.clear();
    }

    public static class FindState {
        public Class<?> clazz;
        public boolean skipSuperClasses;
        public Class<?> subscriberClass;
        public SubscriberInfo subscriberInfo;
        public final List<SubscriberMethod> subscriberMethods = new ArrayList();
        public final Map<Class, Object> anyMethodByEventType = new HashMap();
        public final Map<String, Class> subscriberClassByMethodKey = new HashMap();
        public final StringBuilder methodKeyBuilder = new StringBuilder(128);

        public void recycle() {
            this.subscriberMethods.clear();
            this.anyMethodByEventType.clear();
            this.subscriberClassByMethodKey.clear();
            this.methodKeyBuilder.setLength(0);
            this.subscriberClass = null;
            this.clazz = null;
            this.skipSuperClasses = false;
            this.subscriberInfo = null;
        }

        public void moveToSuperclass() {
            if (this.skipSuperClasses) {
                this.clazz = null;
                return;
            }
            Class<? super Object> superclass = this.clazz.getSuperclass();
            this.clazz = superclass;
            String name = superclass.getName();
            if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.") && !name.startsWith("androidx.")) {
                return;
            }
            this.clazz = null;
        }

        public void initForSubscriber(Class<?> cls) {
            this.clazz = cls;
            this.subscriberClass = cls;
            this.skipSuperClasses = false;
            this.subscriberInfo = null;
        }

        private boolean checkAddWithMethodSignature(Method method, Class<?> cls) {
            this.methodKeyBuilder.setLength(0);
            this.methodKeyBuilder.append(method.getName());
            StringBuilder sb = this.methodKeyBuilder;
            sb.append('>');
            sb.append(cls.getName());
            String string = this.methodKeyBuilder.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.subscriberClassByMethodKey.put(string, declaringClass);
            if (clsPut != null && !clsPut.isAssignableFrom(declaringClass)) {
                this.subscriberClassByMethodKey.put(string, clsPut);
                return false;
            }
            return true;
        }

        public boolean checkAdd(Method method, Class<?> cls) {
            Object objPut = this.anyMethodByEventType.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (checkAddWithMethodSignature((Method) objPut, cls)) {
                    this.anyMethodByEventType.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return checkAddWithMethodSignature(method, cls);
        }
    }

    private FindState prepareFindState() {
        synchronized (FIND_STATE_POOL) {
            int i = 0;
            do {
                FindState[] findStateArr = FIND_STATE_POOL;
                FindState findState = findStateArr[i];
                if (findState != null) {
                    findStateArr[i] = null;
                    return findState;
                }
                i++;
            } while (i < 4);
            return new FindState();
        }
    }

    public static boolean hasCache(Class<?> cls) {
        return METHOD_CACHE.containsKey(cls);
    }

    public List<SubscriberMethod> findUsingReflection(Class<?> cls) throws SecurityException {
        FindState findStatePrepareFindState = prepareFindState();
        findStatePrepareFindState.initForSubscriber(cls);
        while (findStatePrepareFindState.clazz != null) {
            findUsingReflectionInSingleClass(findStatePrepareFindState);
            findStatePrepareFindState.moveToSuperclass();
        }
        return getMethodsAndRelease(findStatePrepareFindState);
    }

    private List<SubscriberMethod> findUsingEventBusInfoAndPreload(IFastEventBus iFastEventBus) {
        List<FastSubscriberMethod> subscriberEventTypes = iFastEventBus.getSubscriberEventTypes();
        ExecutorService preloadService = this.eventBus.getPreloadService();
        if (preloadService != null) {
            for (final List list : splitList(subscriberEventTypes, EventBus.sPreloadGroupSize)) {
                preloadService.execute(new Runnable() { // from class: org.greenrobot.eventbus.SubscriberMethodFinder.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((FastSubscriberMethod) it.next()).run();
                        }
                    }
                });
            }
        }
        ListUtil.unsafeCast(subscriberEventTypes);
        return subscriberEventTypes;
    }

    private List<SubscriberMethod> findUsingInfo(Class<?> cls) throws SecurityException {
        FindState findStatePrepareFindState = prepareFindState();
        findStatePrepareFindState.initForSubscriber(cls);
        while (findStatePrepareFindState.clazz != null) {
            SubscriberInfo subscriberInfo = getSubscriberInfo(findStatePrepareFindState);
            findStatePrepareFindState.subscriberInfo = subscriberInfo;
            if (subscriberInfo != null) {
                for (SubscriberMethod subscriberMethod : subscriberInfo.getSubscriberMethods()) {
                    if (findStatePrepareFindState.checkAdd(subscriberMethod.getMethod(), subscriberMethod.eventType)) {
                        findStatePrepareFindState.subscriberMethods.add(subscriberMethod);
                    }
                }
            } else {
                findUsingReflectionInSingleClass(findStatePrepareFindState);
            }
            findStatePrepareFindState.moveToSuperclass();
        }
        return getMethodsAndRelease(findStatePrepareFindState);
    }

    private List<SubscriberMethod> getMethodsAndRelease(FindState findState) {
        ArrayList arrayList = new ArrayList(findState.subscriberMethods);
        findState.recycle();
        synchronized (FIND_STATE_POOL) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                FindState[] findStateArr = FIND_STATE_POOL;
                if (findStateArr[i] == null) {
                    findStateArr[i] = findState;
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    private SubscriberInfo getSubscriberInfo(FindState findState) {
        SubscriberInfo subscriberInfo = findState.subscriberInfo;
        if (subscriberInfo != null && subscriberInfo.getSuperSubscriberInfo() != null) {
            SubscriberInfo superSubscriberInfo = findState.subscriberInfo.getSuperSubscriberInfo();
            if (findState.clazz == superSubscriberInfo.getSubscriberClass()) {
                return superSubscriberInfo;
            }
        }
        List<SubscriberInfoIndex> list = this.subscriberInfoIndexes;
        if (list != null) {
            Iterator<SubscriberInfoIndex> it = list.iterator();
            while (it.hasNext()) {
                SubscriberInfo subscriberInfo2 = it.next().getSubscriberInfo(findState.clazz);
                if (subscriberInfo2 != null) {
                    return subscriberInfo2;
                }
            }
            return null;
        }
        return null;
    }

    private void findUsingReflectionInSingleClass(FindState findState) throws SecurityException {
        String strRelease;
        Method[] methods;
        try {
            try {
                methods = findState.clazz.getDeclaredMethods();
            } catch (LinkageError e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not inspect methods of ");
                sb.append(findState.clazz.getName());
                String strRelease2 = StringBuilderCache.release(sb);
                if (this.ignoreGeneratedIndex) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease2);
                    sb2.append(". Please consider using EventBus annotation processor to avoid reflection.");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append(". Please make this class visible to EventBus annotation processor to avoid reflection.");
                    strRelease = StringBuilderCache.release(sb3);
                }
                throw new EventBusException(strRelease, e);
            }
        } catch (Throwable unused) {
            methods = findState.clazz.getMethods();
            findState.skipSuperClasses = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    Subscribe subscribe = (Subscribe) method.getAnnotation(Subscribe.class);
                    if (subscribe != null) {
                        Class<?> cls = parameterTypes[0];
                        if (findState.checkAdd(method, cls)) {
                            findState.subscriberMethods.add(new SubscriberMethod(method, cls, subscribe.threadMode(), subscribe.priority(), subscribe.sticky()));
                        }
                    }
                } else if (this.strictMethodVerification && method.isAnnotationPresent(Subscribe.class)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(method.getDeclaringClass().getName());
                    sb4.append(".");
                    sb4.append(method.getName());
                    String strRelease3 = StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("@Subscribe method ");
                    sb5.append(strRelease3);
                    sb5.append("must have exactly 1 parameter but has ");
                    sb5.append(parameterTypes.length);
                    throw new EventBusException(StringBuilderCache.release(sb5));
                }
            } else if (this.strictMethodVerification && method.isAnnotationPresent(Subscribe.class)) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(method.getDeclaringClass().getName());
                sb6.append(".");
                sb6.append(method.getName());
                String strRelease4 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease4);
                sb7.append(" is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                throw new EventBusException(StringBuilderCache.release(sb7));
            }
        }
    }

    public static void addCache(Class<?> cls, List<SubscriberMethod> list) {
        METHOD_CACHE.put(cls, list);
    }

    public static <T> List<List<T>> splitList(List<T> list, int i) {
        int size = list.size() / i;
        ArrayList arrayList = new ArrayList(size + 1);
        int i2 = 0;
        while (i2 <= size) {
            int i3 = i2 * i;
            if (i3 >= list.size()) {
                return arrayList;
            }
            i2++;
            int i4 = i2 * i;
            if (i4 < list.size()) {
                arrayList.add(list.subList(i3, i4));
            } else {
                arrayList.add(list.subList(i3, list.size()));
            }
        }
        return arrayList;
    }

    public SubscriberMethodFinder(EventBus eventBus, List<SubscriberInfoIndex> list, boolean z, boolean z2) {
        this.subscriberInfoIndexes = list;
        this.strictMethodVerification = z;
        this.ignoreGeneratedIndex = z2;
        this.eventBus = eventBus;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<org.greenrobot.eventbus.SubscriberMethod> findSubscriberMethods(boolean r4, boolean r5, java.lang.Class<?> r6, java.lang.Object r7) {
        /*
            r3 = this;
            java.util.Map<java.lang.Class<?>, java.util.List<org.greenrobot.eventbus.SubscriberMethod>> r2 = org.greenrobot.eventbus.SubscriberMethodFinder.METHOD_CACHE
            java.lang.Object r0 = r2.get(r6)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            if (r4 == 0) goto L38
            boolean r0 = r7 instanceof org.greenrobot.eventbus.IFastEventBus
            if (r0 == 0) goto L38
            boolean r0 = r7 instanceof org.greenrobot.eventbus.FastEventBusDisable
            if (r0 != 0) goto L38
            if (r5 == 0) goto L20
            r0 = r7
            org.greenrobot.eventbus.IFastEventBus r0 = (org.greenrobot.eventbus.IFastEventBus) r0
            java.lang.Class r0 = r0.getFastEventBusSubscriberClass()
            if (r0 != r6) goto L38
        L20:
            org.greenrobot.eventbus.IFastEventBus r7 = (org.greenrobot.eventbus.IFastEventBus) r7
            java.util.List r1 = r3.findUsingEventBusInfoAndPreload(r7)
            if (r1 != 0) goto L2e
            java.util.List r1 = r3.findUsingReflection(r6)
        L2c:
            if (r1 == 0) goto L46
        L2e:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L46
            r2.put(r6, r1)
            return r1
        L38:
            boolean r0 = r3.ignoreGeneratedIndex
            if (r0 == 0) goto L41
            java.util.List r1 = r3.findUsingReflection(r6)
            goto L2c
        L41:
            java.util.List r1 = r3.findUsingInfo(r6)
            goto L2c
        L46:
            org.greenrobot.eventbus.EventBusException r2 = new org.greenrobot.eventbus.EventBusException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Subscriber "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " and its super classes have no public methods with the @Subscribe annotation"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.SubscriberMethodFinder.findSubscriberMethods(boolean, boolean, java.lang.Class, java.lang.Object):java.util.List");
    }
}
