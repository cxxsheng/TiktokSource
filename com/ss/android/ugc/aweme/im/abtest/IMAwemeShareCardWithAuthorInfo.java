package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_aweme_share_card_with_author_info")
/* loaded from: classes.dex */
public final class IMAwemeShareCardWithAuthorInfo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMAwemeShareCardWithAuthorInfo$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMAwemeShareCardWithAuthorInfo$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "im_aweme_share_card_with_author_info", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMAwemeShareCardWithAuthorInfo$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
