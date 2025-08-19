package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.location;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewLocationState extends C05I4 {
    public final ShareLocationContent content;
    public final Message msg;
    public final C1746200vQt preloadData;

    public final NewLocationState copy(Message message, ShareLocationContent shareLocationContent, C1746200vQt c1746200vQt) {
        return new NewLocationState(message, shareLocationContent, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewLocationState)) {
            return false;
        }
        NewLocationState newLocationState = (NewLocationState) obj;
        return Intrinsics.areEqual(this.msg, newLocationState.msg) && Intrinsics.areEqual(this.content, newLocationState.content) && Intrinsics.areEqual(this.preloadData, newLocationState.preloadData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareLocationContent shareLocationContent = this.content;
        int iHashCode2 = (iHashCode + (shareLocationContent == null ? 0 : shareLocationContent.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.preloadData;
        return iHashCode2 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewLocationState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", preloadData=");
        sb.append(this.preloadData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareLocationContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final C1746200vQt getPreloadData() {
        return this.preloadData;
    }

    public NewLocationState() {
        this(null, null, null);
    }

    public NewLocationState(Message message, ShareLocationContent shareLocationContent, C1746200vQt c1746200vQt) {
        this.msg = message;
        this.content = shareLocationContent;
        this.preloadData = c1746200vQt;
    }
}
