package com.bytedance.ies.bullet.base.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes26.dex */
public final class ForestSettingsConfig {

    @SerializedName("disallow_list_web")
    public List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("disallow_list_lynx")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("allow_list_web")
    public List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("allow_list_lynx")
    public List<String> LIZLLL = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("enable_session")
    public Boolean enableSession = Boolean.TRUE;

    @SerializedName("buffer_mode")
    public String LJ = LiveAudienceAvatarConfig.DEFAULT;

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.enableSession;
    }

    public final void setEnableSession(Boolean bool) {
        this.enableSession = bool;
    }
}
