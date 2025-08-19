package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase;

import X.C05I4;
import com.bytedance.im.core.model.Message;

/* loaded from: classes6.dex */
public class ShareBaseCellState extends C05I4 {
    public final Message msg;

    public Message getMsg() {
        return this.msg;
    }

    public ShareBaseCellState() {
        this(null);
    }

    public ShareBaseCellState(Message message) {
        this.msg = message;
    }
}
