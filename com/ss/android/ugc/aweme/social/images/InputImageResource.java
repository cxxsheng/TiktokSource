package com.ss.android.ugc.aweme.social.images;

import X.C432550Gqw;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public final class InputImageResource {
    public static final C432550Gqw Companion = new Object() { // from class: X.0Gqw
    };

    @SerializedName("mention_user")
    public List<String> mentionUser;
    public int type;
    public String url;

    public final List<String> getMentionUser() {
        return this.mentionUser;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setMentionUser(List<String> list) {
        this.mentionUser = list;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
