package com.ss.android.ugc.effectmanager.common.cachemanager;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.cachemanager.FileICache;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public class FileICache implements ICache {
    public String cacheDir;

    public final String getCacheDir() {
        return this.cacheDir;
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public void clear() {
        FileUtils.INSTANCE.removeDir(this.cacheDir);
    }

    public final void setCacheDir(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cacheDir = str;
    }

    public FileICache(String cacheDir) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        this.cacheDir = cacheDir;
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return FileUtils.INSTANCE.checkFileExists(generatePath(key));
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public void removePattern(String patternStr) {
        Intrinsics.checkNotNullParameter(patternStr, "patternStr");
        removePattern(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(patternStr));
    }

    private final String generatePath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.cacheDir);
        sb.append((Object) File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public InputStream queryToStream(String key) {
        InputStream fileStream;
        Intrinsics.checkNotNullParameter(key, "key");
        String strGeneratePath = generatePath(key);
        synchronized (FileICache.class) {
            fileStream = FileUtils.INSTANCE.getFileStream(strGeneratePath);
        }
        return fileStream;
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public String queryToValue(String key) {
        String fileContent;
        Intrinsics.checkNotNullParameter(key, "key");
        String strGeneratePath = generatePath(key);
        synchronized (FileICache.class) {
            fileContent = FileUtils.INSTANCE.getFileContent(strGeneratePath);
            if (TextUtils.isEmpty(fileContent)) {
                fileContent = "";
            }
        }
        return fileContent;
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public boolean remove(String key) {
        boolean zRemoveFile;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (FileICache.class) {
            zRemoveFile = FileUtils.INSTANCE.removeFile(generatePath(key));
        }
        return zRemoveFile;
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public void removePattern(final Pattern pattern) {
        if (pattern != null) {
            synchronized (FileICache.class) {
                File[] fileArrListFiles = new File(getCacheDir()).listFiles(new FilenameFilter() { // from class: X.19ya
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str) {
                        return FileICache.m986removePattern$lambda7$lambda6$lambda5(pattern, file, str);
                    }
                });
                if (fileArrListFiles == null) {
                    return;
                }
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File file = fileArrListFiles[i];
                    i++;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public long save(String key, String value) {
        long jWriteToExternal;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (FileICache.class) {
            jWriteToExternal = FileUtils.INSTANCE.writeToExternal(value, generatePath(key));
        }
        return jWriteToExternal;
    }

    @Override // com.ss.android.ugc.effectmanager.common.cachemanager.ICache
    public long save(String key, InputStream inputStream) {
        long jWriteToExternal;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        synchronized (FileICache.class) {
            jWriteToExternal = FileUtils.INSTANCE.writeToExternal(inputStream, generatePath(key));
        }
        return jWriteToExternal;
    }

    /* renamed from: removePattern$lambda-7$lambda-6$lambda-5, reason: not valid java name */
    public static final boolean m986removePattern$lambda7$lambda6$lambda5(Pattern this_apply, File file, String str) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        return this_apply.matcher(str).matches();
    }
}
