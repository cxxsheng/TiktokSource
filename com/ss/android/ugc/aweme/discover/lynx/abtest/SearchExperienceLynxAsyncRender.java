package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_experience_lynx_async_render")
/* loaded from: classes15.dex */
public final class SearchExperienceLynxAsyncRender {

    @Group(english = "", isDefault = true, value = "配置")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(227));

    public static final class Config implements Serializable {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("max_preload_count")
        public Integer maxPreloadCount;

        public final boolean getEnable() {
            return this.enable;
        }

        public final Integer getMaxPreloadCount() {
            return this.maxPreloadCount;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setMaxPreloadCount(Integer num) {
            this.maxPreloadCount = num;
        }
    }
}
