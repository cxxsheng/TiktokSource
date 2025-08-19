package com.ss.android.mannor.generalcomponent.click.handler;

import X.AbstractC21490618wn;
import X.C21490718wo;
import X.C21492618x7;
import X.C21505118z8;
import android.content.Context;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.AdData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class OpenThirdAppClickHandler extends AbstractC21490618wn {
    public static final C21492618x7 Companion = new Object() { // from class: X.18x7
    };

    @Override // X.AbstractC21490618wn
    public boolean meetCondition(AdData adData, Context context) {
        Intrinsics.checkNotNullParameter(adData, "adData");
        String openUrl = adData.getOpenUrl();
        if (openUrl == null || openUrl.length() == 0 || !isInstalledApp(context, adData.getPackageName())) {
            return false;
        }
        return true;
    }

    private final boolean isInstalledApp(Context context, String str) {
        if (context != null && str != null && str.length() != 0) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, ViewCompat.MEASURED_STATE_TOO_SMALL) != null) {
                    return true;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.generalcomponent.click.ha.OpenThirdAppClickHandler", "isins3app", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return false;
    }

    @Override // X.AbstractC21490618wn
    public boolean realHandle(C21490718wo clickDataModel, Context context) {
        Long creativeId;
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(clickDataModel, "clickDataModel");
        Function1<C21490718wo, Boolean> action = getAction();
        if (action != null && (boolInvoke = action.invoke(clickDataModel)) != null) {
            return boolInvoke.booleanValue();
        }
        AdData adData = clickDataModel.LIZIZ;
        if (adData != null && (creativeId = adData.getCreativeId()) != null) {
            creativeId.longValue();
        }
        AdData adData2 = clickDataModel.LIZIZ;
        if (adData2 != null) {
            adData2.getOpenUrl();
        }
        getClickMobParams();
        getClickMobParams();
        getClickMobParams();
        getClickMobParams();
        C21505118z8.LIZ.LIZ();
        return false;
    }
}
