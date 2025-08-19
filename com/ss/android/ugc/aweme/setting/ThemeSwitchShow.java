package com.ss.android.ugc.aweme.setting;

import X.C840820Wrt;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ThemeSwitchShow {
    public static final int OFF = 0;
    public static Integer experimentValue;
    public static Function0<Integer> getExperimentValueFunc;
    public static final ThemeSwitchShow INSTANCE = new ThemeSwitchShow();
    public static final int LIGHT_DEFAULT = 1;
    public static final int DARK_DEFAULT = 2;
    public static final int FOLLOW_TWILIGHT = 3;
    public static AtomicInteger experimentValueLock = new AtomicInteger(0);
    public static AtomicInteger getExperimentValueFuncLock = new AtomicInteger(0);

    public final int getDARK_DEFAULT() {
        return DARK_DEFAULT;
    }

    public final int getFOLLOW_TWILIGHT() {
        return FOLLOW_TWILIGHT;
    }

    public final int getLIGHT_DEFAULT() {
        return LIGHT_DEFAULT;
    }

    public final int getOFF() {
        return OFF;
    }

    private final Function0<Integer> getGetExperimentValueFunc() {
        if (getExperimentValueFuncLock.get() < 2 && getExperimentValueFunc == null) {
            initValueSafe(getExperimentValueFuncLock, AFLambdaS318S0000000_20.get$arr$(571));
        }
        return getExperimentValueFunc;
    }

    public final boolean isShow() {
        Integer experimentValue2 = getExperimentValue();
        int i = OFF;
        if (experimentValue2 != null && experimentValue2.intValue() == i) {
            return false;
        }
        return true;
    }

    public final int defaultSetting() {
        Integer experimentValue2 = getExperimentValue();
        int i = DARK_DEFAULT;
        if (experimentValue2 != null && experimentValue2.intValue() == i) {
            return 0;
        }
        int i2 = LIGHT_DEFAULT;
        if (experimentValue2 != null && experimentValue2.intValue() == i2) {
            return 1;
        }
        int i3 = FOLLOW_TWILIGHT;
        if (experimentValue2 != null && experimentValue2.intValue() == i3) {
            if (hasLocationPermission(C840820Wrt.LIZJ())) {
                return -3;
            }
            CrashlyticsWrapper.log(6, "defaultThemeSetting", "No permission for location, go to follow time");
            return -4;
        }
        return ABManager.getInstance().getIntValue(true, "douyin_day_night_mode", 31744, 0);
    }

    public final Integer getExperimentValue() {
        Integer numValueOf;
        if (experimentValueLock.get() < 2 && experimentValue == null) {
            initValueSafe(experimentValueLock, AFLambdaS318S0000000_20.get$arr$(570));
            if (experimentValue == null) {
                if (getGetExperimentValueFunc() != null) {
                    Function0<Integer> getExperimentValueFunc2 = getGetExperimentValueFunc();
                    Intrinsics.checkNotNull(getExperimentValueFunc2);
                    numValueOf = getExperimentValueFunc2.invoke();
                } else {
                    numValueOf = Integer.valueOf(ABManager.getInstance().getIntValue(true, "theme_switch_show", 0, LIGHT_DEFAULT));
                }
                experimentValue = numValueOf;
            }
        }
        return experimentValue;
    }

    public final void registerGetExperimentCallback(Function0<Integer> getExperimentValue) {
        Intrinsics.checkNotNullParameter(getExperimentValue, "getExperimentValue");
        getExperimentValueFunc = getExperimentValue;
    }

    public final void setExperimentValue(int i) {
        experimentValueLock.compareAndSet(0, 2);
        experimentValue = Integer.valueOf(i);
    }

    private final boolean hasLocationPermission(Context context) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return false;
        }
        return true;
    }

    public final void initValueSafe(AtomicInteger lock, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(block, "block");
        while (lock.get() < 2) {
            if (lock.compareAndSet(0, 1)) {
                block.invoke();
                lock.compareAndSet(1, 2);
                return;
            } else if (lock.get() > 1) {
                return;
            }
        }
    }
}
