package org.greenrobot.eventbus;

import android.app.Application;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.FastEventBusExperiment;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.android.ActivityLifecycle;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;
import org.greenrobot.eventbus.performance.PerformanceConfig;

/* loaded from: classes46.dex */
public class EventBus {
    public static String TAG = "EventBus";
    public static volatile EventBus defaultInstance;
    public final AsyncPoster asyncPoster;
    public final BackgroundPoster backgroundPoster;
    public final ThreadLocal<PostingThreadState> currentPostingThreadState;
    public final boolean eventInheritance;
    public final ExecutorService executorService;
    public final int indexCount;
    public final boolean logNoSubscriberMessages;
    public final boolean logSubscriberExceptions;
    public final Logger logger;
    public final Poster mainThreadPoster;
    public final MainThreadSupport mainThreadSupport;
    public ExecutorService preloadService;
    public final boolean sendNoSubscriberEvent;
    public final boolean sendSubscriberExceptionEvent;
    public final Map<Class<?>, Object> stickyEvents;
    public final SubscriberMethodFinder subscriberMethodFinder;
    public final Map<Class<?>, CopyOnWriteArrayList<Subscription>> subscriptionsByEventType;
    public final boolean throwSubscriberException;
    public final ConcurrentHashMap<Object, List<Class<?>>> typesBySubscriber;
    public static final EventBusBuilder DEFAULT_BUILDER = new EventBusBuilder();
    public static final Map<Class<?>, List<Class<?>>> eventTypesCache = new HashMap();
    public static boolean FAST_MODE_ENABLE = false;
    public static boolean FAST_DIRECT_MODE = false;
    public static int sPreloadGroupSize = 5;
    public static EventBusMonitor MONITOR = null;
    public static PerformanceConfig PERFORMANCE_CONFIG = null;

    /* loaded from: classes23.dex */
    public interface PostCallback {
        void onPostCompleted(List<SubscriberExceptionEvent> list);
    }

    public static final class PostingThreadState {
        public boolean canceled;
        public Object event;
        public final List<Object> eventQueue = new ArrayList();
        public boolean isMainThread;
        public boolean isPosting;
        public int subscriberCount;
        public Subscription subscription;
    }

    public static List lookupAllEventTypes(Class cls) {
        return org_greenrobot_eventbus_EventBus_org_greenrobot_eventbus_EventbusLancet_lookupAllEventTypes(cls);
    }

    private void postToSubscription(Subscription subscription, Object obj, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        org_greenrobot_eventbus_EventBus_org_greenrobot_eventbus_EventbusLancet_postToSubscription(this, subscription, obj, z);
    }

    public void post(Object obj) {
        org_greenrobot_eventbus_EventBus_org_greenrobot_eventbus_EventbusLancet_post(this, obj);
    }

    public void register(Object obj) {
        org_greenrobot_eventbus_EventBus_com_ss_android_ugc_aweme_lancet_EventBusFixLancet_register(this, obj);
    }

    public ExecutorService getExecutorService() {
        return this.executorService;
    }

    public Logger getLogger() {
        return this.logger;
    }

    public ExecutorService getPreloadService() {
        return this.preloadService;
    }

    public static EventBusBuilder builder() {
        return new EventBusBuilder();
    }

    public static void clearCaches() {
        SubscriberMethodFinder.clearCaches();
        eventTypesCache.clear();
    }

    private boolean isMainThread() {
        MainThreadSupport mainThreadSupport = this.mainThreadSupport;
        if (mainThreadSupport != null && !mainThreadSupport.isMainThread()) {
            return false;
        }
        return true;
    }

    public void removeAllStickyEvents() {
        synchronized (this.stickyEvents) {
            this.stickyEvents.clear();
        }
    }

    public static EventBus getDefault() {
        EventBus eventBus;
        EventBus eventBus2 = defaultInstance;
        if (eventBus2 == null) {
            synchronized (EventBus.class) {
                eventBus = defaultInstance;
                if (eventBus == null) {
                    eventBus = new EventBus();
                    defaultInstance = eventBus;
                }
            }
            return eventBus;
        }
        return eventBus2;
    }

    /* renamed from: org.greenrobot.eventbus.EventBus$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$org$greenrobot$eventbus$ThreadMode;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            $SwitchMap$org$greenrobot$eventbus$ThreadMode = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$greenrobot$eventbus$ThreadMode[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$greenrobot$eventbus$ThreadMode[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$greenrobot$eventbus$ThreadMode[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$greenrobot$eventbus$ThreadMode[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventBus[indexCount=");
        sb.append(this.indexCount);
        sb.append(", eventInheritance=");
        sb.append(this.eventInheritance);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public EventBus() {
        ExecutorService executorServiceWorkExecutor;
        this(DEFAULT_BUILDER);
        FAST_DIRECT_MODE = FastEventBusExperiment.LIZ();
        FAST_MODE_ENABLE = FastEventBusExperiment.LIZ();
        if (((Boolean) FastEventBusExperiment.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        if (!FastEventBusExperiment.LIZJ() && !((Boolean) FastEventBusExperiment.LJI.getValue()).booleanValue()) {
            EventBusHelper.setPreloadService(this, null);
        } else {
            if (EventBusHelper.getPreloadService(this) != null) {
                return;
            }
            if (FastEventBusExperiment.LIZJ()) {
                executorServiceWorkExecutor = LegoExecutor.INSTANCE.workInSingleExecutor(false);
            } else {
                executorServiceWorkExecutor = LegoExecutor.INSTANCE.workExecutor(false);
            }
            EventBusHelper.setPreloadService(this, executorServiceWorkExecutor);
        }
    }

    public static List org_greenrobot_eventbus_EventBus_org_greenrobot_eventbus_EventbusLancet_lookupAllEventTypes(Class cls) {
        EventbusLancet.hookLookupAllEventTypes(cls);
        return org_greenrobot_eventbus_EventBus__lookupAllEventTypes$___twin___(cls);
    }

    public void invokeSubscriber(PendingPost pendingPost) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj = pendingPost.event;
        Subscription subscription = pendingPost.subscription;
        PendingPost.releasePendingPost(pendingPost);
        if (subscription.active) {
            invokeSubscriber(subscription, obj);
        }
    }

    public static void initPerformanceConfig(PerformanceConfig performanceConfig) {
        Application application;
        if (PERFORMANCE_CONFIG != null) {
            return;
        }
        PERFORMANCE_CONFIG = performanceConfig;
        if (performanceConfig.enableAutoUnregister && (application = performanceConfig.context) != null) {
            application.registerActivityLifecycleCallbacks(new ActivityLifecycle());
        }
    }

    public synchronized void autoRelease(final Object obj) {
        PerformanceConfig performanceConfig = PERFORMANCE_CONFIG;
        if (performanceConfig != null && performanceConfig.enableAutoUnregister) {
            this.executorService.execute(new Runnable() { // from class: org.greenrobot.eventbus.EventBus.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        EventBus.getDefault().unregister(obj);
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        for (Map.Entry<Object, List<Class<?>>> entry : EventBus.this.typesBySubscriber.entrySet()) {
                            if (entry != null && entry.getKey() != null) {
                                Object key = entry.getKey();
                                if (EventBus.this.needRelease(obj, key, 1)) {
                                    EventBus.getDefault().unregister(key);
                                }
                            }
                            if (SystemClock.uptimeMillis() - jUptimeMillis >= EventBus.PERFORMANCE_CONFIG.maxAutoUnregisterCost) {
                                return;
                            }
                        }
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    public <T> T getStickyEvent(Class<T> cls) {
        T tCast;
        synchronized (this.stickyEvents) {
            tCast = cls.cast(this.stickyEvents.get(cls));
        }
        return tCast;
    }

    public synchronized boolean isRegistered(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.typesBySubscriber.containsKey(obj);
    }

    public void postSticky(Object obj) {
        synchronized (this.stickyEvents) {
            this.stickyEvents.put(obj.getClass(), obj);
        }
        post(obj);
    }

    public <T> T removeStickyEvent(Class<T> cls) {
        T tCast;
        synchronized (this.stickyEvents) {
            tCast = cls.cast(this.stickyEvents.remove(cls));
        }
        return tCast;
    }

    public static List<Class<?>> org_greenrobot_eventbus_EventBus__lookupAllEventTypes$___twin___(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = eventTypesCache;
        synchronized (map) {
            List<Class<?>> list2 = map.get(cls);
            list = list2;
            if (list2 == null) {
                ArrayList arrayList = new ArrayList();
                for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.add(superclass);
                    addInterfaces(arrayList, superclass.getInterfaces());
                }
                eventTypesCache.put(cls, arrayList);
                list = arrayList;
            }
        }
        return list;
    }

    public void cancelEventDelivery(Object obj) {
        PostingThreadState postingThreadState = this.currentPostingThreadState.get();
        if (postingThreadState.isPosting) {
            if (obj != null) {
                if (postingThreadState.event == obj) {
                    if (postingThreadState.subscription.subscriberMethod.threadMode == ThreadMode.POSTING) {
                        postingThreadState.canceled = true;
                        return;
                    }
                    throw new EventBusException(" event handlers may only abort the incoming event");
                }
                throw new EventBusException("Only the currently handled event may be aborted");
            }
            throw new EventBusException("Event may not be null");
        }
        throw new EventBusException("This method may only be called from inside event handling methods on the posting thread");
    }

    public boolean hasSubscriberForEvent(Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        List listLookupAllEventTypes = lookupAllEventTypes(cls);
        if (listLookupAllEventTypes != null) {
            int size = listLookupAllEventTypes.size();
            for (int i = 0; i < size; i++) {
                Object obj = listLookupAllEventTypes.get(i);
                synchronized (this) {
                    copyOnWriteArrayList = this.subscriptionsByEventType.get(obj);
                }
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void org_greenrobot_eventbus_EventBus__post$___twin___(Object obj) {
        PostingThreadState postingThreadState = this.currentPostingThreadState.get();
        List<Object> list = postingThreadState.eventQueue;
        list.add(obj);
        if (!postingThreadState.isPosting) {
            postingThreadState.isMainThread = isMainThread();
            postingThreadState.isPosting = true;
            if (postingThreadState.canceled) {
                throw new EventBusException("Internal error. Abort state was not reset");
            }
            while (true) {
                try {
                    if (!list.isEmpty()) {
                        postSingleEvent(list.remove(0), postingThreadState);
                    } else {
                        return;
                    }
                } finally {
                    postingThreadState.isPosting = false;
                    postingThreadState.isMainThread = false;
                }
            }
        }
    }

    public boolean removeStickyEvent(Object obj) {
        synchronized (this.stickyEvents) {
            Class<?> cls = obj.getClass();
            if (obj.equals(this.stickyEvents.get(cls))) {
                this.stickyEvents.remove(cls);
                return true;
            }
            return false;
        }
    }

    public EventBus(EventBusBuilder eventBusBuilder) {
        Poster posterCreatePoster;
        int size;
        this.currentPostingThreadState = new ThreadLocal<PostingThreadState>() { // from class: org.greenrobot.eventbus.EventBus.1
            @Override // java.lang.ThreadLocal
            public PostingThreadState initialValue() {
                return new PostingThreadState();
            }
        };
        this.logger = eventBusBuilder.getLogger();
        this.subscriptionsByEventType = new HashMap();
        this.typesBySubscriber = new ConcurrentHashMap<>();
        this.stickyEvents = new ConcurrentHashMap();
        MainThreadSupport mainThreadSupport = eventBusBuilder.getMainThreadSupport();
        this.mainThreadSupport = mainThreadSupport;
        if (mainThreadSupport != null) {
            posterCreatePoster = mainThreadSupport.createPoster(this);
        } else {
            posterCreatePoster = null;
        }
        this.mainThreadPoster = posterCreatePoster;
        this.backgroundPoster = new BackgroundPoster(this);
        this.asyncPoster = new AsyncPoster(this);
        List<SubscriberInfoIndex> list = eventBusBuilder.subscriberInfoIndexes;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        this.indexCount = size;
        this.subscriberMethodFinder = new SubscriberMethodFinder(this, eventBusBuilder.subscriberInfoIndexes, eventBusBuilder.strictMethodVerification, eventBusBuilder.ignoreGeneratedIndex);
        this.logSubscriberExceptions = eventBusBuilder.logSubscriberExceptions;
        this.logNoSubscriberMessages = eventBusBuilder.logNoSubscriberMessages;
        this.sendSubscriberExceptionEvent = eventBusBuilder.sendSubscriberExceptionEvent;
        this.sendNoSubscriberEvent = eventBusBuilder.sendNoSubscriberEvent;
        this.throwSubscriberException = eventBusBuilder.throwSubscriberException;
        this.eventInheritance = eventBusBuilder.eventInheritance;
        this.executorService = eventBusBuilder.executorService;
        this.preloadService = eventBusBuilder.preloadService;
    }

    public void org_greenrobot_eventbus_EventBus__register$___twin___(Object obj) {
        long jCurrentTimeMillis;
        if (obj == null) {
            return;
        }
        EventBusMonitor eventBusMonitor = MONITOR;
        if (eventBusMonitor != null) {
            jCurrentTimeMillis = eventBusMonitor.myTimer.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Class<?> cls = obj.getClass();
        List<SubscriberMethod> listFindSubscriberMethods = this.subscriberMethodFinder.findSubscriberMethods(FAST_MODE_ENABLE, FAST_DIRECT_MODE, cls, obj);
        synchronized (this) {
            Iterator<SubscriberMethod> it = listFindSubscriberMethods.iterator();
            while (it.hasNext()) {
                subscribe(obj, it.next());
            }
        }
        if (eventBusMonitor != null) {
            long jCurrentTimeMillis2 = eventBusMonitor.myTimer.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > eventBusMonitor.registeredOutTime) {
                eventBusMonitor.onRegisterTimeOut(cls, jCurrentTimeMillis2);
            }
        }
    }

    public synchronized void unregister(Object obj) {
        if (obj == null) {
            return;
        }
        List<Class<?>> list = this.typesBySubscriber.get(obj);
        if (list != null) {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                unsubscribeByEventType(obj, it.next());
            }
            this.typesBySubscriber.remove(obj);
        } else {
            Logger logger = this.logger;
            Level level = Level.WARNING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Subscriber to unregister was not registered before: ");
            sb.append(obj.getClass());
            logger.log(level, StringBuilderCache.release(sb));
        }
    }

    public static void org_greenrobot_eventbus_EventBus_com_ss_android_ugc_aweme_lancet_EventBusFixLancet_register(EventBus eventBus, Object obj) {
        try {
            eventBus.org_greenrobot_eventbus_EventBus__register$___twin___(obj);
        } catch (EventBusException unused) {
        }
    }

    public static void org_greenrobot_eventbus_EventBus_org_greenrobot_eventbus_EventbusLancet_post(EventBus eventBus, Object obj) {
        EventbusLancet.hookPost(obj);
        eventBus.org_greenrobot_eventbus_EventBus__post$___twin___(obj);
    }

    private void checkPostStickyEventToSubscription(Subscription subscription, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (obj != null) {
            postToSubscription(subscription, obj, isMainThread());
        }
    }

    public static void addInterfaces(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                addInterfaces(list, cls.getInterfaces());
            }
        }
    }

    private void unsubscribeByEventType(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.subscriptionsByEventType.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                Subscription subscription = copyOnWriteArrayList.get(i);
                if (subscription.subscriber == obj) {
                    subscription.active = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    private void postSingleEvent(Object obj, PostingThreadState postingThreadState) {
        long jCurrentTimeMillis;
        boolean zPostSingleEventForEventType;
        Class<?> cls = obj.getClass();
        EventBusMonitor eventBusMonitor = MONITOR;
        postingThreadState.subscriberCount = 0;
        if (eventBusMonitor != null) {
            jCurrentTimeMillis = eventBusMonitor.myTimer.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (this.eventInheritance) {
            List listLookupAllEventTypes = lookupAllEventTypes(cls);
            int size = listLookupAllEventTypes.size();
            zPostSingleEventForEventType = false;
            for (int i = 0; i < size; i++) {
                zPostSingleEventForEventType |= postSingleEventForEventType(obj, postingThreadState, (Class) listLookupAllEventTypes.get(i));
            }
        } else {
            zPostSingleEventForEventType = postSingleEventForEventType(obj, postingThreadState, cls);
        }
        if (eventBusMonitor != null) {
            long jCurrentTimeMillis2 = eventBusMonitor.myTimer.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > eventBusMonitor.postOutTime) {
                eventBusMonitor.onPostTimeOut(obj, postingThreadState.subscriberCount, jCurrentTimeMillis2);
            }
        }
        if (!zPostSingleEventForEventType) {
            if (this.logNoSubscriberMessages) {
                Logger logger = this.logger;
                Level level = Level.FINE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No subscribers registered for event ");
                sb.append(cls);
                logger.log(level, StringBuilderCache.release(sb));
            }
            if (this.sendNoSubscriberEvent && cls != NoSubscriberEvent.class && cls != SubscriberExceptionEvent.class) {
                post(new NoSubscriberEvent(this, obj));
            }
        }
    }

    public void invokeSubscriber(Subscription subscription, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long jCurrentTimeMillis;
        EventBusMonitor eventBusMonitor = MONITOR;
        if (eventBusMonitor != null) {
            jCurrentTimeMillis = eventBusMonitor.myTimer.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Method method = subscription.subscriberMethod.getMethod();
        try {
            method.invoke(subscription.subscriber, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            handleSubscriberException(subscription, obj, e2.getCause());
        }
        if (eventBusMonitor != null) {
            long jCurrentTimeMillis2 = eventBusMonitor.myTimer.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > eventBusMonitor.methodOutTime) {
                eventBusMonitor.onMethodCallTimeOut(obj, method, jCurrentTimeMillis2);
            }
        }
    }

    private void subscribe(Object obj, SubscriberMethod subscriberMethod) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = subscriberMethod.eventType;
        Subscription subscription = new Subscription(obj, subscriberMethod);
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.subscriptionsByEventType.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.subscriptionsByEventType.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(subscription)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Subscriber ");
            sb.append(obj.getClass());
            sb.append(" already registered to event ");
            sb.append(cls);
            throw new EventBusException(StringBuilderCache.release(sb));
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || subscriberMethod.priority > copyOnWriteArrayList.get(i).subscriberMethod.priority) {
                copyOnWriteArrayList.add(i, subscription);
                break;
            }
        }
        List<Class<?>> arrayList = this.typesBySubscriber.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.typesBySubscriber.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (subscriberMethod.sticky) {
            if (this.eventInheritance) {
                for (Map.Entry<Class<?>, Object> entry : this.stickyEvents.entrySet()) {
                    if (cls.isAssignableFrom(entry.getKey())) {
                        checkPostStickyEventToSubscription(subscription, entry.getValue());
                    }
                }
                return;
            }
            checkPostStickyEventToSubscription(subscription, this.stickyEvents.get(cls));
        }
    }

    public boolean needRelease(Object obj, Object obj2, int i) {
        if (i <= PERFORMANCE_CONFIG.maxFindDeep && obj2 != null) {
            try {
                for (Field field : obj2.getClass().getFields()) {
                    field.setAccessible(true);
                    Object obj3 = field.get(obj2);
                    if (obj3 != obj && !needRelease(obj, obj3, i + 1)) {
                    }
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private boolean postSingleEventForEventType(Object obj, PostingThreadState postingThreadState, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.subscriptionsByEventType.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        postingThreadState.subscriberCount += copyOnWriteArrayList.size();
        Iterator<Subscription> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Subscription next = it.next();
            postingThreadState.event = obj;
            postingThreadState.subscription = next;
            try {
                postToSubscription(next, obj, postingThreadState.isMainThread);
                if (postingThreadState.canceled) {
                    return true;
                }
            } finally {
                postingThreadState.event = null;
                postingThreadState.subscription = null;
                postingThreadState.canceled = false;
            }
        }
        return true;
    }

    public void org_greenrobot_eventbus_EventBus__postToSubscription$___twin___(Subscription subscription, Object obj, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        PerformanceConfig performanceConfig;
        int i = AnonymousClass3.$SwitchMap$org$greenrobot$eventbus$ThreadMode[subscription.subscriberMethod.threadMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.asyncPoster.enqueue(subscription, obj);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown thread mode: ");
                        sb.append(subscription.subscriberMethod.threadMode);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    if (z) {
                        this.backgroundPoster.enqueue(subscription, obj);
                        return;
                    } else {
                        invokeSubscriber(subscription, obj);
                        return;
                    }
                }
                Poster poster = this.mainThreadPoster;
                if (poster != null) {
                    poster.enqueue(subscription, obj);
                    return;
                } else {
                    invokeSubscriber(subscription, obj);
                    return;
                }
            }
            if (z && ((performanceConfig = PERFORMANCE_CONFIG) == null || !performanceConfig.enableOptMainThreadPost)) {
                invokeSubscriber(subscription, obj);
                return;
            } else {
                this.mainThreadPoster.enqueue(subscription, obj);
                return;
            }
        }
        invokeSubscriber(subscription, obj);
    }

    private void handleSubscriberException(Subscription subscription, Object obj, Throwable th) {
        if (obj instanceof SubscriberExceptionEvent) {
            if (this.logSubscriberExceptions) {
                Logger logger = this.logger;
                Level level = Level.SEVERE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SubscriberExceptionEvent subscriber ");
                sb.append(subscription.subscriber.getClass());
                sb.append(" threw an exception");
                logger.log(level, StringBuilderCache.release(sb), th);
                SubscriberExceptionEvent subscriberExceptionEvent = (SubscriberExceptionEvent) obj;
                Logger logger2 = this.logger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Initial event ");
                sb2.append(subscriberExceptionEvent.causingEvent);
                sb2.append(" caused exception in ");
                sb2.append(subscriberExceptionEvent.causingSubscriber);
                logger2.log(level, StringBuilderCache.release(sb2), subscriberExceptionEvent.throwable);
                return;
            }
            return;
        }
        if (!this.throwSubscriberException) {
            if (this.logSubscriberExceptions) {
                Logger logger3 = this.logger;
                Level level2 = Level.SEVERE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Could not dispatch event: ");
                sb3.append(obj.getClass());
                sb3.append(" to subscribing class ");
                sb3.append(subscription.subscriber.getClass());
                logger3.log(level2, StringBuilderCache.release(sb3), th);
            }
            if (!this.sendSubscriberExceptionEvent) {
                return;
            }
            post(new SubscriberExceptionEvent(this, th, obj, subscription.subscriber));
            return;
        }
        throw new EventBusException("Invoking subscriber failed", th);
    }

    public static void org_greenrobot_eventbus_EventBus_org_greenrobot_eventbus_EventbusLancet_postToSubscription(EventBus eventBus, Subscription subscription, Object obj, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        EventbusLancet.hookPostToSubscription(subscription, obj, z);
        eventBus.org_greenrobot_eventbus_EventBus__postToSubscription$___twin___(subscription, obj, z);
    }
}
