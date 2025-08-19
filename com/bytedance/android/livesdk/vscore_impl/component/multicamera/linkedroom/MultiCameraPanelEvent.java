package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.C1528505rs;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraPanelEvent extends C1528505rs {
    public static final MultiCameraPanelEvent LIZIZ = new MultiCameraPanelEvent(Action.SHOW);
    public static final MultiCameraPanelEvent LIZJ = new MultiCameraPanelEvent(Action.HIDE);
    public final Action LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action HIDE;
        public static final Action SHOW;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action action = new Action("SHOW", 0);
            SHOW = action;
            Action action2 = new Action("HIDE", 1);
            HIDE = action2;
            Action[] actionArr = {action, action2};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i) {
        }
    }

    public MultiCameraPanelEvent(Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
