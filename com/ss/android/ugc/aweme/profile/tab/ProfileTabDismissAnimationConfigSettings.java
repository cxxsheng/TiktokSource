package com.ss.android.ugc.aweme.profile.tab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("profile_tab_dismiss_animation_config")
/* loaded from: classes33.dex */
public final class ProfileTabDismissAnimationConfigSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final DismissAnimationConfig LIZ = new DismissAnimationConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(585));

    public static final class DismissAnimationConfig implements Serializable {

        @SerializedName("is_anim_enable")
        public final boolean isAnimEnable = true;

        @SerializedName("is_pad_fix_enable")
        public final boolean isPadFixEnable = true;

        @SerializedName("back_delay_time")
        public final int backDelayTime = 600;

        public final int getBackDelayTime() {
            return this.backDelayTime;
        }

        public final boolean isAnimEnable() {
            return this.isAnimEnable;
        }

        public final boolean isPadFixEnable() {
            return this.isPadFixEnable;
        }
    }
}
