package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_crafts_tag_black_list")
/* loaded from: classes.dex */
public final class ProfileSocialTagCraftsBlackListSettings {

    @Group(isDefault = true, value = "默认放开社交标签")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ProfileSocialTagCraftsBlackListSettings$blackList$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.profile.settings.ProfileSocialTagCraftsBlackListSettings$blackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<String> arrayList = ProfileSocialTagCraftsBlackListSettings.LIZ;
                ArrayList<String> arrayList2 = (ArrayList) settingsManager.getValueSafely("profile_crafts_tag_black_list", ArrayList.class, arrayList);
                if (arrayList2 == null) {
                    ArrayList<String> arrayList3 = ProfileSocialTagCraftsBlackListSettings.LIZ;
                    return arrayList;
                }
                return arrayList2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.set1.ProfileSocialTagCraftsBlackListSettings$blackList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ArrayList<String> arrayList4 = ProfileSocialTagCraftsBlackListSettings.LIZ;
                return ProfileSocialTagCraftsBlackListSettings.LIZ;
            }
        }
    });
}
