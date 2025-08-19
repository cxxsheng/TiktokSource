package com.ss.android.ugc.aweme.im.feedguide.unreadshare;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_feed_bottom_button_migrate")
/* loaded from: classes.dex */
public final class IMFeedBottomBtnMigrateExp {

    @Group(isDefault = true, value = "不迁移，保持线上")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMFeedBottomBtnMigrateExp$value$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.im.feedguide.unreadshare.IMFeedBottomBtnMigrateExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                String[] strArr = IMFeedBottomBtnMigrateExp.LIZ;
                String[] strArr2 = (String[]) aBManager.getValueSafely(true, "im_feed_bottom_button_migrate", 31744, strArr);
                if (strArr2 != null) {
                    return strArr2;
                }
                return strArr;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fee40.unr.IMFeedBottomBtnMigrateExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return IMFeedBottomBtnMigrateExp.LIZ;
            }
        }
    });
}
