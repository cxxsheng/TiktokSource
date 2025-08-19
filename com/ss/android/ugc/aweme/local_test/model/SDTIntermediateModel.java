package com.ss.android.ugc.aweme.local_test.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SDTIntermediateModel {
    public static final Companion Companion = new Companion();

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("id")
    public final String id;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public static final class Companion {
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public SDTIntermediateModel() {
        this("", "", false, "");
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schema = str;
    }

    public SDTIntermediateModel(String id, String title, boolean z, String schema) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.id = id;
        this.title = title;
        this.enable = z;
        this.schema = schema;
    }
}
