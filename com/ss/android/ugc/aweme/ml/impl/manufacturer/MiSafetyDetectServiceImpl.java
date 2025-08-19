package com.ss.android.ugc.aweme.ml.impl.manufacturer;

import X.ServiceConnectionC21740119vw;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.ml.impl.manufacturer.MiSafetyDetectServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.security.xsof.IMiSafetyDetectCallback;
import com.xiaomi.security.xsof.IMiSafetyDetectServer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.ALambdaS876S0100000_45;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class MiSafetyDetectServiceImpl {
    public static final Lazy<MiSafetyDetectServiceImpl> LJIIJJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS343S0000000_45.get$arr$(12));
    public boolean LIZLLL;
    public IMiSafetyDetectServer LJ;
    public Boolean LJI;
    public List<String> LJII;
    public JSONObject LJIIIIZZ;
    public long LJIIIZ;
    public final Context LIZ = AppContextManager.INSTANCE.getApplicationContext();
    public final String LIZIZ = "5571750917924";
    public final String LIZJ = "2882303761517509924";
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS876S0100000_45(this, 3));
    public final ServiceConnectionC21740119vw LJIIJ = new ServiceConnection() { // from class: X.19vw
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            MiSafetyDetectServiceImpl miSafetyDetectServiceImpl = this.a;
            miSafetyDetectServiceImpl.LIZLLL = false;
            miSafetyDetectServiceImpl.LJ = null;
        }

        public final void LIZ(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            MiSafetyDetectServiceImpl miSafetyDetectServiceImpl = this.a;
            miSafetyDetectServiceImpl.LIZLLL = true;
            miSafetyDetectServiceImpl.LJ = IMiSafetyDetectServer.Stub.asInterface(service);
            final MiSafetyDetectServiceImpl miSafetyDetectServiceImpl2 = this.a;
            miSafetyDetectServiceImpl2.getClass();
            try {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                IMiSafetyDetectServer iMiSafetyDetectServer = miSafetyDetectServiceImpl2.LJ;
                if (iMiSafetyDetectServer != null) {
                    iMiSafetyDetectServer.getTrustDeviceStatusInfo(miSafetyDetectServiceImpl2.LIZ(), string, 2, new IMiSafetyDetectCallback.Stub() { // from class: X.19vz
                        @Override // com.xiaomi.security.xsof.IMiSafetyDetectCallback
                        public final void onResult(String result, int i) throws JSONException {
                            Intrinsics.checkNotNullParameter(result, "result");
                            JSONObject jSONObjectOptJSONObject = new JSONObject(result).optJSONObject("data");
                            JSONObject jSONObject = new JSONObject();
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("unlock_l1");
                                if (strOptString != null) {
                                    jSONObject.putOpt("unlock_l1", strOptString);
                                }
                                String strOptString2 = jSONObjectOptJSONObject.optString("unlock_l2");
                                if (strOptString2 != null) {
                                    jSONObject.putOpt("unlock_l2", strOptString2);
                                }
                                String strOptString3 = jSONObjectOptJSONObject.optString("root_l1");
                                if (strOptString3 != null) {
                                    jSONObject.putOpt("root_l1", strOptString3);
                                }
                                String strOptString4 = jSONObjectOptJSONObject.optString("selinux_l1");
                                if (strOptString4 != null) {
                                    jSONObject.putOpt("selinux_l1", strOptString4);
                                }
                                String strOptString5 = jSONObjectOptJSONObject.optString("fr_counter_l1");
                                if (strOptString5 != null) {
                                    jSONObject.putOpt("fr_counter_l1", strOptString5);
                                }
                            }
                            miSafetyDetectServiceImpl2.LJIIIIZZ = jSONObject;
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.MiSafetyDetectServiceImpl", "trustDeviceStatusDetect", "java/lang/Throwable", ProfileManager.VERSION);
            }
            final MiSafetyDetectServiceImpl miSafetyDetectServiceImpl3 = this.a;
            miSafetyDetectServiceImpl3.getClass();
            try {
                IMiSafetyDetectServer iMiSafetyDetectServer2 = miSafetyDetectServiceImpl3.LJ;
                if (iMiSafetyDetectServer2 != null) {
                    iMiSafetyDetectServer2.getRiskAppList(miSafetyDetectServiceImpl3.LIZ(), new IMiSafetyDetectCallback.Stub() { // from class: X.19vy
                        @Override // com.xiaomi.security.xsof.IMiSafetyDetectCallback
                        public final void onResult(String result, int i) {
                            String strOptString;
                            Intrinsics.checkNotNullParameter(result, "result");
                            JSONArray jSONArray = new JSONArray(result);
                            ArrayList arrayList = new ArrayList();
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("packageName")) != null) {
                                    arrayList.add(strOptString);
                                }
                            }
                            miSafetyDetectServiceImpl3.LJII = arrayList;
                        }
                    });
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.im.man2.MiSafetyDetectServiceImpl", "riskAppsDetect", "java/lang/Throwable", ProfileManager.VERSION);
            }
            final MiSafetyDetectServiceImpl miSafetyDetectServiceImpl4 = this.a;
            miSafetyDetectServiceImpl4.getClass();
            try {
                IMiSafetyDetectServer iMiSafetyDetectServer3 = miSafetyDetectServiceImpl4.LJ;
                if (iMiSafetyDetectServer3 != null) {
                    iMiSafetyDetectServer3.getSimulatedTouchResult(miSafetyDetectServiceImpl4.LIZ(), miSafetyDetectServiceImpl4.LJIIIZ, new IMiSafetyDetectCallback.Stub() { // from class: X.19w0
                        @Override // com.xiaomi.security.xsof.IMiSafetyDetectCallback
                        public final void onResult(String result, int i) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            JSONObject jSONObject = new JSONObject(result);
                            miSafetyDetectServiceImpl4.LJI = Boolean.valueOf(jSONObject.optBoolean("result", false));
                        }
                    });
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ml.im.man2.MiSafetyDetectServiceImpl", "simulatedTouchDetect", "java/lang/Throwable", ProfileManager.VERSION);
            }
            final MiSafetyDetectServiceImpl miSafetyDetectServiceImpl5 = this.a;
            C20011913Bq.LIZIZ(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: X.19vv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MiSafetyDetectServiceImpl miSafetyDetectServiceImpl6 = miSafetyDetectServiceImpl5;
                    if (miSafetyDetectServiceImpl6.LIZLLL) {
                        try {
                            miSafetyDetectServiceImpl6.LIZ.unbindService(miSafetyDetectServiceImpl6.LJIIJ);
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ml.im.man2.MiSafetyDetectServiceImpl", "unbindMiSafetyService", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        miSafetyDetectServiceImpl6.LIZLLL = false;
                    }
                }
            });
        }
    };

    public final String LIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PACKAGE_NAME", this.LIZ.getPackageName());
            jSONObject.put("APP_KEY", this.LIZIZ);
            jSONObject.put("APP_ID", this.LIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.MiSafetyDetectServiceImpl", "gcompj", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
