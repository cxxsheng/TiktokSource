package com.ss.android.ugc.aweme.editSticker.model;

import X.C410370FwG;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class InfoStickerModel implements Parcelable, Serializable, Cloneable {
    public static final Parcelable.Creator<InfoStickerModel> CREATOR = new Parcelable.Creator<InfoStickerModel>() { // from class: X.0S4v
        @Override // android.os.Parcelable.Creator
        public final InfoStickerModel[] newArray(int i) {
            return new InfoStickerModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfoStickerModel createFromParcel(Parcel parcel) {
            return new InfoStickerModel(parcel);
        }
    };

    @SerializedName("sticker_dir")
    public String infoStickerDraftDir;

    @SerializedName("text_align")
    public int mAlign;

    @SerializedName("bg_mode")
    public int mBgMode;

    @SerializedName("bg_color")
    public int mColor;

    @SerializedName("text_font_id")
    public String mFontId;

    @SerializedName("text_font_path")
    public String mFontPath;

    @SerializedName("text_font")
    public String mFontType;

    @SerializedName("text_audio_length")
    public int mTextAudioLength;

    @SerializedName("stickers")
    public List<StickerItemModel> stickers;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void clearSticker() {
        this.stickers.clear();
    }

    public InfoStickerModel() {
        this.mColor = -1;
        this.mBgMode = 1;
        this.mAlign = 2;
    }

    public String getInfoStickerIds() {
        if (C410370FwG.LIZ(this.stickers)) {
            return "";
        }
        return getNotEmptyInfoStickerIds();
    }

    public void clearInfoSticker() {
        Iterator<StickerItemModel> it = this.stickers.iterator();
        while (it.hasNext()) {
            StickerItemModel next = it.next();
            if (next.isImageSticker() || next.isLyric() || next.isNormalInfoSticker()) {
                it.remove();
            }
        }
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InfoStickerModel m824clone() {
        try {
            InfoStickerModel infoStickerModel = (InfoStickerModel) super.clone();
            ArrayList arrayList = new ArrayList();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel != null) {
                    arrayList.add(stickerItemModel.m825clone());
                }
            }
            infoStickerModel.stickers = arrayList;
            return infoStickerModel;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.mo.InfoStickerModel", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new AssertionError();
        }
    }

    public StickerItemModel getLyricStickerModel() {
        if (C410370FwG.LIZ(this.stickers)) {
            return null;
        }
        for (StickerItemModel stickerItemModel : this.stickers) {
            if (stickerItemModel != null && stickerItemModel.isLyric()) {
                return stickerItemModel;
            }
        }
        return null;
    }

    public String getNotEmptyInfoStickerIds() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (StickerItemModel stickerItemModel : this.stickers) {
            if (stickerItemModel != null && !TextUtils.isEmpty(stickerItemModel.stickerId) && stickerItemModel.type != 2) {
                if (z) {
                    z = false;
                } else {
                    sb.append(',');
                }
                sb.append(stickerItemModel.stickerId);
            }
        }
        return sb.toString();
    }

    public int getSubtitleRule() {
        if (C410370FwG.LIZ(this.stickers)) {
            return -1;
        }
        for (int i = 0; i < this.stickers.size(); i++) {
            StickerItemModel stickerItemModel = this.stickers.get(i);
            if (stickerItemModel != null && stickerItemModel.isSubtitleRule()) {
                return i;
            }
        }
        return -1;
    }

    public boolean hasAnimTimestampSticker() {
        if (C410370FwG.LIZ(this.stickers)) {
            return false;
        }
        for (StickerItemModel stickerItemModel : this.stickers) {
            if (stickerItemModel != null && stickerItemModel.isAnimTimestampSticker()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasImageSticker() {
        if (C410370FwG.LIZ(this.stickers)) {
            return false;
        }
        for (StickerItemModel stickerItemModel : this.stickers) {
            if (stickerItemModel != null && stickerItemModel.isImageSticker()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasLocalHashTagSticker() {
        if (C410370FwG.LIZ(this.stickers)) {
            return false;
        }
        for (StickerItemModel stickerItemModel : this.stickers) {
            if (stickerItemModel != null && stickerItemModel.isLocalHashTagSticker()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasLyricSticker() {
        if (C410370FwG.LIZ(this.stickers)) {
            return false;
        }
        for (StickerItemModel stickerItemModel : this.stickers) {
            if (stickerItemModel != null && stickerItemModel.isLyric()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasSubtitle() {
        if (C410370FwG.LIZ(this.stickers)) {
            return false;
        }
        for (StickerItemModel stickerItemModel : this.stickers) {
            if (stickerItemModel != null && stickerItemModel.isSubtitle()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerModel@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append("{infoStickerDraftDir='");
        sb.append(this.infoStickerDraftDir);
        sb.append('\'');
        sb.append(", stickers=");
        sb.append(this.stickers);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public String getOtherEffect() throws JSONException {
        if (C410370FwG.LIZ(this.stickers)) {
            return "[]";
        }
        JSONArray jSONArray = new JSONArray();
        for (StickerItemModel stickerItemModel : this.stickers) {
            try {
                if (stickerItemModel != null && stickerItemModel.type == 10) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", stickerItemModel.stickerId);
                    jSONObject.put("type", "giphy");
                    jSONArray.put(jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.mo.InfoStickerModel", "getOtherEffect", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONArray.toString();
    }

    public void addSticker(StickerItemModel stickerItemModel) {
        this.stickers.add(stickerItemModel);
    }

    public void removeSticker(StickerItemModel stickerItemModel) {
        this.stickers.remove(stickerItemModel);
    }

    public InfoStickerModel(String str) {
        this.mColor = -1;
        this.mBgMode = 1;
        this.mAlign = 2;
        String str2 = File.separator;
        if (str.endsWith(str2)) {
            this.infoStickerDraftDir = str;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            this.infoStickerDraftDir = StringBuilderCache.release(sb);
        }
        this.stickers = new ArrayList();
    }

    public InfoStickerModel(Parcel parcel) {
        this.mColor = -1;
        this.mBgMode = 1;
        this.mAlign = 2;
        this.infoStickerDraftDir = parcel.readString();
        this.stickers = parcel.createTypedArrayList(StickerItemModel.CREATOR);
        this.mFontType = parcel.readString();
        this.mFontId = parcel.readString();
        this.mFontPath = parcel.readString();
        this.mColor = parcel.readInt();
        this.mBgMode = parcel.readInt();
        this.mAlign = parcel.readInt();
        this.mTextAudioLength = parcel.readInt();
    }

    public InfoStickerModel(InfoStickerModel infoStickerModel) {
        this.mColor = -1;
        this.mBgMode = 1;
        this.mAlign = 2;
        this.infoStickerDraftDir = infoStickerModel.infoStickerDraftDir;
        this.stickers = new ArrayList(infoStickerModel.stickers);
        this.mFontType = infoStickerModel.mFontType;
        this.mFontId = infoStickerModel.mFontId;
        this.mFontPath = infoStickerModel.mFontPath;
        this.mColor = infoStickerModel.mColor;
        this.mBgMode = infoStickerModel.mBgMode;
        this.mAlign = infoStickerModel.mAlign;
        this.mTextAudioLength = infoStickerModel.mTextAudioLength;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.infoStickerDraftDir);
        parcel.writeTypedList(this.stickers);
        parcel.writeString(this.mFontType);
        parcel.writeString(this.mFontId);
        parcel.writeString(this.mFontPath);
        parcel.writeInt(this.mColor);
        parcel.writeInt(this.mBgMode);
        parcel.writeInt(this.mAlign);
        parcel.writeInt(this.mTextAudioLength);
    }
}
