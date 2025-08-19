package com.relax.relaxframework;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class LongPressEvent {
    public ArrayList<TouchEventDetailTouches> changedTouches;
    public long currentTarget;
    public TouchEventDetail detail;
    public long target;
    public long timestamp;
    public ArrayList<TouchEventDetailTouches> touches;
    public String type;

    public final ArrayList<TouchEventDetailTouches> getChangedTouches() {
        return this.changedTouches;
    }

    public final long getCurrentTarget() {
        return this.currentTarget;
    }

    public final TouchEventDetail getDetail() {
        return this.detail;
    }

    public final long getTarget() {
        return this.target;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final ArrayList<TouchEventDetailTouches> getTouches() {
        return this.touches;
    }

    public final String getType() {
        return this.type;
    }

    public final void setCurrentTarget(long j) {
        this.currentTarget = j;
    }

    public final void setTarget(long j) {
        this.target = j;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setChangedTouches(ArrayList<TouchEventDetailTouches> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.changedTouches = arrayList;
    }

    public final void setDetail(TouchEventDetail touchEventDetail) {
        Intrinsics.checkNotNullParameter(touchEventDetail, "<set-?>");
        this.detail = touchEventDetail;
    }

    public final void setTouches(ArrayList<TouchEventDetailTouches> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.touches = arrayList;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public LongPressEvent(ArrayList<TouchEventDetailTouches> changedTouches, ArrayList<TouchEventDetailTouches> touches, TouchEventDetail detail, String type, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(changedTouches, "changedTouches");
        Intrinsics.checkNotNullParameter(touches, "touches");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(type, "type");
        this.changedTouches = changedTouches;
        this.touches = touches;
        this.detail = detail;
        this.type = type;
        this.timestamp = j;
        this.target = j2;
        this.currentTarget = j3;
    }
}
