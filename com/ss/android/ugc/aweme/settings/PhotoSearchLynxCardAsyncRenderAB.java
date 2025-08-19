package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("enable_ecom_search_goods_image_lynx_async_render_android")
/* loaded from: classes20.dex */
public final class PhotoSearchLynxCardAsyncRenderAB {
    public static final PhotoSearchLynxCardAsyncRenderAB INSTANCE = new PhotoSearchLynxCardAsyncRenderAB();

    @Group(isDefault = true, value = "默认配置")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(980));

    public static final class Config implements Serializable {

        @SerializedName("enable")
        public int enable;

        @SerializedName("max_preload_count")
        public Integer maxPreloadCount;

        public final int getEnable() {
            return this.enable;
        }

        public final Integer getMaxPreloadCount() {
            return this.maxPreloadCount;
        }

        public final void setEnable(int i) {
            this.enable = i;
        }

        public final void setMaxPreloadCount(Integer num) {
            this.maxPreloadCount = num;
        }
    }

    public final Integer maxPreloadCount() {
        return ((Config) LIZIZ.getValue()).getMaxPreloadCount();
    }

    public final boolean enable() {
        if (((Config) LIZIZ.getValue()).getEnable() == 1) {
            return true;
        }
        return false;
    }
}
