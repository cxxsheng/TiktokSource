package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;

/* loaded from: classes48.dex */
public interface BaseNoticePieceInterface {
    SystemContent.Key getKey(int i);

    boolean isCurPieceMatch();

    boolean isPrePieceMatch(BaseNoticePiece baseNoticePiece);
}
