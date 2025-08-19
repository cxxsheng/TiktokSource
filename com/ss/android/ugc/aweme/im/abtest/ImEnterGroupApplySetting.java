package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_enter_group_apply_setting")
/* loaded from: classes6.dex */
public final class ImEnterGroupApplySetting {

    @Group(isDefault = true)
    public static final Config LIZ;
    public static final Lazy LIZIZ;

    public static final class Config implements Serializable {

        @SerializedName("multiple_choice_count")
        public int multipleChoiceCount = 50;

        @SerializedName("fetch_apply_page_count")
        public int fetchApplyPageCount = 50;

        public final int getFetchApplyPageCount() {
            return this.fetchApplyPageCount;
        }

        public final int getMultipleChoiceCount() {
            return this.multipleChoiceCount;
        }

        public final void setFetchApplyPageCount(int i) {
            this.fetchApplyPageCount = i;
        }

        public final void setMultipleChoiceCount(int i) {
            this.multipleChoiceCount = i;
        }
    }

    static {
        Config config = new Config();
        config.setMultipleChoiceCount(50);
        config.setFetchApplyPageCount(50);
        LIZ = config;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(179));
    }
}
