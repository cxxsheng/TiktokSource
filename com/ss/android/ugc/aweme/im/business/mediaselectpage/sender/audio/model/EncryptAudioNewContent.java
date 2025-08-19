package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import java.util.List;

/* loaded from: classes29.dex */
public final class EncryptAudioNewContent extends AudioContent {

    @SerializedName("skey")
    public String skey;

    @SerializedName("tkey")
    public String tkey;

    @SerializedName("expire_time")
    public long urlExpiredTs;

    public final String getSkey() {
        return this.skey;
    }

    public final String getTkey() {
        return this.tkey;
    }

    public final long getUrlExpiredTs() {
        return this.urlExpiredTs;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public EncryptAudioNewContent copyWithoutRef() {
        EncryptAudioNewContent encryptAudioNewContent = new EncryptAudioNewContent();
        encryptAudioNewContent.url = this.url;
        encryptAudioNewContent.md5 = this.md5;
        encryptAudioNewContent.duration = this.duration;
        encryptAudioNewContent.waveList = this.waveList;
        encryptAudioNewContent.tkey = this.tkey;
        encryptAudioNewContent.skey = this.skey;
        encryptAudioNewContent.urlExpiredTs = this.urlExpiredTs;
        return encryptAudioNewContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent
    public boolean isUrlModelValid() {
        IMUrlModel iMUrlModel;
        List<String> urlList;
        IMUrlModel iMUrlModel2 = this.url;
        if (iMUrlModel2 == null || iMUrlModel2.getUrlList() == null || (iMUrlModel = this.url) == null || (urlList = iMUrlModel.getUrlList()) == null || !(!urlList.isEmpty()) || this.urlExpiredTs * 1000 <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public final void setSkey(String str) {
        this.skey = str;
    }

    public final void setTkey(String str) {
        this.tkey = str;
    }

    public final void setUrlExpiredTs(long j) {
        this.urlExpiredTs = j;
    }
}
