package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("search_live_lynx_async_render")
/* loaded from: classes44.dex */
public final class SearchLiveLynxAsyncRender {

    @Group(english = "", isDefault = true, value = "配置")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(91));

    public static final class Config implements Serializable {

        @SerializedName("enable")
        public boolean enable;

        public final boolean getEnable() {
            return this.enable;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }
    }

    @JvmStatic
    public static final boolean LIZ() {
        return ((Config) LIZIZ.getValue()).getEnable();
    }
}
