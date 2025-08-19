package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C1017630cTm;
import X.C1275590jBq;
import X.C1276870jDu;
import X.C1276890jDw;
import X.C1276900jDx;
import X.InterfaceC1017640cTn;
import android.content.Context;
import android.util.Base64OutputStream;
import com.bytedance.android.sniper.VerifyBitmapException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SniperReportTask implements LegoTask {
    public static final SniperReportTask a = new SniperReportTask();
    public static final byte[] b = new byte[8192];
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(1252));

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    public final Keva LIZJ() {
        return (Keva) c.getValue();
    }

    public static String LIZ(File file) throws Throwable {
        if (file != null && file.exists()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 0);
                Throwable th = null;
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    while (true) {
                        try {
                            byte[] bArr = b;
                            int i = bufferedInputStream.read(bArr);
                            if (i != -1) {
                                base64OutputStream.write(bArr, 0, i);
                            } else {
                                CloseableKt.closeFinally(bufferedInputStream, null);
                                String string = byteArrayOutputStream.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                CloseableKt.closeFinally(base64OutputStream, null);
                                return string;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.all4.sni", "bas2encfi", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                    CloseableKt.closeFinally(bufferedInputStream, th);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                th = null;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.le.ta.all4.sni", "bas2encfi", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            th = th6;
                            th = th5;
                            CloseableKt.closeFinally(base64OutputStream, th);
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.all4.sni", "bas2encfi", "java/io/IOException", ProfileManager.VERSION);
                return "";
            }
        } else {
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws IOException {
        int i;
        C1276890jDw c1276890jDw;
        if (C1275590jBq.LIZIZ()) {
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: X.0jDv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1276890jDw c1276890jDw2 = C1276870jDu.LIZ().LIZ;
                    if (c1276890jDw2 != null) {
                        c1276890jDw2.LIZLLL = true;
                    }
                }
            }, 60000L);
        }
        if ((C1275590jBq.LIZ & 16) != 0 && C1275590jBq.LIZ()) {
            long j = LIZJ().getLong("sniper_upload_version_code", 0L);
            long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
            if (j == updateVersionCode) {
                long j2 = LIZJ().getLong("sniper_upload_time", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = LIZJ().getInt("upload_interval_day", 0);
                if (1 <= i2 && i2 < 5) {
                    i = 1;
                } else {
                    i = i2 / 4;
                }
                if (jCurrentTimeMillis - j2 >= i * 86400000 && (c1276890jDw = C1276870jDu.LIZ().LIZ) != null) {
                    try {
                        File fileLIZIZ = c1276890jDw.LIZIZ(false);
                        if (fileLIZIZ != null) {
                            File fileLIZIZ2 = c1276890jDw.LIZIZ(true);
                            if (fileLIZIZ2 != null) {
                                C1276900jDx c1276900jDx = c1276890jDw.LIZIZ;
                                if (c1276900jDx == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("config");
                                }
                                InterfaceC1017640cTn interfaceC1017640cTn = c1276900jDx.LIZLLL;
                                if (interfaceC1017640cTn != null) {
                                    ((C1017630cTm) interfaceC1017640cTn).LIZ(fileLIZIZ, fileLIZIZ2);
                                    return;
                                }
                                return;
                            }
                            C1276900jDx c1276900jDx2 = c1276890jDw.LIZIZ;
                            if (c1276900jDx2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("config");
                            }
                            InterfaceC1017640cTn interfaceC1017640cTn2 = c1276900jDx2.LIZLLL;
                            if (interfaceC1017640cTn2 != null) {
                                ((C1017630cTm) interfaceC1017640cTn2).LIZ(fileLIZIZ, null);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (VerifyBitmapException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sniper.Sniper", "reportAssembleUploadData", "com/bytedance/android/sniper/VerifyBitmapException", ProfileManager.VERSION);
                        return;
                    }
                }
                return;
            }
            LIZJ().storeLong("sniper_upload_version_code", updateVersionCode);
            LIZJ().storeInt("upload_interval_day", 0);
            LIZJ().storeLong("sniper_upload_time", 0L);
        }
    }
}
