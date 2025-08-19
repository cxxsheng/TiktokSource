package com.ss.android.excitingvideo.network;

import android.text.TextUtils;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.ss.android.mannor.mannorarmor.MannorArmorCallApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public final class ArmorParamsManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(111));

    public static void LIZ() {
        UserInfo currentUserInfo;
        String str;
        String deviceId;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZ(IAppContextDepend.class);
        if (iAppContextDepend != null && (deviceId = iAppContextDepend.getDeviceId()) != null && deviceId.length() > 0 && !TextUtils.equals(deviceId, MannorArmorCallApi.LIZIZ)) {
            MannorArmorCallApi.LIZIZ = deviceId;
            MannorArmorCallApi.LIZ(1010, null, deviceId);
        }
        IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
        if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null && (str = currentUserInfo.LJIIIIZZ) != null && str.length() > 0 && !TextUtils.equals(str, MannorArmorCallApi.LIZJ)) {
            MannorArmorCallApi.LIZJ = str;
            MannorArmorCallApi.LIZ(1011, null, str);
        }
    }
}
