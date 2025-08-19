package com.bytedance.common.profilesdk.deximage;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.DexImageLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.core.DexOptimizer;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.PathUtils;
import com.bytedance.common.profilesdk.util.VersionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public class ProfileEditor {
    public static int RESULT_COMPILED_NOIMAGE = 107;
    public static int RESULT_FAILED_COMPILED = 108;
    public static int RESULT_FAILED_CREATE_LIST = 102;
    public static int RESULT_FAILED_CREATE_PROFILE = 103;
    public static int RESULT_FAILED_MERGE_CUR = 104;
    public static int RESULT_FAILED_UNSUPPORTED = 101;
    public static int RESULT_SUCCESS_IMAGE = 1;
    public static int RESULT_SUCCESS_MERGED = 2;
    public static int RESULT_SUCCESS_NOTHINGTODO = 5;
    public static int RESULT_SUCCESS_SKIP_IMAGE = 3;
    public static int RESULT_SUCCESS_SKIP_NOIMAGE = 4;
    public boolean mAllMethod;
    public final Context mContext;
    public String mDexPath;
    public boolean mNeedCompile;
    public boolean mNeverSkip;
    public boolean mPreloadClass;
    public boolean mSkipProfile;
    public List<String> mPendingClasses = new ArrayList();
    public Set<String> mClassSet = new HashSet();
    public String mName = "none";
    public String mVersion = "0";
    public List<String> mListFileNames = Collections.emptyList();
    public List<ClassList> mClassLists = new ArrayList();

    public boolean versionSupport() {
        return true;
    }

    public boolean versionSupportProfile() {
        if (!VersionUtils.isP() && !VersionUtils.isQ() && !VersionUtils.isR()) {
            return false;
        }
        return true;
    }

    private String getClassListFileName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("classes_");
        sb.append(this.mName);
        sb.append("_");
        sb.append(this.mVersion);
        sb.append(".list");
        return StringBuilderCache.release(sb);
    }

    private String getProfileFileName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cart_");
        sb.append(this.mName);
        sb.append("_");
        sb.append(this.mVersion);
        sb.append(".prof");
        return StringBuilderCache.release(sb);
    }

    public int commit() throws Throwable {
        Logger.d("ProfileEditor.commit");
        if (!versionSupport()) {
            return RESULT_FAILED_UNSUPPORTED;
        }
        checkClasses();
        if (this.mPreloadClass) {
            ClassList.loadClasses((String[]) this.mClassSet.toArray(new String[0]), SnapBoost.class.getClassLoader());
        }
        if (this.mSkipProfile) {
            return 0;
        }
        return commitProfile();
    }

    private int commitProfile() throws IOException {
        String str;
        if (!versionSupportProfile()) {
            Logger.i("Image only support Android 9/10/11");
            return RESULT_FAILED_UNSUPPORTED;
        }
        if (this.mClassSet.isEmpty()) {
            return RESULT_SUCCESS_NOTHINGTODO;
        }
        File file = new File(AppContext.getProfilesDir(), getProfileFileName());
        if (!this.mNeverSkip && FileUtils.isFileValid(file)) {
            if (new File(AppContext.getPackageImagePath()).exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommitProfile: skip, ");
                sb.append(file.getAbsolutePath());
                sb.append(" exists, base.art exists");
                Logger.i(StringBuilderCache.release(sb));
                return RESULT_SUCCESS_SKIP_IMAGE;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommitProfile: skip, ");
            sb2.append(file.getAbsolutePath());
            sb2.append(" exists, base.art not exists");
            Logger.i(StringBuilderCache.release(sb2));
            return RESULT_SUCCESS_SKIP_NOIMAGE;
        }
        File file2 = new File(AppContext.getProfilesDir(), "cart.list");
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file2, false));
            try {
                for (String str2 : this.mClassSet) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("L");
                    sb3.append(str2.replace('.', '/'));
                    if (this.mAllMethod) {
                        str = ";->*";
                    } else {
                        str = ";";
                    }
                    sb3.append(str);
                    bufferedWriter.write(StringBuilderCache.release(sb3));
                    bufferedWriter.newLine();
                }
                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.com.pro41.dex.ProfileEditor", "commitProfile", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedWriter.close();
                            throw th2;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.com.pro41.dex.ProfileEditor", "commitProfile", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    bufferedWriter.close();
                    throw th4;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.dex.ProfileEditor", "commitProfile", "java/io/IOException", ProfileManager.VERSION);
            Logger.e("io");
        }
        if (!FileUtils.isFileValid(file2)) {
            return RESULT_FAILED_CREATE_LIST;
        }
        if (this.mDexPath == null) {
            this.mDexPath = AppContext.getContext().getPackageCodePath();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Target dex: ");
        sb4.append(this.mDexPath);
        Logger.d(StringBuilderCache.release(sb4));
        if (!DexImageLoader.ProfileChoreographer.createProfileFromList(this.mDexPath, file2, file)) {
            return RESULT_FAILED_CREATE_PROFILE;
        }
        if (!DexImageLoader.ProfileChoreographer.mergeProfiles(file, PathUtils.getPrimaryCurProfile(), false, true)) {
            return RESULT_FAILED_MERGE_CUR;
        }
        if (!this.mNeedCompile) {
            return RESULT_SUCCESS_MERGED;
        }
        if (DexOptimizer.compilePrimaryDex()) {
            return RESULT_SUCCESS_IMAGE;
        }
        return RESULT_FAILED_COMPILED;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void checkClasses() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.profilesdk.deximage.ProfileEditor.checkClasses():void");
    }

    public void addClassList(ClassList classList) {
        if (classList != null) {
            this.mClassLists.add(classList);
        }
    }

    public void addClassList(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mListFileNames.add(str);
        }
    }

    public void putClass(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mPendingClasses.add(str);
    }

    public void putClasses(String[] strArr) {
        for (String str : strArr) {
            putClass(str);
        }
    }

    public ProfileEditor(Context context) {
        this.mContext = context;
    }
}
