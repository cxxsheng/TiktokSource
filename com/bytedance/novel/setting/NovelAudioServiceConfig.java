package com.bytedance.novel.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class NovelAudioServiceConfig {

    @SerializedName("enable_auto_create_channel_id")
    public final boolean LIZ;

    @SerializedName("disable_start_foreground_if_no_permission")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NovelAudioServiceConfig) {
            return CheckNpe.checkEqual(((NovelAudioServiceConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NovelAudioServiceConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public NovelAudioServiceConfig() {
        this(true, false);
    }

    public NovelAudioServiceConfig(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
