package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StoryVideoShootState extends C05I4 {
    public final Function1<View, Unit> clickListener;
    public final BaseContent content;
    public final Message msg;
    public final boolean show;

    public final StoryVideoShootState copy(boolean z, BaseContent baseContent, Message message, Function1<? super View, Unit> function1) {
        return new StoryVideoShootState(z, baseContent, message, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryVideoShootState)) {
            return false;
        }
        StoryVideoShootState storyVideoShootState = (StoryVideoShootState) obj;
        return this.show == storyVideoShootState.show && Intrinsics.areEqual(this.content, storyVideoShootState.content) && Intrinsics.areEqual(this.msg, storyVideoShootState.msg) && Intrinsics.areEqual(this.clickListener, storyVideoShootState.clickListener);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        BaseContent baseContent = this.content;
        int iHashCode = (i + (baseContent == null ? 0 : baseContent.hashCode())) * 31;
        Message message = this.msg;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        Function1<View, Unit> function1 = this.clickListener;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryVideoShootState(show=");
        sb.append(this.show);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<View, Unit> getClickListener() {
        return this.clickListener;
    }

    public final BaseContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final boolean getShow() {
        return this.show;
    }

    public StoryVideoShootState() {
        this(false, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoryVideoShootState(boolean z, BaseContent baseContent, Message message, Function1<? super View, Unit> function1) {
        this.show = z;
        this.content = baseContent;
        this.msg = message;
        this.clickListener = function1;
    }
}
