package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes29.dex */
public final class IconNoticePiece extends BaseNoticePiece {
    public final String drawableStr;
    public final int iconHeight;
    public final int iconWidth;
    public final String text;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isCurPieceMatch() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public boolean isPrePieceMatch(BaseNoticePiece baseNoticePiece) {
        return true;
    }

    public final String getDrawableStr() {
        return this.drawableStr;
    }

    public final int getIconHeight() {
        return this.iconHeight;
    }

    public final int getIconWidth() {
        return this.iconWidth;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePiece
    public String getText() {
        return this.text;
    }

    public IconNoticePiece() {
        this(null, 16, 16);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseNoticePieceInterface
    public SystemContent.Key getKey(int i) {
        SystemContent.Key key = new SystemContent.Key();
        key.name = " ";
        key.action = 22;
        key.extra = MapsKt__MapsKt.mapOf(TuplesKt.to("replace_drawable", String.valueOf(this.drawableStr)), TuplesKt.to("icon_height", String.valueOf(this.iconHeight)), TuplesKt.to("icon_width", String.valueOf(this.iconWidth)));
        key.key = String.valueOf(i);
        return key;
    }

    public IconNoticePiece(String str, int i, int i2) {
        this.drawableStr = str;
        this.iconHeight = i;
        this.iconWidth = i2;
        this.text = "";
    }
}
