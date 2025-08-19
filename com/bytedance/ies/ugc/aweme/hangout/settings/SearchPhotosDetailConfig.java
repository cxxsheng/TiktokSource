package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aweme.hangout.bean.LSearchCommParam;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("AWEPhotosDetailSearchConfig")
/* loaded from: classes42.dex */
public final class SearchPhotosDetailConfig {

    @Group(isDefault = true, value = "线上")
    public static final Config LIZ = new Config(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(23));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(22));

    public static final class Config {

        @SerializedName("mini_page_top_search_icon")
        public final Map<String, Icon> miniPageTopIcon;

        public final Map<String, Icon> getMiniPageTopIcon() {
            return this.miniPageTopIcon;
        }

        public Config() {
            this(null);
        }

        public Config(Map<String, Icon> map) {
            this.miniPageTopIcon = map;
        }
    }

    public static final class Icon extends LSearchCommParam {
        public Icon() {
            this(false, false);
        }

        public Icon(boolean z, boolean z2) {
            super(z, z2);
        }
    }
}
