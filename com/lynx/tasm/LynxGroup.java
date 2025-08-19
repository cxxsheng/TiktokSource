package com.lynx.tasm;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes26.dex */
public class LynxGroup {
    public static String SINGNLE_GROUP = "-1";
    public static int sNextID;
    public Map<String, Object> mConfig;
    public boolean mEnableCanvas;
    public boolean mEnableJSGroupThread;
    public boolean mEnableV8;
    public String mGroupName;
    public String mID;
    public String[] mPreloadJSPaths;
    public LynxWhiteBoard mWhiteBoard;

    public boolean useProviderJsEnv() {
        return false;
    }

    public boolean enableCanvas() {
        return this.mEnableCanvas;
    }

    public boolean enableDynamicV8() {
        return this.mEnableV8;
    }

    public boolean enableJSGroupThread() {
        return this.mEnableJSGroupThread;
    }

    public boolean enableV8() {
        return this.mEnableV8;
    }

    public String getID() {
        return this.mID;
    }

    public String[] getPreloadJSPaths() {
        return this.mPreloadJSPaths;
    }

    public static class LynxGroupBuilder {
        public Map<String, Object> mConfig;
        public boolean mEnableCanvas;
        public Boolean mEnableJSGroupThread;
        public boolean mEnableV8;
        public boolean mEnableWhiteBoard;
        public String mGroupName;
        public boolean mHasSetID;
        public String mID;
        public String[] mPreloadJSPaths;

        public LynxGroupBuilder setUseProviderJsEnv(boolean z) {
            return this;
        }

        public LynxGroup build() {
            return new LynxGroup(this);
        }

        public LynxGroupBuilder setEnableCanvas(boolean z) {
            this.mEnableCanvas = z;
            return this;
        }

        public LynxGroupBuilder setEnableDynamicV8(boolean z) {
            this.mEnableV8 = z;
            return this;
        }

        public LynxGroupBuilder setEnableJSGroupThread(Boolean bool) {
            this.mEnableJSGroupThread = bool;
            return this;
        }

        public LynxGroupBuilder setEnableV8(boolean z) {
            this.mEnableV8 = z;
            return this;
        }

        public LynxGroupBuilder setGroupName(String str) {
            this.mGroupName = str;
            return this;
        }

        public LynxGroupBuilder setPreloadJSPaths(String[] strArr) {
            this.mPreloadJSPaths = strArr;
            return this;
        }

        public LynxGroupBuilder setID(String str) {
            this.mHasSetID = true;
            this.mID = str;
            return this;
        }

        public LynxGroupBuilder setBoolConfig(String str, boolean z) {
            if (this.mConfig == null) {
                this.mConfig = new HashMap();
            }
            this.mConfig.put(str, Boolean.valueOf(z));
            return this;
        }

        public LynxGroupBuilder setStringConfig(String str, String str2) {
            if (this.mConfig == null) {
                this.mConfig = new HashMap();
            }
            this.mConfig.put(str, str2);
            return this;
        }
    }

    public void destroy() {
        LynxWhiteBoard lynxWhiteBoard = this.mWhiteBoard;
        if (lynxWhiteBoard != null) {
            lynxWhiteBoard.destroy();
        }
    }

    public long getWhiteBoardPtr() {
        LynxWhiteBoard lynxWhiteBoard = this.mWhiteBoard;
        if (lynxWhiteBoard != null) {
            return lynxWhiteBoard.getPtr();
        }
        return 0L;
    }

    public static String generateID() {
        String str = String.format("%d", Integer.valueOf(sNextID));
        sNextID++;
        return str;
    }

    public static LynxGroup Create(String str) {
        return Create(str, null);
    }

    public static LynxGroup Create(LynxGroupBuilder lynxGroupBuilder) {
        return lynxGroupBuilder.build();
    }

    public boolean getBoolConfig(String str) {
        Object obj;
        Map<String, Object> map = this.mConfig;
        if (map == null || (obj = map.get(str)) == null || !(obj instanceof Boolean)) {
            return false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public String getStringConfig(String str) {
        Object obj;
        Map<String, Object> map = this.mConfig;
        if (map == null || (obj = map.get(str)) == null || !(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public LynxGroup(LynxGroupBuilder lynxGroupBuilder) {
        this.mGroupName = lynxGroupBuilder.mGroupName;
        String str = lynxGroupBuilder.mID;
        this.mID = str == null ? generateID() : str;
        this.mPreloadJSPaths = lynxGroupBuilder.mPreloadJSPaths;
        Boolean bool = lynxGroupBuilder.mEnableJSGroupThread;
        if (bool == null) {
            this.mEnableJSGroupThread = LynxEnv.getBooleanFromExternalEnv(LynxEnvKey.ENABLE_MULTI_JS_THREAD_BY_DEFAULT, false);
        } else {
            this.mEnableJSGroupThread = bool.booleanValue();
        }
        this.mEnableV8 = lynxGroupBuilder.mEnableV8;
        this.mConfig = lynxGroupBuilder.mConfig;
        if (lynxGroupBuilder.mEnableWhiteBoard) {
            this.mWhiteBoard = new LynxWhiteBoard();
        }
        this.mEnableCanvas = lynxGroupBuilder.mEnableCanvas;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxGroup init with name ");
        sb.append(this.mGroupName);
        sb.append(", id: ");
        sb.append(this.mID);
        sb.append(", enableV8: ");
        sb.append(this.mEnableV8);
        sb.append(", canvas:");
        sb.append(this.mEnableCanvas);
        LLog.i("LynxGroup", StringBuilderCache.release(sb));
    }

    public static LynxGroup Create(String str, String[] strArr) {
        return Create(str, strArr, false, false);
    }

    public static LynxGroup Create(String str, String[] strArr, boolean z, boolean z2) {
        return Create(str, strArr, z, z2, false);
    }

    public static LynxGroup Create(String str, String[] strArr, boolean z, boolean z2, boolean z3) {
        return Create(str, generateID(), strArr, z, z2, z3);
    }

    public static LynxGroup Create(String str, String str2, String[] strArr, boolean z, boolean z2) {
        return Create(str, str2, strArr, z, z2, false);
    }

    public static LynxGroup Create(String str, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        String strGenerateID = generateID();
        if (!z2 && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        return Create(str, strGenerateID, strArr, z, z5, z3);
    }

    public static LynxGroup Create(String str, String str2, String[] strArr, boolean z, boolean z2, boolean z3) {
        return new LynxGroup(str, str2, strArr, z, z2, z3, Boolean.FALSE, false);
    }

    public static LynxGroup Create(String str, String str2, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        if (!z2 && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        return Create(str, str2, strArr, z, z5, z3);
    }

    public LynxGroup(String str, String str2, String[] strArr, boolean z, boolean z2, boolean z3, Boolean bool, boolean z4) {
        this.mGroupName = str;
        this.mID = str2;
        this.mPreloadJSPaths = strArr;
        if (bool == null) {
            this.mEnableJSGroupThread = LynxEnv.getBooleanFromExternalEnv(LynxEnvKey.ENABLE_MULTI_JS_THREAD_BY_DEFAULT, false);
        } else {
            this.mEnableJSGroupThread = bool.booleanValue();
        }
        if (z4) {
            this.mWhiteBoard = new LynxWhiteBoard();
        }
        this.mEnableV8 = z3;
        this.mEnableCanvas = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxGroup init with name ");
        sb.append(str);
        sb.append(", id: ");
        sb.append(str2);
        sb.append(", enableV8: ");
        sb.append(z3);
        sb.append(", canvas:");
        sb.append(this.mEnableCanvas);
        LLog.i("LynxGroup", StringBuilderCache.release(sb));
    }
}
