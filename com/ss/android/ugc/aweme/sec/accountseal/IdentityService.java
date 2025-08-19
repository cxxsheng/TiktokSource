package com.ss.android.ugc.aweme.sec.accountseal;

import X.AbstractC825440WJn;
import X.C0WBP;
import X.C0WJB;
import X.C0WK2;
import X.InterfaceC805580Vc9;
import X.InterfaceC805590VcA;
import X.InterfaceC825710WKo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class IdentityService implements InterfaceC825710WKo {
    public static final IdentityService INSTANCE = new IdentityService();
    public static InterfaceC805580Vc9 secVerifyService;

    @Override // X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        return i == 4;
    }

    public final InterfaceC805580Vc9 getSecVerifyService() {
        return secVerifyService;
    }

    public final void setSecVerifyService(InterfaceC805580Vc9 interfaceC805580Vc9) {
        secVerifyService = interfaceC805580Vc9;
    }

    private final JSONObject getErrorMsg(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sec2.acc10.ide2", "germs", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject.put("msg", "err msg Json exception");
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0WK1] */
    @Override // X.InterfaceC825710WKo
    public boolean execute(AbstractC825440WJn request, final C0WJB callback) {
        C0WK2 c0wk2;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (request instanceof C0WK2) {
            c0wk2 = (C0WK2) request;
        } else {
            c0wk2 = null;
        }
        if (c0wk2 == null) {
            if (!C0WBP.LIZ()) {
                callback.LIZ(996, getErrorMsg("request type is not IdentityRequest!"));
                return true;
            }
            throw new RuntimeException("request type is not IdentityRequest!");
        }
        if (!TextUtils.isEmpty(c0wk2.LJIILJJIL) && !TextUtils.isEmpty(c0wk2.LJIILL)) {
            HashMap map = new HashMap();
            String str = c0wk2.LJIILL;
            Intrinsics.checkNotNull(str);
            map.put(Scene.SCENE_SERVICE, str);
            String str2 = c0wk2.LJIILJJIL;
            Intrinsics.checkNotNull(str2);
            map.put("ticket", str2);
            map.put("mode", ProfileManager.VERSION);
            InterfaceC805580Vc9 interfaceC805580Vc9 = secVerifyService;
            if (interfaceC805580Vc9 != 0) {
                interfaceC805580Vc9.LIZ(map, AbstractC825440WJn.LIZJ(), new InterfaceC805590VcA() { // from class: X.0WK1
                    @Override // X.InterfaceC805590VcA
                    public final void LIZ(JSONObject data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        int iOptInt = data.optInt("error_code", -1);
                        if (iOptInt == 0) {
                            callback.onSuccess(0, data);
                        } else {
                            callback.LIZ(iOptInt + 10000, data);
                        }
                    }
                });
                return true;
            }
            callback.LIZ(996, getErrorMsg("sec verify service is null"));
            return true;
        }
        if (!C0WBP.LIZ()) {
            callback.LIZ(996, getErrorMsg("ticket or scene is null"));
            return true;
        }
        throw new RuntimeException("ticket is empty!");
    }
}
