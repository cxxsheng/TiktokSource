package com.bytedance.ies.popviewmanager.debug;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes35.dex */
public final class PopViewRegistryInfo {

    @SerializedName("business")
    public final String business;

    @SerializedName("condition")
    public final String condition;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("id")
    public final String id;

    @SerializedName("owner")
    public final String owner;

    @SerializedName("priority")
    public final int priority;

    @SerializedName("trigger")
    public final String trigger;

    @SerializedName("triggerDescription")
    public final String triggerDescription;

    public final String getBusiness() {
        return this.business;
    }

    public final String getCondition() {
        return this.condition;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getTrigger() {
        return this.trigger;
    }

    public final String getTriggerDescription() {
        return this.triggerDescription;
    }

    public PopViewRegistryInfo() {
        this(0, null, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            priority = ");
        sb.append(this.priority);
        sb.append("\n            id = ");
        sb.append(this.id);
        sb.append("\n            trigger = ");
        sb.append(this.trigger);
        sb.append("\n            condition = ");
        sb.append(this.condition);
        sb.append("\n            owner = ");
        sb.append(this.owner);
        sb.append("\n            business = ");
        sb.append(this.business);
        sb.append("\n            description = ");
        sb.append(this.description);
        sb.append("\n            triggerDescription = ");
        sb.append(this.triggerDescription);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public PopViewRegistryInfo(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.priority = i;
        this.id = str;
        this.trigger = str2;
        this.condition = str3;
        this.owner = str4;
        this.business = str5;
        this.description = str6;
        this.triggerDescription = str7;
    }
}
