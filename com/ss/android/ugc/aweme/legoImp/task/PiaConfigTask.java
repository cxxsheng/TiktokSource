package com.ss.android.ugc.aweme.legoImp.task;

import X.C1G1G;
import X.C1GBB;
import X.InterfaceC19854112fQ;
import X.RunnableC2332041GAd;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentKey;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.spi.api.IPiaConfigTask;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes47.dex */
public final class PiaConfigTask implements IPiaConfigTask {
    public static volatile PiaConfigTask a;
    public CallbackRunnable _d_p;

    public static PiaConfigTask LIZ() {
        if (a == null) {
            synchronized (PiaConfigTask.class) {
                if (a == null) {
                    a = new PiaConfigTask();
                }
            }
        }
        return a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Application application = ApplicationHolder.getApplication();
        if (application != null && C1GBB.LIZ == null) {
            C1GBB.LIZ = application;
        }
        InterfaceC19854112fQ interfaceC19854112fQ = new InterfaceC19854112fQ() { // from class: X.12fN
            @Override // X.InterfaceC19854112fQ
            public final C19854212fR getPIAConfig() {
                IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
                if (iBulletSettingsService != null) {
                    return (C19854212fR) iBulletSettingsService.obtainSettings(C19854212fR.class);
                }
                return null;
            }

            @Override // X.InterfaceC19854112fQ
            public final <T> T getValue(String str, Type type, T t2) {
                T t3;
                if (str != null) {
                    try {
                        t3 = (T) new ExperimentKey(str, type, t2).LIZ(true);
                        Result.m1866constructorimpl(t3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.PiaConfigTask$run$1", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                        t3 = (T) ResultKt.createFailure(th);
                        Result.m1866constructorimpl(t3);
                    }
                    if (!Result.m1872isFailureimpl(t3)) {
                        return t3;
                    }
                }
                return t2;
            }
        };
        if (C1GBB.LIZJ == null) {
            C1GBB.LIZJ = interfaceC19854112fQ;
        }
        ((ArrayList) C1GBB.LJI).add(new C1G1G() { // from class: X.0WNp
            @Override // X.C1G1G
            public final Object create() {
                return C0WND.LIZ;
            }

            @Override // X.C1G1G
            public final Object create(Object obj) {
                create();
                return C0WND.LIZ;
            }
        });
        C1G1G c1g1g = new C1G1G() { // from class: X.0pE8
            @Override // X.C1G1G
            public final Object create() {
                if (AnnieConfigSettingKeys.ENABLE_ANNIEX_PIA_INIT_XBRIDGE_FIX.LIZ().booleanValue()) {
                    ((InterfaceC1429010nBI) Annie.LJIIIZ(InterfaceC1429010nBI.class, "host")).P2();
                }
                List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"x.getAppInfo", "x.getAPIParams", "x.getUserInfo", "x.getSettings", "x.setStorageItem", "x.getStorageItem", "x.getStorageInfo", "x.removeStorageItem", "x.reportAppLog", "x.reportMonitorLog", "x.reportALog", "x.request", "x.subscribeEvent", "x.unsubscribeEvent", "x.publishEvent"});
                ArrayList arrayList = new ArrayList();
                for (String str : listListOf) {
                    final Class<? extends XBridgeMethod> clsFindMethodClass = XBridge.findMethodClass(XBridgePlatformType.ALL, str, "DEFAULT");
                    if (clsFindMethodClass != null) {
                        arrayList.add(new PiaMethod(str, new C1G1G() { // from class: X.0pE9
                            @Override // X.C1G1G
                            public final Object create() {
                                return new C1508440pFP(clsFindMethodClass);
                            }

                            @Override // X.C1G1G
                            public final Object create(Object obj) {
                                return create();
                            }
                        }));
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Find standard method failed: ");
                        sb.append(str);
                        StringBuilderCache.release(sb);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                mutableList.add(new PiaMethod("x.preloadResource", new C1G1G() { // from class: X.0pEA
                    @Override // X.C1G1G
                    public final Object create() {
                        return new C1508440pFP(C1502820p6L.class);
                    }

                    @Override // X.C1G1G
                    public final Object create(Object obj) {
                        return create();
                    }
                }));
                return CollectionsKt___CollectionsKt.toSet(mutableList);
            }

            @Override // X.C1G1G
            public final Object create(Object obj) {
                return create();
            }
        };
        if (C1GBB.LJII == null) {
            C1GBB.LJII = c1g1g;
        }
        C1G1G c1g1g2 = new C1G1G() { // from class: X.0Fwc
            @Override // X.C1G1G
            public final Object create() {
                return new InterfaceC410580Fwb() { // from class: X.0Fwa
                    @Override // X.InterfaceC410580Fwb
                    public final <T> T create(String str, Class<T> cls) {
                        if (str != null) {
                            return (T) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(str).create(cls);
                        }
                        return null;
                    }
                };
            }

            @Override // X.C1G1G
            public final Object create(Object obj) {
                return create();
            }
        };
        if (C1GBB.LJFF == null) {
            C1GBB.LJFF = c1g1g2;
        }
        C1G1G c1g1g3 = new C1G1G() { // from class: X.0phr
            @Override // X.C1G1G
            public final Object create() {
                return new C1528490plk();
            }

            @Override // X.C1G1G
            public final Object create(Object obj) {
                return create();
            }
        };
        if (C1GBB.LJ == null) {
            C1GBB.LJ = c1g1g3;
        }
        RunnableC2332041GAd runnableC2332041GAd = new Runnable() { // from class: X.1GAd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2332051GAe c2332051GAe = new C2332051GAe();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                c2332051GAe.LIZ = appContextManager.getAppId();
                c2332051GAe.LIZLLL = appContextManager.getAppName();
                c2332051GAe.LJII = appContextManager.getVersionName();
                c2332051GAe.LJ = appContextManager.getChannel();
                String deviceId = DeviceRegisterManager.getDeviceId();
                c2332051GAe.LIZJ = deviceId;
                c2332051GAe.LIZIZ = -1L;
                if (c2332051GAe.LIZ != 0 && !TextUtils.isEmpty(deviceId)) {
                    try {
                        Pattern pattern = C1GAZ.LJIIIIZZ;
                        Matcher matcher = pattern.matcher(c2332051GAe.LJII);
                        if (matcher.find() && matcher.group(0) != null) {
                            c2332051GAe.LJII = matcher.group(0);
                            if (c2332051GAe.LIZIZ <= 0) {
                                c2332051GAe.LIZIZ = -1L;
                            }
                            try {
                                Matcher matcher2 = pattern.matcher(c2332051GAe.LJI);
                                if (matcher2.find() && matcher2.group(0) != null) {
                                    c2332051GAe.LJI = matcher2.group(0);
                                }
                                C1GAZ c1gaz = new C1GAZ(c2332051GAe.LIZJ, c2332051GAe.LIZLLL, c2332051GAe.LJ, c2332051GAe.LJFF, c2332051GAe.LJI, c2332051GAe.LJII, c2332051GAe.LIZ, c2332051GAe.LIZIZ);
                                InterfaceC2332031GAc interfaceC2332031GAc = (InterfaceC2332031GAc) C525001uP.LIZ(InterfaceC2332031GAc.class);
                                if (interfaceC2332031GAc != null) {
                                    interfaceC2332031GAc.LIZ(c1gaz);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.pi.co.api.PiaAppInfo$Builder", "bu", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.pi.co.api.PiaAppInfo$Builder", "bu", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        };
        if (C1GBB.LIZIZ == null) {
            C1GBB.LIZIZ = runnableC2332041GAd;
        }
    }
}
