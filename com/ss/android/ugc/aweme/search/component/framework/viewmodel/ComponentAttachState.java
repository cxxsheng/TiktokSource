package com.ss.android.ugc.aweme.search.component.framework.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComponentAttachState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentAttachState[] $VALUES;
    public static final ComponentAttachState ATTACHED;
    public static final ComponentAttachState DETACHED;

    public static EnumEntries<ComponentAttachState> getEntries() {
        return $ENTRIES;
    }

    public static ComponentAttachState[] values() {
        return (ComponentAttachState[]) $VALUES.clone();
    }

    static {
        ComponentAttachState componentAttachState = new ComponentAttachState("ATTACHED", 0);
        ATTACHED = componentAttachState;
        ComponentAttachState componentAttachState2 = new ComponentAttachState("DETACHED", 1);
        DETACHED = componentAttachState2;
        ComponentAttachState[] componentAttachStateArr = {componentAttachState, componentAttachState2};
        $VALUES = componentAttachStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentAttachStateArr);
    }

    public static ComponentAttachState valueOf(String str) {
        return (ComponentAttachState) Enum.valueOf(ComponentAttachState.class, str);
    }

    public ComponentAttachState(String str, int i) {
    }
}
