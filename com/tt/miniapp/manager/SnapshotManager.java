package com.tt.miniapp.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.util.ProcessUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class SnapshotManager {
    public static final ConcurrentHashMap<String, String> sSnapshotIdToFilePathMap = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedQueue<AbsSnapshotFetcher> sSnapshotFetcherList = new ConcurrentLinkedQueue<>();

    public static void clearCacheSnapshot() {
        BdpLogger.i("SnapshotManager", "clearCacheSnapshot");
        sSnapshotIdToFilePathMap.clear();
        sSnapshotFetcherList.clear();
    }

    public static String getSnapshotSuffix() {
        String processIdentify = getProcessIdentify();
        processIdentify.getClass();
        if (!processIdentify.equals(":miniappX")) {
            if (!processIdentify.equals("hostProcess")) {
                return "";
            }
            return ".h";
        }
        return ".mx";
    }

    public static String getProcessIdentify() {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (ProcessUtils.isMainProcess(hostApplication)) {
            return "hostProcess";
        }
        ProcessMonitor processMonitorWithProcessName = ProcessManager.getProcessMonitorWithProcessName(ProcessUtils.getCurProcessName(hostApplication));
        if (processMonitorWithProcessName != null) {
            return processMonitorWithProcessName.processIdentity;
        }
        return "";
    }

    public static void clearSnapshotDir(Context context) {
        getClearSnapshotDirTask(context).start();
    }

    public static byte[] compressSnapshot(Bitmap bitmap) {
        byte[] byteArray;
        if (bitmap == null) {
            return null;
        }
        int i = 100;
        do {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            i -= 20;
            if (byteArray.length < 524288) {
                break;
            }
        } while (i > 60);
        return byteArray;
    }

    public static byte[] compressSnapshotPng(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static Chain<Object> getClearSnapshotDirTask(final Context context) {
        Chain<Object> chainCreate = Chain.create();
        chainCreate.postOnCPU();
        return chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: com.tt.miniapp.manager.SnapshotManager.1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Object obj, Flow flow) {
                IOUtils.clearDir(SnapshotManager.getSnapshotDir(context));
                return null;
            }
        });
    }

    public static File getSnapshotDir(Context context) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "miniapp_ss");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static void getSnapShotFilePath(final AbsSnapshotFetcher absSnapshotFetcher) {
        ConcurrentHashMap<String, String> concurrentHashMap = sSnapshotIdToFilePathMap;
        synchronized (concurrentHashMap) {
            String str = concurrentHashMap.get(absSnapshotFetcher.snapshotId);
            if (str == null) {
                sSnapshotFetcherList.add(absSnapshotFetcher);
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.delayedMillis(absSnapshotFetcher.timeout);
                builder.onCPU();
                builder.runnable(new Runnable() { // from class: com.tt.miniapp.manager.SnapshotManager.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (SnapshotManager.sSnapshotFetcherList.remove(absSnapshotFetcher)) {
                            absSnapshotFetcher.onTimeout();
                        }
                    }
                });
                builder.build().start();
                return;
            }
            absSnapshotFetcher.onSuccess(str);
            concurrentHashMap.remove(absSnapshotFetcher.snapshotId);
        }
    }

    public static void invalidateWebView(View view) {
        if (view instanceof WebView) {
            view.invalidate();
            return;
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() == 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            invalidateWebView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String bitmapToBase64(android.graphics.Bitmap r14) throws java.lang.Throwable {
        /*
            java.lang.String r13 = "bitmapToBase64 finally"
            java.lang.String r6 = "SnapshotManager"
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r7 = "bittbas2"
            java.lang.String r5 = "c.tt.m.man.SnapshotManager"
            r14.prepareToDraw()
            r12 = 1
            r4 = 2
            r3 = 0
            r11 = 0
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L6e
            r10.<init>()     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L6e
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L6b
            r0 = 10
            r14.compress(r1, r0, r10)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L6b
            r10.flush()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L6b
            r10.close()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L6b
            byte[] r0 = r10.toByteArray()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L6b
            java.lang.String r11 = android.util.Base64.encodeToString(r0, r3)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L6b
            r10.flush()     // Catch: java.io.IOException -> L5d
            r10.close()     // Catch: java.io.IOException -> L5d
            return r11
        L34:
            r2 = move-exception
            goto L38
        L36:
            r2 = move-exception
            r10 = r11
        L38:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L6b
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = "bitmapToBase64"
            r1[r3] = r0     // Catch: java.lang.Throwable -> L6b
            r1[r12] = r2     // Catch: java.lang.Throwable -> L6b
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r6, r1)     // Catch: java.lang.Throwable -> L6b
            if (r10 == 0) goto L6a
            r10.flush()     // Catch: java.io.IOException -> L4f
            r10.close()     // Catch: java.io.IOException -> L4f
            return r11
        L4f:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r8, r9)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r3] = r13
            r0[r12] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r6, r0)
            return r11
        L5d:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r8, r9)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r3] = r13
            r0[r12] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r6, r0)
        L6a:
            return r11
        L6b:
            r2 = move-exception
            r11 = r10
            goto L6f
        L6e:
            r2 = move-exception
        L6f:
            if (r11 == 0) goto L85
            r11.flush()     // Catch: java.io.IOException -> L78
            r11.close()     // Catch: java.io.IOException -> L78
            throw r2
        L78:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r8, r9)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r3] = r13
            r0[r12] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r6, r0)
        L85:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.manager.SnapshotManager.bitmapToBase64(android.graphics.Bitmap):java.lang.String");
    }

    public static abstract class AbsSnapshotFetcher {
        public final boolean removeSnapshotCache;
        public final String snapshotId;
        public final long timeout;

        public abstract void onError(String str);

        public abstract void onSuccess(String str);

        public abstract void onTimeout();

        public AbsSnapshotFetcher(String str, long j) {
            this(str, j, false);
        }

        public AbsSnapshotFetcher(String str, long j, boolean z) {
            this.snapshotId = str;
            this.timeout = j;
            this.removeSnapshotCache = z;
        }
    }

    public static Bitmap getSnapshot(Activity activity, boolean z) {
        return getSnapshot(activity, -1, z);
    }

    public static byte[] compressSnapshotWithQuality(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap getBitmapFromFile(String str, boolean z) throws Throwable {
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenStream = IOUtils.openStream(new File(str));
            if (inputStreamOpenStream == null) {
                IOUtils.close(inputStreamOpenStream);
                return null;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenStream, null, options);
                if (z) {
                    IOUtils.delete(new File(str));
                }
                IOUtils.close(inputStreamOpenStream);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenStream;
                IOUtils.close(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static BitmapDrawable getSnapshotDrawableFromFile(Resources resources, String str) {
        try {
            return getSnapshotDrawableFromFile(resources, str, -1, -1);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.SnapshotManager", "getSnapshotDrawableFromFile", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            BdpLogger.e("SnapshotManager", "getSnapshotDrawableFromFile OutOfMemoryError:", e);
            IOUtils.delete(new File(str));
            return null;
        }
    }

    public static void notifySnapshotFailed(String str, String str2) {
        Iterator<AbsSnapshotFetcher> it = sSnapshotFetcherList.iterator();
        synchronized (sSnapshotIdToFilePathMap) {
            while (it.hasNext()) {
                AbsSnapshotFetcher next = it.next();
                if (next.snapshotId.equals(str)) {
                    next.onError(str2);
                    it.remove();
                }
            }
            sSnapshotIdToFilePathMap.remove(str);
        }
    }

    public static void notifySnapshotFinish(String str, String str2) {
        Iterator<AbsSnapshotFetcher> it = sSnapshotFetcherList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            AbsSnapshotFetcher next = it.next();
            if (next.snapshotId.equals(str)) {
                next.onSuccess(str2);
                it.remove();
                z |= next.removeSnapshotCache;
            }
        }
        if (z) {
            sSnapshotIdToFilePathMap.remove(str);
        }
    }

    public static File saveSnapshotFile(Context context, byte[] bArr) {
        if (context != null && bArr != null) {
            File snapshotDir = getSnapshotDir(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(getSnapshotSuffix());
            File file = new File(snapshotDir, StringBuilderCache.release(sb));
            try {
                IOUtils.writeBytesToFile(file.getAbsolutePath(), bArr);
                return file;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.man.SnapshotManager", "saveSnapshotFile", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    public static String startSnapshot(final Activity activity, final boolean z) {
        BdpLogger.i("SnapshotManager", "preloadSnapshot activity:", activity);
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != 0) {
            viewGroup = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadSnapshot");
        sb.append(System.currentTimeMillis());
        final String strRelease = StringBuilderCache.release(sb);
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.tt.miniapp.manager.SnapshotManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpSnapshotService.SnapshotResponse snapshotResponseRequestViewSnapshot = ((BdpSnapshotService) BdpManager.getInst().getService(BdpSnapshotService.class)).requestViewSnapshot(z, viewGroup, new BdpSnapshotService.SnapshotRequest(Bitmap.Config.ARGB_8888, Collections.singletonList(new BdpSnapshotService.AbsSnapshotProcessor() { // from class: X.0J9l
                    public final float LIZ = 0.5f;

                    public final String toString() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("BdpSnapshotSampleProcessor(sampleRate=");
                        sb2.append(this.LIZ);
                        sb2.append(')');
                        return StringBuilderCache.release(sb2);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService.AbsSnapshotProcessor
                    public final Bitmap afterSnapshot(Bitmap bitmap) {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handle sample rate: ");
                        sb2.append(this.LIZ);
                        BdpLogger.i("BdpSnapshotSampleProcessor", StringBuilderCache.release(sb2));
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        Matrix matrix = new Matrix();
                        float f = this.LIZ;
                        matrix.setScale(f, f);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(bitmap,\n   …ate) },\n            true)");
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }
                })));
                if (snapshotResponseRequestViewSnapshot.getSuccess()) {
                    SnapshotManager.saveSnapshotFile(activity, strRelease, SnapshotManager.compressSnapshotPng(snapshotResponseRequestViewSnapshot.getBitmap()));
                } else {
                    SnapshotManager.notifySnapshotFailed(strRelease, snapshotResponseRequestViewSnapshot.getErrorMsg());
                }
            }
        });
        return strRelease;
    }

    public static Bitmap getCropBitmap(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i <= 0 || i >= width) {
            i = width;
        }
        if (i2 <= 0 || i2 >= height) {
            i2 = height;
        }
        if (i == width && i2 == height) {
            return bitmap;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, i, i2);
    }

    public static Bitmap getSnapshot(Activity activity, int i, boolean z) {
        if (activity == null) {
            BdpLogger.e("SnapshotManager", "getSnapshot activity == null");
            return null;
        }
        return generateSnapshot(activity, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    public static Bitmap generateSnapshot(Activity activity, int i, boolean z) {
        ViewGroup viewGroupCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        BdpLogger.i("SnapshotManager", "generateCacheSnapshot activity:", activity);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        if (i != -1) {
            ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
            viewGroupCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == 0) {
                viewGroupCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            }
        } else {
            viewGroupCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        }
        if (viewGroupCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewGroup = viewGroupCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        }
        try {
            invalidateWebView(viewGroup);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.SnapshotManager", "generateSnapshot", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.logOrThrow("SnapshotManager", e);
        }
        BdpSnapshotService.SnapshotResponse snapshotResponseRequestViewSnapshot = ((BdpSnapshotService) BdpManager.getInst().getService(BdpSnapshotService.class)).requestViewSnapshot(z, viewGroup, new BdpSnapshotService.SnapshotRequest(Bitmap.Config.RGB_565, null));
        BdpLogger.i("SnapshotManager", "generatedCacheSnapshot finish");
        return snapshotResponseRequestViewSnapshot.getBitmap();
    }

    public static File saveSnapshotFile(Context context, String str, byte[] bArr) {
        File fileSaveSnapshotFile = saveSnapshotFile(context, bArr);
        if (fileSaveSnapshotFile != null) {
            BdpLogger.i("SnapshotManager", "saveSnapshotFile: ", str);
            ConcurrentHashMap<String, String> concurrentHashMap = sSnapshotIdToFilePathMap;
            synchronized (concurrentHashMap) {
                concurrentHashMap.put(str, fileSaveSnapshotFile.getAbsolutePath());
                notifySnapshotFinish(str, fileSaveSnapshotFile.getAbsolutePath());
            }
            return fileSaveSnapshotFile;
        }
        return fileSaveSnapshotFile;
    }

    public static BitmapDrawable getSnapshotDrawableFromFile(Resources resources, String str, int i, int i2) {
        Bitmap bitmapFromFile = getBitmapFromFile(str, true);
        if (bitmapFromFile == null) {
            return null;
        }
        return new BitmapDrawable(resources, getCropBitmap(bitmapFromFile, i, i2));
    }
}
