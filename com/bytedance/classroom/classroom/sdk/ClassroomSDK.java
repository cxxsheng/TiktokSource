package com.bytedance.classroom.classroom.sdk;

import X.C0X0M;
import X.C0X0N;
import X.C0X0O;
import X.C1HCI;
import X.C1HMX;
import X.C1HMY;
import X.C1HMZ;
import X.InterfaceC859530Xgy;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom.sdk.api.IHostServiceImplProvider;
import com.bytedance.classroom.classroom_base.router.AbsContainerFragment;
import com.bytedance.classroom.classroom_base.router.annotation.RouterIndicator;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import com.bytedance.classroom.hostapi.IHostService;
import com.bytedance.classroom.hostapi.business.IHostAccount;
import com.bytedance.classroom.hostapi.business.IHostHomework;
import com.bytedance.classroom.hostapi.business.IHostMessage;
import com.bytedance.classroom.hostapi.dependency.router.ClassroomRouterException;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.IHostDownloader;
import com.bytedance.classroom.hostapi.foundation.IHostExecutors;
import com.bytedance.classroom.hostapi.foundation.IHostNetwork;
import com.bytedance.classroom.hostapi.foundation.IHostPad;
import com.bytedance.classroom.hostapi.foundation.IHostRouter;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.hostapi.foundation.IHostUI;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.IHostAppLog;
import com.bytedance.classroom.hostapi.platform.IHostExperiments;
import com.bytedance.classroom.hostapi.platform.IHostFilePicker;
import com.bytedance.classroom.hostapi.platform.IHostMonitor;
import com.bytedance.classroom.hostapi.platform.IHostPlayer;
import com.bytedance.classroom.hostapi.platform.IHostSettings;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class ClassroomSDK {
    public static final ClassroomSDK INSTANCE = new ClassroomSDK();
    public static final AtomicBoolean isInitialize = new AtomicBoolean(false);

    @JvmStatic
    public static final boolean isInitialized() {
        return isInitialize.get();
    }

    /* JADX WARN: Finally extract failed */
    private final void ensureInitialize() {
        int readHoldCount;
        String serviceName;
        if (!isInitialize.get()) {
            ReentrantReadWriteLock reentrantReadWriteLock = C1HCI.LIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                AtomicReference<IHostService> atomicReference = C1HCI.LIZIZ;
                IHostService iHostService = atomicReference.get();
                if (iHostService == null) {
                    IHostServiceImplProvider iHostServiceImplProvider = (IHostServiceImplProvider) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostServiceImplProvider.class));
                    if (iHostServiceImplProvider == null || (serviceName = iHostServiceImplProvider.getServiceName()) == null) {
                        serviceName = "com.bytedance.ies.ugc.classroom_host_impl.ClassroomHostServiceImpl";
                    }
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(serviceName);
                    if (IHostService.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                        Constructor declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                        declaredConstructor.setAccessible(true);
                        Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                        if (objNewInstance != null) {
                            iHostService = (IHostService) objNewInstance;
                            while (!atomicReference.compareAndSet(null, iHostService) && atomicReference.get() == null) {
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.classroom.hostapi.IHostService");
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("class type is different.T type is: ");
                        sb.append(IHostService.class.getName());
                        sb.append(", parameter type is ");
                        sb.append(serviceName);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                initialize(iHostService);
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    @JvmStatic
    public static final void initialize(IHostService hostService) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(hostService, "hostService");
        if (!isInitialize.get()) {
            ReentrantReadWriteLock reentrantReadWriteLock = C1HCI.LIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i = 0; i < readHoldCount; i++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                AtomicReference<IHostService> atomicReference = C1HCI.LIZIZ;
                IHostService iHostService = atomicReference.get();
                while (!atomicReference.compareAndSet(iHostService, hostService) && atomicReference.get() == iHostService) {
                }
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.lock();
                }
                writeLock.unlock();
                IHostApp iHostAppApp = hostService.app();
                KClass clazz = Reflection.getOrCreateKotlinClass(IHostApp.class);
                Intrinsics.checkNotNullParameter(iHostAppApp, "<this>");
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                C0X0N.LIZJ(clazz, iHostAppApp);
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostALog.class), hostService.aLog());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostAccount.class), hostService.user());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostNetwork.class), hostService.network());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostExecutors.class), hostService.executors());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class), hostService.storage());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(InterfaceC859530Xgy.class), new InterfaceC859530Xgy() { // from class: X.12LW
                    public static final AtomicReference<Retrofit> LIZIZ = new AtomicReference<>(null);
                    public static final ConcurrentHashMap<Class<?>, Object> LIZJ = new ConcurrentHashMap<>();

                    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
                    @Override // X.InterfaceC859530Xgy
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final <S> S create(java.lang.Class<S> r12) {
                        /*
                            r11 = this;
                            java.lang.String r0 = "clazz"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                            java.lang.Class<com.bytedance.classroom.hostapi.foundation.IHostNetwork> r0 = com.bytedance.classroom.hostapi.foundation.IHostNetwork.class
                            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                            java.lang.Object r3 = X.C0X0O.LIZLLL(r0)
                            com.bytedance.classroom.hostapi.foundation.IHostNetwork r3 = (com.bytedance.classroom.hostapi.foundation.IHostNetwork) r3
                            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, java.lang.Object> r2 = X.C12LW.LIZJ
                            java.lang.Object r1 = r2.get(r12)
                            if (r1 == 0) goto L23
                            boolean r0 = r12.isInstance(r1)
                            if (r0 == 0) goto L20
                            return r1
                        L20:
                            r2.remove(r12)
                        L23:
                            java.util.concurrent.atomic.AtomicReference<com.bytedance.retrofit2.Retrofit> r2 = X.C12LW.LIZIZ
                            java.lang.Object r1 = r2.get()
                            com.bytedance.retrofit2.Retrofit r1 = (com.bytedance.retrofit2.Retrofit) r1
                            if (r1 != 0) goto La9
                            com.bytedance.retrofit2.Retrofit$Builder r7 = new com.bytedance.retrofit2.Retrofit$Builder
                            r7.<init>()
                            java.lang.String r0 = r3.domain()
                            r7.setEndpoint(r0)
                            com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor
                            r0.<init>()
                            r7.httpExecutor(r0)
                            X.0zVJ r0 = new X.0zVJ
                            r0.<init>()
                            r7.client(r0)
                            kotlin.Lazy r0 = com.bytedance.classroom.sdk.platform.util.GsonUtils.LIZ
                            java.lang.Object r0 = r0.getValue()
                            com.google.gson.Gson r0 = (com.google.gson.Gson) r0
                            com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory r0 = com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory.create(r0)
                            r7.addConverterFactory(r0)
                            r3 = 8400100(0x802ce4, float:1.1771047E-38)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                            if (r0 != 0) goto Lb3
                            r1 = 0
                            java.lang.Object[] r8 = new java.lang.Object[r1]
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                            if (r0 != 0) goto Lb3
                            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r3.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "()Lcom/bytedance/retrofit2/Retrofit;"
                            r10.<init>(r1, r0)
                            r0 = -1456655067(0xffffffffa92d3525, float:-3.8459812E-14)
                            r10.setHashTokenValue(r0)
                            r10.psm = r1
                            r4 = 8400100(0x802ce4, float:1.1771047E-38)
                            java.lang.String r5 = "com/bytedance/retrofit2/Retrofit$Builder"
                            java.lang.String r6 = "build"
                            java.lang.String r9 = "com.bytedance.retrofit2.Retrofit"
                            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                            boolean r0 = r1.isIntercept()
                            if (r0 == 0) goto Lb3
                            java.lang.Object r1 = r1.getReturnValue()
                            com.bytedance.retrofit2.Retrofit r1 = (com.bytedance.retrofit2.Retrofit) r1
                        L97:
                            java.lang.String r0 = "build(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        L9c:
                            r0 = 0
                            boolean r0 = r2.compareAndSet(r0, r1)
                            if (r0 != 0) goto La9
                            java.lang.Object r0 = r2.get()
                            if (r0 == 0) goto L9c
                        La9:
                            java.lang.Object r1 = r1.create(r12)
                            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, java.lang.Object> r0 = X.C12LW.LIZJ
                            r0.put(r12, r1)
                            return r1
                        Lb3:
                            com.bytedance.retrofit2.Retrofit r1 = r7.build()
                            goto L97
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C12LW.create(java.lang.Class):java.lang.Object");
                    }
                });
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostAppLog.class), hostService.appLog());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostMonitor.class), hostService.monitor());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(C1HMY.class), hostService.action());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostMessage.class), hostService.message());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostExperiments.class), hostService.experiments());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostSettings.class), hostService.settings());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostRouter.class), hostService.router());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostPlayer.class), hostService.player());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostFilePicker.class), hostService.fileSelector());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostHomework.class), hostService.homework());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostUI.class), hostService.ui());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostPad.class), hostService.pad());
                C0X0O.LIZ(Reflection.getOrCreateKotlinClass(IHostDownloader.class), hostService.downloader());
                isInitialize.compareAndSet(false, true);
            } catch (Throwable th) {
                for (int i3 = 0; i3 < readHoldCount; i3++) {
                    lock.lock();
                }
                writeLock.unlock();
                throw th;
            }
        }
    }

    public final Fragment resolveFragment(Intent intent, int i) throws NoSuchMethodException, SecurityException {
        String path;
        RouterIndicator routerIndicator;
        Class<? extends AbsClassroomRouterParam> clsClazz;
        ensureInitialize();
        C0X0M c0x0m = C0X0M.LIZIZ;
        c0x0m.getClass();
        AbsContainerFragment absContainerFragmentLIZIZ = null;
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("router_params");
        if (stringExtra != null && !StringsKt__StringsKt.isBlank(stringExtra)) {
            if (StringsKt__StringsKt.isBlank(stringExtra)) {
                return null;
            }
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(stringExtra);
                if (!(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName instanceof Class) || clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                    return null;
                }
                absContainerFragmentLIZIZ = C0X0M.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, intent);
                return absContainerFragmentLIZIZ;
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.cla.sd.pla.abi.ro.dyn3", "finfrbrou1na", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
                if (iBaseHostALog != null) {
                    iBaseHostALog.e("ClassroomRouterManager", e);
                    return absContainerFragmentLIZIZ;
                }
                return absContainerFragmentLIZIZ;
            }
        }
        Uri data = intent.getData();
        if (data == null || (path = data.getPath()) == null || StringsKt__StringsKt.isBlank(path)) {
            return null;
        }
        c0x0m.LIZJ();
        ConcurrentHashMap<String, RouterIndicator> concurrentHashMap = C0X0M.LIZJ;
        if (concurrentHashMap.isEmpty() || (routerIndicator = concurrentHashMap.get(path)) == null || (clsClazz = routerIndicator.clazz()) == null) {
            return null;
        }
        return C0X0M.LIZIZ(clsClazz, intent);
    }

    public final void open(Context context, AbsClassroomRouterParam param, C1HMZ c1hmz) {
        C1HMX c1hmxRoute;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        ensureInitialize();
        C0X0M c0x0m = C0X0M.LIZIZ;
        c0x0m.getClass();
        c0x0m.LIZJ();
        ConcurrentHashMap<String, RouterIndicator> concurrentHashMap = C0X0M.LIZJ;
        if (concurrentHashMap.isEmpty()) {
            if (c1hmz != null) {
                new ClassroomRouterException("The routing path is not declared!");
                c1hmz.onFailed();
                return;
            }
            return;
        }
        Iterator<Map.Entry<String, RouterIndicator>> it = concurrentHashMap.entrySet().iterator();
        while (true) {
            c1hmxRoute = null;
            if (it.hasNext()) {
                Map.Entry<String, RouterIndicator> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Map.Entry<String, RouterIndicator> entry = next;
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                str = key;
                RouterIndicator value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(value.clazz()), Reflection.getOrCreateKotlinClass(param.getClass()))) {
                    break;
                }
            } else {
                str = null;
                break;
            }
        }
        Bundle bundleTransformToBundle = param.transformToBundle();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            IHostRouter iHostRouter = (IHostRouter) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostRouter.class));
            if (iHostRouter != null) {
                c1hmxRoute = iHostRouter.route(context, str);
            }
            IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open business page by router path: ");
                sb.append(str);
                iBaseHostALog.i("ClassroomRouterManager", StringBuilderCache.release(sb));
            }
            if (c1hmxRoute == null) {
                if (c1hmz == null) {
                    return;
                }
                new ClassroomRouterException("host router ability not found!");
                c1hmz.onFailed();
                return;
            }
            if (bundleTransformToBundle != null) {
                String string = bundleTransformToBundle.getString("router_params");
                IBaseHostALog iBaseHostALog2 = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
                if (iBaseHostALog2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("open business page by router param: ");
                    sb2.append(string);
                    iBaseHostALog2.i("ClassroomRouterManager", StringBuilderCache.release(sb2));
                }
                c1hmxRoute.LIZIZ(bundleTransformToBundle);
            }
            if (c1hmz != null) {
                c1hmxRoute.LIZ(c1hmz);
            }
            c1hmxRoute.open();
            return;
        }
        if (c1hmz == null) {
            return;
        }
        new ClassroomRouterException("The routing path is empty or blank!");
        c1hmz.onFailed();
    }
}
