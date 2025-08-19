package com.ss.android.ugc.aweme.lego.tracer;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TaskReport {
    public int begin;
    public int count;
    public int cpuDuration;
    public int duration;
    public final String name;
    public int resourceType;
    public int scheduleType;

    public final int getBegin() {
        return this.begin;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getCpuDuration() {
        return this.cpuDuration;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getName() {
        return this.name;
    }

    public final int getResourceType() {
        return this.resourceType;
    }

    public final int getScheduleType() {
        return this.scheduleType;
    }

    public final void setBegin(int i) {
        this.begin = i;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setCpuDuration(int i) {
        this.cpuDuration = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setResourceType(int i) {
        this.resourceType = i;
    }

    public final void setScheduleType(int i) {
        this.scheduleType = i;
    }

    public TaskReport(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }
}
