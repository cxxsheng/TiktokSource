package com.bytedance.common.profilesdk.snapboost;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import dalvik.system.PathClassLoader;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class ClassList {
    public static Class sClzBootClassLoader;
    public List<String> mClassNames = new ArrayList();
    public String mFileName;
    public ClassLoader mLoader;

    public static class PreloadResult {
        public static PreloadResult EMPTY = new PreloadResult(0, 0);
        public final int loadedCount;
        public final int notFoundCount;

        public int getLoadedCount() {
            return this.loadedCount;
        }

        public int getNotFoundCount() {
            return this.notFoundCount;
        }

        public PreloadResult(int i, int i2) {
            this.loadedCount = i;
            this.notFoundCount = i2;
        }
    }

    static {
        try {
            sClzBootClassLoader = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.BootClassLoader");
        } catch (ClassNotFoundException unused) {
        }
    }

    public boolean exists() {
        return getFilePath().exists();
    }

    public File getFilePath() {
        return new File(AppContext.getProfilesDir(), this.mFileName);
    }

    public boolean isRaw() {
        return !getFilePath().exists();
    }

    private boolean isEnabled() {
        if (SnapBoost.versionSupport() && SnapBoost.hasInited() && SnapBoost.isEnabled(SnapBoost.CODE.CODE_CLASSLIST_PRELOAD)) {
            return true;
        }
        return false;
    }

    public PreloadResult preloadAll() throws IOException {
        if (!isEnabled()) {
            return PreloadResult.EMPTY;
        }
        processWildcardIfNeeded();
        return tryPreloadClasses();
    }

    public void processWildcardIfNeeded() throws IOException {
        if (isEnabled() && isRaw()) {
            processWildcard();
        }
    }

    public PreloadResult tryPreloadClasses() {
        if (!isEnabled()) {
            return PreloadResult.EMPTY;
        }
        List<String> classNames = getClassNames();
        if (!classNames.isEmpty()) {
            return loadClasses((String[]) classNames.toArray(new String[0]), this.mLoader);
        }
        return PreloadResult.EMPTY;
    }

    public List<String> getClassNames() {
        if (SnapBoost.isClassListBlackList(this.mFileName)) {
            return Collections.emptyList();
        }
        if (!this.mClassNames.isEmpty()) {
            return this.mClassNames;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(getFilePath()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    arrayList.add(line);
                } finally {
                }
            }
            bufferedReader.close();
            z = true;
        } catch (FileNotFoundException unused) {
        } catch (IOException e) {
            Logger.e("io exception", e);
        }
        if (!z) {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(AppContext.getContext().getAssets().open(this.mFileName)));
                while (true) {
                    try {
                        String line2 = bufferedReader2.readLine();
                        if (line2 == null) {
                            break;
                        }
                        if (!line2.endsWith("*")) {
                            arrayList.add(line2);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                bufferedReader2.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                }
                bufferedReader2.close();
            } catch (FileNotFoundException e2) {
                Logger.e("FileNotFoundException ", e2);
            } catch (IOException e3) {
                Logger.e("IOException ", e3);
            }
        }
        this.mClassNames.addAll(arrayList);
        return this.mClassNames;
    }

    private void processWildcard() throws IOException {
        if (!isEnabled()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(AppContext.getContext().getAssets().open(this.mFileName)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        arrayList.add(line);
                    }
                } finally {
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ClassList: process ");
            sb.append(this.mFileName);
            sb.append(" from assets");
            Logger.d(StringBuilderCache.release(sb));
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            Logger.e("FileNotFoundException ", e);
        } catch (IOException e2) {
            Logger.e("IOException ", e2);
        }
        Iterator it = arrayList.iterator();
        List<String> dexClassNames = null;
        int i = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.endsWith("*")) {
                if (dexClassNames == null) {
                    dexClassNames = AppContext.getDexClassNames();
                }
                String strSubstring = str.substring(0, str.lastIndexOf(42));
                int i2 = 0;
                for (String str2 : dexClassNames) {
                    if (str2.startsWith(strSubstring)) {
                        this.mClassNames.add(str2);
                        i++;
                        i2++;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ClassList: process ");
                sb2.append(str);
                sb2.append(" match ");
                sb2.append(i2);
                Logger.d(StringBuilderCache.release(sb2));
            } else {
                this.mClassNames.add(str);
            }
        }
        if (!this.mClassNames.isEmpty()) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(getFilePath(), false));
                try {
                    Iterator<String> it2 = this.mClassNames.iterator();
                    while (it2.hasNext()) {
                        bufferedWriter.write(it2.next());
                        bufferedWriter.newLine();
                    }
                    bufferedWriter.close();
                } finally {
                }
            } catch (IOException e3) {
                Logger.e("io exception: ", e3);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ClassList: process ");
        sb3.append(arrayList.size());
        sb3.append(" line, found ");
        sb3.append(this.mClassNames.size());
        sb3.append("(");
        sb3.append(i);
        sb3.append("), took ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb3.append("ms, save to ");
        sb3.append(getFilePath().getAbsolutePath());
        Logger.d(StringBuilderCache.release(sb3));
    }

    public ClassList(String str, ClassLoader classLoader) {
        this.mLoader = null;
        this.mFileName = str;
        if (classLoader instanceof PathClassLoader) {
            this.mLoader = classLoader;
        }
    }

    public static PreloadResult loadClasses(String[] strArr, ClassLoader classLoader) {
        Class cls;
        if (!SnapBoost.versionSupport()) {
            return PreloadResult.EMPTY;
        }
        if (!SnapBoost.isEnabled(SnapBoost.CODE.CODE_CLASSLIST_PRELOAD)) {
            return PreloadResult.EMPTY;
        }
        if (classLoader == null) {
            return PreloadResult.EMPTY;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        int i2 = 0;
        for (String str : strArr) {
            try {
                i++;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, classLoader).getClassLoader() != classLoader && !(classLoader instanceof PathClassLoader) && (((cls = sClzBootClassLoader) == null || !cls.isInstance(classLoader)) && (Logger.isEnabled() || Logger.getEnableLoadClass()))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LoadClasses: class load error, ");
                    sb.append(str);
                    sb.append(" loader: ");
                    sb.append(classLoader.getClass().getName());
                    sb.append(classLoader.hashCode());
                    Logger.d(StringBuilderCache.release(sb));
                }
            } catch (Throwable unused) {
                i2++;
                if (Logger.isEnabled() || Logger.getEnableLoadClass()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LoadClasses: class not found ");
                    sb2.append(str);
                    Logger.d(StringBuilderCache.release(sb2));
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LoadClasses: load ");
        sb3.append(i);
        sb3.append(", ");
        sb3.append(i2);
        sb3.append(" not found, took ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Logger.e(StringBuilderCache.release(sb3));
        return new PreloadResult(i, i2);
    }
}
