package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CourseIMInfo implements Serializable {

    @SerializedName("unread_messages_num")
    public final Long unreadMsgNum;

    public final CourseIMInfo copy(Long l) {
        return new CourseIMInfo(l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CourseIMInfo) && Intrinsics.areEqual(this.unreadMsgNum, ((CourseIMInfo) obj).unreadMsgNum);
    }

    public int hashCode() {
        Long l = this.unreadMsgNum;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CourseIMInfo(unreadMsgNum=");
        sb.append(this.unreadMsgNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getUnreadMsgNum() {
        return this.unreadMsgNum;
    }

    public CourseIMInfo() {
        this(0L);
    }

    public CourseIMInfo(Long l) {
        this.unreadMsgNum = l;
    }
}
