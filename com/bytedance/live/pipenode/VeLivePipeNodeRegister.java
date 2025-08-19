package com.bytedance.live.pipenode;

import X.C0INM;
import android.util.AndroidRuntimeException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class VeLivePipeNodeRegister {
    public static HashMap<String, C0INM> mFactoryMap = new HashMap<>();

    public static VeLivePipeNode createNodeWithName(String str) {
        if (mFactoryMap.containsKey(str)) {
            return mFactoryMap.get(str).LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createNodeWithName Failed");
        sb.append(str);
        throw new AndroidRuntimeException(StringBuilderCache.release(sb));
    }

    public static boolean registerNodeWithName(String str, C0INM c0inm) {
        if (!mFactoryMap.containsKey(str)) {
            mFactoryMap.put(str, c0inm);
            return true;
        }
        return true;
    }
}
