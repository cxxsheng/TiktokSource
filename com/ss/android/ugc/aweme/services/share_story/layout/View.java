package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes11.dex */
public abstract class View implements Parcelable, Serializable {

    @SerializedName("constraints")
    public Constraints constraints;

    @SerializedName("id")
    public String id;

    @SerializedName("style")
    public Style style;

    public abstract String getType();

    public final Constraints getConstraints() {
        return this.constraints;
    }

    public final String getId() {
        return this.id;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final void setConstraints(Constraints constraints) {
        this.constraints = constraints;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }
}
