package com.bytedance.ug.sdk.luckycat.lynx.service;

import X.C1156280g5P;
import X.C1160410gC4;
import X.C818870Vxa;
import X.InterfaceC1156210g5I;
import X.InterfaceC1527450pk4;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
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
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class ResourceLoaderDepender implements InterfaceC1527450pk4 {
    public static final /* synthetic */ KProperty[] LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(214));
    public File LIZIZ;
    public ResourceLoaderService LIZJ;
    public final Context LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ResourceLoaderDepender.class), "depender", "getDepender()Lcom/bytedance/ies/bullet/kit/resourceloader/GeckoXDepender;");
        Reflection.property1(propertyReference1Impl);
        LJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final TaskConfig mergeConfig(Uri uri, TaskConfig taskConfig) {
        return taskConfig;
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
        ResourceLoaderConfig resourceConfig = ResourceLoader.INSTANCE.with("luckycat", "default_bid").getResourceConfig();
        if (TextUtils.isEmpty(resourceConfig.getDid())) {
            try {
                deviceId = LuckyCatConfigManager.getInstance().getDidOrCacheDid(this.LIZLLL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.se.ResourceLoaderDepender", "gdid", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                deviceId = luckyCatConfigManager.getDeviceId();
            }
            if (!TextUtils.isEmpty(deviceId)) {
                if (deviceId == null) {
                    try {
                        Intrinsics.throwNpe();
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.ly.se.ResourceLoaderDepender", "fixAndGetGlobalConfig", "java/lang/Throwable", ProfileManager.VERSION);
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

    public ResourceLoaderDepender(Context context) {
        this.LIZLLL = context;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final void deleteChannel(TaskConfig taskConfig) {
        File file;
        GeckoConfig geckoConfig = LIZ().getGeckoConfig(taskConfig.getAccessKey());
        String offlineDir = geckoConfig.getOfflineDir();
        if (!geckoConfig.isRelativePath()) {
            file = new File(offlineDir);
        } else {
            if (this.LIZIZ == null) {
                this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZLLL);
            }
            try {
                file = new File(this.LIZIZ, offlineDir);
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ly.se.ResourceLoaderDepender", "ggecxoffroodirfiwitacc2k", "java/lang/Exception", ProfileManager.VERSION);
                file = new File(offlineDir);
            }
        }
        ResLoadUtils.deleteChannel(file, taskConfig.getAccessKey(), taskConfig.getChannel());
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final Map<String, String> getPreloadConfigs(String str, String str2) {
        return new LinkedHashMap();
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
        C1160410gC4.LIZJ("LuckyCatLynxResourceConfig", StringBuilderCache.release(sb));
        return zCheckExist;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
    public final void checkUpdate(TaskConfig taskConfig, List<String> list, OnUpdateListener onUpdateListener) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Lazy lazy;
        boolean z;
        C1160410gC4.LIZJ("LuckyCatLynxResourceConfig", "checkUpdate");
        try {
            Object objLJIIJ = C818870Vxa.LIZ.LJIIJ("container_config", "enable_resloader_update");
            if ((objLJIIJ instanceof Integer) && ((Number) objLJIIJ).intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.se.ResourceLoaderDepender", "chu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (((Boolean) objCreateFailure).booleanValue()) {
            C1160410gC4.LIZJ("LuckyCatLynxResourceConfig", "depender!!.checkUpdate " + list);
            try {
                LIZ();
                lazy = this.LIZ;
                KProperty[] kPropertyArr = LJ;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.ly.se.ResourceLoaderDepender", "chu", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (((GeckoXDepender) lazy.getValue()) == null) {
                if (onUpdateListener != null) {
                    OnUpdateListener.DefaultImpls.onUpdateFailed$default(onUpdateListener, list, null, 2, null);
                    return;
                }
                return;
            }
            GeckoXDepender geckoXDepender = (GeckoXDepender) this.LIZ.getValue();
            if (geckoXDepender == null) {
                Intrinsics.throwNpe();
            }
            geckoXDepender.checkUpdate(taskConfig, list, onUpdateListener);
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
        Pair pair;
        boolean z2;
        C1156280g5P c1156280g5P = C1156280g5P.b;
        String defaultGeckoKey = c1156280g5P.getDefaultGeckoKey();
        if (StringsKt__StringsKt.isBlank(defaultGeckoKey)) {
            z = true;
        } else {
            z = false;
        }
        String strLIZIZ = null;
        if (z) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str3, "/", false, 2, null)) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 1, false, 4, (Object) null);
            if (str3 != null) {
                String strSubstring = str3.substring(1, iIndexOf$default);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                CharSequence charSequenceSubSequence = str3.subSequence(StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 1, false, 4, (Object) null) + 1, str3.length());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getChannelAndPath, channel: ");
                sb.append(strSubstring);
                sb.append(", path: ");
                sb.append(charSequenceSubSequence);
                C1160410gC4.LIZJ("LuckyCatLynxResourceConfig", StringBuilderCache.release(sb));
                pair = new Pair(strSubstring, charSequenceSubSequence.toString());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null);
            if (str3 != null) {
                String strSubstring2 = str3.substring(1, iIndexOf$default2);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                CharSequence charSequenceSubSequence2 = str3.subSequence(StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null) + 1, str3.length());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getChannelAndPath, channel: ");
                sb2.append(strSubstring2);
                sb2.append(", path: ");
                sb2.append(charSequenceSubSequence2);
                C1160410gC4.LIZJ("LuckyCatLynxResourceConfig", StringBuilderCache.release(sb2));
                pair = new Pair(strSubstring2, charSequenceSubSequence2.toString());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        String str4 = (String) pair.getFirst();
        String str5 = (String) pair.getSecond();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(defaultGeckoKey);
        sb3.append('/');
        sb3.append(str4);
        File file = new File(str, StringBuilderCache.release(sb3));
        InterfaceC1156210g5I geckoClient = c1156280g5P.getGeckoClient(defaultGeckoKey);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("gecko client is null ");
        if (geckoClient == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb4.append(z2);
        sb4.append(c1156280g5P.getGeckoClient(defaultGeckoKey));
        StringBuilderCache.release(sb4);
        if (geckoClient != null) {
            strLIZIZ = geckoClient.LIZIZ(str4);
        }
        File file2 = new File(file, strLIZIZ);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("res/");
        sb5.append(str5);
        File file3 = new File(file2, StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("relativePath： ");
        sb6.append(str3);
        sb6.append(" is match? ");
        sb6.append(file3.exists());
        StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("relativePath： ");
        sb7.append(str3);
        sb7.append(" is match? ");
        sb7.append(file3.exists());
        C1160410gC4.LIZJ("LuckyCatLynxResourceConfig", StringBuilderCache.release(sb7));
        return file3.getAbsolutePath();
    }
}
