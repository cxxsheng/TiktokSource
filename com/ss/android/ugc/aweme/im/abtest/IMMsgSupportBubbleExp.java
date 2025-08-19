package com.ss.android.ugc.aweme.im.abtest;

import X.C1748700vUv;
import X.C1750190vXK;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_support_user_bubble")
/* loaded from: classes6.dex */
public final class IMMsgSupportBubbleExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMMsgSupportBubbleExp$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue;
            try {
                stringValue = ABManager.getInstance().getStringValue(true, "im_support_user_bubble", 31744, "0");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMMsgSupportBubbleExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                stringValue = null;
            }
            if (stringValue == null) {
                return "0";
            }
            return stringValue;
        }
    });

    public static boolean LIZIZ() {
        if (!Intrinsics.areEqual(LIZ.getValue(), "0") && IMMsgBubbleDressUpExp.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        return C1748700vUv.LJIILL(PlatformAbility.LIZIZ.getAccount().getCurUser().getRoleIds());
    }

    public static boolean LIZ() {
        Lazy lazy = LIZ;
        if (!Intrinsics.areEqual(lazy.getValue(), "0")) {
            if (!Intrinsics.areEqual(lazy.getValue(), ProfileManager.VERSION)) {
                IMKevaConfig.Companion.getClass();
                if (!C1750190vXK.LIZ().getIsBubbleUserDiff()) {
                    return false;
                }
            }
            if (IMMsgBubbleDressUpExp.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
