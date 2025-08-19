package com.ss.android.ugc.aweme.commercialize.xigua;

import X.C02TQ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;

@SettingsKey("aweme_to_xigua")
/* loaded from: classes26.dex */
public final class AwemeToXiguaSettings {

    @Group(isDefault = true, value = "配置集合")
    public static final CommonConfig LIZ = new CommonConfig();

    public static final class CommonConfig {

        @SerializedName("inject_xg_lynx_video_enabled")
        public boolean injectXgLynxVideoEnabled = true;

        @SerializedName("xig_anchor_interactive_opt_enabled")
        public boolean interactiveOptEnabled;

        public Class getGsonSetClass() {
            return CommonConfig.class;
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1075742601) {
                if (str.equals("inject_xg_lynx_video_enabled")) {
                    this.injectXgLynxVideoEnabled = C02TQ.LIZ(obj);
                }
            } else if (iHashCode == -257053161 && str.equals("xig_anchor_interactive_opt_enabled")) {
                this.interactiveOptEnabled = C02TQ.LIZ(obj);
            }
        }

        public final boolean getInjectXgLynxVideoEnabled() {
            return this.injectXgLynxVideoEnabled;
        }

        public final boolean getInteractiveOptEnabled() {
            return this.interactiveOptEnabled;
        }

        public final void setInjectXgLynxVideoEnabled(boolean z) {
            this.injectXgLynxVideoEnabled = z;
        }

        public final void setInteractiveOptEnabled(boolean z) {
            this.interactiveOptEnabled = z;
        }
    }
}
