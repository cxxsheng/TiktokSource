package com.ss.android.ugc.aweme.im.abtest;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_chat_theme_mob_delay_settings")
/* loaded from: classes.dex */
public final class IMChatThemeMobSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMChatThemeMobSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMChatThemeMobSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Integer numValueOf;
            int iIntValue = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            try {
                numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_chat_theme_mob_delay_settings", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMChatThemeMobSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            return Integer.valueOf(iIntValue);
        }
    });
}
