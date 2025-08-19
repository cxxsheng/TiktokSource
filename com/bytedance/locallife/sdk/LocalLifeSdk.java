package com.bytedance.locallife.sdk;

import X.C1276160jCl;
import X.C1516450pSK;
import X.C1533980pub;
import X.C16IT;
import X.C16IU;
import X.C16KN;
import X.C1911710zjq;
import X.C1GFA;
import X.C2333271GEw;
import X.InterfaceC1488670ojW;
import X.InterfaceC1516430pSI;
import X.InterfaceC1534000pud;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.locallife.biz.base.DitoReceiverRegisterImpl;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeCustomizeInterceptor;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.host.ILifeBulletService;
import com.bytedance.locallife.host.ILifeGeckoInitService;
import com.bytedance.locallife.host.ILifeHostService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LocalLifeSdk {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static Function0<Unit> LIZJ;
    public static final Lazy LIZLLL;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "LocalLifeSdk_<clinit>_handler");
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(125));
    }

    public static void LIZIZ(Class clazz, Object obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        LifeServiceManager.LIZ.put(clazz, obj);
    }

    public static void LIZ(Function0 function0, Function0 function02) {
        LIZJ = function02;
        LifeBusinessInitializer.INSTANCE.init();
        function0.invoke();
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        ((ILifeHostService) LifeServiceManager.LIZ(ILifeHostService.class)).initialize();
        Lighten.init(LightenConfig.newBuilder(HostServiceUtilsKt.LJJII().getApplicationContext()).build());
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        C16KN c16kn = new C16KN();
        C2333271GEw.LIZ = c16kn.LIZIZ;
        InterfaceC1534000pud interfaceC1534000pud = c16kn.LIZ;
        Intrinsics.checkNotNullParameter(interfaceC1534000pud, "<set-?>");
        C1533980pub.LIZ = interfaceC1534000pud;
        InterfaceC1516430pSI interfaceC1516430pSI = c16kn.LIZJ;
        Intrinsics.checkNotNullParameter(interfaceC1516430pSI, "<set-?>");
        C1516450pSK.LIZ = interfaceC1516430pSI;
        ICubeCustomizeInterceptor iCubeCustomizeInterceptor = c16kn.LIZLLL;
        if (iCubeCustomizeInterceptor != null) {
            C1GFA.LIZ.getClass();
            CopyOnWriteArrayList<ICubeCustomizeInterceptor> copyOnWriteArrayList = C1GFA.LIZIZ;
            if (!copyOnWriteArrayList.contains(iCubeCustomizeInterceptor)) {
                copyOnWriteArrayList.add(iCubeCustomizeInterceptor);
            }
        }
        Dito dito = Dito.LIZ;
        C1911710zjq c1911710zjq = new C1911710zjq() { // from class: X.0zjs
            @Override // X.C1911710zjq, X.C1910570zi0
            public final <T> T LIZ(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                if (Intrinsics.areEqual(clazz, InterfaceC1912690zlQ.class)) {
                    return (T) new InterfaceC1912690zlQ() { // from class: X.0zk2
                        @Override // X.InterfaceC1912690zlQ
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LIZJ() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LIZLLL() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LJ() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LJFF() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LJI() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LJII() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void LJIIIIZZ() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void getExperimentService() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void getLogService() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void getMobService() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void getPerformanceService() {
                        }

                        @Override // X.InterfaceC1912690zlQ
                        public final void getSettingsService() {
                        }
                    };
                }
                if (Intrinsics.areEqual(clazz, InterfaceC1910120zhH.class)) {
                    return (T) new InterfaceC1910120zhH() { // from class: X.0zjt
                        @Override // X.InterfaceC1910120zhH
                        public final Bitmap LIZ(String str) {
                            if (str != null && str.length() != 0) {
                                return Lighten.LIZ().LIZJ(Uri.parse(str));
                            }
                            return null;
                        }

                        @Override // X.InterfaceC1910120zhH
                        public final void LIZIZ(final String str, Context context, final InterfaceC1911790zjy callback) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                            lightenImageRequestBuilderLoad.with(context);
                            lightenImageRequestBuilderLoad.callerId("dito");
                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0zjv
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                    callback.onFail();
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    callback.onCompleted(bitmap);
                                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("fetch completed, url = ");
                                    sb.append(str);
                                    sb.append(", bitmap = ");
                                    sb.append(bitmap);
                                    c1916390zrO.d("ImageController", StringBuilderCache.release(sb));
                                }
                            });
                        }
                    };
                }
                if (Intrinsics.areEqual(clazz, InterfaceC1007130cCq.class)) {
                    return (T) new DitoReceiverRegisterImpl();
                }
                if (Intrinsics.areEqual(clazz, InterfaceC1908640zet.class)) {
                    return (T) new C1913350zmU() { // from class: X.0zjr
                        @Override // X.C1913350zmU
                        public final Integer LJFF(Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            Integer numLJFF = HostServiceUtilsKt.LJJIJLIJ().LJFF(throwable);
                            if (numLJFF == null) {
                                return super.LJFF(throwable);
                            }
                            return numLJFF;
                        }
                    };
                }
                return (T) super.LIZ(clazz);
            }
        };
        if (Dito.LJ) {
            synchronized (dito) {
                if (Dito.LJ) {
                    Dito.LJFF = c1911710zjq;
                    Dito.LJ = false;
                }
            }
        }
        ((ILifeBulletService) LifeServiceManager.LIZ(ILifeBulletService.class)).initialize(null);
        ((ILifeGeckoInitService) LifeServiceManager.LIZ(ILifeGeckoInitService.class)).registerLifeGecko();
        ((C16IU) LifeServiceManager.LIZ(C16IU.class)).initialize();
        ((InterfaceC1488670ojW) LifeServiceManager.LIZ(InterfaceC1488670ojW.class)).initialize();
        ((C16IT) LifeServiceManager.LIZ(C16IT.class)).initialize();
    }
}
