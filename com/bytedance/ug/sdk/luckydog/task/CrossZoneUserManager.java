package com.bytedance.ug.sdk.luckydog.task;

import X.RunnableC20474214xF;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IHasActionCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.CrossZoneUserType;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkExceptionUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.task.CrossZoneUserManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class CrossZoneUserManager {
    public static final CrossZoneUserManager INSTANCE = new CrossZoneUserManager();
    public static final TransmitHandler LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static String LJFF;
    public static int LJI;
    public static Long LJII;
    public static CrossZoneUserType LJIIIIZZ;
    public static Boolean LJIIIZ;
    public static IHasActionCallback LJIIJ;
    public static volatile boolean LJIIJJI;
    public static final AtomicBoolean LJIIL;
    public static final AtomicBoolean LJIILIIL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CrossZoneUserManager_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LJFF = "";
        LJIIL = new AtomicBoolean(false);
        LJIILIIL = new AtomicBoolean(false);
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "CrossZoneUserManager_<clinit>_mHandler");
    }

    public final void uploadCrossZoneAckAction(final String str, final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadCrossZoneAckAction called, crossToken:");
        sb.append(str);
        sb.append(", taskType:");
        sb.append(i);
        LuckyDogLogger.i("CrossZoneUserManager", StringBuilderCache.release(sb));
        if (LIZIZ) {
            LuckyDogLogger.i("CrossZoneUserManager", "request is not finish");
            return;
        }
        if (!LIZJ) {
            LuckyDogLogger.i("CrossZoneUserManager", "privacy not OK pending.");
            LIZLLL = true;
            LJFF = str;
            LJI = i;
            return;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (TextUtils.isEmpty(luckyDogApiConfigManager.getDeviceId()) && LuckyDogApiConfigManager.LIZ() && !LJIIL.get()) {
            LuckyDogLogger.i("CrossZoneUserManager", "请求ack_action之前检测到没有did, 强制等待");
            LJ = true;
            LJFF = str;
            LJI = i;
            return;
        }
        LIZIZ = true;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "response empty";
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("开始请求ack_action接口, crossToken: ");
        sb2.append(str);
        sb2.append(", taskType: ");
        sb2.append(i);
        LuckyDogLogger.i("CrossZoneUserManager", StringBuilderCache.release(sb2));
        luckyDogApiConfigManager.execute(new Runnable() { // from class: X.14xH
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v14, types: [T, java.lang.Object, java.lang.String] */
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z = true;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cross_token", str);
                    jSONObject.put("luckydog_task_type", i);
                    String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/ack_action/", jSONObject, true).body();
                    if (!TextUtils.isEmpty(strBody)) {
                        booleanRef.element = true;
                        JSONObject jSONObject2 = new JSONObject(strBody);
                        intRef.element = jSONObject2.optInt("err_no");
                        Ref.ObjectRef objectRef2 = objectRef;
                        ?? OptString = jSONObject2.optString("err_tips", "nil");
                        Intrinsics.checkExpressionValueIsNotNull(OptString, "res.optString(\"err_tips\", \"nil\")");
                        objectRef2.element = OptString;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.CrossZoneUserManager$uploadCrossZoneAckAction$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objectRef.element = "exception caught: " + th.getLocalizedMessage();
                    intRef.element = NetworkExceptionUtil.checkApiException(LuckyDogApiConfigManager.INSTANCE.getAppContext(), th);
                }
                LuckyDogLogger.i("CrossZoneUserManager", "ack_action接口请求结束, errNo:" + intRef.element + ", msg:" + ((String) objectRef.element));
                if (booleanRef.element) {
                    C20474714xK c20474714xK = C20474714xK.LJIIIIZZ;
                    LuckyDogTaskManager.INSTANCE.getClass();
                    c20474714xK.LIZIZ(LuckyDogTaskManager.LIZ(), CrossZoneUserType.TYPE_ACQUAINTANCE, "case_ack_action");
                } else {
                    C20474714xK c20474714xK2 = C20474714xK.LJIIIIZZ;
                    LuckyDogTaskManager.INSTANCE.getClass();
                    c20474714xK2.LIZIZ(LuckyDogTaskManager.LIZ(), null, "case_ack_action");
                }
                int i2 = intRef.element;
                if (i2 != 0) {
                    z = false;
                }
                LuckyDogEventHelper.onAckActionEvent(z, i2, (String) objectRef.element);
                CrossZoneUserManager.INSTANCE.getClass();
                CrossZoneUserManager.LIZIZ = false;
            }
        });
    }

    public final void checkIsCrossZoneUser(long j, CrossZoneUserType crossZoneUserType, boolean z, IHasActionCallback iHasActionCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkIsCrossZoneUser called, actionAfter:");
        sb.append(j);
        sb.append(", actionFilter:");
        sb.append(crossZoneUserType.getValue());
        sb.append(", withRecord:");
        sb.append(z);
        LuckyDogLogger.i("CrossZoneUserManager", StringBuilderCache.release(sb));
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (TextUtils.isEmpty(luckyDogApiConfigManager.getDeviceId()) && LuckyDogApiConfigManager.LIZ() && !LJIILIIL.get()) {
            LuckyDogLogger.i("CrossZoneUserManager", "请求has_action之前检测到没有did, 强制等待");
            LJII = Long.valueOf(j);
            LJIIIIZZ = crossZoneUserType;
            LJIIIZ = Boolean.valueOf(z);
            LJIIJ = iHasActionCallback;
            LJIIJJI = true;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("开始请求has_action接口, actionAfter:");
        sb2.append(j);
        sb2.append(", actionFilter:");
        sb2.append(crossZoneUserType.getValue());
        sb2.append(", withRecord:");
        sb2.append(z);
        LuckyDogLogger.i("CrossZoneUserManager", StringBuilderCache.release(sb2));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "response empty";
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = false;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        luckyDogApiConfigManager.execute(new RunnableC20474214xF(j, crossZoneUserType, z, booleanRef, objectRef2, booleanRef2, objectRef, intRef, iHasActionCallback));
    }
}
