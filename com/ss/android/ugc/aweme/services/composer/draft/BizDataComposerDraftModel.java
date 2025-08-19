package com.ss.android.ugc.aweme.services.composer.draft;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BizDataComposerDraftModel implements IComposerDaftModel, Serializable {
    public final String content;
    public final String tag;

    public final String getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.draft.IComposerDaftModel
    public String getTag() {
        return this.tag;
    }

    public BizDataComposerDraftModel(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.content = str;
    }
}
