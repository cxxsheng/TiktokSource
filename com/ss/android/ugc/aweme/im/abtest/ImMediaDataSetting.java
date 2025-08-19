package com.ss.android.ugc.aweme.im.abtest;

import X.C0M6W;
import X.C0M7C;
import X.C0M7D;
import X.C0M7R;
import X.C0M7S;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_media_data_setting")
/* loaded from: classes6.dex */
public final class ImMediaDataSetting {

    @Group(isDefault = true)
    public static final C0M7R LIZ = new C0M7R(new C0M7S(50, 1000, QueryMediaType.All), new C0M7C(LivePhotoEditExperiments.DEFAULT, QueryMediaType.All, false, true), new C0M7D(1000, 100), new C0M6W(3, 512, 384, false, false, true, true, true, true, true, 1, true, 20, 12, 8, 10, true));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(183));

    public static C0M7D LIZ() {
        C0M7D c0m7dLIZ = ((C0M7R) LIZIZ.getValue()).LIZ();
        if (c0m7dLIZ == null) {
            return new C0M7D(1000, 100);
        }
        return c0m7dLIZ;
    }

    public static C0M6W LIZIZ() {
        C0M6W c0m6wLIZIZ = ((C0M7R) LIZIZ.getValue()).LIZIZ();
        if (c0m6wLIZIZ == null) {
            return new C0M6W(3, 512, 384, false, false, true, true, true, true, true, 1, true, 20, 12, 8, 10, true);
        }
        return c0m6wLIZIZ;
    }
}
