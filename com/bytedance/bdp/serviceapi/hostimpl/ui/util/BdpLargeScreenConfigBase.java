package com.bytedance.bdp.serviceapi.hostimpl.ui.util;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class BdpLargeScreenConfigBase {
    public static final BdpLargeScreenConfigBase INSTANCE = new BdpLargeScreenConfigBase();
    public static final Lazy largeScreenConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(27));
    public static final Lazy padOptBlockMpIds$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(30));
    public static final Lazy isResizableTrueWhiteMpIds$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(26));
    public static final Lazy padOptBlockMpIdsDefault$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(31));
    public static final Lazy largeScreenConfigListenerConfigChange$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(28));
    public static final Lazy padOptBlockDevices$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(29));
    public static final Lazy padOptLargeScreenWidthHeightRate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(33));
    public static final Lazy padOptLargeScreenWidthMin$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(34));
    public static final Lazy padOptFoldEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(32));
    public static final Lazy padOptOrientationEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(35));

    private final JSONArray getPadOptBlockDevices() {
        return (JSONArray) padOptBlockDevices$delegate.getValue();
    }

    private final JSONArray getPadOptBlockMpIds() {
        return (JSONArray) padOptBlockMpIds$delegate.getValue();
    }

    private final boolean getPadOptBlockMpIdsDefault() {
        return ((Boolean) padOptBlockMpIdsDefault$delegate.getValue()).booleanValue();
    }

    private final JSONArray isResizableTrueWhiteMpIds() {
        return (JSONArray) isResizableTrueWhiteMpIds$delegate.getValue();
    }

    public final boolean enableLibVersion() {
        JSONObject largeScreenConfig = getLargeScreenConfig();
        if (largeScreenConfig == null) {
            return false;
        }
        return largeScreenConfig.optBoolean("libEnable", false);
    }

    public final JSONObject getLargeScreenConfig() {
        return (JSONObject) largeScreenConfig$delegate.getValue();
    }

    public final boolean getLargeScreenConfigListenerConfigChange() {
        return ((Boolean) largeScreenConfigListenerConfigChange$delegate.getValue()).booleanValue();
    }

    public final boolean getPadOptFoldEnable() {
        return ((Boolean) padOptFoldEnable$delegate.getValue()).booleanValue();
    }

    public final double getPadOptLargeScreenWidthHeightRate() {
        return ((Number) padOptLargeScreenWidthHeightRate$delegate.getValue()).doubleValue();
    }

    public final int getPadOptLargeScreenWidthMin() {
        return ((Number) padOptLargeScreenWidthMin$delegate.getValue()).intValue();
    }

    public final boolean getPadOptOrientationEnable() {
        return ((Boolean) padOptOrientationEnable$delegate.getValue()).booleanValue();
    }

    private final String getDeviceIdentifier() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append('-');
        sb.append(Build.MODEL);
        return StringBuilderCache.release(sb);
    }

    public final boolean enableDeviceAdapt() throws JSONException {
        String str;
        if (getPadOptBlockDevices().length() == 0) {
            return true;
        }
        String deviceIdentifier = getDeviceIdentifier();
        if (TextUtils.isEmpty(deviceIdentifier)) {
            return true;
        }
        int length = getPadOptBlockDevices().length();
        for (int i = 0; i < length; i++) {
            Object obj = getPadOptBlockDevices().get(i);
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            if (!Intrinsics.areEqual(str, deviceIdentifier)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('-');
                if (!StringsKt__StringsJVMKt.startsWith$default(deviceIdentifier, StringBuilderCache.release(sb), false, 2, null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean enableMpIdAdapt(String str) {
        if (getPadOptBlockMpIds().length() == 0) {
            return true;
        }
        if (str == null) {
            return getPadOptBlockMpIdsDefault();
        }
        int length = getPadOptBlockMpIds().length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(getPadOptBlockMpIds().get(i), str)) {
                return false;
            }
        }
        return true;
    }

    public final boolean forceMpIdTrue(String str) {
        if (isResizableTrueWhiteMpIds().length() == 0) {
            return false;
        }
        int length = isResizableTrueWhiteMpIds().length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(isResizableTrueWhiteMpIds().get(i), str)) {
                return true;
            }
        }
        return false;
    }
}
