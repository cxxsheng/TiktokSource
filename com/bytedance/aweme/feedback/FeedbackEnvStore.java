package com.bytedance.aweme.feedback;

import X.C1281130jKm;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Query;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.MultipartBody;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class FeedbackEnvStore {
    public static volatile FeedbackEnvStore LJ;
    public File LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public boolean LIZJ = false;
    public final Map<String, C1281130jKm> LIZLLL = new HashMap();

    public interface FileService {
        @Multipart
        @POST("/storage/api/v1/upload")
        Call<String> uploadZipFile(@Query("feedback_env") int i, @Part MultipartBody.Part part);
    }

    public static FeedbackEnvStore LIZIZ() {
        if (LJ == null) {
            synchronized (FeedbackEnvStore.class) {
                if (LJ == null) {
                    LJ = new FeedbackEnvStore();
                }
            }
        }
        return LJ;
    }

    public final void LIZ(C1281130jKm c1281130jKm, String str, int i) {
        int size = (c1281130jKm.LIZJ.size() - c1281130jKm.LIZIZ) + i;
        for (int i2 = 0; i2 < size; i2++) {
            String strRemoveFirst = c1281130jKm.LIZJ.removeFirst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.getAbsolutePath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(str);
            sb.append(str2);
            sb.append(strRemoveFirst);
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public final void LIZJ(C1281130jKm c1281130jKm, String str, String str2, String str3, String str4, ByteString byteString) throws IOException {
        c1281130jKm.LIZJ.addLast(str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getAbsolutePath());
        String str5 = File.separator;
        sb.append(str5);
        sb.append(str2);
        sb.append(str5);
        sb.append(str3);
        File file = new File(StringBuilderCache.release(sb));
        file.getParentFile().mkdirs();
        if (!file.exists()) {
            file.createNewFile();
        }
        Item item = new Item(str, str4, byteString);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            Item.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) item);
            fileOutputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.aw.fee2.fee29", "sabyt1", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.aw.fee2.fee29", "sabyt1", "java/lang/Throwable", ProfileManager.VERSION);
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
