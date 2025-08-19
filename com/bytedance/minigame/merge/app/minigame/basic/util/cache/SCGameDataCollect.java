package com.bytedance.minigame.merge.app.minigame.basic.util.cache;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class SCGameDataCollect {
    public static final Companion Companion = new Companion();
    public final SCEngine engine;
    public String gameMainPath;
    public final List<String> pkgPathList;
    public final List<String> storagePathList;
    public final List<String> userFilePathList;

    public static final class Companion {
    }

    public enum SCEngine {
        NATIVE,
        IG,
        WEBGL
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SCEngine.values().length];
            try {
                iArr[SCEngine.NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bas1.uti.ca.SCGameDataCollect$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SCEngine.WEBGL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.bas1.uti.ca.SCGameDataCollect$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SCEngine.IG.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.ap.mi.bas1.uti.ca.SCGameDataCollect$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract Chain<Map<String, Long>> getGamePkgCacheSize();

    public abstract Chain<Map<String, Long>> getLocalStorageCacheSize();

    public abstract Chain<Map<String, Long>> getLocalUserFileSize();

    public final SCEngine getEngine() {
        return this.engine;
    }

    public final String getGameMainPath() {
        return this.gameMainPath;
    }

    public final List<String> getPkgPathList() {
        return this.pkgPathList;
    }

    public final List<String> getStoragePathList() {
        return this.storagePathList;
    }

    public final List<String> getUserFilePathList() {
        return this.userFilePathList;
    }

    public final void setGameMainPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gameMainPath = str;
    }

    public SCGameDataCollect(SCEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.engine = engine;
        ArrayList arrayList = new ArrayList();
        this.pkgPathList = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.userFilePathList = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.storagePathList = arrayList3;
        Context applicationContext = HostAppInfoUtil.getHostApplication().getApplicationContext();
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext);
        String absolutePath2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null ? fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath() : null;
        absolutePath2 = absolutePath2 == null ? "" : absolutePath2;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, "");
        String absolutePath3 = (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null || (absolutePath3 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath()) == null) ? "" : absolutePath3;
        String parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getParent();
        String str = parent != null ? parent : "";
        int i = WhenMappings.$EnumSwitchMapping$0[engine.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(absolutePath);
                    sb.append("/StarkContainer/InstantGame/");
                    arrayList.add(StringBuilderCache.release(sb));
                    if (!TextUtils.isEmpty(str)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("/shared_prefs");
                        arrayList2.add(StringBuilderCache.release(sb2));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(absolutePath2);
                    sb3.append("/StarkContainer/InstantGame");
                    arrayList3.add(StringBuilderCache.release(sb3));
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(absolutePath);
                sb4.append("/StarkContainer/WebGL");
                arrayList.add(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(absolutePath);
                sb5.append("/StarkContainer/WebGL");
                arrayList2.add(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(absolutePath);
                sb6.append("/StarkContainer/WebGL");
                arrayList3.add(StringBuilderCache.release(sb6));
                if (!TextUtils.isEmpty(absolutePath2)) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(absolutePath2);
                    sb7.append("/StarkContainer/WebGL");
                    arrayList3.add(StringBuilderCache.release(sb7));
                }
            }
        } else {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(absolutePath);
            sb8.append("/StarkContainer/Unity");
            arrayList.add(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(absolutePath);
            sb9.append("/StarkContainer/_uclib/Unity/");
            arrayList.add(StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(absolutePath);
            sb10.append("//StarkContainer/_userdata/Unity/");
            arrayList2.add(StringBuilderCache.release(sb10));
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(str);
                sb11.append("/shared_prefs");
                arrayList2.add(StringBuilderCache.release(sb11));
            }
            if (!TextUtils.isEmpty(absolutePath3)) {
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(absolutePath3);
                sb12.append("/StarkContainer/Unity");
                arrayList3.add(StringBuilderCache.release(sb12));
            }
            if (!TextUtils.isEmpty(absolutePath2)) {
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(absolutePath2);
                sb13.append("/StarkContainer/Unity/");
                arrayList3.add(StringBuilderCache.release(sb13));
            }
        }
        this.gameMainPath = (String) CollectionsKt___CollectionsKt.first((List) arrayList);
    }
}
