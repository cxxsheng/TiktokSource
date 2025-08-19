package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class NormalNameNoticePiece extends BaseNoticePiece {
    public final String secUid;
    public final String text;
    public final String uid;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public SystemContent.Key getKey(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isCurPieceMatch() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isPrePieceMatch(BaseNoticePiece baseNoticePiece) {
        return true;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePiece
    public String getText() {
        return this.text;
    }

    public final String getUid() {
        return this.uid;
    }

    public NormalNameNoticePiece(String text, String str, String str2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.uid = str;
        this.secUid = str2;
    }
}
