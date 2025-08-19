package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1712290uYC;
import X.C1740710vI2;
import X.C1754270vdu;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes29.dex */
public class AudioContent extends BaseContent implements Parcelable {
    public static final Parcelable.Creator<AudioContent> CREATOR = new Parcelable.Creator<AudioContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioContent[] newArray(int i) {
            return new AudioContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioContent createFromParcel(Parcel parcel) {
            return new AudioContent(parcel);
        }
    };
    public static String voiceHint = "";

    @SerializedName("audio_content_type")
    public String audioContentType;

    @SerializedName("duration")
    public long duration;

    @SerializedName("md5")
    public String md5;

    @SerializedName("resource_url")
    public IMUrlModel url;

    @SerializedName("voice_wave")
    public List<Float> waveList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AudioContent() {
    }

    public String getAudioContentType() {
        return this.audioContentType;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getMd5() {
        return this.md5;
    }

    public UrlModel getUrl() {
        return this.url;
    }

    public List<Float> getWaveList() {
        return this.waveList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        return voiceHint;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (ContentParseSetting.LIZJ().LIZ() + ContentParseSetting.LIZ());
    }

    public boolean isAINewVoice() {
        if (this.type == 1701) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public AudioContent copyWithoutRef() {
        AudioContent audioContent = new AudioContent();
        audioContent.url = this.url;
        audioContent.md5 = this.md5;
        audioContent.duration = this.duration;
        audioContent.waveList = this.waveList;
        audioContent.audioContentType = this.audioContentType;
        return audioContent;
    }

    public boolean isUrlModelValid() {
        IMUrlModel iMUrlModel = this.url;
        if (iMUrlModel != null && iMUrlModel.getUrlList() != null && !this.url.getUrlList().isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        Context contextLIZJ;
        if (TextUtils.isEmpty(voiceHint) && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            voiceHint = contextLIZJ.getString(R.string.__res_0x7f114980);
        }
    }

    public void setAudioContentType(String str) {
        this.audioContentType = str;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setWaveList(List<Float> list) {
        this.waveList = list;
    }

    public void setUrl(UrlModel urlModel) {
        this.url = new IMUrlModel(urlModel);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        return C1754270vdu.LIZIZ().LJJIIZ(message);
    }

    private String getDurationString(String str) {
        long j = this.duration;
        if (j > 0 && j < 1000) {
            j = 1000;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j / 1000);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public AudioContent(Parcel parcel) {
        super(parcel);
        this.url = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.md5 = parcel.readString();
        this.duration = parcel.readLong();
        if (this.waveList == null) {
            this.waveList = new ArrayList();
        }
        parcel.readList(this.waveList, Float.class.getClassLoader());
        this.audioContentType = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        writeBaseToParcel(parcel, i);
        parcel.writeParcelable(this.url, i);
        parcel.writeString(this.md5);
        parcel.writeLong(this.duration);
        parcel.writeList(this.waveList);
        parcel.writeString(this.audioContentType);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (C1712290uYC.LIZ(this, Long.valueOf(this.createdAt)) && z) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114483);
            this.msgHint = string;
            return string;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getMsgHint());
            sb.append(" ");
            sb.append(getDurationString("\""));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getMsgHint());
        sb2.append(" ");
        sb2.append(getDurationString("\""));
        return StringBuilderCache.release(sb2);
    }
}
