package com.bytedance.helios.binder.impl;

import X.C1247580iSf;
import X.C1247770iSy;
import X.C1248410iU0;
import X.C1248490iU8;
import X.C1248500iU9;
import X.C1248540iUD;
import X.C1248640iUN;
import X.C1248660iUP;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1246620iR7;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248570iUG;
import X.InterfaceC1248590iUI;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.HeliosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public class BinderService implements HeliosService {
    public C1248490iU8 mBinderConfig;
    public C1248660iUP mConsumer = new C1248660iUP();
    public Context mContext;

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setEventMonitor(InterfaceC1248130iTY interfaceC1248130iTY) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setLogger(InterfaceC1237510iCQ interfaceC1237510iCQ) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setRuleEngine(InterfaceC1246620iR7 interfaceC1246620iR7) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setStore(InterfaceC1248140iTZ interfaceC1248140iTZ) {
    }

    public void stop() {
    }

    @Override // com.bytedance.helios.api.HeliosService
    public void start() throws Exception {
        if (this.mBinderConfig != null && this.mContext != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BinderService start: ");
            sb.append(this.mBinderConfig.LIZ());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.mBinderConfig.LIZIZ().size());
            C1247770iSy.LIZIZ("HeliosService", StringBuilderCache.release(sb));
            BinderMonitor binderMonitor = BinderMonitor.get();
            final C1248640iUN c1248640iUN = new C1248640iUN();
            Context context = this.mContext;
            try {
                ProviderInfo[] providerInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers;
                if (providerInfoArr != null) {
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        String str = providerInfo.authority;
                        if (str != null) {
                            ((HashMap) c1248640iUN.LIZ).put(str, Boolean.valueOf(providerInfo.exported));
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.bin.im.ContentProviderInterceptor", "initProviderInfo", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                C1247770iSy.LIZJ("CpInterceptor", "initProviderInfo: ", e);
            }
            InterfaceC1248570iUG interfaceC1248570iUG = new InterfaceC1248570iUG(c1248640iUN) { // from class: X.0iUA
                public final C1248650iUO LIZ = new C1248650iUO();
                public final InterfaceC1248570iUG LIZIZ;

                {
                    this.LIZIZ = c1248640iUN;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1248570iUG
                public final boolean LIZ(String str2, Method method, Parcel parcel, Parcel parcel2) {
                    boolean zContains;
                    Set<String> set;
                    if (Intrinsics.areEqual(str2, "android.content.IContentProvider")) {
                        return this.LIZIZ.LIZ(str2, method, parcel, parcel2);
                    }
                    this.LIZ.getClass();
                    C1248540iUD c1248540iUD = C1248500iU9.LIZ;
                    if (c1248540iUD.LIZ && (set = c1248540iUD.LJ.get(str2)) != null) {
                        zContains = set.contains(method.getName());
                    } else {
                        zContains = false;
                    }
                    if (zContains) {
                        C1248650iUO c1248650iUO = this.LIZ;
                        c1248650iUO.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            return c1248650iUO.LIZIZ(str2, method, parcel);
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.hel2.bin.im.SharingProcessor", "processSharing", "java/lang/Throwable", ProfileManager.VERSION);
                                return false;
                            } finally {
                                String strSubstring = str2.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, '.', 0, false, 6, (Object) null) + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("SharingInterceptor_");
                                sb2.append(strSubstring);
                                sb2.append('_');
                                sb2.append(method.getName());
                                C1247720iSt c1247720iStLIZJ = C1247720iSt.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, StringBuilderCache.release(sb2));
                                Intrinsics.checkExpressionValueIsNotNull(c1247720iStLIZJ, "ApmEvent.createForPerf(m…rentTimeMillis() - last))");
                                C1247580iSf.LIZIZ(c1247720iStLIZJ);
                            }
                        }
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    try {
                        return C1247180iS1.LIZ(str2, method, parcel2, null);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.b.hel2.bin.im.DefaultInterceptor", "neeint", "java/lang/Throwable", ProfileManager.VERSION);
                            C1247770iSy.LIZJ("DefaultInterceptor", "needIntercept exception: ", th2);
                            return false;
                        } finally {
                            String strSubstring2 = str2.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, '.', 0, false, 6, (Object) null) + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DefaultInterceptor_");
                            sb3.append(strSubstring2);
                            sb3.append('_');
                            sb3.append(method.getName());
                            C1247720iSt c1247720iStLIZJ2 = C1247720iSt.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis2, StringBuilderCache.release(sb3));
                            Intrinsics.checkExpressionValueIsNotNull(c1247720iStLIZJ2, "ApmEvent.createForPerf(m…rentTimeMillis() - last))");
                            C1247580iSf.LIZIZ(c1247720iStLIZJ2);
                        }
                    }
                }
            };
            if (!((CopyOnWriteArrayList) binderMonitor.LIZ).contains(interfaceC1248570iUG)) {
                ((CopyOnWriteArrayList) binderMonitor.LIZ).add(interfaceC1248570iUG);
            }
            C1248540iUD c1248540iUD = C1248500iU9.LIZ;
            C1248500iU9.LIZ(this.mBinderConfig);
            binderMonitor.LIZJ(this.mBinderConfig, this.mContext);
        }
    }

    @Override // X.InterfaceC1247830iT4
    public void setAppLog(InterfaceC1248590iUI interfaceC1248590iUI) {
        this.mConsumer.LIZ = interfaceC1248590iUI;
    }

    @Override // X.InterfaceC1247830iT4
    public void setExceptionMonitor(InterfaceC1248080iTT interfaceC1248080iTT) {
        this.mConsumer.LIZIZ = interfaceC1248080iTT;
    }

    @Override // X.InterfaceC1248070iTS
    public void onNewSettings(C1248410iU0 c1248410iU0) throws Exception {
        if (c1248410iU0 != null && c1248410iU0.LJIIJ() != null && !c1248410iU0.LJIIJ().equals(this.mBinderConfig)) {
            this.mBinderConfig = c1248410iU0.LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BinderService onNewSettings：");
            sb.append(this.mBinderConfig.LIZ());
            sb.append(", ");
            sb.append(this.mBinderConfig.LIZIZ().size());
            C1247770iSy.LIZIZ("HeliosService", StringBuilderCache.release(sb));
            BinderMonitor.get().LIZJ(this.mBinderConfig, this.mContext);
            C1248540iUD c1248540iUD = C1248500iU9.LIZ;
            C1248500iU9.LIZ(this.mBinderConfig);
        }
    }

    @Override // X.InterfaceC1247830iT4
    public void init(Application application, Map<String, Object> map) {
        C1247770iSy.LIZ("HeliosService", "BinderService init");
        this.mContext = application;
        C1248410iU0 c1248410iU0 = (C1248410iU0) map.get("settings");
        if (c1248410iU0 != null) {
            this.mBinderConfig = c1248410iU0.LJIIJ();
        }
        C1247580iSf.LJ.LIZ(this.mConsumer);
    }
}
