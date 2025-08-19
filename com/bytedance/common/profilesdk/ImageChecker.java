package com.bytedance.common.profilesdk;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.core.Oatdump;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.VersionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class ImageChecker {
    public static int chechImage(List<String> list) throws IOException {
        int i = 0;
        if (!VersionUtils.isOPQ()) {
            return 0;
        }
        if (!new File(AppContext.getPackageImagePath()).exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageChecker: image not exist, path=");
            sb.append(AppContext.getPackageImagePath());
            Logger.d(StringBuilderCache.release(sb));
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        File file = new File(AppContext.getExternalCachecDir(), "appclass.dump");
        File file2 = new File(AppContext.getExternalCachecDir(), "appimage.dump");
        if (FileUtils.getCreationTime(file.getAbsolutePath()) > FileUtils.getCreationTime(AppContext.getPackageImagePath())) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.com.pro41.ImageChecker", "chechImage", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    bufferedReader.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.com.pro41.ImageChecker", "chechImage", "java/lang/Throwable", ProfileManager.VERSION);
                                    th.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            bufferedReader.close();
                            throw th4;
                        }
                    }
                }
                bufferedReader.close();
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.pro41.ImageChecker", "chechImage", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.pro41.ImageChecker", "chechImage", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Read ");
            sb2.append(arrayList.size());
            sb2.append(" classes from ");
            sb2.append(file.getAbsolutePath());
            Logger.d(StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Dumping image ");
            sb3.append(AppContext.getPackageImagePath());
            sb3.append(" -> ");
            sb3.append(file2);
            Logger.d(StringBuilderCache.release(sb3));
            Oatdump.Builder builder = new Oatdump.Builder();
            builder.addOption("--image=/system/framework/boot.art");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("--instruction-set=");
            sb4.append(AppContext.getInstructionSet());
            builder.addOption(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("--app-oat=");
            sb5.append(AppContext.getPackageOdexPath());
            builder.addOption(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("--app-image=");
            sb6.append(AppContext.getPackageImagePath());
            builder.addOption(StringBuilderCache.release(sb6));
            builder.addOption("--no-disassemble");
            builder.addOption("--list-classes");
            builder.outputImage(file2);
            builder.outputClassList(file);
            builder.outClassList(arrayList);
            builder.build().run();
        }
        int size = list.size();
        for (String str : list) {
            if (arrayList.contains(str)) {
                i++;
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("ImageChecker: Failed to find ");
                sb7.append(str);
                sb7.append(" in image");
                Logger.d(StringBuilderCache.release(sb7));
            }
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("ImageChecker: pass -> ");
        sb8.append(i);
        sb8.append("/");
        sb8.append(size);
        Logger.d(StringBuilderCache.release(sb8));
        return i;
    }
}
