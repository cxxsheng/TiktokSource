package org.greenrobot.eventbus;

import X.C370001Pb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.FastEventBusExperiment;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;
import org.greenrobot.eventbus.EventbusLancet;

/* loaded from: classes46.dex */
public class EventbusLancet {
    public void createEventBus() {
        ExecutorService executorServiceWorkExecutor;
        EventBus.FAST_DIRECT_MODE = FastEventBusExperiment.LIZ();
        EventBus.FAST_MODE_ENABLE = FastEventBusExperiment.LIZ();
        if (((Boolean) FastEventBusExperiment.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        EventBus eventBus = (EventBus) This.get();
        if (!FastEventBusExperiment.LIZJ() && !((Boolean) FastEventBusExperiment.LJI.getValue()).booleanValue()) {
            EventBusHelper.setPreloadService(eventBus, null);
        } else {
            if (EventBusHelper.getPreloadService(eventBus) != null) {
                return;
            }
            if (FastEventBusExperiment.LIZJ()) {
                executorServiceWorkExecutor = LegoExecutor.INSTANCE.workInSingleExecutor(false);
            } else {
                executorServiceWorkExecutor = LegoExecutor.INSTANCE.workExecutor(false);
            }
            EventBusHelper.setPreloadService(eventBus, executorServiceWorkExecutor);
        }
    }

    public void post(Object obj) {
        hookPost(obj);
        Origin.callVoid();
    }

    public static void hookLookupAllEventTypes(final Class<?> cls) {
        C370001Pb.LIZ(new Function0() { // from class: X.1Dmx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EventbusLancet.lambda$hookLookupAllEventTypes$1(cls);
            }
        });
    }

    public static void hookPost(final Object obj) {
        C370001Pb.LIZ(new Function0() { // from class: X.1Dmy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EventbusLancet.lambda$hookPost$0(obj);
            }
        });
    }

    public static List<Class<?>> lookupAllEventTypes(Class<?> cls) {
        hookLookupAllEventTypes(cls);
        return (List) Origin.call();
    }

    public static /* synthetic */ String lambda$hookLookupAllEventTypes$1(Class cls) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Eventbus.lookupAllEventTypes->");
        sb.append(cls);
        return StringBuilderCache.release(sb);
    }

    public static /* synthetic */ String lambda$hookPost$0(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Eventbus.event->");
        sb.append(obj);
        return StringBuilderCache.release(sb);
    }

    public static String print(Subscription subscription) {
        if (subscription == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("active:");
        sb.append(subscription.active);
        sb.append(",er:");
        sb.append(subscription.subscriber);
        sb.append(",method:");
        sb.append(printMethod(subscription.subscriberMethod));
        return StringBuilderCache.release(sb);
    }

    public static String printMethod(SubscriberMethod subscriberMethod) {
        if (subscriberMethod == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("m:");
        sb.append(subscriberMethod.method);
        sb.append(",mode:");
        sb.append(subscriberMethod.threadMode);
        sb.append(",s:");
        sb.append(subscriberMethod.sticky);
        return StringBuilderCache.release(sb);
    }

    public void postToSubscription(Subscription subscription, Object obj, boolean z) {
        hookPostToSubscription(subscription, obj, z);
        Origin.callVoid();
    }

    public static void hookPostToSubscription(final Subscription subscription, final Object obj, final boolean z) {
        C370001Pb.LIZ(new Function0() { // from class: X.1Dmw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EventbusLancet.lambda$hookPostToSubscription$2(obj, subscription, z);
            }
        });
    }

    public static /* synthetic */ String lambda$hookPostToSubscription$2(Object obj, Subscription subscription, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Eventbus.postToSubscription->");
        sb.append(obj);
        sb.append(",s:");
        sb.append(print(subscription));
        sb.append(",main");
        sb.append(z);
        return StringBuilderCache.release(sb);
    }
}
