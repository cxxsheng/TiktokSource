package com.bytedance.android.livesdkapi.lifecycle;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public interface ILiveLifecycleObserver {
    void onLifecycleEvent(Event event, String str, Map<String, ? extends Object> map);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event EndSession;
        public static final Event EnterLiveRoomSuccess;
        public static final Event InteractionFragmentDestroy;
        public static final Event ShowLiveEnd;
        public final String description;
        public final List<Triple<String, String, Class<?>>> paramDescription;

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            Event event = new Event("EnterLiveRoomSuccess", 0, "进入直播间成功", CollectionsKt__CollectionsJVMKt.listOf(new Triple("roomOwnerId", "直播间所有者id", String.class)));
            EnterLiveRoomSuccess = event;
            Event event2 = new Event("InteractionFragmentDestroy", 1, "直播页面上的控件页面销毁。在直播广场上下滑动直播间也会回调。横竖屏切换也会回调", CollectionsKt__CollectionsKt.emptyList());
            InteractionFragmentDestroy = event2;
            Event event3 = new Event("ShowLiveEnd", 2, "展示直播结束页面", CollectionsKt__CollectionsKt.emptyList());
            ShowLiveEnd = event3;
            Event event4 = new Event("EndSession", 3, "直播间关闭", CollectionsKt__CollectionsJVMKt.listOf(new Triple(MiPushCommandMessage.KEY_REASON, "退出直播的原因,比如关播", String.class)));
            EndSession = event4;
            Event[] eventArr = {event, event2, event3, event4};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, List list) {
            this.description = str2;
            this.paramDescription = list;
        }
    }
}
