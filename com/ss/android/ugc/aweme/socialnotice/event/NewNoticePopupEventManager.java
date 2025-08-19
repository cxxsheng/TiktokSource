package com.ss.android.ugc.aweme.socialnotice.event;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NewNoticePopupEventManager {
    public static boolean LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType CLICK;
        public static final ActionType DISAPPEAR_AUTO;
        public static final ActionType DISAPPEAR_OTHER;
        public static final ActionType DISAPPEAR_REFRESH;
        public static final ActionType SHOW;
        public final String value;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("SHOW", 0, "show");
            SHOW = actionType;
            ActionType actionType2 = new ActionType("CLICK", 1, "click");
            CLICK = actionType2;
            ActionType actionType3 = new ActionType("DISAPPEAR_AUTO", 2, "disappear_auto");
            DISAPPEAR_AUTO = actionType3;
            ActionType actionType4 = new ActionType("DISAPPEAR_REFRESH", 3, "disappear_refresh");
            DISAPPEAR_REFRESH = actionType4;
            ActionType actionType5 = new ActionType("DISAPPEAR_OTHER", 4, "disappear_other");
            DISAPPEAR_OTHER = actionType5;
            ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZ(ActionType type) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LIZ) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            eventMapBuilderNewBuilder.appendParam("action_type", type.getValue());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("new_notice_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.event.NewNoticePopupEventManager", "com.ss.android.ugc.aweme.socialnotice.event.NewNoticePopupEventManager", "mob", "(Lcom/ss/android/ugc/aweme/socialnotice/event/NewNoticePopupEventManager$ActionType;)V", "0");
            if (type == ActionType.CLICK) {
                z = true;
            } else {
                z = false;
            }
            LIZ = z;
        }
    }
}
