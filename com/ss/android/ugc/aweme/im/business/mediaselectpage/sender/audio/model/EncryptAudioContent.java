package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model;

import com.bytedance.framwork.core.utils.ListUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;

/* loaded from: classes29.dex */
public class EncryptAudioContent extends AudioContent {

    @SerializedName("url")
    public List<String> array;

    @SerializedName("skey")
    public String skey;

    @SerializedName("tkey")
    public String tkey;

    @SerializedName("url_expired_ts")
    public long urlExpiredTs;

    public List<String> getArray() {
        return this.array;
    }

    public String getSkey() {
        return this.skey;
    }

    public String getTkey() {
        return this.tkey;
    }

    public long getUrlExpiredTs() {
        return this.urlExpiredTs;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public /* bridge */ /* synthetic */ BaseContent copyWithoutRef() {
        return copyWithoutRef();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public AudioContent copyWithoutRef() {
        new EncryptAudioContent();
        return super.copyWithoutRef();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent
    public UrlModel getUrl() {
        if (ListUtils.isEmpty(this.array)) {
            return super.getUrl();
        }
        UrlModel url = super.getUrl();
        if (url == null) {
            url = new EncryptUrlModel();
        }
        url.setUrlList(this.array);
        return url;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent
    public boolean isUrlModelValid() {
        IMUrlModel iMUrlModel = this.url;
        if (iMUrlModel != null && iMUrlModel.getUrlList() != null && !this.url.getUrlList().isEmpty() && getUrlExpiredTs() * 1000 > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public void setArray(List<String> list) {
        this.array = list;
    }

    public void setSkey(String str) {
        this.skey = str;
    }

    public void setTkey(String str) {
        this.tkey = str;
    }
}
