package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_crafts_social_tag_open")
/* loaded from: classes.dex */
public final class ProfileSocialTagCraftsSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileSocialTagCraftsSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.profile.settings.ProfileSocialTagCraftsSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            int intValue = SettingsManager.getInstance().getIntValue("profile_crafts_social_tag_open", 1);
            Lazy lazy = ProfileSocialTagCraftsSettings.LIZ;
            if (intValue != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        ArrayList<String> arrayList = ProfileSocialTagCraftsBlackListSettings.LIZ;
        if (str != null && str.length() != 0 && ((ArrayList) ProfileSocialTagCraftsBlackListSettings.LIZIZ.getValue()).contains(str)) {
            return false;
        }
        return true;
    }
}
