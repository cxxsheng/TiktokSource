package com.bytedance.common.profilesdk.snapboost;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.DexImageLoader;
import com.bytedance.common.profilesdk.DeximageMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.core.DexOptimizer;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.PathUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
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
    public String mDexPath;
    public boolean mNeedCompile;
    public boolean mNeverSkip;
    public List<String> mPendingClasses = new ArrayList();
    public Set<String> mClassSet = new HashSet();
    public String mName = "none";
    public String mVersion = "0";
    public List<ClassList> mClassLists = new ArrayList();

    private boolean isEnabled() {
        if (SnapBoost.hasInited() && SnapBoost.isEnabled(SnapBoost.CODE.CODE_PROFILE_EDITER)) {
            return true;
        }
        return false;
    }

    private boolean profileCommited() {
        return FileUtils.isFileValid(new File(AppContext.getProfilesDir(), getProfileFileName()));
    }

    public void putBaseDexClasses() {
        if (!isEnabled()) {
            Logger.w("Please make sure SnapBoost.init(...) first");
        } else {
            this.mPendingClasses.addAll(AppContext.getDexClassNames());
        }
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

    public int commit() {
        if (!isEnabled()) {
            Logger.w("Please make sure SnapBoost.init(...) before ProfileEditor.commit()");
            return 0;
        }
        Logger.d("ProfileEditor.commit");
        if (!SnapBoost.versionSupportProfile()) {
            Logger.w("Image only support Android 9/10/11");
            return RESULT_FAILED_UNSUPPORTED;
        }
        if (!this.mNeverSkip && profileCommited()) {
            if (new File(AppContext.getPackageImagePath()).exists()) {
                Logger.w("CommitProfile: skip, base.art exists");
                return RESULT_SUCCESS_SKIP_IMAGE;
            }
            Logger.w("CommitProfile: skip, base.art not exists");
            return RESULT_SUCCESS_SKIP_NOIMAGE;
        }
        checkClasses();
        if (this.mClassSet.isEmpty()) {
            return RESULT_SUCCESS_NOTHINGTODO;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iCommitInternal = commitInternal();
        DeximageMonitor.monitorProfileCommit(SystemClock.uptimeMillis() - jUptimeMillis, iCommitInternal);
        return iCommitInternal;
    }

    private void checkClasses() throws IOException {
        List<String> dexClassNames = null;
        for (String str : this.mPendingClasses) {
            if (str.endsWith("*")) {
                if (dexClassNames == null) {
                    dexClassNames = AppContext.getDexClassNames();
                }
                int i = 0;
                String strSubstring = str.substring(0, str.lastIndexOf(42));
                for (String str2 : dexClassNames) {
                    if (str2.startsWith(strSubstring)) {
                        this.mClassSet.add(str2);
                        i++;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CheckClasses: ");
                sb.append(str);
                sb.append(" match ");
                sb.append(i);
                Logger.d(StringBuilderCache.release(sb));
            } else {
                this.mClassSet.add(str);
            }
        }
        for (ClassList classList : this.mClassLists) {
            classList.processWildcardIfNeeded();
            this.mClassSet.addAll(classList.getClassNames());
        }
    }

    private int commitInternal() throws IOException {
        String str;
        File file = new File(AppContext.getProfilesDir(), getProfileFileName());
        File file2 = new File(AppContext.getProfilesDir(), "cart.list");
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file2, false));
            try {
                for (String str2 : this.mClassSet) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("L");
                    sb.append(str2.replace('.', '/'));
                    if (this.mAllMethod) {
                        str = ";->*";
                    } else {
                        str = ";";
                    }
                    sb.append(str);
                    bufferedWriter.write(StringBuilderCache.release(sb));
                    bufferedWriter.newLine();
                }
                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.com.pro41.snapboost.ProfileEditor", "commitInternal", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedWriter.close();
                            throw th2;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.com.pro41.snapboost.ProfileEditor", "commitInternal", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.snapboost.ProfileEditor", "commitInternal", "java/io/IOException", ProfileManager.VERSION);
            Logger.e("io");
        }
        if (!FileUtils.isFileValid(file2)) {
            return RESULT_FAILED_CREATE_LIST;
        }
        if (this.mDexPath == null) {
            this.mDexPath = AppContext.getContext().getPackageCodePath();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Target dex: ");
        sb2.append(this.mDexPath);
        Logger.d(StringBuilderCache.release(sb2));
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

    public void addClassList(ClassList classList) {
        if (classList != null) {
            this.mClassLists.add(classList);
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
}
