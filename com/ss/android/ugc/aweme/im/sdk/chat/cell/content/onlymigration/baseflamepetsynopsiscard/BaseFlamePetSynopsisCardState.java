package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;

/* loaded from: classes29.dex */
public class BaseFlamePetSynopsisCardState extends C05I4 {
    public final FlamePetSynopsisContent content;
    public final Message msg;

    public FlamePetSynopsisContent getContent() {
        return this.content;
    }

    public Message getMsg() {
        return this.msg;
    }

    public BaseFlamePetSynopsisCardState() {
        this(null, null);
    }

    public BaseFlamePetSynopsisCardState(FlamePetSynopsisContent flamePetSynopsisContent, Message message) {
        this.content = flamePetSynopsisContent;
        this.msg = message;
    }
}
