package com.ss.android.ugc.aweme.profile.experiment;

import X.C19510211Er;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class ProfilePostTabTaskCardConfig implements Serializable {
    public static final C19510211Er TaskStyle = new Object() { // from class: X.11Er
    };

    @SerializedName("task_card_style")
    public final int taskCardStyle;

    @SerializedName("name_card_config")
    public final CardTitleConfig nameCardConfig = new CardTitleConfig();

    @SerializedName("avatar_card_config")
    public final CardTitleConfig avatarCardConfig = new CardTitleConfig();

    public final CardTitleConfig getAvatarCardConfig() {
        return this.avatarCardConfig;
    }

    public final CardTitleConfig getNameCardConfig() {
        return this.nameCardConfig;
    }

    public final int getTaskCardStyle() {
        return this.taskCardStyle;
    }
}
