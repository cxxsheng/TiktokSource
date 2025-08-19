package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_dynamic_tab_delay_idle")
/* loaded from: classes20.dex */
public final class DynamicTabDelayIdleExp {

    @Group(isDefault = true, value = "不开启")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(258));

    public static final class Config implements Serializable {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("max_delay")
        public long maxDelay = -1;

        public final boolean getEnable() {
            return this.enable;
        }

        public final long getMaxDelay() {
            return this.maxDelay;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setMaxDelay(long j) {
            this.maxDelay = j;
        }
    }
}
