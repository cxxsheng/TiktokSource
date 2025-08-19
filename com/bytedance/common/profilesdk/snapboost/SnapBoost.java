package com.bytedance.common.profilesdk.snapboost;

import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.VersionUtils;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class SnapBoost {
    public static volatile boolean sInited;
    public static final boolean[] sIsEnabledFlag = {true, true};
    public static final ConcurrentHashMap<String, Boolean> mClassListBlackList = new ConcurrentHashMap<>();

    public enum CODE {
        CODE_PROFILE_EDITER,
        CODE_CLASSLIST_PRELOAD
    }

    public static boolean versionSupport() {
        return true;
    }

    public static boolean hasInited() {
        return sInited;
    }

    public static ProfileEditorBuilder createEditorBuidler() {
        return new ProfileEditorBuilder();
    }

    public static class ProfileEditorBuilder {
        public boolean mAllMethod;
        public String mDexPath;
        public boolean mNeedCompile;
        public boolean mNeverSkip;
        public String mName = "none";
        public String mVersion = "0";

        public ProfileEditor build() {
            ProfileEditor profileEditor = new ProfileEditor();
            profileEditor.mNeedCompile = this.mNeedCompile;
            profileEditor.mNeverSkip = this.mNeverSkip;
            profileEditor.mDexPath = this.mDexPath;
            profileEditor.mName = this.mName;
            profileEditor.mVersion = this.mVersion;
            profileEditor.mAllMethod = this.mAllMethod;
            return profileEditor;
        }

        public ProfileEditorBuilder allMethod(boolean z) {
            this.mAllMethod = z;
            return this;
        }

        public ProfileEditorBuilder dexPath(String str) {
            this.mDexPath = str;
            return this;
        }

        public ProfileEditorBuilder name(String str) {
            this.mName = str;
            return this;
        }

        public ProfileEditorBuilder needCompile(boolean z) {
            this.mNeedCompile = z;
            return this;
        }

        public ProfileEditorBuilder neverSkip(boolean z) {
            this.mNeverSkip = z;
            return this;
        }

        public ProfileEditorBuilder version(String str) {
            this.mVersion = str;
            return this;
        }
    }

    public static boolean versionSupportProfile() {
        if (!VersionUtils.isP() && !VersionUtils.isQ() && !VersionUtils.isR()) {
            return false;
        }
        return true;
    }

    public static void setDebug(boolean z) {
        Logger.enable(z);
    }

    public static ClassList findClassList(String str) {
        return new ClassList(str, SnapBoost.class.getClassLoader());
    }

    public static boolean isEnabled(CODE code) {
        return sIsEnabledFlag[code.ordinal()];
    }

    public static boolean isClassListBlackList(String str) {
        Boolean bool = mClassListBlackList.get(str);
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public static void init(Application application, boolean z) {
        init((Context) application, z);
    }

    public static ClassList findClassList(String str, ClassLoader classLoader) {
        return new ClassList(str, classLoader);
    }

    public static void init(Context context, boolean z) {
        AppContext.init(context);
        sInited = true;
    }

    public static void addClassListBlackList(String str, boolean z) {
        mClassListBlackList.put(str, Boolean.valueOf(z));
    }

    public static void setIsEnabled(CODE code, boolean z) {
        sIsEnabledFlag[code.ordinal()] = z;
    }
}
