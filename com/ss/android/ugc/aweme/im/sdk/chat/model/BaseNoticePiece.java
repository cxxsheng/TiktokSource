package com.ss.android.ugc.aweme.im.sdk.chat.model;

/* loaded from: classes48.dex */
public abstract class BaseNoticePiece implements BaseNoticePieceInterface {
    public boolean isEnd;
    public boolean isStart;
    public final String text = "";

    public String getText() {
        return this.text;
    }

    public final boolean isEnd() {
        return this.isEnd;
    }

    public final boolean isStart() {
        return this.isStart;
    }

    public final void setEnd(boolean z) {
        this.isEnd = z;
    }

    public final void setStart(boolean z) {
        this.isStart = z;
    }
}
