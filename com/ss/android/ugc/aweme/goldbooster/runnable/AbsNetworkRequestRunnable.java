package com.ss.android.ugc.aweme.goldbooster.runnable;

import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AbsNetworkRequestRunnable implements Runnable, WeakHandler.IHandler {
    public CallbackRunnable _d_p;
    public final NetworkRequestType a;
    public final WeakHandler b;

    public enum NetworkRequestType {
        POST,
        GET
    }

    public abstract JSONObject LIZIZ();

    public abstract String LIZJ();

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strLIZ;
        try {
            String strOptString = "";
            int iOptInt = -1;
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                LIZLLL(-1, "", null);
                return;
            }
            String strLIZJ = LIZJ();
            if (TextUtils.isEmpty(strLIZJ)) {
                LIZLLL(-1, "", null);
                return;
            }
            if (!StringUtils.isEmpty(strLIZJ) && (strLIZJ.startsWith("http://") || strLIZJ.startsWith("https://"))) {
                if (NetworkRequestType.GET.equals(this.a)) {
                    strLIZ = LIZ(LIZJ(), null);
                } else if (NetworkRequestType.POST.equals(this.a)) {
                    strLIZ = LIZ(LIZJ(), LIZIZ());
                } else {
                    LIZLLL(-1, "", null);
                    return;
                }
                if (TextUtils.isEmpty(strLIZ)) {
                    LIZLLL(-1, "", null);
                    return;
                }
                JSONObject jSONObject = new JSONObject(strLIZ);
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject.has("err_no")) {
                    iOptInt = jSONObject.optInt("err_no", -1);
                }
                if (jSONObject.has("err_tips")) {
                    strOptString = jSONObject.optString("err_tips", "");
                }
                if (jSONObject.has("data")) {
                    jSONObject2 = jSONObject.optJSONObject("data");
                }
                LIZLLL(iOptInt, strOptString, jSONObject2);
                return;
            }
            LIZLLL(-1, "", null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.run.abs4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public AbsNetworkRequestRunnable(NetworkRequestType networkRequestType) {
        this.a = NetworkRequestType.GET;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "AbsNetworkRequestRunnable_<init>_mHandler");
        this.b = weakHandler;
        this.a = networkRequestType;
    }

    public static String LIZ(String str, JSONObject jSONObject) {
        byte[] bytes;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (jSONObject != null) {
            bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes();
        } else {
            bytes = null;
        }
        return NetworkUtils.executePost(20480, str, bytes, NetworkUtils.CompressType.GZIP, "application/json; charset=utf-8", new ArrayList());
    }

    public final void LIZLLL(int i, String str, JSONObject jSONObject) {
        try {
            if (this.b == null) {
                return;
            }
            Object obj = new Object() { // from class: X.0HnN
                {
                    new JSONObject();
                }
            };
            TextUtils.isEmpty(str);
            if (jSONObject == null) {
                new JSONObject();
            }
            if (QmiHandler.hasMessages2(this.b, 1)) {
                QmiHandler.removeMessages2(this.b, 1);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = obj;
            this.b.sendMessage(messageObtain);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.run.abs4", "senme", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
