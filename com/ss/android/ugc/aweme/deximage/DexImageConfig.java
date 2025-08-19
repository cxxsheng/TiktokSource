package com.ss.android.ugc.aweme.deximage;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.RegularPreloadAB;
import com.ss.android.ugc.aweme.interfaces.IDexImageConfig;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class DexImageConfig implements IDexImageConfig {
    public static volatile DexImageConfig LIZIZ;
    public File LIZ;

    public static DexImageConfig LIZ() {
        if (LIZIZ == null) {
            synchronized (DexImageConfig.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DexImageConfig();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final boolean debug() {
        return enable();
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final String getUpdateVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final String outputPath() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath();
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final boolean enable() {
        try {
            return ABManager.getInstance().getBooleanValue(true, "collect_dex_image_class", 31744, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dex.dex6", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final boolean isPreloadEnable(String sceneName) {
        Lazy lazy = RegularPreloadAB.LIZ;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        if (((Boolean) RegularPreloadAB.LIZ.getValue()).booleanValue()) {
            return ((Keva) RegularPreloadAB.LIZIZ.getValue()).getBoolean(sceneName, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final void onSceneStart(String sceneName) {
        Lazy lazy = RegularPreloadAB.LIZ;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        if (((Boolean) RegularPreloadAB.LIZ.getValue()).booleanValue()) {
            ((Keva) RegularPreloadAB.LIZIZ.getValue()).storeBoolean(sceneName, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageConfig
    public final String getClassNameList(String str, String str2) {
        String str3;
        if (this.LIZ == null) {
            this.LIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "offlineX");
        }
        File file = this.LIZ;
        if (GeckoGlobalConfig.ENVType.PROD.equals(GeckoGlobalManager.inst().getGlobalConfig().getEnv())) {
            str3 = "5fb33cde3ebff01c8433ddc22aac0816";
        } else {
            str3 = "36723dc3e85a23e701d1697d57de07ed";
        }
        String channelPath = ResLoadUtils.getChannelPath(file, str3, "class_list_resource_douyin");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(channelPath);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(str2);
        sb.append(str4);
        sb.append(str);
        sb.append(".deximage");
        return StringBuilderCache.release(sb);
    }
}
