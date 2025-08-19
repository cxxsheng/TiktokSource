package com.ss.android.ugc.aweme.commerce.sdk.hostimpl;

import X.C1006140cBF;
import X.C999790c10;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.host.api.location.IECLocateCallback;
import com.bytedance.android.ec.host.api.location.IECSubmitListener;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.SubmitListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS80S2100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class HostLocationService implements IHostLocationService, LocationCallback {
    public static final HostLocationService a = new HostLocationService();
    public static ECBaseBridgeMethod.IReturn b;
    public static int c;
    public static boolean d;

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void initInvokeStatus() {
        d = false;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final boolean onActivityResult(int i, int i2, Intent intent, boolean z) {
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void release() {
        b = null;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final boolean isLocationEnabled() {
        try {
            return SimpleLocationHelper.Companion.isLocationEnabled(AppContextManager.INSTANCE.getApplicationContext());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.hos17", "isloc1ena2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationError(LocationException locationException) throws JSONException {
        Intrinsics.checkNotNullParameter(locationException, "locationException");
        LIZ(null, 0);
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationSuccess(LocationResult locationResult) throws JSONException {
        int i = 0;
        if (locationResult != null && locationResult.isValid()) {
            i = 1;
        }
        LIZ(locationResult, i);
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void addLightLocationSubmitNotification(final IECSubmitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SimpleLocationHelper.Companion.getINSTANCE().addLightLocationSubmitNotification(new SubmitListener() { // from class: X.15Mu
            @Override // com.ss.android.ugc.aweme.location.SubmitListener
            public final void onSubmit(LocationResult locationResult) {
                Intrinsics.checkNotNullParameter(locationResult, "locationResult");
            }

            @Override // com.ss.android.ugc.aweme.location.SubmitListener
            public final void onLightSubmit(LocationResult locationResult) {
                listener.onSubmit(null);
            }
        });
    }

    public final void LIZIZ(TokenCert tokenCert) throws JSONException {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache(tokenCert);
        if (locationFromCache != null) {
            if (locationFromCache.isValid()) {
                try {
                    LIZ(locationFromCache, 1);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.hos17", "ores1ca", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            LIZ(locationFromCache, 0);
            return;
        }
        companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-ecGetCurrentGCJLocation_jsb_handleAlreadyGranted_forceLocate"), this);
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final ECLocation getLocationFromCache(final String tokenCert, final String auth) {
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        Intrinsics.checkNotNullParameter(auth, "auth");
        TokenCert tokenCertWith = TokenCert.Companion.with(tokenCert);
        tokenCertWith.auth(auth);
        return (ECLocation) C999790c10.LIZ(tokenCertWith, new Function0<ECLocation>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.HostLocationService.getLocationFromCache.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ECLocation invoke() {
                SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                TokenCert tokenCertWith2 = TokenCert.Companion.with(tokenCert);
                tokenCertWith2.auth(auth);
                LocationResult locationFromCache = instance.getLocationFromCache(tokenCertWith2);
                if (locationFromCache != null) {
                    return new ECLocation(locationFromCache.getLatitude(), locationFromCache.getLongitude());
                }
                return null;
            }
        });
    }

    public final void LIZ(LocationResult locationResult, int i) throws JSONException {
        String str;
        String string;
        String string2;
        if (d) {
            return;
        }
        String strLIZJ = C1006140cBF.LIZJ();
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            str = "0";
        } else {
            str = "";
        }
        ECBaseBridgeMethod.IReturn iReturn = b;
        if (iReturn != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (locationResult == null || (string = Double.valueOf(locationResult.getLatitude()).toString()) == null) {
                string = str;
            }
            jSONObject2.put("latitude", string);
            if (locationResult != null && (string2 = Double.valueOf(locationResult.getLongitude()).toString()) != null) {
                str = string2;
            }
            jSONObject2.put("longitude", str);
            jSONObject2.put("is_pop_select", c);
            jSONObject2.put("city_code", strLIZJ);
            jSONObject2.put("city_name", C1006140cBF.LJFF());
            jSONObject.put("data", jSONObject2);
            jSONObject.put("permission", i);
            iReturn.onRawSuccess(jSONObject);
        }
        d = true;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void addSubmitNotification(String tokenCert, String auth, IECSubmitListener listener) {
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TokenCert tokenCertWith = TokenCert.Companion.with(tokenCert);
        tokenCertWith.auth(auth);
        C999790c10.LIZ(tokenCertWith, new ALambdaS80S2100000_42(tokenCert, auth, listener, 2));
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void getLocationWithoutDialog(Context context, ECBaseBridgeMethod.IReturn cb, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cb, "cb");
        b = cb;
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            if (z) {
                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-bpea-ecGetCurrentGCJLocation_silent_forcelocate_true_nocache"), this);
                return;
            } else {
                LIZIZ(TokenCert.Companion.with("bpea-ecGetCurrentGCJLocation_jsb_getLocationFromCache"));
                return;
            }
        }
        LIZ(null, 0);
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void tryToLocate(String tokenCert, String auth, IECLocateCallback callback) {
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TokenCert tokenCertWith = TokenCert.Companion.with(tokenCert);
        tokenCertWith.auth(auth);
        C999790c10.LIZ(tokenCertWith, new ALambdaS80S2100000_42(tokenCert, auth, callback, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0091  */
    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getLocationWithDialog(android.content.Context r19, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn r20, final boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.HostLocationService.getLocationWithDialog(android.content.Context, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn, boolean):void");
    }
}
