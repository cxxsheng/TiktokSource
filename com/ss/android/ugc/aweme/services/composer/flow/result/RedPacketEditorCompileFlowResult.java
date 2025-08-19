package com.ss.android.ugc.aweme.services.composer.flow.result;

import java.util.List;
import kotlin.Pair;

/* loaded from: classes5.dex */
public final class RedPacketEditorCompileFlowResult extends EditorCompileFlowResult {
    public final String stickerIds;

    public final String getStickerIds() {
        return this.stickerIds;
    }

    public RedPacketEditorCompileFlowResult(Pair<? extends List<String>, ? extends List<String>> pair, String str, String str2) {
        super(pair, str, null);
        this.stickerIds = str2;
    }
}
