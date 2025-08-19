package com.bytedance.pitaya.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PTYApplogEvent implements ReflectionCall {
    public final String args;
    public final String eventName;
    public final double timestamp;
    public final PTYApplogEventType type;

    public final PTYApplogEvent copy(String eventName, String str, PTYApplogEventType type) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PTYApplogEvent(eventName, str, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYApplogEvent)) {
            return false;
        }
        PTYApplogEvent pTYApplogEvent = (PTYApplogEvent) obj;
        return Intrinsics.areEqual(this.eventName, pTYApplogEvent.eventName) && Intrinsics.areEqual(this.args, pTYApplogEvent.args) && this.type == pTYApplogEvent.type;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        String str = this.args;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYApplogEvent(eventName=");
        sb.append(this.eventName);
        sb.append(", args=");
        sb.append(this.args);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArgs() {
        return this.args;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final double getTimestamp() {
        return this.timestamp;
    }

    public final PTYApplogEventType getType() {
        return this.type;
    }

    public PTYApplogEvent(String eventName, String str, PTYApplogEventType type) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.eventName = eventName;
        this.args = str;
        this.type = type;
        this.timestamp = System.currentTimeMillis() / 1000.0d;
    }
}
