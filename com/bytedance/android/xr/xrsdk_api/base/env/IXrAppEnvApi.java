package com.bytedance.android.xr.xrsdk_api.base.env;

import android.app.Activity;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IXrAppEnvApi {
    boolean LIZJ(Activity activity);

    @Deprecated(message = "use XrHostInquireUtils#isNoticeInAppPushOpen instead")
    boolean LIZLLL();

    @Deprecated(message = "use XrHostUtils#checkInNotBotherbMode instead")
    void LJFF(String str, Function1<? super Boolean, Unit> function1);

    @Deprecated(message = "use XrHostUtils#addUserLoginInfoChangeCallback instead")
    void LJI(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03);

    @Deprecated(message = "use XrHostInquireUtils#isCallFloatWindowEnable instead")
    boolean LJII();

    Activity LJIIIIZZ();

    void LJIIIZ();

    boolean LJIIJ();

    void LJIIJJI(Activity activity, String[] strArr, PermissionRequestCallback permissionRequestCallback, String str);

    Class LJIIL();

    boolean LJIILIIL(Activity activity, String[] strArr);
}
