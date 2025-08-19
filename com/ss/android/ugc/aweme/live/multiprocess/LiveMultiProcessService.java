package com.ss.android.ugc.aweme.live.multiprocess;

import X.AbstractBinderC460640Hv9;
import X.C461010Hvk;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.multiprocess.LiveMultiProcessService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes3.dex */
public final class LiveMultiProcessService extends Service {
    public static final C461010Hvk Companion = new Object() { // from class: X.0Hvk
    };
    public final AbstractBinderC460640Hv9 stub = new AbstractBinderC460640Hv9() { // from class: X.0Hvi
        @Override // X.InterfaceC460630Hv8
        public final void LJJJ() {
            ALogger.i("LiveMultiProcessService", "LiveMultiProcessService,kill self");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveMultiProcessService$stub$1_killSelf");
            final LiveMultiProcessService liveMultiProcessService = this.b;
            transmitHandler.post(new Runnable() { // from class: X.0Hvj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALogger.i("LiveMultiProcessService", "LiveMultiProcessService,handler postDelay");
                    liveMultiProcessService.finishAllActivity();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                }
            });
        }

        @Override // X.InterfaceC460630Hv8
        public final ParcelFileDescriptor LJJIFFI(int i) {
            if (i == 0) {
                return this.b.getRoomDataPFD();
            }
            if (i == 1) {
                return this.b.getLastFramePFD();
            }
            return null;
        }
    };

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public final AbstractBinderC460640Hv9 getStub() {
        return this.stub;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ALogger.i("LiveMultiProcessService", "LiveMultiProcessService,onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ALogger.i("LiveMultiProcessService", "LiveMultiProcessService,onDestroy");
    }

    public final void finishAllActivity() {
        List<Activity> allActivity;
        ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
        if (iLiveHostOuterServiceLJ != null && (allActivity = iLiveHostOuterServiceLJ.getAllActivity()) != null) {
            for (Activity activity : allActivity) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("finish activity:");
                sb.append(activity);
                ALogger.i("LiveMultiProcessService", StringBuilderCache.release(sb));
                activity.finish();
            }
        }
    }

    public final ParcelFileDescriptor getLastFramePFD() throws NoSuchMethodException, SecurityException, IOException {
        Bitmap lastFrame;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
        if (liveService != null && (lastFrame = liveService.getLastFrame()) != null) {
            try {
                int byteCount = lastFrame.getByteCount();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start use share memory,bitmap size:");
                sb.append(byteCount);
                ALogger.i("LiveMultiProcessService", StringBuilderCache.release(sb));
                MemoryFile memoryFile = new MemoryFile("live_share_memory_bitmap", byteCount + 4);
                Method declaredMethod = memoryFile.getClass().getDeclaredMethod("getFileDescriptor", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, memoryFile, new Object[0]);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("return descriptor");
                sb2.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                ALogger.i("LiveMultiProcessService", StringBuilderCache.release(sb2));
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof FileDescriptor) {
                    OutputStream outputStream = memoryFile.getOutputStream();
                    outputStream.write(intToBytesBigEndian(byteCount));
                    lastFrame.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                    outputStream.close();
                    return ParcelFileDescriptor.dup((FileDescriptor) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.multiprocess.LiveMultiProcessService", "getLastFramePFD", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveMultiProcessService", e);
                return null;
            }
        }
        return null;
    }

    public final ParcelFileDescriptor getRoomDataPFD() throws NoSuchMethodException, IOException, SecurityException {
        String multiProcessShareData;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
        if (liveService != null) {
            multiProcessShareData = liveService.getMultiProcessShareData();
        } else {
            multiProcessShareData = null;
        }
        if (multiProcessShareData != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config length:");
            sb.append(multiProcessShareData.length());
            ALogger.i("LiveMultiProcessService", StringBuilderCache.release(sb));
            byte[] bytes = multiProcessShareData.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            try {
                int length = bytes.length;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start use share memory,data size:");
                sb2.append(length);
                ALogger.i("LiveMultiProcessService", StringBuilderCache.release(sb2));
                MemoryFile memoryFile = new MemoryFile("live_shared_memory_data", length + 4);
                OutputStream outputStream = memoryFile.getOutputStream();
                outputStream.write(intToBytesBigEndian(length));
                outputStream.write(bytes);
                outputStream.flush();
                outputStream.close();
                Method declaredMethod = memoryFile.getClass().getDeclaredMethod("getFileDescriptor", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, memoryFile, new Object[0]);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("return descriptor");
                sb3.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                ALogger.i("LiveMultiProcessService", StringBuilderCache.release(sb3));
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof FileDescriptor) {
                    return ParcelFileDescriptor.dup((FileDescriptor) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.multiprocess.LiveMultiProcessService", "getRoomDataPFD", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveMultiProcessService", e);
            }
        }
        return null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ALogger.i("LiveMultiProcessService", "LiveMultiProcessService,onBind");
        return this.stub;
    }

    private final byte[] intToBytesBigEndian(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        byte[] bArrArray = byteBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public static void com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(LiveMultiProcessService liveMultiProcessService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        liveMultiProcessService.com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService__attachBaseContext$___twin___(context);
    }

    public static int com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(LiveMultiProcessService liveMultiProcessService, Intent intent, int i, int i2) {
        int iCom_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService__onStartCommand$___twin___ = liveMultiProcessService.com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(LiveMultiProcessService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LiveMultiProcessService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LiveMultiProcessService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessService__onStartCommand$___twin___;
    }
}
