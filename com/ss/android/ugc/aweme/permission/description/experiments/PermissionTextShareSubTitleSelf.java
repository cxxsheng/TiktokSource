package com.ss.android.ugc.aweme.permission.description.experiments;

import X.AnonymousClass1164;
import X.C3301019s;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("privacy_text_share_sub_title_me")
/* loaded from: classes.dex */
public final class PermissionTextShareSubTitleSelf {

    @Group
    public static final Map<String, String> LIZ;
    public static final Lazy LIZIZ;

    static {
        String str;
        Pair[] pairArr = new Pair[2];
        if (!PermissionTextMutualFollowUpdate.LIZ()) {
            str = "仅你的互关朋友才能查看本视频";
        } else {
            str = "仅与你互相关注的人才能查看本视频";
        }
        pairArr[0] = TuplesKt.to("2", str);
        pairArr[1] = TuplesKt.to("163", "仅你的朋友才能查看本视频");
        LIZ = MapsKt__MapsKt.mapOf(pairArr);
        LIZIZ = LazyKt__LazyJVMKt.lazy((PermissionTextShareSubTitleSelf$titleValue$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextShareSubTitleSelf$titleValue$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                try {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    Map<String, String> map = PermissionTextShareSubTitleSelf.LIZ;
                    Map<String, ? extends String> map2 = (Map) settingsManager.getValueSafely("privacy_text_share_sub_title_me", Map.class, map);
                    if (map2 == null) {
                        Map<String, String> map3 = PermissionTextShareSubTitleSelf.LIZ;
                        return map;
                    }
                    return map2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.per.description.exp4.PermissionTextShareSubTitleSelf$titleValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Map<String, String> map4 = PermissionTextShareSubTitleSelf.LIZ;
                    return PermissionTextShareSubTitleSelf.LIZ;
                }
            }
        });
    }

    public static boolean LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (C3301019s.LIZ() && AnonymousClass1164.LIZIZ.LJIILJJIL() && num.intValue() == 163) {
                return true;
            }
            return false;
        }
        return false;
    }
}
