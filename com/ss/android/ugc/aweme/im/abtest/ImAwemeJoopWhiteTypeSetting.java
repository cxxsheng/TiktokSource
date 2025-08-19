package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_aweme_joop_setting")
/* loaded from: classes.dex */
public final class ImAwemeJoopWhiteTypeSetting {

    @Group(isDefault = true, value = "跳转优化白名单")
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(8, 105);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImAwemeJoopWhiteTypeSetting$whiteList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImAwemeJoopWhiteTypeSetting$whiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<Integer> arrayList = ImAwemeJoopWhiteTypeSetting.LIZ;
                List<? extends Integer> list = (List) settingsManager.getValueSafely("im_aweme_joop_setting", ArrayList.class, arrayList);
                if (list != null) {
                    return list;
                }
                return arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ImAwemeJoopWhiteTypeSetting$whiteList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    });
}
