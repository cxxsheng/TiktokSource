package com.ss.android.ugc.aweme.location.permission.guide;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("location_system_float_guide_black_list_setting")
/* loaded from: classes36.dex */
public final class BlackListSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final BlackList LIZ = new BlackList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(632));

    /* loaded from: classes25.dex */
    public static final class BlackList {

        @SerializedName("brand_list")
        public final List<String> brandList;

        @SerializedName("model_list")
        public final List<String> modelList;

        @SerializedName("system_list")
        public final List<String> systemList;

        public final List<String> getBrandList() {
            return this.brandList;
        }

        public final List<String> getModelList() {
            return this.modelList;
        }

        public final List<String> getSystemList() {
            return this.systemList;
        }
    }
}
