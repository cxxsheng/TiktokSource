package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AGC;
import X.C0AQI;
import X.C262390A9y;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.data.Decoration")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomDecoration extends FlexModelBase<IRoomDecoration> implements IRoomDecoration {

    @SerializedName("audit_text_color")
    public String auditTextColor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("id")
    public long id;

    @SerializedName("image")
    public ImageModel image;

    @SerializedName("input_rect")
    public long[] inputRect;

    @IgnoreProtoFieldCheck
    @SerializedName("kind")
    public int kind;

    @SerializedName("max_length")
    public int maxLength;

    @SerializedName("nine_patch_image")
    public ImageModel ninePatchImage;

    @SerializedName("reservation")
    public C0AQI reservation;

    @SerializedName("h")
    public int screenHeight;

    @SerializedName("w")
    public int screenWidth;

    @IgnoreProtoFieldCheck
    @IgnoreProtoDecode
    public C0AGC selectedComposeOption;

    @IgnoreProtoFieldCheck
    @SerializedName("sit_rect")
    public List<Double> sit_rect;

    @SerializedName("status")
    public int status;

    @IgnoreProtoFieldCheck
    @SerializedName("sub_type")
    public int subType;

    @SerializedName("text_color")
    public String textColor;

    @IgnoreProtoFieldCheck
    @SerializedName("tag")
    public List<C0AGC> textComposeOptions;

    @SerializedName("text_font_config")
    public C262390A9y textFontConfig;

    @SerializedName("text_image_adjustable_end_position")
    public int textImageAdjustableEndPosition;

    @SerializedName("text_image_adjustable_start_position")
    public int textImageAdjustableStartPosition;

    @SerializedName("text_size")
    public int textSize;

    @SerializedName("text_special_effects")
    public List<Long> textSpecialEffects;

    @SerializedName("type")
    public int type;

    @SerializedName("x")
    public int x;

    @SerializedName("y")
    public int y;

    public String getAuditTextColor() {
        return this.auditTextColor;
    }

    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomDecoration
    public long getId() {
        return this.id;
    }

    public ImageModel getImage() {
        return this.image;
    }

    public long[] getInputRect() {
        return this.inputRect;
    }

    public int getKind() {
        return this.kind;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public ImageModel getNinePatchImage() {
        return this.ninePatchImage;
    }

    public C0AQI getReservation() {
        return this.reservation;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public List<Double> getSit_rect() {
        return this.sit_rect;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSubType() {
        return this.subType;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public List<C0AGC> getTextComposeOptions() {
        return this.textComposeOptions;
    }

    public C262390A9y getTextFontConfig() {
        return this.textFontConfig;
    }

    public int getTextImageAdjustableEndPosition() {
        return this.textImageAdjustableEndPosition;
    }

    public int getTextImageAdjustableStartPosition() {
        return this.textImageAdjustableStartPosition;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public List<Long> getTextSpecialEffects() {
        return this.textSpecialEffects;
    }

    public int getType() {
        return this.type;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public boolean isTextSticker() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public RoomDecoration() {
        super(IRoomDecoration.class);
        this.x = -1;
        this.y = -1;
    }

    public boolean isComposeSticker() {
        List<C0AGC> list = this.textComposeOptions;
        if (list != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    public boolean isLegacyTimeDecoration() {
        if (this.type == 1 && this.subType == 1) {
            return true;
        }
        return false;
    }

    public double getTextMinWidth() {
        return (Math.abs(this.textImageAdjustableEndPosition - this.textImageAdjustableStartPosition) * 1.0d) / 2.0d;
    }

    public boolean isCustomFont() {
        C262390A9y c262390A9y = this.textFontConfig;
        if (c262390A9y != null && c262390A9y.c != null && c262390A9y.d == 1) {
            return true;
        }
        return false;
    }

    public boolean isReserveDecoration() {
        if (this.type == 1 && this.subType == 2 && this.reservation != null) {
            return true;
        }
        return false;
    }

    public boolean isTimeDecoration() {
        if (!isLegacyTimeDecoration()) {
            C0AGC c0agc = this.selectedComposeOption;
            if (c0agc != null && c0agc.LIZLLL()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void setAuditTextColor(String str) {
        this.auditTextColor = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setImage(ImageModel imageModel) {
        this.image = imageModel;
    }

    public void setInputRect(long[] jArr) {
        this.inputRect = jArr;
    }

    @SerializedName("kind")
    public void setKind(int i) {
        this.kind = i;
    }

    public void setMaxLength(int i) {
        this.maxLength = i;
    }

    public void setNinePatchImage(ImageModel imageModel) {
        this.ninePatchImage = imageModel;
    }

    public void setReservation(C0AQI c0aqi) {
        this.reservation = c0aqi;
    }

    @SerializedName("h")
    public void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    @SerializedName("w")
    public void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    @SerializedName("sit_rect")
    public void setSit_rect(List<Double> list) {
        this.sit_rect = list;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    @SerializedName("x")
    public void setX(int i) {
        this.x = i;
    }

    @SerializedName("y")
    public void setY(int i) {
        this.y = i;
    }

    public RoomDecoration(RoomDecoration roomDecoration) {
        super(IRoomDecoration.class);
        this.x = -1;
        this.y = -1;
        this.image = roomDecoration.image;
        this.textColor = roomDecoration.textColor;
        this.textSize = roomDecoration.textSize;
        this.content = roomDecoration.content;
        this.maxLength = roomDecoration.maxLength;
        this.inputRect = roomDecoration.inputRect;
        this.type = roomDecoration.type;
        this.id = roomDecoration.id;
        this.x = roomDecoration.x;
        this.y = roomDecoration.y;
        this.screenWidth = roomDecoration.screenWidth;
        this.screenHeight = roomDecoration.screenHeight;
        this.status = roomDecoration.status;
        this.ninePatchImage = roomDecoration.ninePatchImage;
        this.textFontConfig = roomDecoration.textFontConfig;
        this.auditTextColor = roomDecoration.auditTextColor;
        this.subType = roomDecoration.subType;
        this.reservation = roomDecoration.reservation;
        this.selectedComposeOption = roomDecoration.selectedComposeOption;
        this.textSpecialEffects = roomDecoration.textSpecialEffects;
    }
}
