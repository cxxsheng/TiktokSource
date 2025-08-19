package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.ITextEffect;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GiftMessage.TextEffect")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TextEffect extends FlexModelBase<ITextEffect> implements ITextEffect {

    @SerializedName("landscape")
    public Detail landscapeDetail;

    @SerializedName("portrait")
    public Detail portraitDetail;

    @ProtoMessage("webcast.im.GiftMessage.TextEffect.Detail")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Detail extends FlexModelBase<ITextEffect.IDetail> implements ITextEffect.IDetail {

        @SerializedName("background")
        public ImageModel background;

        @SerializedName("duration")
        public long duration;

        @SerializedName("height")
        public int height;

        @SerializedName("shadow_color")
        public String shadowColor;

        @SerializedName("shadow_dx")
        public int shadowDx;

        @SerializedName("shadow_dy")
        public int shadowDy;

        @SerializedName("shadow_radius")
        public int shadowRadius;

        @SerializedName("start")
        public long start;

        @SerializedName("stroke_color")
        public String strokeColor;

        @SerializedName("stroke_width")
        public int strokeWidth;

        @SerializedName("text")
        public Text text;

        @SerializedName("text_font_size")
        public int textFontSize;

        @SerializedName("width")
        public int width;

        @SerializedName("x")
        public int x;

        @SerializedName("y")
        public int y;

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public ImageModel getBackground() {
            return this.background;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public long getDuration() {
            return this.duration;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public int getHeight() {
            return this.height;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public String getShadowColor() {
            return this.shadowColor;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public long getStart() {
            return this.start;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public String getStrokeColor() {
            return this.strokeColor;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public Text getText() {
            return this.text;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public int getTextFontSize() {
            return this.textFontSize;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public int getWidth() {
            return this.width;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public int getX() {
            return this.x;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public int getY() {
            return this.y;
        }

        public Detail() {
            super(ITextEffect.IDetail.class);
        }

        public float getHeightScale() {
            return this.height / 10000.0f;
        }

        public int getNormalTextSize() {
            return this.textFontSize / 100;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public float getShadowDx() {
            return this.shadowDx / 100;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public float getShadowDy() {
            return this.shadowDy / 100;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public float getShadowRadius() {
            return this.shadowRadius / 100;
        }

        @Override // com.bytedance.android.livesdk.message.model.ITextEffect.IDetail
        public float getStrokeWidth() {
            return this.strokeWidth / 100;
        }

        public float getWidthScale() {
            return this.width / 10000.0f;
        }

        public float getXScale() {
            return this.x / 10000.0f;
        }

        public float getYScale() {
            return this.y / 10000.0f;
        }

        public void setBackground(ImageModel imageModel) {
            this.background = imageModel;
        }

        public void setDuration(long j) {
            this.duration = j;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setShadowColor(String str) {
            this.shadowColor = str;
        }

        public void setShadowDx(int i) {
            this.shadowDx = i;
        }

        public void setShadowDy(int i) {
            this.shadowDy = i;
        }

        public void setShadowRadius(int i) {
            this.shadowRadius = i;
        }

        public void setStart(long j) {
            this.start = j;
        }

        public void setStrokeColor(String str) {
            this.strokeColor = str;
        }

        public void setStrokeWidth(int i) {
            this.strokeWidth = i;
        }

        public void setText(Text text) {
            this.text = text;
        }

        public void setTextFontSize(int i) {
            this.textFontSize = i;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public void setX(int i) {
            this.x = i;
        }

        public void setY(int i) {
            this.y = i;
        }
    }

    @Override // com.bytedance.android.livesdk.message.model.ITextEffect
    public Detail getLandscapeDetail() {
        return this.landscapeDetail;
    }

    @Override // com.bytedance.android.livesdk.message.model.ITextEffect
    public Detail getPortraitDetail() {
        return this.portraitDetail;
    }

    public TextEffect() {
        super(ITextEffect.class);
    }

    public void setLandscapeDetail(Detail detail) {
        this.landscapeDetail = detail;
    }

    public void setPortraitDetail(Detail detail) {
        this.portraitDetail = detail;
    }
}
