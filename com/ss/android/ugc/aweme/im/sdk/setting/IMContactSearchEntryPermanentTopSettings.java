package com.ss.android.ugc.aweme.im.sdk.setting;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_contact_search_entry_permanent_top")
/* loaded from: classes.dex */
public final class IMContactSearchEntryPermanentTopSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMContactSearchEntryPermanentTopSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.setting.IMContactSearchEntryPermanentTopSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Boolean boolValueOf;
            boolean z;
            boolean zBooleanValue = true;
            try {
                int intValue = SettingsManager.getInstance().getIntValue("im_contact_search_entry_permanent_top", 1);
                Lazy lazy = IMContactSearchEntryPermanentTopSettings.LIZ;
                if (intValue == 1) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.set.IMContactSearchEntryPermanentTopSettings$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
