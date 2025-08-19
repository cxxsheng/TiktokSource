package com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer;

import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes19.dex */
public interface IViewLifeCycleListener {
    void LIZ(BulletContainerView bulletContainerView);

    boolean onBackPressed();

    void onDestroy();

    void onPause();

    void onResume();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event VIEW_CREATED;
        public static final Event VIEW_DESTROY;
        public static final Event VIEW_PAUSE;
        public static final Event VIEW_RESUME;

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            Event event = new Event("VIEW_CREATED", 0);
            VIEW_CREATED = event;
            Event event2 = new Event("VIEW_RESUME", 1);
            VIEW_RESUME = event2;
            Event event3 = new Event("VIEW_PAUSE", 2);
            VIEW_PAUSE = event3;
            Event event4 = new Event("VIEW_DESTROY", 3);
            VIEW_DESTROY = event4;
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
}
