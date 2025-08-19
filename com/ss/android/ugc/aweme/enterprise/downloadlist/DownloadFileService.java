package com.ss.android.ugc.aweme.enterprise.downloadlist;

import X.C0L1E;
import X.C1291240jb5;
import X.InterfaceC1291160jax;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.ss.android.constants.CommonConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DownloadFileService {
    public static final RealApi LIZ;

    public interface RealApi {
        @GET
        @Streaming
        Call<TypedInput> downloadFile(@Url String str, @QueryMap Map<String, String> map);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (RealApi) objCreate;
    }

    public static C1291240jb5 LIZ(TypedInput typedInput) throws IOException {
        Gson gson = new Gson();
        TypeAdapter adapter = gson.getAdapter(TypeToken.get(C1291240jb5.class));
        String charset = "UTF-8";
        if (typedInput.mimeType() != null) {
            charset = MimeUtil.parseCharset(typedInput.mimeType(), "UTF-8");
        }
        InputStreamReader inputStreamReader = new InputStreamReader(typedInput.in(), charset);
        try {
            C1291240jb5 c1291240jb5 = (C1291240jb5) adapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(gson.newJsonReader(inputStreamReader));
            try {
                inputStreamReader.close();
                return c1291240jb5;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.dow19", "paj", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return c1291240jb5;
            }
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
                throw th;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.dow6.dow19", "paj", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                throw th;
            }
        }
    }

    public static void LIZIZ(TypedInput typedInput, String str, String str2, String str3, InterfaceC1291160jax interfaceC1291160jax) throws Throwable {
        BdFile bdFileLIZ;
        InputStream inputStreamIn;
        FileOutputStream fileOutputStream;
        if (typedInput == null || (bdFileLIZ = C0L1E.LIZ(str, str2)) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(File.separator);
        sb.append(str3);
        BdFile bdFile = new BdFile(bdFileLIZ, StringBuilderCache.release(sb));
        BdFile parentFile = bdFile.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            byte[] bArr = new byte[2048];
            long length = typedInput.length();
            inputStreamIn = typedInput.in();
            try {
                try {
                    fileOutputStream = new FileOutputStream(bdFile);
                    long j = 0;
                    while (true) {
                        try {
                            int i = inputStreamIn.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            int i2 = 0;
                            fileOutputStream.write(bArr, 0, i);
                            j += i;
                            if (interfaceC1291160jax != null) {
                                if (j > 0 && length > 0) {
                                    i2 = j > length ? 100 : (int) ((j * 100.0f) / length);
                                }
                                interfaceC1291160jax.onProgress(i2);
                            }
                        } catch (IOException e) {
                            e = e;
                            fileOutputStream2 = fileOutputStream;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.dow19", "satfi", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (inputStreamIn != null) {
                                inputStreamIn.close();
                            }
                            if (fileOutputStream2 != null) {
                                fileOutputStream = fileOutputStream2;
                                fileOutputStream.close();
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream2 = fileOutputStream;
                            if (inputStreamIn != null) {
                                inputStreamIn.close();
                            }
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                                throw th;
                            }
                            throw th;
                        }
                    }
                    fileOutputStream.flush();
                    inputStreamIn.close();
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            inputStreamIn = null;
        } catch (Throwable th3) {
            throw th3;
        }
        fileOutputStream.close();
    }
}
