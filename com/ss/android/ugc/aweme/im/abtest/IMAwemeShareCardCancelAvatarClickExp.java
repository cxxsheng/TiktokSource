package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_share_card_cancel_avatar_click_action")
/* loaded from: classes.dex */
public final class IMAwemeShareCardCancelAvatarClickExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMAwemeShareCardCancelAvatarClickExp$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMAwemeShareCardCancelAvatarClickExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "im_share_card_cancel_avatar_click_action", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMAwemeShareCardCancelAvatarClickExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
