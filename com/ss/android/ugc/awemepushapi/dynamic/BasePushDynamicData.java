package com.ss.android.ugc.awemepushapi.dynamic;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes23.dex */
public class BasePushDynamicData implements Serializable {

    @SerializedName("id")
    public final Integer id = 0;

    @SerializedName("type")
    public final String type = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content = "";

    @SerializedName("position")
    public final ArrayList<Integer> position = new ArrayList<>();

    @SerializedName("box")
    public final PushDynamicRelationInfo relationInfo = new PushDynamicRelationInfo();

    @SerializedName("size")
    public final ArrayList<Integer> size = new ArrayList<>();

    @SerializedName("center")
    public final ArrayList<Boolean> isCentered = new ArrayList<>();

    @SerializedName("padding")
    public final ArrayList<Integer> padding = new ArrayList<>();

    @SerializedName("priority")
    public final Integer priority = 0;

    @SerializedName("large_font")
    public final Boolean largeFont = Boolean.FALSE;

    @SerializedName("alpha")
    public final Float alpha = Float.valueOf(1.0f);

    @SerializedName("actions")
    public final ArrayList<PushDynamicActionInfo> actions = new ArrayList<>();

    public final ArrayList<PushDynamicActionInfo> getActions() {
        return this.actions;
    }

    public final Float getAlpha() {
        return this.alpha;
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Boolean getLargeFont() {
        return this.largeFont;
    }

    public final ArrayList<Integer> getPadding() {
        return this.padding;
    }

    public final ArrayList<Integer> getPosition() {
        return this.position;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final PushDynamicRelationInfo getRelationInfo() {
        return this.relationInfo;
    }

    public final ArrayList<Integer> getSize() {
        return this.size;
    }

    public final String getType() {
        return this.type;
    }

    public final ArrayList<Boolean> isCentered() {
        return this.isCentered;
    }
}
