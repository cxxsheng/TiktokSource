package com.ss.android.ugc.aweme.feed.experiment;

import X.C1022900ccH;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedCacheReviseItemConfig {
    public static final C1022900ccH Companion = new Object() { // from class: X.0ccH
    };
    public long delayTime;
    public int interact;
    public boolean visibleForUser;
    public String toast = "";
    public int playThreshold = -1;

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final int getInteract() {
        return this.interact;
    }

    public final int getPlayThreshold() {
        return this.playThreshold;
    }

    public final String getToast() {
        return this.toast;
    }

    public final boolean getVisibleForUser() {
        return this.visibleForUser;
    }

    public final int interactStyle() {
        return this.interact % 100;
    }

    public final int triggerType() {
        return this.interact - interactStyle();
    }

    public final void setDelayTime(long j) {
        this.delayTime = j;
    }

    public final void setInteract(int i) {
        this.interact = i;
    }

    public final void setPlayThreshold(int i) {
        this.playThreshold = i;
    }

    public final void setVisibleForUser(boolean z) {
        this.visibleForUser = z;
    }

    public final void setToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.toast = str;
    }
}
