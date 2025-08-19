package com.ss.android.ugc.aweme.discover.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

/* loaded from: classes20.dex */
public class SearchSugEntity {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public Map<String, String> extraParam;
    public boolean isMobShow;

    @SerializedName("pos")
    public List<Position> position;

    @SerializedName("extra_info")
    public SugExtraInfo sugExtraInfo;

    @SerializedName("sug_type")
    public String sugType;

    @SerializedName("word_record")
    public Word word;

    public final String LIZ() {
        return this.content;
    }

    public final Map<String, String> LIZIZ() {
        return this.extraParam;
    }

    public final List<Position> LIZLLL() {
        return this.position;
    }

    public final SugExtraInfo LJ() {
        return this.sugExtraInfo;
    }

    public final String LJFF() {
        return this.sugType;
    }

    public final Word LJI() {
        return this.word;
    }

    public final boolean LJIIIIZZ() {
        return this.isMobShow;
    }

    public final void LJIILL() {
        this.sugType = "sug_phone_number_hint";
    }

    public final String LIZJ() {
        if (TextUtils.equals(this.sugType, "newHistory")) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final boolean LJII() {
        return TextUtils.equals(this.sugType, "newHistory");
    }

    public final int LJIIIZ() {
        SugExtraInfo sugExtraInfo = this.sugExtraInfo;
        if (sugExtraInfo == null) {
            return 0;
        }
        return sugExtraInfo.getRichSugType();
    }

    public final void LJIIJ(String str) {
        this.content = str;
    }

    public final void LJIIJJI(Map<String, String> map) {
        this.extraParam = map;
    }

    public final void LJIIL(boolean z) {
        this.isMobShow = z;
    }

    public final void LJIILIIL(List<Position> list) {
        this.position = list;
    }

    public final void LJIILJJIL(SugExtraInfo sugExtraInfo) {
        this.sugExtraInfo = sugExtraInfo;
    }
}
