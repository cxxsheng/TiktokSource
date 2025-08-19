package com.bytedance.ies.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.IMMsgEncryptedDBConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("im_db_encrypted")
/* loaded from: classes13.dex */
public final class ImDbEncryptedExperiment {
    public static final ImDbEncryptedExperiment INSTANCE = new ImDbEncryptedExperiment();

    @Group(isDefault = true, value = "对照组")
    public static final IMMsgEncryptedDBConfig DEFAULT = new IMMsgEncryptedDBConfig(false);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(123));

    public final IMMsgEncryptedDBConfig getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final boolean isEncryptedEnable() {
        return INSTANCE.getConfig().getEncryptedEnable();
    }

    public final IMMsgEncryptedDBConfig getConfig() {
        return (IMMsgEncryptedDBConfig) config$delegate.getValue();
    }

    @JvmStatic
    public static final IMMsgEncryptedDBConfig getIMMsgEncryptedDBConfig() {
        try {
            return (IMMsgEncryptedDBConfig) ABManager.getInstance().getValue(true, "im_db_encrypted", 31744, IMMsgEncryptedDBConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.exp1.imd13", "gimmsenc4dbcon", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
