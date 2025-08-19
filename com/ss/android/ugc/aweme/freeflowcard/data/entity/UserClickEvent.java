package com.ss.android.ugc.aweme.freeflowcard.data.entity;

import java.io.Serializable;

/* loaded from: classes30.dex */
public class UserClickEvent implements Serializable {
    public int clickType;
    public int id;
    public boolean isAutoPlay;
    public long time;

    public UserClickEvent(long j, int i, boolean z) {
        this.time = j;
        this.clickType = i;
        this.isAutoPlay = z;
    }
}
