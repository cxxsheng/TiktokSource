package com.ss.android.ugc.aweme.im.sdk.chat.recallnotice;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_recall_notice_delete_max_size")
/* loaded from: classes.dex */
public final class ImRecallNoticeDeleteMaxSize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImRecallNoticeDeleteMaxSize$maxSize$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.recallnotice.ImRecallNoticeDeleteMaxSize$maxSize$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Integer numValueOf;
            int iIntValue = 300;
            try {
                numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_recall_notice_delete_max_size", 300));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.recallnotice.ImRecallNoticeDeleteMaxSize$maxSize$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
