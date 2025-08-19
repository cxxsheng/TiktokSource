package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C2045907t8;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("im_notice_no_hint_extra")
/* loaded from: classes45.dex */
public final class IMRemindOpenPushTipHintSetting {

    @Group(isDefault = true, value = "隐藏提醒")
    public static final C2045907t8 LIZ = new Object() { // from class: X.07t8

        @SerializedName("no_hint_config")
        public Map<String, ? extends List<Integer>> LIZ = MapsKt__MapsKt.emptyMap();

        public final Map<String, List<Integer>> LIZ() {
            return this.LIZ;
        }
    };
    public static final Lazy LIZIZ;
    public static final Map<String, List<Integer>> LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.07t8] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(577));
        LIZIZ = lazy;
        Map<String, List<Integer>> mapLIZ = ((C2045907t8) lazy.getValue()).LIZ();
        if (mapLIZ == null) {
            mapLIZ = MapsKt__MapsKt.emptyMap();
        }
        LIZJ = mapLIZ;
    }
}
