package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("search_miui_widget_update_config")
/* loaded from: classes19.dex */
public final class SearchMiuiWidgetUpdateExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(419));

    public static final class Config implements Serializable {

        @SerializedName("update_interval")
        public long updateInterval = 600000;

        @SerializedName("enable_update_by_clicked")
        public boolean enableUpdateByClicked = true;

        public final boolean getEnableUpdateByClicked() {
            return this.enableUpdateByClicked;
        }

        public final long getUpdateInterval() {
            return this.updateInterval;
        }

        public final void setEnableUpdateByClicked(boolean z) {
            this.enableUpdateByClicked = z;
        }

        public final void setUpdateInterval(long j) {
            this.updateInterval = j;
        }
    }
}
