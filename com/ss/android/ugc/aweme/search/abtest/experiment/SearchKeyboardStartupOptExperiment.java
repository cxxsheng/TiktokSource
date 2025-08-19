package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_keyboard_startup_optimize")
/* loaded from: classes20.dex */
public final class SearchKeyboardStartupOptExperiment {
    public static final SearchKeyboardStartupOptExperiment INSTANCE = new SearchKeyboardStartupOptExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(538));

    public static final class Config implements Serializable {

        @SerializedName("enable_keyboard_task_optimize")
        public boolean enableKeyboardTaskOptimize = true;

        @SerializedName("enable_soft_input_mode")
        public boolean enableSoftInputMode;

        public final boolean getEnableKeyboardTaskOptimize() {
            return this.enableKeyboardTaskOptimize;
        }

        public final boolean getEnableSoftInputMode() {
            return this.enableSoftInputMode;
        }

        public final void setEnableKeyboardTaskOptimize(boolean z) {
            this.enableKeyboardTaskOptimize = z;
        }

        public final void setEnableSoftInputMode(boolean z) {
            this.enableSoftInputMode = z;
        }
    }

    @JvmStatic
    public static final Config getConfig() {
        INSTANCE.getClass();
        return (Config) LIZ.getValue();
    }

    public final boolean enable() {
        if (LIZ.getValue() != null) {
            return true;
        }
        return false;
    }
}
