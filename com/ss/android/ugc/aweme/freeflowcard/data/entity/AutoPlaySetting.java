package com.ss.android.ugc.aweme.freeflowcard.data.entity;

import java.io.Serializable;

/* loaded from: classes30.dex */
public class AutoPlaySetting implements Serializable {
    public int changeType;
    public long dayOpenResetTime;
    public int id;
    public boolean isDayOpen;
    public boolean isOpen;
    public int monthlyState;
    public long resetTime;

    public AutoPlaySetting(boolean z, int i, long j, int i2, boolean z2, long j2) {
        this.isOpen = z;
        this.changeType = i;
        this.resetTime = j;
        this.monthlyState = i2;
        this.isDayOpen = z2;
        this.dayOpenResetTime = j2;
    }
}
