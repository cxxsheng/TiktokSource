package com.bytedance.android.livesdk.room.state;

import X.C04NP;
import X.C04Q9;
import X.C1128804Mx;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class LiveSessionState implements C04NP {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveSessionState[] $VALUES;
    public static final C04Q9 Companion;
    public static final LiveSessionState SESSION_CONTAINER_SCROLL_CHANGED;
    public static final LiveSessionState SESSION_CONTAINER_STATE_CHANGED;
    public static final LiveSessionState SESSION_CREATE_FINISHING;
    public static final LiveSessionState SESSION_EXIT_CONTAINER;
    public static final LiveSessionState SESSION_PRE_SESSION_INIT;
    public static final LiveSessionState SESSION_PRE_START_CREATE;
    public ContainerLifecycle containerLifecycle;
    public ContainerScrollLifecycle containerScrollStateChanged;
    public final String des;
    public C1128804Mx extraContainerData;

    public LiveSessionState() {
        throw null;
    }

    public static EnumEntries<LiveSessionState> getEntries() {
        return $ENTRIES;
    }

    public final ContainerLifecycle getContainerLifecycle() {
        return this.containerLifecycle;
    }

    public final ContainerScrollLifecycle getContainerScrollStateChanged() {
        return this.containerScrollStateChanged;
    }

    public final String getDes() {
        return this.des;
    }

    public final C1128804Mx getExtraContainerData() {
        return this.extraContainerData;
    }

    public static LiveSessionState[] values() {
        return (LiveSessionState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(" ->> ");
        Object obj = this.containerLifecycle;
        Object obj2 = "";
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append(", ");
        Object obj3 = this.extraContainerData;
        if (obj3 == null) {
            obj3 = "";
        }
        sb.append(obj3);
        sb.append(", ");
        ContainerScrollLifecycle containerScrollLifecycle = this.containerScrollStateChanged;
        if (containerScrollLifecycle != null) {
            obj2 = containerScrollLifecycle;
        }
        sb.append(obj2);
        return StringBuilderCache.release(sb);
    }

    static {
        LiveSessionState liveSessionState = new LiveSessionState("SESSION_PRE_START_CREATE", 0, "pre_start_create", null, null, null, 14, null);
        SESSION_PRE_START_CREATE = liveSessionState;
        LiveSessionState liveSessionState2 = new LiveSessionState("SESSION_PRE_SESSION_INIT", 1, "container_init", null, null, null, 14, null);
        SESSION_PRE_SESSION_INIT = liveSessionState2;
        LiveSessionState liveSessionState3 = new LiveSessionState("SESSION_CREATE_FINISHING", 2, "container_finish", null, null, null, 14, null);
        SESSION_CREATE_FINISHING = liveSessionState3;
        LiveSessionState liveSessionState4 = new LiveSessionState("SESSION_CONTAINER_STATE_CHANGED", 3, "container_changed", null, null, null, 14, null);
        SESSION_CONTAINER_STATE_CHANGED = liveSessionState4;
        LiveSessionState liveSessionState5 = new LiveSessionState("SESSION_CONTAINER_SCROLL_CHANGED", 4, "container_scroll", null, null, null, 14, null);
        SESSION_CONTAINER_SCROLL_CHANGED = liveSessionState5;
        LiveSessionState liveSessionState6 = new LiveSessionState("SESSION_EXIT_CONTAINER", 5, "exit_container", null, null, null, 14, null);
        SESSION_EXIT_CONTAINER = liveSessionState6;
        LiveSessionState[] liveSessionStateArr = {liveSessionState, liveSessionState2, liveSessionState3, liveSessionState4, liveSessionState5, liveSessionState6};
        $VALUES = liveSessionStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveSessionStateArr);
        Companion = new C04Q9();
    }

    public final void setContainerLifecycle(ContainerLifecycle containerLifecycle) {
        this.containerLifecycle = containerLifecycle;
    }

    public final void setContainerScrollStateChanged(ContainerScrollLifecycle containerScrollLifecycle) {
        this.containerScrollStateChanged = containerScrollLifecycle;
    }

    public final void setExtraContainerData(C1128804Mx c1128804Mx) {
        this.extraContainerData = c1128804Mx;
    }

    public static LiveSessionState valueOf(String str) {
        return (LiveSessionState) Enum.valueOf(LiveSessionState.class, str);
    }

    public LiveSessionState(String str, int i, String str2, ContainerLifecycle containerLifecycle, ContainerScrollLifecycle containerScrollLifecycle, C1128804Mx c1128804Mx, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i2 & 1) != 0 ? "" : str2;
        containerLifecycle = (i2 & 2) != 0 ? null : containerLifecycle;
        containerScrollLifecycle = (i2 & 4) != 0 ? null : containerScrollLifecycle;
        c1128804Mx = (i2 & 8) != 0 ? null : c1128804Mx;
        this.des = str2;
        this.containerLifecycle = containerLifecycle;
        this.containerScrollStateChanged = containerScrollLifecycle;
        this.extraContainerData = c1128804Mx;
    }
}
