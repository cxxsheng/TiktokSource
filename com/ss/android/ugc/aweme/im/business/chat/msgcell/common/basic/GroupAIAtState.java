package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupAIAtState extends C05I4 {
    public final Function1<Unit, Unit> clickListener;
    public final Integer commonBgRes;
    public final String enterFrom;
    public final Message message;
    public final boolean show;
    public final Integer wallPaperBgRes;

    public final GroupAIAtState copy(Message message, String enterFrom, boolean z, Integer num, Integer num2, Function1<? super Unit, Unit> function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new GroupAIAtState(message, enterFrom, z, num, num2, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupAIAtState)) {
            return false;
        }
        GroupAIAtState groupAIAtState = (GroupAIAtState) obj;
        return Intrinsics.areEqual(this.message, groupAIAtState.message) && Intrinsics.areEqual(this.enterFrom, groupAIAtState.enterFrom) && this.show == groupAIAtState.show && Intrinsics.areEqual(this.wallPaperBgRes, groupAIAtState.wallPaperBgRes) && Intrinsics.areEqual(this.commonBgRes, groupAIAtState.commonBgRes) && Intrinsics.areEqual(this.clickListener, groupAIAtState.clickListener);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (((((message == null ? 0 : message.hashCode()) * 31) + this.enterFrom.hashCode()) * 31) + (this.show ? 1231 : 1237)) * 31;
        Integer num = this.wallPaperBgRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.commonBgRes;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Function1<Unit, Unit> function1 = this.clickListener;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAIAtState(message=");
        sb.append(this.message);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", show=");
        sb.append(this.show);
        sb.append(", wallPaperBgRes=");
        sb.append(this.wallPaperBgRes);
        sb.append(", commonBgRes=");
        sb.append(this.commonBgRes);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<Unit, Unit> getClickListener() {
        return this.clickListener;
    }

    public final Integer getCommonBgRes() {
        return this.commonBgRes;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final Integer getWallPaperBgRes() {
        return this.wallPaperBgRes;
    }

    public GroupAIAtState() {
        this(null, "", false, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupAIAtState(Message message, String enterFrom, boolean z, Integer num, Integer num2, Function1<? super Unit, Unit> function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.message = message;
        this.enterFrom = enterFrom;
        this.show = z;
        this.wallPaperBgRes = num;
        this.commonBgRes = num2;
        this.clickListener = function1;
    }
}
