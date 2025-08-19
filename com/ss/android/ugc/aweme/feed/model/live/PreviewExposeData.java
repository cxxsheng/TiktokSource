package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class PreviewExposeData implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreviewExposeData> CREATOR = new C445510HSg(PreviewExposeData.class);
    public static final Companion Companion = new Companion();

    @SerializedName("chat_msgs")
    public List<PreviewChatMessage> chatMessages;

    @SerializedName("force_insertion")
    public List<PreviewMeta> forceInsertion;
    public boolean isShowMoreTime;

    @SerializedName("message_scroll_after_ms")
    public long messageScrollAfterMs;

    @SerializedName("message_scroll_interval_ms")
    public long messageScrollIntervalMs;

    @SerializedName("metas")
    public List<PreviewMeta> metas;

    @SerializedName("need_realtime")
    public boolean needRealtime;

    @SerializedName("preview_extend_area")
    public PreviewExtendArea previewExtend;

    @SerializedName("preview_guide")
    public PreviewGuide previewGuide;

    @SerializedName("preview_intro")
    public String previewIntro;

    @SerializedName("scroll_after_ms")
    public long scrollAfterMs;

    @SerializedName("show_name_abbreviation")
    public int showNameAbberviation;

    @SerializedName("show_uv_pv")
    public int showUvPv;

    @SerializedName("style")
    public int style;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.style);
        parcel.writeParcelable(this.previewGuide, i);
        parcel.writeTypedList(this.metas);
        parcel.writeTypedList(this.chatMessages);
        parcel.writeTypedList(this.forceInsertion);
        parcel.writeLong(this.scrollAfterMs);
        parcel.writeLong(this.messageScrollAfterMs);
        parcel.writeLong(this.messageScrollIntervalMs);
        parcel.writeByte(this.needRealtime ? (byte) 1 : (byte) 0);
        parcel.writeString(this.previewIntro);
        parcel.writeParcelable(this.previewExtend, i);
        parcel.writeByte(this.isShowMoreTime ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showUvPv);
        parcel.writeInt(this.showNameAbberviation);
    }

    public PreviewExposeData() {
    }

    public final List<PreviewChatMessage> getChatMessages() {
        return this.chatMessages;
    }

    public final List<PreviewMeta> getForceInsertion() {
        return this.forceInsertion;
    }

    public final long getMessageScrollAfterMs() {
        return this.messageScrollAfterMs;
    }

    public final long getMessageScrollIntervalMs() {
        return this.messageScrollIntervalMs;
    }

    public final List<PreviewMeta> getMetas() {
        return this.metas;
    }

    public final boolean getNeedRealtime() {
        return this.needRealtime;
    }

    public final PreviewExtendArea getPreviewExtend() {
        return this.previewExtend;
    }

    public final PreviewGuide getPreviewGuide() {
        return this.previewGuide;
    }

    public final String getPreviewIntro() {
        return this.previewIntro;
    }

    public final long getScrollAfterMs() {
        return this.scrollAfterMs;
    }

    public final int getShowNameAbberviation() {
        return this.showNameAbberviation;
    }

    public final int getShowUvPv() {
        return this.showUvPv;
    }

    public final int getStyle() {
        return this.style;
    }

    public final boolean isShowMoreTime() {
        return this.isShowMoreTime;
    }

    public final void setChatMessages(List<PreviewChatMessage> list) {
        this.chatMessages = list;
    }

    public final void setForceInsertion(List<PreviewMeta> list) {
        this.forceInsertion = list;
    }

    public final void setMessageScrollAfterMs(long j) {
        this.messageScrollAfterMs = j;
    }

    public final void setMessageScrollIntervalMs(long j) {
        this.messageScrollIntervalMs = j;
    }

    public final void setMetas(List<PreviewMeta> list) {
        this.metas = list;
    }

    public final void setNeedRealtime(boolean z) {
        this.needRealtime = z;
    }

    public final void setPreviewExtend(PreviewExtendArea previewExtendArea) {
        this.previewExtend = previewExtendArea;
    }

    public final void setPreviewGuide(PreviewGuide previewGuide) {
        this.previewGuide = previewGuide;
    }

    public final void setPreviewIntro(String str) {
        this.previewIntro = str;
    }

    public final void setScrollAfterMs(long j) {
        this.scrollAfterMs = j;
    }

    public final void setShowMoreTime(boolean z) {
        this.isShowMoreTime = z;
    }

    public final void setShowNameAbberviation(int i) {
        this.showNameAbberviation = i;
    }

    public final void setShowUvPv(int i) {
        this.showUvPv = i;
    }

    public final void setStyle(int i) {
        this.style = i;
    }

    public PreviewExposeData(Parcel parcel) {
        boolean z;
        this.style = parcel.readInt();
        this.previewGuide = (PreviewGuide) parcel.readParcelable(PreviewGuide.class.getClassLoader());
        Parcelable.Creator<PreviewMeta> creator = PreviewMeta.CREATOR;
        this.metas = parcel.createTypedArrayList(creator);
        this.chatMessages = parcel.createTypedArrayList(PreviewChatMessage.CREATOR);
        this.forceInsertion = parcel.createTypedArrayList(creator);
        this.scrollAfterMs = parcel.readLong();
        this.messageScrollAfterMs = parcel.readLong();
        this.messageScrollIntervalMs = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needRealtime = z;
        this.previewIntro = parcel.readString();
        this.previewExtend = (PreviewExtendArea) parcel.readParcelable(PreviewExtendArea.class.getClassLoader());
        this.isShowMoreTime = parcel.readByte() != 0;
        this.showUvPv = parcel.readInt();
        this.showNameAbberviation = parcel.readInt();
    }
}
