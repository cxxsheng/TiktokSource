package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;

/* loaded from: classes29.dex */
public class BaseRedPacketNewStyleState extends C05I4 {
    public final BaseRedPacketContent content;
    public final Message msg;

    public BaseRedPacketContent getContent() {
        return this.content;
    }

    public Message getMsg() {
        return this.msg;
    }

    public BaseRedPacketNewStyleState() {
        this(null, null);
    }

    public BaseRedPacketNewStyleState(BaseRedPacketContent baseRedPacketContent, Message message) {
        this.content = baseRedPacketContent;
        this.msg = message;
    }
}
