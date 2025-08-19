package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C734220SkL;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.TextStickerParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerParams extends NativeStickerParams {
    public static final C734220SkL CREATOR = new Parcelable.Creator<TextStickerParams>() { // from class: X.0SkL
        @Override // android.os.Parcelable.Creator
        public final TextStickerParams[] newArray(int i) {
            return new TextStickerParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStickerParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TextStickerParams(parcel);
        }
    };

    @SerializedName("align")
    public int align;

    @SerializedName("applyShadow")
    public boolean applyShadow;

    @SerializedName("color")
    public int color;

    @SerializedName("fontSize")
    public int fontSize;

    @SerializedName("fontType")
    public String fontType;

    @SerializedName("isLeftAxis")
    public boolean isLeftAxis;

    @SerializedName("maxTBPadding")
    public float maxTBPadding;

    @SerializedName("shade")
    public int shade;

    @SerializedName("strokeWidth")
    public float strokeWidth;

    @SerializedName("textExtraList")
    public List<? extends TextExtraStruct> textExtraList;

    @SerializedName("textList")
    public List<String> textList;

    @SerializedName("textWrapList")
    public List<TextStickerTextWrap> textWrapList;

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.NativeStickerParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getAlign() {
        return this.align;
    }

    public final boolean getApplyShadow() {
        return this.applyShadow;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final float getMaxTBPadding() {
        return this.maxTBPadding;
    }

    public final int getShade() {
        return this.shade;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final List<TextExtraStruct> getTextExtraList() {
        return this.textExtraList;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final List<TextStickerTextWrap> getTextWrapList() {
        return this.textWrapList;
    }

    public final boolean isLeftAxis() {
        return this.isLeftAxis;
    }

    public TextStickerParams() {
        this.textList = new ArrayList();
        this.textWrapList = new ArrayList();
        this.shade = 1;
        this.color = -1;
        this.align = 2;
        this.fontSize = 28;
        this.strokeWidth = 4.0f;
        this.maxTBPadding = -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.NativeStickerParams
    public int renderHash() {
        int iHashCode;
        int i;
        int iRenderHash = super.renderHash();
        List<String> list = this.textList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                iRenderHash = (iRenderHash * 31) + ((String) it.next()).hashCode();
            }
        }
        int i2 = ((((((iRenderHash * 31) + this.shade) * 31) + this.color) * 31) + this.align) * 31;
        String str = this.fontType;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = (((i2 + iHashCode) * 31) + this.fontSize) * 31;
        int i4 = 1231;
        if (this.applyShadow) {
            i = 1231;
        } else {
            i = 1237;
        }
        int iFloatToIntBits = (((i3 + i) * 31) + Float.floatToIntBits(this.strokeWidth)) * 31;
        if (!this.isLeftAxis) {
            i4 = 1237;
        }
        return ((iFloatToIntBits + i4) * 31) + Float.floatToIntBits(this.maxTBPadding);
    }

    public final void setAlign(int i) {
        this.align = i;
    }

    public final void setApplyShadow(boolean z) {
        this.applyShadow = z;
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setFontSize(int i) {
        this.fontSize = i;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public final void setLeftAxis(boolean z) {
        this.isLeftAxis = z;
    }

    public final void setMaxTBPadding(float f) {
        this.maxTBPadding = f;
    }

    public final void setShade(int i) {
        this.shade = i;
    }

    public final void setStrokeWidth(float f) {
        this.strokeWidth = f;
    }

    public final void setTextExtraList(List<? extends TextExtraStruct> list) {
        this.textExtraList = list;
    }

    public final void setTextList(List<String> list) {
        this.textList = list;
    }

    public final void setTextWrapList(List<TextStickerTextWrap> list) {
        this.textWrapList = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStickerParams(Parcel parcel) {
        boolean z;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.textList = new ArrayList();
        this.textWrapList = new ArrayList();
        this.shade = 1;
        this.color = -1;
        this.align = 2;
        this.fontSize = 28;
        this.strokeWidth = 4.0f;
        this.maxTBPadding = -1.0f;
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        Intrinsics.checkNotNull(arrayListCreateStringArrayList);
        this.textList = arrayListCreateStringArrayList;
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            Object parcelable = parcel.readParcelable(CREATOR.getClass().getClassLoader());
            if (!(parcelable instanceof TextStickerTextWrap) || parcelable == null) {
                HashMap map = new HashMap();
                Pair pair = new Pair("", new ArrayList());
                parcelable = new TextStickerTextWrap(map, pair, ((String) pair.getFirst()).length(), false, false);
            }
            arrayList.add(parcelable);
        }
        this.textWrapList = arrayList;
        this.textExtraList = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.shade = parcel.readInt();
        this.color = parcel.readInt();
        this.align = parcel.readInt();
        this.fontType = parcel.readString();
        this.fontSize = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.applyShadow = z;
        this.strokeWidth = parcel.readFloat();
        this.isLeftAxis = parcel.readByte() != 0;
        this.maxTBPadding = parcel.readFloat();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.infini.sticker.NativeStickerParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        super.writeToParcel(parcel, i);
        parcel.writeStringList(this.textList);
        List<TextStickerTextWrap> listEmptyList = this.textWrapList;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        parcel.writeInt(listEmptyList.size());
        Iterator<TextStickerTextWrap> it = listEmptyList.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), i);
        }
        parcel.writeTypedList(this.textExtraList);
        parcel.writeInt(this.shade);
        parcel.writeInt(this.color);
        parcel.writeInt(this.align);
        parcel.writeString(this.fontType);
        parcel.writeInt(this.fontSize);
        parcel.writeByte(this.applyShadow ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.strokeWidth);
        parcel.writeByte(this.isLeftAxis ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.maxTBPadding);
    }
}
