package com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("local_rec_replace_dou_plus_entiry")
/* loaded from: classes.dex */
public final class LocalPromotionPrivateMessageAnchorAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LocalPromotionPrivateMessageAnchorAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.ui.masklayer2.action.localpromotion.LocalPromotionPrivateMessageAnchorAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "local_rec_replace_dou_plus_entiry", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.act1.localpromotion.LocalPromotionPrivateMessageAnchorAB$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
