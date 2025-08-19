package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorTextSticker implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorTextSticker> CREATOR = new Creator();

    @SerializedName("text_panel_edit_text_size")
    public Integer editTextDefaultTextSizeInDp;

    @SerializedName("text_panel_edit_view_padding")
    public List<Integer> editTextPaddings;

    @SerializedName("text_empty_input_hint")
    public String emptyInputHint;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enable_hash_tag")
    public Boolean enableHashTag;

    @SerializedName("enable_mask_style")
    public Boolean enableMaskStyle;

    @SerializedName("enable_mention_tag")
    public Boolean enableMentionTag;

    @SerializedName("enable_text_read")
    public Boolean enableTextRead;

    @SerializedName("show_bg_grey_mask")
    public Boolean showBgGreyMask;

    @SerializedName("text_panel_cancel_style")
    public Integer textPanelCancelStyle;

    @SerializedName("text_size_bar_attach_left")
    public Boolean textSizeBarAttachLeft;

    @SerializedName("text_sticker_click_action")
    public Integer textStickerClickAction;

    @SerializedName("text_sticker_panel_items")
    public List<String> textStickerPanelItems;

    public static final class Creator implements Parcelable.Creator<FeatureEditorTextSticker> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorTextSticker createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf4 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Boolean boolValueOf5 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                }
            }
            return new FeatureEditorTextSticker(enableModeValueOf, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, string, numValueOf, boolValueOf5, arrayList, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorTextSticker[] newArray(int i) {
            return new FeatureEditorTextSticker[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        Boolean bool = this.enableTextRead;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enableMentionTag;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.enableHashTag;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.enableMaskStyle;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.emptyInputHint);
        Integer num = this.textPanelCancelStyle;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool5 = this.showBgGreyMask;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        List<Integer> list = this.editTextPaddings;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                dest.writeInt(it.next().intValue());
            }
        }
        Integer num2 = this.editTextDefaultTextSizeInDp;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool6 = this.textSizeBarAttachLeft;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Integer num3 = this.textStickerClickAction;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeStringList(this.textStickerPanelItems);
    }

    public final Integer getEditTextDefaultTextSizeInDp() {
        return this.editTextDefaultTextSizeInDp;
    }

    public final List<Integer> getEditTextPaddings() {
        return this.editTextPaddings;
    }

    public final String getEmptyInputHint() {
        return this.emptyInputHint;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getEnableHashTag() {
        return this.enableHashTag;
    }

    public final Boolean getEnableMaskStyle() {
        return this.enableMaskStyle;
    }

    public final Boolean getEnableMentionTag() {
        return this.enableMentionTag;
    }

    public final Boolean getEnableTextRead() {
        return this.enableTextRead;
    }

    public final Boolean getShowBgGreyMask() {
        return this.showBgGreyMask;
    }

    public final Integer getTextPanelCancelStyle() {
        return this.textPanelCancelStyle;
    }

    public final Boolean getTextSizeBarAttachLeft() {
        return this.textSizeBarAttachLeft;
    }

    public final Integer getTextStickerClickAction() {
        return this.textStickerClickAction;
    }

    public final List<String> getTextStickerPanelItems() {
        return this.textStickerPanelItems;
    }

    public FeatureEditorTextSticker() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setEditTextDefaultTextSizeInDp(Integer num) {
        this.editTextDefaultTextSizeInDp = num;
    }

    public final void setEditTextPaddings(List<Integer> list) {
        this.editTextPaddings = list;
    }

    public final void setEmptyInputHint(String str) {
        this.emptyInputHint = str;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableHashTag(Boolean bool) {
        this.enableHashTag = bool;
    }

    public final void setEnableMaskStyle(Boolean bool) {
        this.enableMaskStyle = bool;
    }

    public final void setEnableMentionTag(Boolean bool) {
        this.enableMentionTag = bool;
    }

    public final void setEnableTextRead(Boolean bool) {
        this.enableTextRead = bool;
    }

    public final void setShowBgGreyMask(Boolean bool) {
        this.showBgGreyMask = bool;
    }

    public final void setTextPanelCancelStyle(Integer num) {
        this.textPanelCancelStyle = num;
    }

    public final void setTextSizeBarAttachLeft(Boolean bool) {
        this.textSizeBarAttachLeft = bool;
    }

    public final void setTextStickerClickAction(Integer num) {
        this.textStickerClickAction = num;
    }

    public final void setTextStickerPanelItems(List<String> list) {
        this.textStickerPanelItems = list;
    }

    public FeatureEditorTextSticker(EnableMode enableMode, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str, Integer num, Boolean bool5, List<Integer> list, Integer num2, Boolean bool6, Integer num3, List<String> list2) {
        this.enable = enableMode;
        this.enableTextRead = bool;
        this.enableMentionTag = bool2;
        this.enableHashTag = bool3;
        this.enableMaskStyle = bool4;
        this.emptyInputHint = str;
        this.textPanelCancelStyle = num;
        this.showBgGreyMask = bool5;
        this.editTextPaddings = list;
        this.editTextDefaultTextSizeInDp = num2;
        this.textSizeBarAttachLeft = bool6;
        this.textStickerClickAction = num3;
        this.textStickerPanelItems = list2;
    }
}
