package com.ss.android.ugc.aweme.sec;

import X.C0H27;
import X.C0WMS;
import X.C825810WKy;
import X.InterfaceC805500Vc1;
import X.InterfaceC805580Vc9;
import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.secapi.ISecApi;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class SecApiImpl implements ISecApi {
    public static volatile SecApiImpl LIZ;

    public static SecApiImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SecApiImpl.class) {
                if (LIZ == null) {
                    LIZ = new SecApiImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void loadSo() {
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final String onEvent() {
        return DmtSec.INSTANCE.onEvent();
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void setParams() {
        DmtSec.INSTANCE.setParams();
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void dismissCaptcha() {
        CrashlyticsWrapper.log(4, "Sec", "dismissCaptcha");
        DmtSec.dismissCaptcha();
    }

    public static ISecApi LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISecApi.class, false);
        if (serviceFromMap != null) {
            return (ISecApi) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void addSecInitTokenListener(C0H27 mSecInitTokenListener) {
        Intrinsics.checkNotNullParameter(mSecInitTokenListener, "mSecInitTokenListener");
        DmtSec.addSecInitTokenListener(mSecInitTokenListener);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void removeSecInitTokenListener(C0H27 mSecInitTokenListener) {
        Intrinsics.checkNotNullParameter(mSecInitTokenListener, "mSecInitTokenListener");
        DmtSec.removeSecInitTokenListener(mSecInitTokenListener);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void reportData(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        DmtSec.report(scene);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final boolean needVerifyImage(int i) {
        boolean zNeedVerifyImage = DmtSec.needVerifyImage(i);
        if (zNeedVerifyImage) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needVerifyImage: ");
            sb.append(i);
            CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        }
        return zNeedVerifyImage;
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final boolean isCaptchaUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        boolean zIsCaptchaUrl = DmtSec.isCaptchaUrl(url);
        if (zIsCaptchaUrl) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCaptchaUrl: ");
            sb.append(url);
            CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        }
        return zIsCaptchaUrl;
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final Map<String, String> frameSign(String string2sign, int i) {
        Intrinsics.checkNotNullParameter(string2sign, "string2sign");
        return DmtSec.INSTANCE.frameSign(string2sign, i);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void updateDeviceIdAndInstallId(String deviceId, String iid) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(iid, "iid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDeviceIdAndInstallId:did = ");
        sb.append(deviceId);
        sb.append("  iid = ");
        sb.append(iid);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        DmtSec.updateDeviceIdAndInstallId(deviceId, iid);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void setCollectMode(boolean z, boolean z2, boolean z3) {
        DmtSec.setCollectMode(z, z2, z3);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void popCaptcha(Activity activity, int i, C825810WKy secCaptchaListener) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(secCaptchaListener, "secCaptchaListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popCaptcha - errorcode = ");
        sb.append(i);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        DmtSec.popCaptcha(i, activity, secCaptchaListener);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void popCaptchaV2(Activity activity, String riskInfo, C825810WKy secCaptchaListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
        Intrinsics.checkNotNullParameter(secCaptchaListener, "secCaptchaListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popCaptchaV2 - errorcode = ");
        sb.append(riskInfo);
        CrashlyticsWrapper.log(4, "Sec", StringBuilderCache.release(sb));
        DmtSec.popCaptchaV2(riskInfo, activity, secCaptchaListener);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void unseal(Context context, String uid, String secUid, InterfaceC805580Vc9 interfaceC805580Vc9, InterfaceC805500Vc1 interfaceC805500Vc1) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        DmtSec.INSTANCE.unseal(context, uid, secUid, interfaceC805580Vc9, interfaceC805500Vc1);
    }

    @Override // com.ss.android.ugc.aweme.secapi.ISecApi
    public final void initSec(Context context, String language, int i, String appName, String channel, boolean z, C0WMS secGetDataCallBack, Function0<Boolean> isGuestMode, Function0<Boolean> isTeenMode, boolean z2, int i2, Map<String, String> customTags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(secGetDataCallBack, "secGetDataCallBack");
        Intrinsics.checkNotNullParameter(isGuestMode, "isGuestMode");
        Intrinsics.checkNotNullParameter(isTeenMode, "isTeenMode");
        Intrinsics.checkNotNullParameter(customTags, "customTags");
        CrashlyticsWrapper.log(4, "Sec", "initSec");
        DmtSec.init(context, language, i, appName, channel, z, secGetDataCallBack, isGuestMode, isTeenMode, z2, i2, customTags);
    }
}
