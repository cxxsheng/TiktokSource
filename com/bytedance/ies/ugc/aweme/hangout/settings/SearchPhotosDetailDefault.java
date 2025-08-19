package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aweme.hangout.settings.SearchPhotosDetailConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("AWEPhotosDetailSearchDefault")
/* loaded from: classes42.dex */
public final class SearchPhotosDetailDefault {

    @Group(isDefault = true, value = "线上")
    public static final Config LIZ = new Config(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(25));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(24));

    public static final class Config {

        @SerializedName("mini_page_top_search_icon")
        public final SearchPhotosDetailConfig.Icon miniPageTopIcon;

        public final SearchPhotosDetailConfig.Icon getMiniPageTopIcon() {
            return this.miniPageTopIcon;
        }

        public Config() {
            this(null);
        }

        public Config(SearchPhotosDetailConfig.Icon icon) {
            this.miniPageTopIcon = icon;
        }
    }
}
