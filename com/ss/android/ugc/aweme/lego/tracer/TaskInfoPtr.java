package com.ss.android.ugc.aweme.lego.tracer;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TaskInfoPtr {
    public long begin;
    public long cpuEnd;
    public long cpuStart;
    public long end;
    public String name;
    public TaskInfoPtr next;
    public TaskInfoPtr prev;
    public int resourceType;
    public int scheduleType;
    public long start;
    public String taskClass;

    public final long getBegin() {
        return this.begin;
    }

    public final long getCpuEnd() {
        return this.cpuEnd;
    }

    public final long getCpuStart() {
        return this.cpuStart;
    }

    public final long getEnd() {
        return this.end;
    }

    public final String getName() {
        return this.name;
    }

    public final TaskInfoPtr getNext() {
        return this.next;
    }

    public final TaskInfoPtr getPrev() {
        return this.prev;
    }

    public final int getResourceType() {
        return this.resourceType;
    }

    public final int getScheduleType() {
        return this.scheduleType;
    }

    public final long getStart() {
        return this.start;
    }

    public final String getTaskClass() {
        return this.taskClass;
    }

    public final TaskInfoPtr pop() {
        TaskInfoPtr taskInfoPtr = this.prev;
        if (taskInfoPtr == null) {
            return null;
        }
        taskInfoPtr.next = null;
        this.prev = null;
        return taskInfoPtr;
    }

    public final void setBegin(long j) {
        this.begin = j;
    }

    public final void setCpuEnd(long j) {
        this.cpuEnd = j;
    }

    public final void setCpuStart(long j) {
        this.cpuStart = j;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNext(TaskInfoPtr taskInfoPtr) {
        this.next = taskInfoPtr;
    }

    public final void setPrev(TaskInfoPtr taskInfoPtr) {
        this.prev = taskInfoPtr;
    }

    public final void setResourceType(int i) {
        this.resourceType = i;
    }

    public final void setScheduleType(int i) {
        this.scheduleType = i;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public final void setTaskClass(String str) {
        this.taskClass = str;
    }

    public final TaskInfoPtr push(TaskInfoPtr info) {
        Intrinsics.checkNotNullParameter(info, "info");
        info.prev = this;
        this.next = info;
        return info;
    }
}
