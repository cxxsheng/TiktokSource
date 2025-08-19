package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class FormItem implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("key")
    public final String key;

    @SerializedName("options")
    public final List<Option> options;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }

    public final List<Option> getOptions() {
        return this.options;
    }

    public final String getTitle() {
        return this.title;
    }
}
