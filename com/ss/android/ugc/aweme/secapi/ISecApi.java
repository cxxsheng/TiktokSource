package com.ss.android.ugc.aweme.secapi;

import X.C0H27;
import X.C0WMS;
import X.C825810WKy;
import X.InterfaceC805500Vc1;
import X.InterfaceC805580Vc9;
import android.app.Activity;
import android.content.Context;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public interface ISecApi {
    void addSecInitTokenListener(C0H27 c0h27);

    void dismissCaptcha();

    Map<String, String> frameSign(String str, int i);

    void initSec(Context context, String str, int i, String str2, String str3, boolean z, C0WMS c0wms, Function0<Boolean> function0, Function0<Boolean> function02, boolean z2, int i2, Map<String, String> map);

    boolean isCaptchaUrl(String str);

    void loadSo();

    boolean needVerifyImage(int i);

    String onEvent();

    void popCaptcha(Activity activity, int i, C825810WKy c825810WKy);

    void popCaptchaV2(Activity activity, String str, C825810WKy c825810WKy);

    void removeSecInitTokenListener(C0H27 c0h27);

    void reportData(String str);

    void setCollectMode(boolean z, boolean z2, boolean z3);

    void setParams();

    void unseal(Context context, String str, String str2, InterfaceC805580Vc9 interfaceC805580Vc9, InterfaceC805500Vc1 interfaceC805500Vc1);

    void updateDeviceIdAndInstallId(String str, String str2);
}
