package com.bytedance.mt.protector;

import X.C0I25;
import X.C1258460ikD;
import X.InterfaceC1258270iju;
import Y.AConsumerS73S0101000_27;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.MethodTrace;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public class MethodTrace {
    public static Disposable disposable = null;
    public static boolean sAutoUpload = false;
    public static int[] sBuffer = null;
    public static int sBufferSize = 0;
    public static String sBuildUUID = "";
    public static Context sContext = null;
    public static int sHigher = 0;
    public static int sIndex = -1;
    public static boolean sInit = false;
    public static int sInterestType = 0;
    public static int sLower = 0;
    public static int sMethodCount = 0;
    public static int sRandomZone = -1;
    public static int sStartUpId = -1;
    public static int[] sTmpBuffer1 = null;
    public static InterfaceC1258270iju sUploadCallback = null;
    public static int startUpIndex = -1;
    public static int[] sStartUpBuffer = new int[500000];
    public static final Random sRandom = new Random();
    public static boolean sIsUpLoading = false;
    public static boolean meetStartUpCondition = false;

    public static void disableTrace() {
        sInit = false;
        Disposable disposable2 = disposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static void setBuildUUID(String str) {
        sBuildUUID = str;
    }

    public static void setInterestType(int i) {
        sInterestType = i;
    }

    public static void setMethodCount(int i) {
        sMethodCount = i;
    }

    public static void setStartUpId(int i) {
        sStartUpId = i;
    }

    public static void i(int i) {
        if (!sInit) {
            return;
        }
        if (!meetStartUpCondition) {
            int i2 = startUpIndex + 1;
            startUpIndex = i2;
            if (i2 < 500000) {
                sStartUpBuffer[i2] = i;
            } else {
                startUpIndex = -1;
            }
        }
        if (i == sStartUpId) {
            meetStartUpCondition = true;
            InterfaceC1258270iju interfaceC1258270iju = sUploadCallback;
            final int[] iArr = sStartUpBuffer;
            C1258460ikD c1258460ikD = (C1258460ikD) interfaceC1258270iju;
            c1258460ikD.getClass();
            if (sStartUpId != -1) {
                ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                final String str = c1258460ikD.LIZ;
                final C0I25 c0i25 = c1258460ikD.LIZIZ;
                final Gson gson = c1258460ikD.LIZLLL;
                iOExecutor.execute(new Runnable() { // from class: X.0ikE
                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr2 = iArr;
                        String str2 = str;
                        C0I25 c0i252 = c0i25;
                        Gson gson2 = gson;
                        MethodTraceLauncher.MethodTraceApi methodTraceApi = (MethodTraceLauncher.MethodTraceApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://rig.bytedance.net").create(MethodTraceLauncher.MethodTraceApi.class);
                        HashSet hashSet = new HashSet();
                        for (int i3 : iArr2) {
                            hashSet.add(String.valueOf(Integer.valueOf(i3)));
                        }
                        try {
                            if (!hashSet.isEmpty()) {
                                HashMap map = new HashMap();
                                map.put("build_uuid", MethodTrace.sBuildUUID);
                                map.put("session_id", MethodTraceLauncher.LIZ);
                                map.put("device_id", str2);
                                map.put("method_trace", hashSet.toArray());
                                c0i252.getClass();
                                map.put("version_name", "35.5.0");
                                map.put("method_sum", Integer.valueOf(hashSet.size()));
                                C156X.LIZ().LIZIZ().getClass();
                                map.put("aid", 1128);
                                map.put("aos", "Android");
                                methodTraceApi.postMethodTraceV2(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), gson2.toJson(map)));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.met15.MethodTraceLauncher$1", "lambda$uploadStartUp$0", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        if (sStartUpId == -1 && !sIsUpLoading && i >= sLower && i <= sHigher) {
            try {
                int i3 = sIndex + 1;
                sIndex = i3;
                int i4 = sBufferSize;
                if (i3 < i4) {
                    sBuffer[i3] = i;
                    return;
                }
                sIsUpLoading = true;
                sIndex = -1;
                sAutoUpload = true;
                System.arraycopy(sBuffer, 0, sTmpBuffer1, 0, i4);
                InterfaceC1258270iju interfaceC1258270iju2 = sUploadCallback;
                C1258460ikD c1258460ikD2 = (C1258460ikD) interfaceC1258270iju2;
                c1258460ikD2.LIZ(sRandomZone, sTmpBuffer1);
                sIsUpLoading = false;
            } catch (Throwable unused) {
            }
        }
    }

    public static /* synthetic */ void lambda$init$0(InterfaceC1258270iju interfaceC1258270iju, int i, Long l) {
        try {
            int i2 = sIndex;
            if (i2 != -1) {
                if (!sAutoUpload) {
                    if (sIsUpLoading) {
                        return;
                    }
                    sIsUpLoading = true;
                    System.arraycopy(sBuffer, 0, sTmpBuffer1, 0, i2 + 1);
                    C1258460ikD c1258460ikD = (C1258460ikD) interfaceC1258270iju;
                    c1258460ikD.LIZ(sRandomZone, sTmpBuffer1);
                    sBuffer = new int[i];
                    sTmpBuffer1 = new int[i];
                    sIndex = -1;
                    sIsUpLoading = false;
                }
                sAutoUpload = false;
            }
        } catch (Exception unused) {
        }
    }

    public static void init(Context context, InterfaceC1258270iju interfaceC1258270iju, int i, int i2, int i3, int i4) {
        sContext = context;
        sUploadCallback = interfaceC1258270iju;
        if (sStartUpId == -1) {
            sBufferSize = i3;
            sBuffer = new int[i3];
            sTmpBuffer1 = new int[i3];
            int i5 = i2 / i;
            int iNextInt = sRandom.nextInt(i);
            sRandomZone = iNextInt;
            int i6 = iNextInt * i5;
            sLower = i6;
            if (iNextInt == i - 1) {
                sHigher = i2;
            } else {
                sHigher = i6 + i5;
            }
            disposable = Observable.interval(i4, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS73S0101000_27(interfaceC1258270iju, i3, 1));
        }
        sInit = true;
    }
}
