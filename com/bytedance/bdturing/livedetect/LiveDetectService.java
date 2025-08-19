package com.bytedance.bdturing.livedetect;

import O.O;
import X.AbstractC825440WJn;
import X.C01ZZ;
import X.C0WBQ;
import X.C0WJB;
import X.C0WK6;
import X.C0WL7;
import X.C0WLE;
import X.C0WMD;
import X.C280650AsW;
import X.C444520HOl;
import X.C825370WJg;
import X.C825890WLg;
import X.InterfaceC825880WLf;
import X.InterfaceC825920WLj;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.camera.ImageDataWrapper;
import com.bytedance.bdturing.verify.ITuringVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class LiveDetectService implements ITuringVerifyService {
    public static volatile LiveDetectService sInstance;
    public boolean isOnVerify;
    public C0WJB mCallback;
    public AbstractC825440WJn mRequest;

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        return 16 == i;
    }

    public AbstractC825440WJn getRequest() {
        return this.mRequest;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService
    public synchronized boolean isOnVerify() {
        return this.isOnVerify;
    }

    public static LiveDetectService getInstance() {
        if (sInstance == null) {
            synchronized (LiveDetectService.class) {
                if (sInstance == null) {
                    sInstance = new LiveDetectService();
                }
            }
        }
        return sInstance;
    }

    public boolean detectPageShowing() {
        Activity topActivity;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null && (topActivity = bdTuringConfig.getTopActivity()) != null && (topActivity instanceof TuringLiveDetectActivity)) {
            return true;
        }
        return false;
    }

    public void updatePermissionState() {
        Context applicationContext;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null && (applicationContext = bdTuringConfig.getApplicationContext()) != null) {
            C280650AsW.LIZ(applicationContext, "camera_permission_key");
        }
    }

    public boolean isRequestCameraPermissionFirstTime() {
        Context applicationContext;
        String string;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null) {
            applicationContext = bdTuringConfig.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if (applicationContext == null || TextUtils.isEmpty("turing_live_detect_cfg") || TextUtils.isEmpty("camera_permission_key")) {
            string = "0";
        } else {
            string = KevaSpAopHook.getSharedPreferences(applicationContext, "turing_live_detect_cfg", 0).getString("camera_permission_key", "0");
        }
        return "0".equals(string);
    }

    public synchronized void setOnVerify(boolean z) {
        EventReport.LIZLLL(this.mRequest, "LiveDetectService", z);
        this.isOnVerify = z;
    }

    public void onResult(int i, JSONObject jSONObject) throws JSONException {
        setOnVerify(false);
        EventReport.LJJJJ(i, this.mRequest);
        C0WJB c0wjb = this.mCallback;
        if (c0wjb != null) {
            if (i == 0) {
                c0wjb.onSuccess(i, jSONObject);
            } else {
                c0wjb.LIZ(i, jSONObject);
            }
            this.mCallback = null;
        }
    }

    public void createSession(String str, final InterfaceC825880WLf interfaceC825880WLf) {
        new StringBuilder();
        String strC = O.C(C0WL7.LIZJ(), "auth/live/get");
        HashMap map = new HashMap();
        map.put("detail", str);
        HashMap map2 = new HashMap();
        map2.put("Content-Type", "application/json; charset=utf-8");
        try {
            new C825890WLg(strC, map, null, map2).LIZJ(new InterfaceC825920WLj() { // from class: X.0WLd
                @Override // X.InterfaceC825920WLj
                public final void onError(Throwable th) {
                    InterfaceC825880WLf interfaceC825880WLf2 = interfaceC825880WLf;
                    if (interfaceC825880WLf2 != null) {
                        interfaceC825880WLf2.onError(th);
                    }
                }

                @Override // X.InterfaceC825920WLj
                public final void LIZ(C825910WLi c825910WLi) throws JSONException {
                    boolean z;
                    int i;
                    if (c825910WLi.LIZ == 200) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str2 = c825910WLi.LIZJ;
                    AbstractC825440WJn abstractC825440WJn = this.LIZIZ.mRequest;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", "turing_live_create_session");
                        if (z) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        jSONObject.put("result", i);
                        jSONObject.put("custom", str2);
                        EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "createSession", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    InterfaceC825880WLf interfaceC825880WLf2 = interfaceC825880WLf;
                    if (interfaceC825880WLf2 != null) {
                        interfaceC825880WLf2.LIZ(c825910WLi.LIZ, c825910WLi.LIZIZ, c825910WLi.LIZJ);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.LiveDetectService", "createSession", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (interfaceC825880WLf != null) {
                interfaceC825880WLf.onError(e);
            }
        }
    }

    private String buildVerifyData(String str, C0WMD... c0wmdArr) throws JSONException, IOException {
        String strEncodeToString;
        boolean z;
        String strLIZ = "";
        if (c0wmdArr != null && c0wmdArr.length != 0 && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (C0WMD c0wmd : c0wmdArr) {
                    JSONObject jSONObject = new JSONObject();
                    ImageDataWrapper imageDataWrapper = c0wmd.LIZLLL;
                    byte[] bArr = imageDataWrapper.rgbBytes;
                    if (bArr != null && bArr.length > 0) {
                        if (bArr.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            strEncodeToString = Base64.encodeToString(bArr, 2);
                        } else {
                            strEncodeToString = null;
                        }
                    } else {
                        Bitmap bitmap = imageDataWrapper.bitmap;
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        strEncodeToString = Base64.encodeToString(byteArray, 2);
                    }
                    jSONObject.put("image", strEncodeToString);
                    JSONArray jSONArray2 = new JSONArray();
                    if (c0wmd.LIZJ != null) {
                        for (int i = 0; i < c0wmd.LIZJ.size(); i++) {
                            jSONArray2.put(c0wmd.LIZJ.get(i));
                        }
                    }
                    jSONObject.put("roi", jSONArray2);
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("images", jSONArray);
                strLIZ = C444520HOl.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), str);
                return strLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.LiveDetectService", "buildVerifyData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strLIZ;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean execute(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) throws JSONException {
        boolean z;
        AbstractC825440WJn abstractC825440WJn2;
        EventReport.LJJJJZ(abstractC825440WJn);
        if (abstractC825440WJn instanceof C0WK6) {
            z = abstractC825440WJn.LJII;
            abstractC825440WJn2 = ((C0WK6) abstractC825440WJn).LJIILL;
        } else {
            z = false;
            abstractC825440WJn2 = null;
        }
        if (abstractC825440WJn2 != null && (abstractC825440WJn2 instanceof C825370WJg)) {
            if (isOnVerify()) {
                c0wjb.LIZ(998, null);
                C0WLE.LIZ().LIZLLL(abstractC825440WJn);
                EventReport.LJJJJL(abstractC825440WJn, "LiveDetectService");
                return true;
            }
            abstractC825440WJn.getClass();
            Activity activityLIZJ = AbstractC825440WJn.LIZJ();
            if (activityLIZJ == null) {
                EventReport.LJJIII(abstractC825440WJn, "activity_is_null");
                c0wjb.LIZ(1, null);
                return true;
            }
            this.mRequest = abstractC825440WJn;
            this.mCallback = c0wjb;
            if (!z) {
                String str = ((C825370WJg) abstractC825440WJn2).LJIILJJIL;
                Intent intent = new Intent(activityLIZJ, (Class<?>) TuringLiveDetectGuideActivity.class);
                intent.putExtra("detail", str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, intent);
                EventReport.LJJIJIIJI(abstractC825440WJn, TuringLiveDetectGuideActivity.class.getName(), true);
                return true;
            }
            String str2 = ((C825370WJg) abstractC825440WJn2).LJIILJJIL;
            Intent intent2 = new Intent(activityLIZJ, (Class<?>) TuringLiveDetectActivity.class);
            intent2.putExtra("detail", str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, intent2);
            EventReport.LJJIJIIJI(abstractC825440WJn, TuringLiveDetectActivity.class.getName(), true);
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        C01ZZ.LIZIZ("errorMsg", "request type is not LiveDetectRequest!", jSONObject);
        c0wjb.LIZ(996, jSONObject);
        return true;
    }

    public void verify(String str, String str2, String str3, C0WMD c0wmd, final InterfaceC825880WLf interfaceC825880WLf) {
        new StringBuilder();
        String strC = O.C(C0WL7.LIZJ(), "auth/live/verify");
        HashMap map = new HashMap();
        map.put("detail", str);
        map.put("ticket", str2);
        HashMap map2 = new HashMap();
        map2.put("data", buildVerifyData(str3, c0wmd));
        HashMap map3 = new HashMap();
        map3.put("Content-Type", "application/json; charset=utf-8");
        try {
            new C825890WLg(strC, map, map2, map3).LIZJ(new InterfaceC825920WLj() { // from class: X.0WLe
                @Override // X.InterfaceC825920WLj
                public final void onError(Throwable th) {
                    InterfaceC825880WLf interfaceC825880WLf2 = interfaceC825880WLf;
                    if (interfaceC825880WLf2 != null) {
                        interfaceC825880WLf2.onError(th);
                    }
                }

                @Override // X.InterfaceC825920WLj
                public final void LIZ(C825910WLi c825910WLi) {
                    InterfaceC825880WLf interfaceC825880WLf2 = interfaceC825880WLf;
                    if (interfaceC825880WLf2 != null) {
                        interfaceC825880WLf2.LIZ(c825910WLi.LIZ, c825910WLi.LIZIZ, c825910WLi.LIZJ, c825910WLi.LIZLLL);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.LiveDetectService", MicroConstants.Key.VERSION, "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (interfaceC825880WLf != null) {
                interfaceC825880WLf.onError(e);
            }
        }
    }
}
