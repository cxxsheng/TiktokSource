package com.ss.android.ugc.aweme.homepage.tab.monitor.stat;

import X.C1BN7;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface IBusinessEnterEventConsumer {
    public static final Companion j1 = Companion.LIZ;

    void onCustomEvent(String str, Event event);

    void onMotionEvent(C1BN7 c1bn7, MotionEvent motionEvent);

    void onPredictEvent(IEnterTabPredict.SCENE scene, String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event CLICK;
        public static final Event KEY_CANCEL;
        public static final Event KEY_UP;
        public static final Event SCROLL_END;

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            Event event = new Event("KEY_UP", 0);
            KEY_UP = event;
            Event event2 = new Event("KEY_CANCEL", 1);
            KEY_CANCEL = event2;
            Event event3 = new Event("CLICK", 2);
            CLICK = event3;
            Event event4 = new Event("SCROLL_END", 3);
            SCROLL_END = event4;
            Event[] eventArr = {event, event2, event3, event4};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i) {
        }
    }

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<WeakHashMap<LifecycleOwner, IBusinessEnterEventConsumer>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(334));

        public static IBusinessEnterEventConsumer LIZ(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner != null && HomeStateSeriesExp.LIZ()) {
                Lazy<WeakHashMap<LifecycleOwner, IBusinessEnterEventConsumer>> lazy = LIZIZ;
                IBusinessEnterEventConsumer iBusinessEnterEventConsumer = lazy.getValue().get(lifecycleOwner);
                if (iBusinessEnterEventConsumer == null) {
                    BusinessEnterEventConsumer businessEnterEventConsumer = new BusinessEnterEventConsumer(lifecycleOwner);
                    lifecycleOwner.getLifecycle().addObserver(businessEnterEventConsumer);
                    lazy.getValue().put(lifecycleOwner, businessEnterEventConsumer);
                    return businessEnterEventConsumer;
                }
                return iBusinessEnterEventConsumer;
            }
            return new IBusinessEnterEventConsumer() { // from class: X.1BKn
                @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer
                public void onCustomEvent(String businessId, IBusinessEnterEventConsumer.Event event) {
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                    Intrinsics.checkNotNullParameter(event, "event");
                }

                @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer
                public void onMotionEvent(C1BN7 c1bn7, MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                }

                @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer
                public void onPredictEvent(IEnterTabPredict.SCENE scene, String businessId) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                }
            };
        }
    }
}
