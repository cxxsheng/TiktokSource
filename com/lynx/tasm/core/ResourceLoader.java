package com.lynx.tasm.core;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes26.dex */
public class ResourceLoader {
    private native void nativeConfigLynxResourceSetting();

    private byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00d2: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17170642), block:B:32:0x00d2 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] loadLynxJSAsset(java.lang.String r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r4 = "loadLynxJSAsset inputStream close error: "
            java.lang.String r3 = "ResourceLoader"
            r0 = 14
            java.lang.String r2 = r8.substring(r0)
            r6 = 0
            com.lynx.tasm.LynxEnv r0 = com.lynx.tasm.LynxEnv.inst()     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            boolean r0 = r0.isDevtoolEnabled()     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            if (r0 == 0) goto L4d
            java.lang.String r0 = "\\."
            java.lang.String[] r5 = r2.split(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            int r1 = r5.length     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r0 = 2
            if (r1 != r0) goto L4d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r0 = 0
            r0 = r5[r0]     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r1.append(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            java.lang.String r0 = "_dev."
            r1.append(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r0 = 1
            r0 = r5[r0]     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r1.append(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            com.lynx.tasm.LynxEnv r0 = com.lynx.tasm.LynxEnv.inst()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            android.content.Context r0 = r0.getAppContext()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            java.io.InputStream r5 = r0.open(r1)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            goto L4e
        L4d:
            r5 = r6
        L4e:
            if (r5 != 0) goto L64
            com.lynx.tasm.LynxEnv r0 = com.lynx.tasm.LynxEnv.inst()     // Catch: java.io.IOException -> L86 java.lang.Throwable -> Ld1
            android.content.Context r0 = r0.getAppContext()     // Catch: java.io.IOException -> L86 java.lang.Throwable -> Ld1
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.io.IOException -> L86 java.lang.Throwable -> Ld1
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.io.IOException -> L86 java.lang.Throwable -> Ld1
            java.io.InputStream r5 = r0.open(r2)     // Catch: java.io.IOException -> L86 java.lang.Throwable -> Ld1
        L64:
            if (r5 == 0) goto Lc7
            byte[] r2 = r7.toByteArray(r5)     // Catch: java.io.IOException -> L86 java.lang.Throwable -> Ld1
            r5.close()     // Catch: java.io.IOException -> L6e
            goto L85
        L6e:
            r0 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.tasm.base.LLog.e(r3, r0)
            return r2
        L85:
            return r2
        L86:
            r2 = move-exception
            goto L8c
        L88:
            r2 = move-exception
            goto Ld3
        L8a:
            r2 = move-exception
            r5 = r6
        L8c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld1
            java.lang.String r0 = "loadLynxJSAsset "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld1
            r1.append(r8)     // Catch: java.lang.Throwable -> Ld1
            java.lang.String r0 = "with error message "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld1
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> Ld1
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld1
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ld1
            com.lynx.tasm.base.LLog.e(r3, r0)     // Catch: java.lang.Throwable -> Ld1
            if (r5 == 0) goto Lc7
            r5.close()     // Catch: java.io.IOException -> Lb1
            goto Lc7
        Lb1:
            r0 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.tasm.base.LLog.e(r3, r0)
        Lc7:
            java.lang.String r0 = "loadLynxJSAsset failed, can not load "
            java.lang.String r0 = r0.concat(r8)
            com.lynx.tasm.base.LLog.e(r3, r0)
            return r6
        Ld1:
            r2 = move-exception
            r6 = r5
        Ld3:
            if (r6 == 0) goto Lef
            r6.close()     // Catch: java.io.IOException -> Ld9
            throw r2
        Ld9:
            r0 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.tasm.base.LLog.e(r3, r0)
        Lef:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.core.ResourceLoader.loadLynxJSAsset(java.lang.String):byte[]");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x010f: MOVE (r5 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:17236239), block:B:53:0x010f */
    private byte[] loadJSSource(String str) throws Throwable {
        InputStream inputStream;
        InputStream inputStreamOpen;
        File file;
        InputStream inputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            LLog.w("ResourceLoader", "loadJSSource failed with empty name");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadJSSource with name ");
        sb.append(str);
        LLog.i("ResourceLoader", StringBuilderCache.release(sb));
        try {
            try {
                try {
                    if ("assets://lynx_core.js".equals(str) && LynxEnv.inst().isDevtoolEnabled()) {
                        try {
                            inputStreamOpen = LynxEnv.inst().getAppContext().getResources().getAssets().open("lynx_core_dev.js");
                        } catch (IOException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            inputStreamOpen = null;
                        }
                        if (inputStreamOpen != null) {
                            try {
                                nativeConfigLynxResourceSetting();
                            } catch (IOException e2) {
                                e = e2;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("loadJSSource ");
                                sb2.append(str);
                                sb2.append("with error message ");
                                sb2.append(e.getMessage());
                                LLog.e("ResourceLoader", StringBuilderCache.release(sb2));
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                LLog.e("ResourceLoader", "loadJSSource failed, can not load " + str);
                                return null;
                            }
                        }
                    } else {
                        inputStreamOpen = null;
                    }
                    if (inputStreamOpen == null) {
                        if (str.length() > 7 && str.startsWith("file://")) {
                            String strSubstring = str.substring(7);
                            if (strSubstring.startsWith("/")) {
                                file = new File(strSubstring);
                            } else {
                                file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LynxEnv.inst().getAppContext()), strSubstring);
                            }
                            inputStreamOpen = new FileInputStream(file);
                        } else if (str.length() > 9 && str.startsWith("assets://")) {
                            inputStreamOpen = LynxEnv.inst().getAppContext().getResources().getAssets().open(str.substring(9));
                        } else if (str.startsWith("lynx_assets://")) {
                            return loadLynxJSAsset(str);
                        }
                    }
                    if (inputStreamOpen != null) {
                        byte[] byteArray = toByteArray(inputStreamOpen);
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                        }
                        return byteArray;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                inputStreamOpen = null;
            }
            LLog.e("ResourceLoader", "loadJSSource failed, can not load " + str);
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = inputStream;
        }
    }
}
