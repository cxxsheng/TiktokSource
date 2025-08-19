package com.bytedance.oscar.channel;

import X.C0G0J;
import X.C0WE2;
import X.C857740Xe5;
import X.C857750Xe6;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.oscar.logger.LLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes14.dex */
public final class CmdManagerHelper {
    public static final /* synthetic */ KProperty[] LIZ;
    public static boolean LIZIZ;
    public static final Lazy LIZJ;
    public static final CmdManagerHelper LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CmdManagerHelper.class), "uiHandler", "getUiHandler()Lcom/bytedance/oscar/threads/OscarHandler;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new CmdManagerHelper();
        LIZJ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(101));
    }

    public static void LIZ(String str) throws IOException {
        String fileName;
        String str2;
        File[] fileArrListFiles;
        int iIndexOf;
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        Request requestBuild = builder.build();
        Intrinsics.checkExpressionValueIsNotNull(requestBuild, "Request.Builder().url(url).build()");
        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder2.connectTimeout(30L, timeUnit);
        builder2.readTimeout(30L, timeUnit);
        builder2.writeTimeout(30L, timeUnit);
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder2);
        Intrinsics.checkExpressionValueIsNotNull(okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build, "OkHttpClient.Builder().c…TimeUnit.SECONDS).build()");
        Call callNewCall = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newCall(requestBuild);
        Intrinsics.checkExpressionValueIsNotNull(callNewCall, "generateOkClient().newCall(request)");
        Response response = callNewCall.execute();
        Intrinsics.checkExpressionValueIsNotNull(response, "response");
        if (response.isSuccessful()) {
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null) {
                Intrinsics.throwNpe();
            }
            String strValueOf = String.valueOf(responseBodyBody.contentType());
            ResponseBody responseBodyBody2 = response.body();
            if (responseBodyBody2 == null) {
                Intrinsics.throwNpe();
            }
            long jContentLength = responseBodyBody2.contentLength();
            String strHeader = response.header("Content-Disposition");
            if (!TextUtils.isEmpty(strHeader) && (iIndexOf = strHeader.indexOf("filename=")) > 0) {
                fileName = strHeader.substring(iIndexOf + 9);
            } else {
                fileName = str.substring(str.lastIndexOf("/") + 1);
            }
            if (jContentLength >= 1024) {
                if (jContentLength >= 1048576) {
                    str2 = String.format("%.2fMB", Arrays.copyOf(new Object[]{Float.valueOf((jContentLength / 1024.0f) / 1024.0f)}, 1));
                    Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
                } else {
                    str2 = String.format("%.2fKB", Arrays.copyOf(new Object[]{Float.valueOf(jContentLength / 1024.0f)}, 1));
                    Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
                }
            } else if (jContentLength == -1) {
                str2 = "Unknown";
            } else {
                str2 = String.format("%.2fByte", Arrays.copyOf(new Object[]{Float.valueOf(jContentLength)}, 1));
                Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
            }
            String str3 = String.format("文件名称%s,文件类型为%s,文件大小为%s-%d", Arrays.copyOf(new Object[]{fileName, strValueOf, str2, Long.valueOf(jContentLength)}, 4));
            Intrinsics.checkExpressionValueIsNotNull(str3, "java.lang.String.format(format, *args)");
            LLog.LIZJ("CmdManagerHelper", str3, new Object[0]);
            Context context = C0WE2.LIZIZ;
            if (context == null) {
                Intrinsics.throwNpe();
            }
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
            if (!LIZIZ) {
                LLog.LIZJ("CmdManagerHelper", "prepare 2 deleteHistoryCacheFiles!", new Object[0]);
                Context context2 = C0WE2.LIZIZ;
                if (context2 == null) {
                    Intrinsics.throwNpe();
                }
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context2, null);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2.exists() && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2.isDirectory() && (fileArrListFiles = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2.listFiles()) != null) {
                    Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (it.hasNext()) {
                        File file = (File) it.next();
                        Intrinsics.checkExpressionValueIsNotNull(file, "file");
                        if (file.isFile()) {
                            String name = file.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
                            if (!StringsKt__StringsJVMKt.endsWith$default(name, "mockData.zip", false, 2, null)) {
                                String name2 = file.getName();
                                Intrinsics.checkExpressionValueIsNotNull(name2, "file.name");
                                if (!StringsKt__StringsJVMKt.endsWith$default(name2, "network.json", false, 2, null)) {
                                    String name3 = file.getName();
                                    Intrinsics.checkExpressionValueIsNotNull(name3, "file.name");
                                    if (!StringsKt__StringsJVMKt.endsWith$default(name3, "mock_ab_data.json", false, 2, null)) {
                                        String name4 = file.getName();
                                        Intrinsics.checkExpressionValueIsNotNull(name4, "file.name");
                                        if (StringsKt__StringsJVMKt.endsWith$default(name4, "record_ab_data.json", false, 2, null)) {
                                        }
                                    }
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        } else if (file.isDirectory()) {
                            String name5 = file.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name5, "file.name");
                            if (StringsKt__StringsJVMKt.endsWith$default(name5, "mockData", false, 2, null)) {
                                FilesKt__UtilsKt.deleteRecursively(file);
                            }
                        }
                    }
                }
                LIZIZ = true;
            }
            C857750Xe6 c857750Xe6 = C857740Xe5.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(fileName, "fileName");
            ResponseBody responseBodyBody3 = response.body();
            if (responseBodyBody3 == null) {
                Intrinsics.throwNpe();
            }
            InputStream inputStreamByteStream = responseBodyBody3.byteStream();
            c857750Xe6.getClass();
            File file2 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, fileName);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamByteStream);
                byte[] bArr = new byte[8192];
                new Ref.IntRef();
                while (true) {
                    int i = bufferedInputStream.read(bArr, 0, 8192);
                    if (i >= 0) {
                        bufferedOutputStream.write(bArr, 0, i);
                    } else {
                        file2.setExecutable(true, false);
                        file2.setReadable(true, false);
                        file2.setWritable(true, false);
                        C857750Xe6.LIZ(file2);
                        return;
                    }
                }
            } finally {
                bufferedOutputStream.close();
            }
        }
    }
}
