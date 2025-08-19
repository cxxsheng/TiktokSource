package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.ugc.aweme.ImGroupStickerStruct;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class ConversationStickerConfig implements Serializable {
    public ImGroupStickerStruct conversationStickerModel;

    public final ImGroupStickerStruct getConversationStickerModel() {
        return this.conversationStickerModel;
    }

    public final void setConversationStickerModel(ImGroupStickerStruct imGroupStickerStruct) {
        this.conversationStickerModel = imGroupStickerStruct;
    }
}
