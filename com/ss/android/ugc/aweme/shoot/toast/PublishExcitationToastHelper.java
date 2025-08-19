package com.ss.android.ugc.aweme.shoot.toast;

import X.AbstractC21647719h2;
import X.C1133650fUu;
import X.C565630M0g;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PublishExcitationToastHelper {
    public static C1133650fUu LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(855));

    public static boolean LIZIZ() {
        LIZ().length();
        ALog.i("PublishExcitationToastHelper", "is not in current fragment, return");
        return false;
    }

    public static String LIZ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) mainActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return "";
        }
        AbstractC21647719h2.w.getClass();
        String str = C565630M0g.LIZ(fragmentActivity).j;
        if (Intrinsics.areEqual("FAMILIAR", str)) {
            return "homepage_familiar";
        }
        if (Intrinsics.areEqual("HOME", str)) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility != null && iMFPageAbility.onFeedPage()) {
                return "homepage_hot";
            }
            IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility2 != null && iMFPageAbility2.z70()) {
                return "homepage_nearby";
            }
        }
        return "";
    }
}
