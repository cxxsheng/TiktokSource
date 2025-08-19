package com.bytedance.ug.sdk.luckycat.container;

import X.C1156280g5P;
import X.C1160410gC4;
import X.C1540640q5L;
import X.C818870Vxa;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class BulletResourceLoaderDepender implements ILoaderDepender {
    public static final /* synthetic */ KProperty[] LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 257));
    public File LIZIZ;
    public ResourceLoaderService LIZJ;
    public final Context LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BulletResourceLoaderDepender.class), "depender", "getDepender()Lcom/bytedance/ies/bullet/kit/resourceloader/GeckoXDepender;");
        Reflection.property1(propertyReference1Impl);
        LJ = new KProperty[]{propertyReference1Impl};
    }

    public final GeckoXDepender LIZIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LJ;
        return (GeckoXDepender) lazy.getValue();
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final String getSdkVersion() {
        return ILoaderDepender.DefaultImpls.getSdkVersion(this);
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final ResourceLoaderService getService() {
        ResourceLoaderService resourceLoaderService = this.LIZJ;
        if (resourceLoaderService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("service");
        }
        return resourceLoaderService;
    }

    public final ResourceLoaderConfig LIZ() {
        String deviceId;
        ResourceLoaderConfig resourceConfig = ResourceLoader.INSTANCE.with("BDUG_BID", "default_bid").getResourceConfig();
        if (TextUtils.isEmpty(resourceConfig.getDid())) {
            try {
                deviceId = LuckyCatConfigManager.getInstance().getDidOrCacheDid(this.LIZLLL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.BulletResourceLoaderDepender", "gdid", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                deviceId = luckyCatConfigManager.getDeviceId();
            }
            if (!TextUtils.isEmpty(deviceId)) {
                if (deviceId == null) {
                    try {
                        Intrinsics.throwNpe();
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.BulletResourceLoaderDepender", "fixAndGetGlobalConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                resourceConfig.setDid(deviceId);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return resourceConfig;
            }
        }
        return resourceConfig;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final void setService(ResourceLoaderService resourceLoaderService) {
        this.LIZJ = resourceLoaderService;
    }

    public BulletResourceLoaderDepender(Context context) {
        this.LIZLLL = context;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final void deleteChannel(TaskConfig taskConfig) {
        boolean zBooleanValue;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "delete_gecko_channel_by_bullet");
        if (objLJIIJ instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            try {
                C1160410gC4.LIZJ("LuckyCatBulletImpl", "delete by bullet, " + taskConfig + " depender: " + LIZIZ());
                GeckoXDepender geckoXDependerLIZIZ = LIZIZ();
                if (geckoXDependerLIZIZ != null) {
                    geckoXDependerLIZIZ.deleteChannel(taskConfig);
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.BulletResourceLoaderDepender", "deleteChannel", "java/lang/Throwable", ProfileManager.VERSION);
                C1160410gC4.LIZJ("LuckyCatBulletImpl", Log.getStackTraceString(th));
                return;
            }
        }
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "delete by lucky");
        GeckoConfig geckoConfig = LIZ().getGeckoConfig(taskConfig.getAccessKey());
        ResLoadUtils.deleteChannel(LIZJ(geckoConfig.getOfflineDir(), geckoConfig.isRelativePath()), taskConfig.getAccessKey(), taskConfig.getChannel());
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final Map<String, String> getPreloadConfigs(String str, String str2) {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final TaskConfig mergeConfig(Uri uri, TaskConfig taskConfig) {
        GeckoXDepender geckoXDependerLIZIZ;
        TaskConfig taskConfigMergeConfig;
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "mergeConfig exec");
        if (LuckyCatConfigManager.getInstance().enableMultiAk() && (geckoXDependerLIZIZ = LIZIZ()) != null && (taskConfigMergeConfig = geckoXDependerLIZIZ.mergeConfig(uri, taskConfig)) != null) {
            return taskConfigMergeConfig;
        }
        return taskConfig;
    }

    public final File LIZJ(String str, boolean z) {
        if (!z) {
            return new File(str);
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZLLL);
        }
        try {
            File file = new File(this.LIZIZ, str);
            if (!file.exists()) {
                file.mkdirs();
                return file;
            }
            return file;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.BulletResourceLoaderDepender", "ggecxoffroodirfiwitacc2k", "java/lang/Exception", ProfileManager.VERSION);
            return new File(str);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final long getChannelVersion(String str, String str2, String str3) {
        return ILoaderDepender.DefaultImpls.getChannelVersion(this, str, str2, str3);
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final boolean checkIsExists(String str, String str2, String str3) {
        boolean zCheckExist = ResLoadUtils.checkExist(new File(str), str2, str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkIsExists(");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append("): ");
        sb.append(zCheckExist);
        C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", StringBuilderCache.release(sb));
        return zCheckExist;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final void checkUpdate(TaskConfig taskConfig, List<String> list, OnUpdateListener onUpdateListener) {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean zBooleanValue;
        C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", "checkUpdate");
        try {
            Object objLJIIJ = C818870Vxa.LIZ.LJIIJ("container_config", "enable_resloader_update_v2");
            if (objLJIIJ instanceof Boolean) {
                zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
            } else {
                zBooleanValue = true;
            }
            objCreateFailure = Boolean.valueOf(zBooleanValue);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.BulletResourceLoaderDepender", "chu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (((Boolean) objCreateFailure).booleanValue()) {
            C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", "depender!!.checkUpdate " + list);
            try {
                LIZ();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.BulletResourceLoaderDepender", "chu", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (LIZIZ() == null) {
                if (onUpdateListener != null) {
                    OnUpdateListener.DefaultImpls.onUpdateFailed$default(onUpdateListener, list, null, 2, null);
                    return;
                }
                return;
            }
            C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", "GeckoXDepender begin checkUpdate");
            GeckoXDepender geckoXDependerLIZIZ = LIZIZ();
            if (geckoXDependerLIZIZ == null) {
                Intrinsics.throwNpe();
            }
            geckoXDependerLIZIZ.checkUpdate(taskConfig, list, onUpdateListener);
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null && onUpdateListener != null) {
                OnUpdateListener.DefaultImpls.onUpdateFailed$default(onUpdateListener, list, null, 2, null);
                return;
            }
            return;
        }
        if (onUpdateListener != null) {
            OnUpdateListener.DefaultImpls.onUpdateFailed$default(onUpdateListener, list, null, 2, null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final String getGeckoOfflineDir(String str, String str2, String str3) {
        boolean z;
        C1540640q5L c1540640q5L;
        Pair pair;
        String channelPath;
        boolean z2;
        boolean z3;
        String defaultGeckoKey = str2;
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "getGeckoOfflineDir exec");
        if (TextUtils.isEmpty(defaultGeckoKey)) {
            defaultGeckoKey = C1156280g5P.b.getDefaultGeckoKey();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use ug ak , ");
            sb.append(defaultGeckoKey);
            C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
        }
        if (TextUtils.isEmpty(defaultGeckoKey)) {
            C1160410gC4.LIZJ("LuckyCatBulletImpl", "getGeckoOfflineDir, curAccessKey is empty");
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("curAccessKey = ");
        sb2.append(defaultGeckoKey);
        C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb2));
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        String absolutePath = geckoGlobalManagerInst.getAccessKeyDirs().get(defaultGeckoKey);
        if (TextUtils.isEmpty(absolutePath)) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            Map<String, String> ak2FileDirMap = luckyCatConfigManager.getAk2FileDirMap();
            if (ak2FileDirMap != null) {
                absolutePath = ak2FileDirMap.get(defaultGeckoKey);
            } else {
                absolutePath = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ak2FileDirMap, curOfflineDir=");
            sb3.append(absolutePath);
            C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb3));
        }
        if (TextUtils.isEmpty(absolutePath)) {
            ResourceLoaderConfig resourceLoaderConfigLIZ = LIZ();
            if (defaultGeckoKey == null) {
                Intrinsics.throwNpe();
            }
            absolutePath = LIZJ(str, resourceLoaderConfigLIZ.getGeckoConfig(defaultGeckoKey).isRelativePath()).getAbsolutePath();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getGeckoXOfflineRootDirFileWithoutAccessKey, curOfflineDir=");
            sb4.append(absolutePath);
            C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb4));
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("curOfflineDir=");
        sb5.append(absolutePath);
        C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb5));
        File file = new File(absolutePath);
        if (StringsKt__StringsJVMKt.startsWith$default(str3, "/", false, 2, null)) {
            z = false;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 1, false, 4, (Object) null);
            if (str3 != null) {
                String strSubstring = str3.substring(1, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                c1540640q5L = null;
                CharSequence charSequenceSubSequence = str3.subSequence(StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 1, false, 4, (Object) null) + 1, str3.length());
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("getChannelAndPath, channel: ");
                sb6.append(strSubstring);
                sb6.append(", path: ");
                sb6.append(charSequenceSubSequence);
                C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", StringBuilderCache.release(sb6));
                pair = new Pair(strSubstring, charSequenceSubSequence.toString());
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            z = false;
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null);
            if (str3 != null) {
                String strSubstring2 = str3.substring(1, iIndexOf$default2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                c1540640q5L = null;
                CharSequence charSequenceSubSequence2 = str3.subSequence(StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null) + 1, str3.length());
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("getChannelAndPath, channel: ");
                sb7.append(strSubstring2);
                sb7.append(", path: ");
                sb7.append(charSequenceSubSequence2);
                C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", StringBuilderCache.release(sb7));
                pair = new Pair(strSubstring2, charSequenceSubSequence2.toString());
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        String str4 = (String) pair.getFirst();
        String str5 = (String) pair.getSecond();
        if (!StringsKt__StringsJVMKt.endsWith$default(str5, "/template.js", z, 2, c1540640q5L)) {
            String channelPath2 = ResLoadUtils.getChannelPath(file, defaultGeckoKey, str4);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("is not LynxTemplate, path = ");
            sb8.append(channelPath2);
            sb8.append(", bundle = ");
            sb8.append(str5);
            C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb8));
            if (str5.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(channelPath2);
                sb9.append(File.separator);
                sb9.append(str5);
                return StringBuilderCache.release(sb9);
            }
            return channelPath2;
        }
        try {
            LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
            C1540640q5L c1540640q5L2 = new C1540640q5L(luckyCatConfigManager2.getApplication(), defaultGeckoKey);
            try {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(str4);
                sb10.append(File.separator);
                sb10.append(str5);
                channelPath = c1540640q5L2.LIZIZ(StringBuilderCache.release(sb10));
                c1540640q5L2.LIZJ();
            } catch (Throwable th) {
                th = th;
                c1540640q5L = c1540640q5L2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.BulletResourceLoaderDepender", "ggecoffdir", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("GeckoXDepender check file content failed, ");
                    sb11.append(th.getMessage());
                    C1160410gC4.LIZIZ("LuckyCatBulletImpl", StringBuilderCache.release(sb11));
                    channelPath = ResLoadUtils.getChannelPath(file, defaultGeckoKey, str4);
                    if (str5.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append(channelPath);
                        sb12.append(File.separator);
                        sb12.append(str5);
                        channelPath = StringBuilderCache.release(sb12);
                    }
                    C1160410gC4.LIZJ("LuckyCatBulletImpl", "isLynxTemplate, path=" + channelPath);
                    return channelPath;
                } finally {
                    if (c1540640q5L != null) {
                        c1540640q5L.LIZJ();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "isLynxTemplate, path=" + channelPath);
        return channelPath;
    }
}
