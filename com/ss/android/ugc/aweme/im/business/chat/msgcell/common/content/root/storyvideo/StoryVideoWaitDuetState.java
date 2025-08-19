package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoWaitDuetState extends C05I4 {
    public final BaseContent baseContent;
    public final Function1<View, Unit> clickListener;
    public final Message message;
    public final boolean show;

    public final StoryVideoWaitDuetState copy(boolean z, BaseContent baseContent, Message message, Function1<? super View, Unit> function1) {
        return new StoryVideoWaitDuetState(z, baseContent, message, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryVideoWaitDuetState)) {
            return false;
        }
        StoryVideoWaitDuetState storyVideoWaitDuetState = (StoryVideoWaitDuetState) obj;
        return this.show == storyVideoWaitDuetState.show && Intrinsics.areEqual(this.baseContent, storyVideoWaitDuetState.baseContent) && Intrinsics.areEqual(this.message, storyVideoWaitDuetState.message) && Intrinsics.areEqual(this.clickListener, storyVideoWaitDuetState.clickListener);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        BaseContent baseContent = this.baseContent;
        int iHashCode = (i + (baseContent == null ? 0 : baseContent.hashCode())) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        Function1<View, Unit> function1 = this.clickListener;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryVideoWaitDuetState(show=");
        sb.append(this.show);
        sb.append(", baseContent=");
        sb.append(this.baseContent);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseContent getBaseContent() {
        return this.baseContent;
    }

    public final Function1<View, Unit> getClickListener() {
        return this.clickListener;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getShow() {
        return this.show;
    }

    public StoryVideoWaitDuetState() {
        this(false, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoryVideoWaitDuetState(boolean z, BaseContent baseContent, Message message, Function1<? super View, Unit> function1) {
        this.show = z;
        this.baseContent = baseContent;
        this.message = message;
        this.clickListener = function1;
    }
}
