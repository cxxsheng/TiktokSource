package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CutVideoTitleBarState implements State {
    public final JediBooleanEvent animateTitleBarEvent;
    public final Boolean backEnable;
    public final Boolean backVisible;
    public final Boolean nextEnable;
    public final Boolean nextVisible;

    public final CutVideoTitleBarState copy(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, JediBooleanEvent jediBooleanEvent) {
        return new CutVideoTitleBarState(bool, bool2, bool3, bool4, jediBooleanEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutVideoTitleBarState)) {
            return false;
        }
        CutVideoTitleBarState cutVideoTitleBarState = (CutVideoTitleBarState) obj;
        return Intrinsics.areEqual(this.backVisible, cutVideoTitleBarState.backVisible) && Intrinsics.areEqual(this.nextVisible, cutVideoTitleBarState.nextVisible) && Intrinsics.areEqual(this.backEnable, cutVideoTitleBarState.backEnable) && Intrinsics.areEqual(this.nextEnable, cutVideoTitleBarState.nextEnable) && Intrinsics.areEqual(this.animateTitleBarEvent, cutVideoTitleBarState.animateTitleBarEvent);
    }

    public int hashCode() {
        Boolean bool = this.backVisible;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.nextVisible;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.backEnable;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.nextEnable;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.animateTitleBarEvent;
        return iHashCode4 + (jediBooleanEvent != null ? jediBooleanEvent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoTitleBarState(backVisible=");
        sb.append(this.backVisible);
        sb.append(", nextVisible=");
        sb.append(this.nextVisible);
        sb.append(", backEnable=");
        sb.append(this.backEnable);
        sb.append(", nextEnable=");
        sb.append(this.nextEnable);
        sb.append(", animateTitleBarEvent=");
        sb.append(this.animateTitleBarEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getAnimateTitleBarEvent() {
        return this.animateTitleBarEvent;
    }

    public final Boolean getBackEnable() {
        return this.backEnable;
    }

    public final Boolean getBackVisible() {
        return this.backVisible;
    }

    public final Boolean getNextEnable() {
        return this.nextEnable;
    }

    public final Boolean getNextVisible() {
        return this.nextVisible;
    }

    public CutVideoTitleBarState() {
        this(null, null, null, null, null);
    }

    public CutVideoTitleBarState(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, JediBooleanEvent jediBooleanEvent) {
        this.backVisible = bool;
        this.nextVisible = bool2;
        this.backEnable = bool3;
        this.nextEnable = bool4;
        this.animateTitleBarEvent = jediBooleanEvent;
    }
}
