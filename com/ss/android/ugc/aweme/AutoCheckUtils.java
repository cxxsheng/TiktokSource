package com.ss.android.ugc.aweme;

import com.bytedance.env.api.AccessKeyType;
import com.bytedance.env.api.EnvConfig;
import com.bytedance.env.api.EnvManager;
import com.bytedance.env.api.EnvType;
import com.bytedance.env.api.GeckoConfig;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AutoCheckUtils {
    public static final AutoCheckUtils INSTANCE = new AutoCheckUtils();

    @JvmStatic
    public static final boolean openGeckoOnline() {
        EnvManager.Companion.getService().setGeckoConfig(new GeckoConfig(AccessKeyType.ONLINE, ""));
        return true;
    }

    @JvmStatic
    public static final boolean openGeckoLocalTest(String ppeName) {
        Intrinsics.checkNotNullParameter(ppeName, "ppeName");
        EnvManager.Companion.getService().setGeckoConfig(new GeckoConfig(AccessKeyType.INHOUSE, ppeName));
        return true;
    }

    @JvmStatic
    public static final boolean setBOE(String boeName) {
        Intrinsics.checkNotNullParameter(boeName, "boeName");
        EnvManager.Companion.getService().setEnvConfig(new EnvConfig(EnvType.BOE, boeName, false, new HashMap()));
        return true;
    }

    @JvmStatic
    public static final boolean setPPE(String ppeName) {
        Intrinsics.checkNotNullParameter(ppeName, "ppeName");
        EnvManager.Companion.getService().setEnvConfig(new EnvConfig(EnvType.PPE, ppeName, false, new HashMap()));
        return true;
    }
}
