package com.bytedance.common.profilesdk;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.core.Profman;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.VersionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import dalvik.system.DexFile;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

/* loaded from: classes3.dex */
public class DexImageLoader {
    public static String getSecondaryProfilePath(String str) {
        return getSecondaryProfile(str).getAbsolutePath();
    }

    public static boolean deleteFile(File file) {
        if (file.isFile() && file.exists()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        return false;
    }

    public static File getSecondaryProfile(String str) {
        File file = new File(str);
        File file2 = new File(file.getParent(), "oat");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getName());
        sb.append(".prof");
        return new File(file2, StringBuilderCache.release(sb));
    }

    public static File getSecondaryCurrentProfile(String str) {
        if (VersionUtils.supportLegacySecondaryProfile()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".prof");
            return new File(StringBuilderCache.release(sb));
        }
        if (VersionUtils.supportSecondaryProfile()) {
            File file = new File(str);
            File file2 = new File(file.getParent(), "oat");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(file.getName());
            sb2.append(".cur.prof");
            return new File(file2, StringBuilderCache.release(sb2));
        }
        return null;
    }

    public static boolean registerDexProfileToJit(String str) throws NoSuchMethodException, SecurityException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerDexProfileToJit >>> ");
        sb.append(str);
        Logger.d(StringBuilderCache.release(sb));
        if (!VersionUtils.supportSecondaryProfile()) {
            return false;
        }
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.DexLoadReporter");
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"getInstance", null});
            if (method == null) {
                return false;
            }
            method.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
            Method method2 = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"registerSecondaryDexForProfiling", new Class[]{String.class, String[].class}});
            method2.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{str, new String[]{str}});
            Logger.d("registerDexProfileToJit >>> success");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.DexImageLoader", "registerDexProfileToJit", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("registerDexProfileToJit >>> failed ", e);
            EnsureManager.ensureNotReachHere(e);
            return false;
        }
    }

    public static class ProfileChoreographer {
        public static File dumpProfileToList(String str, File file) {
            if (!FileUtils.isFileValid(file)) {
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                Logger.d("illegal dex location.");
                return null;
            }
            File file2 = new File(str);
            if (!file2.exists()) {
                Logger.d("dex location does not exist.");
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getAbsolutePath());
            sb.append(".plist");
            File file3 = new File(StringBuilderCache.release(sb));
            dumpProfileToList(file2, file, file3);
            return file3;
        }

        public static boolean createAllClassProfile(String str, String str2) throws IOException {
            File secondaryProfile;
            if (!VersionUtils.supportProfman()) {
                return false;
            }
            List<String> listDumpClassesFromDexFile = DexImageLoader.dumpClassesFromDexFile(str, true);
            if (str2 != null) {
                secondaryProfile = new File(str2);
                secondaryProfile.getParentFile().mkdirs();
            } else {
                secondaryProfile = DexImageLoader.getSecondaryProfile(str);
            }
            new StringBuilder();
            File file = new File(O.C(str, ".list"));
            if (!listDumpClassesFromDexFile.isEmpty()) {
                try {
                    FileWriter fileWriter = new FileWriter(file, false);
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                        for (int i = 0; i < listDumpClassesFromDexFile.size(); i++) {
                            try {
                                bufferedWriter.newLine();
                                bufferedWriter.write(listDumpClassesFromDexFile.get(i));
                            } catch (Throwable th) {
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.com.pro41.DexImageLoader$ProfileChoreographer", "createAllClassProfile", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.com.pro41.DexImageLoader$ProfileChoreographer", "createAllClassProfile", "java/lang/Throwable", ProfileManager.VERSION);
                                            th.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                } finally {
                                    bufferedWriter.close();
                                }
                            }
                        }
                        bufferedWriter.close();
                        fileWriter.close();
                        new StringBuilder();
                        File file2 = new File(O.C(str, ".prof.intermediate"));
                        createProfileFromList(str, file, file2);
                        if (FileUtils.isFileValid(file2)) {
                            mergeProfiles(file2, secondaryProfile, false, true);
                        }
                        bufferedWriter.close();
                    } catch (Throwable th4) {
                        try {
                            CatcherTrace.reportThrowable(th4, "c.b.com.pro41.DexImageLoader$ProfileChoreographer", "createAllClassProfile", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    CatcherTrace.reportThrowable(th6, "c.b.com.pro41.DexImageLoader$ProfileChoreographer", "createAllClassProfile", "java/lang/Throwable", ProfileManager.VERSION);
                                    th4.addSuppressed(th6);
                                    throw th5;
                                }
                            }
                        } finally {
                            fileWriter.close();
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.pro41.DexImageLoader$ProfileChoreographer", "createAllClassProfile", "java/lang/Exception", ProfileManager.VERSION);
                    Logger.d(O.C("createFinalProfile error ", e.getMessage()));
                }
            }
            if (!FileUtils.isFileValid(secondaryProfile)) {
                return false;
            }
            mergeProfiles(DexImageLoader.getSecondaryCurrentProfile(str), secondaryProfile, false);
            return true;
        }

        public static boolean mergeProfiles(File file, File file2, boolean z) {
            return mergeProfiles(file, file2, z, false);
        }

        public static boolean createProfileFromList(String str, File file, File file2) {
            if (!FileUtils.isFileValid(file)) {
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                Logger.d("illegal dex location.");
                return false;
            }
            File file3 = new File(str);
            if (!file3.exists()) {
                Logger.d("dex location does not exist.");
                return false;
            }
            Profman.Builder builder = new Profman.Builder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("--create-profile-from=");
            sb.append(file.toString());
            builder.addOption(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("--apk=");
            sb2.append(file3.toString());
            builder.addOption(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("--dex-location=");
            sb3.append(file3.getName());
            builder.addOption(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("--reference-profile-file=");
            sb4.append(file2.toString());
            builder.addOption(StringBuilderCache.release(sb4));
            if (builder.build().run() != 0) {
                return false;
            }
            return true;
        }

        public static boolean dumpProfileToList(File file, File file2, File file3) {
            Profman.Builder builder = new Profman.Builder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("--profile-file=");
            sb.append(file2.toString());
            builder.addOption(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("--apk=");
            sb2.append(file.toString());
            builder.addOption(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("--dex-location=");
            sb3.append(file.getName());
            builder.addOption(StringBuilderCache.release(sb3));
            builder.addOption("--dump-classes-and-methods");
            builder.redirectOutput(file3);
            if (builder.build().run() == 0) {
                return true;
            }
            return false;
        }

        public static synchronized boolean mergeProfiles(File file, File file2, boolean z, boolean z2) {
            String str;
            boolean z3;
            Logger.d("Try to merge current profile:" + file + " with reference profile:" + file2);
            boolean z4 = false;
            if (!FileUtils.isFileValid(file) || file2 == null) {
                return false;
            }
            try {
            } catch (Exception e) {
                e = e;
            }
            if (TextUtils.equals(file.getCanonicalPath(), file2.getCanonicalPath())) {
                Logger.d("Skip identical currentProfile and referenceProfile");
                return false;
            }
            if (!FileUtils.createIfNotExist(file2)) {
                Logger.d("fail to create " + file2.getAbsolutePath());
            }
            Profman.Builder builder = new Profman.Builder();
            builder.addOption("--profile-file=" + file.toString());
            builder.addOption("--reference-profile-file=" + file2.toString());
            if (z2) {
                builder.addOption("--force-merge");
            }
            int iRun = builder.build().run();
            boolean z5 = true;
            if (iRun != 0) {
                if (iRun != 1) {
                    if (iRun != 2) {
                        if (iRun != 3 && iRun != 4) {
                            str = "Unknown error code while processing profiles " + file + " and " + file2;
                        } else {
                            str = "IO error while reading profiles " + file + " and " + file2;
                        }
                    } else {
                        str = "Bad profiles in merging " + file + " and " + file2 + ", do clean-up.";
                        z3 = true;
                        z5 = false;
                        z4 = true;
                    }
                } else {
                    str = "There is not enough new information added by the current profiles, skip.";
                }
                z3 = false;
                z5 = false;
            } else {
                str = "Profiles merged successfully.";
                z3 = false;
                z4 = true;
            }
            try {
                Logger.e(str);
                if (z) {
                    if (z4) {
                        Logger.d("Clearing profile: " + file);
                        DexImageLoader.deleteFile(file);
                        file.createNewFile();
                    }
                    if (z3) {
                        DexImageLoader.deleteFile(file2);
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z4 = z5;
                CatcherTrace.reportThrowable(e, "c.b.com.pro41.DexImageLoader$ProfileChoreographer", "mergeProfiles", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Logger.e(e.toString(), e);
                z5 = z4;
                return z5;
            }
            return z5;
        }
    }

    public static List<String> dumpClassesFromDexFile(DexFile dexFile, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (dexFile == null) {
            return arrayList;
        }
        try {
            Enumeration<String> enumerationEntries = dexFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                String strNextElement = enumerationEntries.nextElement();
                if (z) {
                    new StringBuilder();
                    arrayList.add(O.C("L", strNextElement.replace('.', '/'), ";"));
                } else {
                    arrayList.add(strNextElement);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.DexImageLoader", "dumpClassesFromDexFile", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("exception dumping classes.");
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058 A[Catch: IOException -> 0x0062, TRY_LEAVE, TryCatch #0 {IOException -> 0x0062, blocks: (B:11:0x0052, B:13:0x0058), top: B:27:0x0052 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.String> dumpClassesFromDexFile(java.lang.String r9, boolean r10) {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "dumpClassesFromDexFile"
            java.lang.String r3 = "c.b.com.pro41.DexImageLoader"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            long r7 = android.os.SystemClock.uptimeMillis()
            boolean r0 = com.bytedance.common.profilesdk.util.VersionUtils.isNOP()     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L50
            boolean r0 = dalvik.system.DexFile.isDexOptNeeded(r9)     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L50
            java.util.List r2 = com.bytedance.common.profilesdk.deximage.DeximageHelper.loadDexFileInMemory(r9)     // Catch: java.lang.Exception -> L45
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L45
            java.lang.String r0 = "["
            r6.append(r0)     // Catch: java.lang.Exception -> L45
            r6.append(r9)     // Catch: java.lang.Exception -> L45
            java.lang.String r0 = "] need opt, loadDexFileInMemory took "
            r6.append(r0)     // Catch: java.lang.Exception -> L45
            long r0 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Exception -> L45
            long r0 = r0 - r7
            r6.append(r0)     // Catch: java.lang.Exception -> L45
            java.lang.String r0 = "ms"
            r6.append(r0)     // Catch: java.lang.Exception -> L45
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)     // Catch: java.lang.Exception -> L45
            com.bytedance.common.profilesdk.util.Logger.d(r0)     // Catch: java.lang.Exception -> L45
            goto L50
        L45:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            java.lang.String r0 = "Failed to loadDexFileInMemory"
            com.bytedance.common.profilesdk.util.Logger.e(r0, r1)
        L50:
            if (r2 == 0) goto L58
            boolean r0 = r2.isEmpty()     // Catch: java.io.IOException -> L62
            if (r0 == 0) goto L6d
        L58:
            r1 = 0
            r0 = 0
            dalvik.system.DexFile r0 = dalvik.system.DexFile.loadDex(r9, r1, r0)     // Catch: java.io.IOException -> L62
            r2.add(r0)     // Catch: java.io.IOException -> L62
            goto L6d
        L62:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            java.lang.String r0 = "Failed to loadDex"
            com.bytedance.common.profilesdk.util.Logger.e(r0, r1)
        L6d:
            if (r2 == 0) goto Lcc
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lcc
            long r4 = android.os.SystemClock.uptimeMillis()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r2.iterator()
        L82:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r1.next()
            dalvik.system.DexFile r0 = (dalvik.system.DexFile) r0
            java.util.List r0 = dumpClassesFromDexFile(r0, r10)
            r3.addAll(r0)
            goto L82
        L96:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "open dexfile["
            r2.<init>(r0)
            r2.append(r9)
            java.lang.String r0 = "] took "
            r2.append(r0)
            long r0 = r4 - r7
            r2.append(r0)
            java.lang.String r0 = "ms, dump classes took "
            r2.append(r0)
            long r0 = android.os.SystemClock.uptimeMillis()
            long r0 = r0 - r4
            r2.append(r0)
            java.lang.String r0 = "ms, classlist_size="
            r2.append(r0)
            int r0 = r3.size()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.bytedance.common.profilesdk.util.Logger.d(r0)
            return r3
        Lcc:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.profilesdk.DexImageLoader.dumpClassesFromDexFile(java.lang.String, boolean):java.util.List");
    }
}
