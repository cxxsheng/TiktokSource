package com.ss.android.ugc.aweme.legoImp.task;

import X.C1274260j9h;
import X.C930630aDS;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveHprofUploadImpl {
    public static SharedPreferences LIZ;
    public static final C1274260j9h LIZIZ = new C1274260j9h();
    public static String LIZJ = "";

    public static final class Companion {
        public static void LIZJ(File file, boolean z) {
            String str;
            if (file.exists() && z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            HashMap map = new HashMap();
            if (z) {
                str = "upload_success";
            } else {
                str = "upload_fail";
            }
            map.put("dump_status", str);
            LIZ(null, map);
        }

        public static void LIZIZ(Context context, File targetZipFile) {
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(targetZipFile, "targetZipFile");
            if (LiveHprofUploadImpl.LIZ == null) {
                LiveHprofUploadImpl.LIZ = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_dump_hprof_meta", 0);
            }
            SharedPreferences sharedPreferences = LiveHprofUploadImpl.LIZ;
            String str = "";
            if (sharedPreferences != null && (string = sharedPreferences.getString("meta_info", "")) != null) {
                str = string;
            }
            LiveHprofUploadImpl.LIZJ = str;
            ILiveCrashApi.LIZ.getClass();
            C930630aDS.LIZ().getUploadInfo(1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(targetZipFile, 581), 221), new AConsumerS109S0100000_22((Function1) AFLambdaS356S0000000_4.get$arr$(393), 221));
        }

        public static void LIZ(Context context, HashMap extra) {
            boolean z;
            String string;
            String string2 = "oom";
            Intrinsics.checkNotNullParameter(extra, "extra");
            try {
                extra.put("dump_type", "oom");
                String str = LiveHprofUploadImpl.LIZJ;
                if (str == null || str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strValueOf = "";
                if (z && context != null) {
                    if (LiveHprofUploadImpl.LIZ == null) {
                        LiveHprofUploadImpl.LIZ = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_dump_hprof_meta", 0);
                    }
                    SharedPreferences sharedPreferences = LiveHprofUploadImpl.LIZ;
                    if (sharedPreferences == null || (string = sharedPreferences.getString("meta_info", "")) == null) {
                        string = "";
                    }
                    LiveHprofUploadImpl.LIZJ = string;
                    if (string.length() == 0) {
                        return;
                    }
                }
                String str2 = LiveHprofUploadImpl.LIZJ;
                if (str2 != null) {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (!jSONObject.isNull("dump_type")) {
                        string2 = JSONObjectProtectorUtils.getString(jSONObject, "dump_type");
                    }
                    extra.put("dump_type", string2);
                    if (!jSONObject.isNull("room_id")) {
                        strValueOf = String.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "room_id"));
                    }
                    extra.put("room_id", strValueOf);
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("livesdk_ttlive_start_live_dump_info", new JSONObject(extra.toString()), "com.ss.android.ugc.aweme.legoImp.task.LiveHprofUploadImpl", "com.ss.android.ugc.aweme.legoImp.task.LiveHprofUploadImpl$Companion", "reportDumpInfo", "(Ljava/util/HashMap;Landroid/content/Context;)V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.liv414", "rdumi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
