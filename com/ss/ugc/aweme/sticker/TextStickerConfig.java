package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.StickerAlign;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import com.ss.ugc.aweme.sticker.TextStyle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class TextStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<TextStickerConfig> CREATOR = new Parcelable.Creator<TextStickerConfig>() { // from class: X.0LDY
        @Override // android.os.Parcelable.Creator
        public final TextStickerConfig[] newArray(int i) {
            return new TextStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStickerConfig createFromParcel(Parcel parcel) {
            TextStyle textStyleValueOf;
            Float fValueOf;
            StickerAlign stickerAlignValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            BasicConfig basicConfig = (BasicConfig) parcel.readParcelable(TextStickerConfig.class.getClassLoader());
            String string = parcel.readString();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                textStyleValueOf = null;
            } else {
                textStyleValueOf = TextStyle.valueOf(parcel.readString());
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            float f = parcel.readFloat();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(TextStickerConfig.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                stickerAlignValueOf = null;
            } else {
                stickerAlignValueOf = StickerAlign.valueOf(parcel.readString());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new TextStickerConfig(basicConfig, string, textStyleValueOf, string2, string3, string4, f, arrayList, fValueOf, stickerAlignValueOf, boolValueOf);
        }
    };

    @SerializedName("align")
    public StickerAlign align;

    @SerializedName("alpha")
    public Float alpha;

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("color")
    public String color;

    @SerializedName("extra_infos")
    public List<TextStickerExtra> extraInfos;

    @SerializedName("font_name")
    public String fontName;

    @SerializedName("font_size")
    public float fontSize;

    @SerializedName("is_interact")
    public Boolean isInteract;

    @SerializedName("text")
    public String text;

    @SerializedName("text_style")
    public TextStyle textStyle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.basic, i);
        dest.writeString(this.text);
        TextStyle textStyle = this.textStyle;
        if (textStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(textStyle.name());
        }
        dest.writeString(this.color);
        dest.writeString(this.borderColor);
        dest.writeString(this.fontName);
        dest.writeFloat(this.fontSize);
        List<TextStickerExtra> list = this.extraInfos;
        dest.writeInt(list.size());
        Iterator<TextStickerExtra> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        Float f = this.alpha;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        StickerAlign stickerAlign = this.align;
        if (stickerAlign == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(stickerAlign.name());
        }
        Boolean bool = this.isInteract;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final StickerAlign getAlign() {
        return this.align;
    }

    public final Float getAlpha() {
        return this.alpha;
    }

    public final BasicConfig getBasic() {
        return this.basic;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getColor() {
        return this.color;
    }

    public final List<TextStickerExtra> getExtraInfos() {
        return this.extraInfos;
    }

    public final String getFontName() {
        return this.fontName;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getText() {
        return this.text;
    }

    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    public final Boolean isInteract() {
        return this.isInteract;
    }

    public final void setAlign(StickerAlign stickerAlign) {
        this.align = stickerAlign;
    }

    public final void setAlpha(Float f) {
        this.alpha = f;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setFontName(String str) {
        this.fontName = str;
    }

    public final void setFontSize(float f) {
        this.fontSize = f;
    }

    public final void setInteract(Boolean bool) {
        this.isInteract = bool;
    }

    public final void setTextStyle(TextStyle textStyle) {
        this.textStyle = textStyle;
    }

    public final void setBasic(BasicConfig basicConfig) {
        Intrinsics.checkNotNullParameter(basicConfig, "<set-?>");
        this.basic = basicConfig;
    }

    public final void setExtraInfos(List<TextStickerExtra> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.extraInfos = list;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public TextStickerConfig(BasicConfig basic, String text, TextStyle textStyle, String str, String str2, String str3, float f, List<TextStickerExtra> extraInfos, Float f2, StickerAlign stickerAlign, Boolean bool) {
        Intrinsics.checkNotNullParameter(basic, "basic");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(extraInfos, "extraInfos");
        this.basic = basic;
        this.text = text;
        this.textStyle = textStyle;
        this.color = str;
        this.borderColor = str2;
        this.fontName = str3;
        this.fontSize = f;
        this.extraInfos = extraInfos;
        this.alpha = f2;
        this.align = stickerAlign;
        this.isInteract = bool;
    }
}
