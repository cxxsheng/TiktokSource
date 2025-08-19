package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.AuthorModel;
import com.ss.ugc.effectplatform.model.AuthorThumbModel;
import com.ss.ugc.effectplatform.model.InspirationFeedEffectModel;
import com.ss.ugc.effectplatform.model.InspirationModel;
import com.ss.ugc.effectplatform.model.MaterialModel;
import com.ss.ugc.effectplatform.model.VideoModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspirationFeedEffectsResponse extends AbstractC2317351FgY<List<? extends Effect>> implements Serializable {
    public ArrayList<Effect> effectList;
    public int has_more;
    public List<InspirationFeedEffectModel> inspiration_awemes;
    public String message;
    public int status_code;

    private final ArrayList<Effect> component5() {
        return this.effectList;
    }

    public final InspirationFeedEffectsResponse copy(List<InspirationFeedEffectModel> list, String str, int i, int i2, ArrayList<Effect> arrayList) {
        return new InspirationFeedEffectsResponse(list, str, i, i2, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspirationFeedEffectsResponse)) {
            return false;
        }
        InspirationFeedEffectsResponse inspirationFeedEffectsResponse = (InspirationFeedEffectsResponse) obj;
        return Intrinsics.areEqual(this.inspiration_awemes, inspirationFeedEffectsResponse.inspiration_awemes) && Intrinsics.areEqual(this.message, inspirationFeedEffectsResponse.message) && this.status_code == inspirationFeedEffectsResponse.status_code && this.has_more == inspirationFeedEffectsResponse.has_more && Intrinsics.areEqual(this.effectList, inspirationFeedEffectsResponse.effectList);
    }

    public int hashCode() {
        List<InspirationFeedEffectModel> list = this.inspiration_awemes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status_code) * 31) + this.has_more) * 31;
        ArrayList<Effect> arrayList = this.effectList;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspirationFeedEffectsResponse(inspiration_awemes=");
        sb.append(this.inspiration_awemes);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", effectList=");
        sb.append(this.effectList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHas_more() {
        return this.has_more;
    }

    public final List<InspirationFeedEffectModel> getInspiration_awemes() {
        return this.inspiration_awemes;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public InspirationFeedEffectsResponse() {
        this(null, null, 0, 0, null);
    }

    @Override // X.AbstractC2317351FgY
    public List<? extends Effect> getResponseData() {
        String nickname;
        AuthorThumbModel avatar_thumb;
        long jLongValue;
        VideoModel video;
        UrlModel play_addr;
        AuthorModel author;
        AuthorModel author2;
        ArrayList<Effect> arrayList = this.effectList;
        if (arrayList != null && !arrayList.isEmpty()) {
            return this.effectList;
        }
        this.effectList = new ArrayList<>();
        List<InspirationFeedEffectModel> list = this.inspiration_awemes;
        if (list != null) {
            for (InspirationFeedEffectModel inspirationFeedEffectModel : list) {
                List<MaterialModel> materials = inspirationFeedEffectModel.getMaterials();
                if (materials != null) {
                    for (MaterialModel materialModel : materials) {
                        Effect sticker_data = materialModel.getSticker_data();
                        if (sticker_data != null) {
                            InspirationModel aweme = inspirationFeedEffectModel.getAweme();
                            List<String> url_list = null;
                            if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                                nickname = author2.getNickname();
                            } else {
                                nickname = null;
                            }
                            sticker_data.setNickname(nickname);
                            InspirationModel aweme2 = inspirationFeedEffectModel.getAweme();
                            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                                avatar_thumb = author.getAvatar_thumb();
                            } else {
                                avatar_thumb = null;
                            }
                            sticker_data.setAvatar_thumb(avatar_thumb);
                            Long use_count = materialModel.getUse_count();
                            if (use_count == null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = use_count.longValue();
                            }
                            sticker_data.setUse_number(jLongValue);
                            InspirationModel aweme3 = inspirationFeedEffectModel.getAweme();
                            if (aweme3 != null && (video = aweme3.getVideo()) != null && (play_addr = video.getPlay_addr()) != null) {
                                url_list = play_addr.getUrl_list();
                            }
                            sticker_data.setVideoPlayURLs(url_list);
                            ArrayList<Effect> arrayList2 = this.effectList;
                            if (arrayList2 != null) {
                                arrayList2.add(sticker_data);
                            }
                        }
                    }
                }
            }
        }
        return this.effectList;
    }

    public final void setHas_more(int i) {
        this.has_more = i;
    }

    public final void setInspiration_awemes(List<InspirationFeedEffectModel> list) {
        this.inspiration_awemes = list;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public InspirationFeedEffectsResponse(List<InspirationFeedEffectModel> list, String str, int i, int i2, ArrayList<Effect> arrayList) {
        this.inspiration_awemes = list;
        this.message = str;
        this.status_code = i;
        this.has_more = i2;
        this.effectList = arrayList;
    }
}
