package com.ss.android.ugc.aweme.search.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TranscodeExtra implements Serializable {

    @SerializedName("enable_auto_transcoding")
    public final int enableAutoTranscoding;

    @SerializedName("enable_generate_transcoding")
    public final int enableGenerateTranscoding;

    @SerializedName("enable_transcoding_main_switch")
    public final int enableTranscodingMainSwitch;

    @SerializedName("need_auto_transcoding")
    public final int needAutoTranscoding;

    @SerializedName("need_novel_transcoding")
    public final int needNovelTranscoding;

    public final int getEnableAutoTranscoding() {
        return this.enableAutoTranscoding;
    }

    public final int getEnableGenerateTranscoding() {
        return this.enableGenerateTranscoding;
    }

    public final int getEnableTranscodingMainSwitch() {
        return this.enableTranscodingMainSwitch;
    }

    public final int getNeedAutoTranscoding() {
        return this.needAutoTranscoding;
    }

    public final int getNeedNovelTranscoding() {
        return this.needNovelTranscoding;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
