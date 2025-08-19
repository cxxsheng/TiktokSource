package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceGift;
import com.bytedance.android.live.base.model.message.ITextPieceHeart;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPiecePatternRef;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TextPiece extends FlexModelBase<ITextPiece> implements ITextPiece {

    @SerializedName("format")
    public TextFormat format;

    @SerializedName("gift_value")
    public TextPieceGift giftValue;

    @SerializedName("heart_value")
    public TextPieceHeart heartValue;

    @SerializedName("image_value")
    public TextPieceImage imageValue;
    public boolean isNormalPiece;

    @SerializedName("pattern_ref_value")
    public TextPiecePatternRef patternRefValue;

    @SerializedName("value_ref")
    public String refKey;

    @SerializedName("schema_key")
    public String schemaKey;

    @SerializedName("string_value")
    public String stringValue;

    @SerializedName("type")
    public int type;

    @SerializedName("user_value")
    public TextPieceUser userValue;

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public TextFormat getFormat() {
        return this.format;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public TextPieceGift getGiftValue() {
        return this.giftValue;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public TextPieceHeart getHeartValue() {
        return this.heartValue;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public TextPieceImage getImageValue() {
        return this.imageValue;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public TextPiecePatternRef getPatternRefValue() {
        return this.patternRefValue;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public String getRefKey() {
        return this.refKey;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public String getSchemaKey() {
        return this.schemaKey;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public String getStringValue() {
        return this.stringValue;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public int getType() {
        return this.type;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public TextPieceUser getUserValue() {
        return this.userValue;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public boolean isNormalPiece() {
        return this.isNormalPiece;
    }

    public TextPiece() {
        super(ITextPiece.class);
        this.stringValue = "";
    }

    public String getFormatColor() {
        TextFormat textFormat = this.format;
        if (textFormat != null) {
            return textFormat.color;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPiece{type=");
        sb.append(this.type);
        sb.append(", format=");
        sb.append(this.format);
        sb.append(", stringValue='");
        sb.append(this.stringValue);
        sb.append('\'');
        sb.append(", userValue=");
        sb.append(this.userValue);
        sb.append(", giftValue=");
        sb.append(this.giftValue);
        sb.append(", heartValue=");
        sb.append(this.heartValue);
        sb.append(", patternRefValue=");
        sb.append(this.patternRefValue);
        sb.append(", imageValue=");
        sb.append(this.imageValue);
        sb.append(", refKey=");
        sb.append(this.refKey);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setFormat(TextFormat textFormat) {
        this.format = textFormat;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setNormalPiece(boolean z) {
        this.isNormalPiece = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setRefKey(String str) {
        this.refKey = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setSchemaKey(String str) {
        this.schemaKey = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setStringValue(String str) {
        this.stringValue = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setType(int i) {
        this.type = i;
    }

    public void setUserValue(TextPieceUser textPieceUser) {
        this.userValue = textPieceUser;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setFormat(ITextFormat iTextFormat) {
        this.format = (TextFormat) ModelUtilsKt.LIZ(TextFormat.class, iTextFormat);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setGiftValue(ITextPieceGift iTextPieceGift) {
        this.giftValue = (TextPieceGift) ModelUtilsKt.LIZ(TextPieceGift.class, iTextPieceGift);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setHeartValue(ITextPieceHeart iTextPieceHeart) {
        this.heartValue = (TextPieceHeart) ModelUtilsKt.LIZ(TextPieceHeart.class, iTextPieceHeart);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setImageValue(ITextPieceImage iTextPieceImage) {
        this.imageValue = (TextPieceImage) ModelUtilsKt.LIZ(TextPieceImage.class, iTextPieceImage);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setPatternRefValue(ITextPiecePatternRef iTextPiecePatternRef) {
        this.patternRefValue = (TextPiecePatternRef) ModelUtilsKt.LIZ(TextPiecePatternRef.class, iTextPiecePatternRef);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiece
    public void setUserValue(ITextPieceUser iTextPieceUser) {
        this.userValue = (TextPieceUser) ModelUtilsKt.LIZ(TextPieceUser.class, iTextPieceUser);
    }
}
