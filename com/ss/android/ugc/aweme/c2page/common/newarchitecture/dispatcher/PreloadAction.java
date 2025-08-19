package com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher;

import X.InterfaceC534800KrT;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PreloadAction implements InterfaceC534800KrT {
    public final ActionType LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType CANCEL_PRELOAD;
        public static final ActionType CLEAR_PRELOAD_IMAGES;
        public static final ActionType PRELOAD_COVER;
        public static final ActionType PRELOAD_COVER_AND_VIDEO;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("PRELOAD_COVER_AND_VIDEO", 0);
            PRELOAD_COVER_AND_VIDEO = actionType;
            ActionType actionType2 = new ActionType("PRELOAD_COVER", 1);
            PRELOAD_COVER = actionType2;
            ActionType actionType3 = new ActionType("CANCEL_PRELOAD", 2);
            CANCEL_PRELOAD = actionType3;
            ActionType actionType4 = new ActionType("CLEAR_PRELOAD_IMAGES", 3);
            CLEAR_PRELOAD_IMAGES = actionType4;
            ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i) {
        }
    }

    public PreloadAction(ActionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }
}
