package com.ss.android.ugc.aweme.legoImp.task.jarvis;

import X.C0I8O;
import Y.AConsumerS98S0100000_10;
import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.utils.FileUtils;
import io.reactivex.Observable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class JarvisUploader {
    public static final AtomicBoolean LIZ = new AtomicBoolean();
    public static volatile IUploaderApi LIZIZ;

    public interface IUploaderApi {
        @Multipart
        @POST("/explore/api/v1/cprf")
        Observable<String> report(@Part("zip_file\"; filename=\"file.zip") RequestBody requestBody, @Part("params") RequestBody requestBody2);

        @POST("/explore/api/v1/bigJank")
        Observable<String> reportBigJank(@Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);
    }

    public static IUploaderApi LIZ() {
        if (LIZIZ == null) {
            synchronized (JarvisUploader.class) {
                if (LIZIZ == null) {
                    String str = "https://scalpel-perf.zijieapi.com";
                    if (LocalTest.get().scalpelUseBoeEnv()) {
                        str = "https://scalpel-perf.bytedance.net";
                    }
                    LIZIZ = (IUploaderApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).build().create(IUploaderApi.class);
                }
            }
        }
        return LIZIZ;
    }

    public static void LIZIZ(byte[] bArr, List<Header> list) {
        try {
            LIZ().reportBigJank(new TypedByteArray("application/octet-stream", bArr, new String[0]), 10485760, list).subscribe();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ja.jar", "rjanme", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Finally extract failed */
    public static void LIZLLL(File file, OutputStream outputStream) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        byte[] bArr = new byte[4096];
        ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
        try {
            for (File file2 : fileArrListFiles) {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i < 0) {
                            break;
                        } else {
                            zipOutputStream.write(bArr, 0, i);
                        }
                    }
                    zipOutputStream.closeEntry();
                    fileInputStream.close();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.jar", "zdirtstr1", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                    }
                    throw th;
                }
            }
            zipOutputStream.flush();
            zipOutputStream.close();
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.ja.jar", "zdirtstr1", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                zipOutputStream.close();
                throw th3;
            } finally {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.ja.jar", "zdirtstr1", "java/lang/Throwable", ProfileManager.VERSION);
                th3.addSuppressed(th2);
            }
        }
    }

    public static void LIZJ(Context context, File file, int i, long j, boolean z) throws JSONException, IOException {
        File[] fileArrListFiles;
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (z) {
            File file2 = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, ""), "cprf"), String.valueOf(Process.myPid()));
            file2.mkdirs();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID());
            sb.append(".zip");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file2, StringBuilderCache.release(sb)));
                try {
                    File parentFile = file2.getParentFile();
                    if (LIZ.compareAndSet(false, true) && parentFile != null && (fileArrListFiles = parentFile.listFiles()) != null) {
                        for (File file3 : fileArrListFiles) {
                            if (!file3.equals(file2)) {
                                FileUtils.LJIIIZ(file3.getAbsolutePath());
                            }
                        }
                    }
                    LIZLLL(file, fileOutputStream);
                    fileOutputStream.close();
                } finally {
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ja.jar", "saloc", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", AppContextManager.INSTANCE.getAppId());
            jSONObject.put("deviceId", deviceId);
            jSONObject.put("sceneId", i);
            jSONObject.put("currentTimeMs", j);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.ja.jar", "up", "org/json/JSONException", ProfileManager.VERSION);
        }
        try {
            C0I8O c0i8o = new C0I8O(file);
            LIZ().report(c0i8o, RequestBody.create(MediaType.parse("text/plain"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))).subscribe(new AConsumerS98S0100000_10(c0i8o, 10), new AConsumerS98S0100000_10(c0i8o, 11));
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.ja.jar", "up", "java/io/IOException", ProfileManager.VERSION);
        }
    }
}
