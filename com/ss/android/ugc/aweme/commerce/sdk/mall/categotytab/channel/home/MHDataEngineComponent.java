package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home;

import X.C01ZB;
import X.C039G;
import X.C0NFS;
import X.C0NGH;
import X.C0O4K;
import X.C584250Mp2;
import X.C588560Mvz;
import X.C589710Mxq;
import X.C592460N5l;
import X.C593640N9z;
import X.C595080NFn;
import X.InterfaceC582750Mmc;
import X.InterfaceC584110Moo;
import X.InterfaceC593620N9x;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ec.host.impl.HybridHostService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridApiConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MHDataEngineComponent extends MallBaseComponent<ViewModel, MHFMiddleware> implements InterfaceC582750Mmc {
    public static final /* synthetic */ Collection e;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 870));
    public IECNativeDataEngine c;
    public boolean d;

    static {
        ArrayList arrayList = new ArrayList(3);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MHDataEngineComponent";
    }

    @Override // X.InterfaceC582750Mmc
    public final boolean wH() {
        return this.d;
    }

    @Override // X.InterfaceC582750Mmc
    public final C589710Mxq fh() {
        return ECMallAIPrefetch.LIZLLL();
    }

    public final void LJFF() {
        String string;
        boolean z;
        IECNativeDataEngine iECNativeDataEngine;
        IECNativeDataEngine iECNativeDataEngine2;
        String cacheByApiKey;
        String strLIZIZ = LIZLLL().LIZIZ();
        Object obj = LIZLLL().LJIILL.get("xtab_toast_info");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        boolean z2 = false;
        if (Intrinsics.areEqual(LIZLLL().LJIILL.get("enter_from"), ECMallAIPrefetch.LJIILJJIL) && ((string == null || string.length() == 0) && strLIZIZ.length() <= 0)) {
            z = false;
        } else {
            z = true;
        }
        IECNativeDataEngine iECNativeDataEngine3 = this.c;
        if (iECNativeDataEngine3 == null || (cacheByApiKey = iECNativeDataEngine3.getCacheByApiKey("homepage")) == null || cacheByApiKey.length() == 0) {
            z2 = true;
        }
        if (z2) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) this.b.getValue());
            sb.append(".prefetch");
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
            IECNativeDataEngine iECNativeDataEngine4 = this.c;
            if (iECNativeDataEngine4 != null) {
                iECNativeDataEngine4.onNetStart(System.currentTimeMillis());
            }
            MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
            Map<String, Object> map = LIZLLL().LJIILL;
            mixedMallPreloadUtil.getClass();
            if (!MixedMallPreloadUtil.LIZ(strLIZIZ, map) && (iECNativeDataEngine2 = this.c) != null) {
                iECNativeDataEngine2.LJIILL(true, null);
            }
        } else {
            Integer numLIZ = ECMallAIPrefetch.LIZ(z);
            if (numLIZ != null && numLIZ.intValue() == 1) {
                C589710Mxq c589710MxqLIZLLL = ECMallAIPrefetch.LIZLLL();
                if (c589710MxqLIZLLL != null) {
                    IECNativeDataEngine iECNativeDataEngine5 = this.c;
                    if (iECNativeDataEngine5 != null) {
                        iECNativeDataEngine5.onNetStart(c589710MxqLIZLLL.LIZIZ);
                    }
                    IECNativeDataEngine iECNativeDataEngine6 = this.c;
                    if (iECNativeDataEngine6 != null) {
                        iECNativeDataEngine6.onNetEnd(c589710MxqLIZLLL.LIZJ);
                    }
                }
                this.d = true;
                Lazy lazy2 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C584250Mp2.LIZIZ, "pitaya prefetch data valid");
                IECNativeDataEngine iECNativeDataEngine7 = this.c;
                if (iECNativeDataEngine7 != null) {
                    iECNativeDataEngine7.LJIIIZ();
                }
            } else {
                Lazy lazy3 = ECMallLogUtil.LIZ;
                C584250Mp2 c584250Mp2 = C584250Mp2.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pitaya prefetch data invalid, release fetcher, preloadState:");
                sb2.append(numLIZ);
                ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb2));
                IECNativeDataEngine iECNativeDataEngine8 = this.c;
                if (iECNativeDataEngine8 != null) {
                    iECNativeDataEngine8.LIZJ();
                }
                IECNativeDataEngine iECNativeDataEngine9 = this.c;
                if (iECNativeDataEngine9 != null) {
                    iECNativeDataEngine9.onNetStart(System.currentTimeMillis());
                }
                C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((String) this.b.getValue());
                sb3.append(".prefetch");
                ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb3));
                MixedMallPreloadUtil mixedMallPreloadUtil2 = MixedMallPreloadUtil.LIZ;
                Map<String, Object> map2 = LIZLLL().LJIILL;
                mixedMallPreloadUtil2.getClass();
                if (!MixedMallPreloadUtil.LIZ(strLIZIZ, map2) && (iECNativeDataEngine = this.c) != null) {
                    iECNativeDataEngine.LJIILL(true, null);
                }
            }
        }
        ECMallAIPrefetch.LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v79, types: [X.0Mop] */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        MCTFMiddleware mCTFMiddleware;
        String string;
        Map<String, String> map;
        String str;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        NativeMallGeckoHelper nativeMallGeckoHelperLJFF;
        Long lLJI;
        IECNativeDataEngine iECNativeDataEngine;
        Bundle bundleLIZ = null;
        DataEngineWrapper dataEngine = null;
        if (i == 101) {
            LIZLLL().LJIIJJI = this;
            LIZLLL().LJFF();
            ECHybrid eCHybrid = ECHybrid.INSTANCE;
            HybridHostService hybridHostService = new HybridHostService();
            ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
            eCHybrid.getClass();
            ECHybrid.LJ(hybridHostService, iOExecutor);
            MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
            String str2 = (String) LIZLLL().LJIJ.getValue();
            mixedMallPreloadUtil.getClass();
            MixedMallPreloadUtil.LJIIL(str2, true);
            if (ECSdk.INSTANCE.isInitialized()) {
                IECNativeDataEngine iECNativeDataEngine2 = this.c;
                if (iECNativeDataEngine2 != null) {
                    iECNativeDataEngine2.LIZLLL(1);
                }
            } else {
                IECNativeDataEngine iECNativeDataEngine3 = this.c;
                if (iECNativeDataEngine3 != null) {
                    iECNativeDataEngine3.LIZLLL(2);
                }
            }
            C0NGH.LIZ.getClass();
            C0NGH.LIZ();
            synchronized (MixedMallPreloadUtil.LJIILJJIL) {
                MixedMallPreloadUtil.LJIILLIIL("homepage_bottom_tab");
                IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                if (iECNativeHomeServiceLJIILJJIL != null) {
                    dataEngine = iECNativeHomeServiceLJIILJJIL.getDataEngine((String) LIZLLL().LJIJ.getValue());
                }
                this.c = dataEngine;
                LIZLLL().LJIIJ = dataEngine;
                if (!LIZLLL().LJI() && (iECNativeDataEngine = this.c) != 0) {
                    iECNativeDataEngine.LJIIIIZZ(new InterfaceC584110Moo() { // from class: X.0Mop
                        @Override // X.InterfaceC584110Moo
                        public final ECHybridApiConfigDTO LIZ(ECHybridConfigDTO eCHybridConfigDTO) {
                            if (eCHybridConfigDTO != null) {
                                return eCHybridConfigDTO.getCategoryApiConfig();
                            }
                            return null;
                        }
                    });
                }
                IECNativeDataEngine iECNativeDataEngine4 = this.c;
                if (iECNativeDataEngine4 != null) {
                    C592460N5l.LIZ.getClass();
                    iECNativeDataEngine4.initDataEngine(C592460N5l.LIZ().LIZ(), LIZLLL().LIZLLL());
                }
            }
            final IECNativeDataEngine iECNativeDataEngine5 = this.c;
            if (iECNativeDataEngine5 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                iECNativeDataEngine5.onOpenTime(jCurrentTimeMillis);
                iECNativeDataEngine5.onBundleStart(jCurrentTimeMillis);
                if (MixedMallPreloadUtil.LJII && iECNativeDataEngine5.isReady()) {
                    LIZLLL().LJIILIIL = true;
                    LIZLLL().LJIIL = MixedMallPreloadUtil.LJIIJJI;
                    IECNativeHomeService iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                    if (iECNativeHomeServiceLJIILJJIL2 != null && (nativeMallGeckoHelperLJFF = iECNativeHomeServiceLJIILJJIL2.LJFF()) != null && (lLJI = nativeMallGeckoHelperLJFF.LJI()) != null) {
                        LIZLLL().LJIIL = Long.valueOf(lLJI.longValue());
                    }
                    iECNativeDataEngine5.LJII(System.currentTimeMillis(), MixedMallPreloadUtil.LJIIJ);
                    if (C01ZB.LIZJ) {
                        if (!MixedMallPreloadUtil.LIZ(LIZLLL().LIZIZ(), LIZLLL().LJIILL)) {
                            LJFF();
                            return;
                        }
                        return;
                    }
                    LJFF();
                    return;
                }
                iECNativeDataEngine5.LJIILLIIL(MixedMallPreloadUtil.LJ(), new Function5<Boolean, Throwable, String, Long, ECHybridConfigDTO, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHDataEngineComponent$initDataEngine$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str3, Long l, ECHybridConfigDTO eCHybridConfigDTO) {
                        InterfaceC593620N9x interfaceC593620N9x;
                        boolean zBooleanValue = bool.booleanValue();
                        String str4 = str3;
                        Long l2 = l;
                        this.this$0.LIZLLL().LJIILIIL = zBooleanValue;
                        this.this$0.LIZLLL().LJIIL = l2;
                        Lazy lazy = ECMallLogUtil.LIZ;
                        C0NFS c0nfs = C0NFS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check version in shopping mall , is valid: ");
                        sb.append(zBooleanValue);
                        sb.append(", from: ");
                        sb.append(str4);
                        sb.append(", version: ");
                        sb.append(l2);
                        ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
                        if (zBooleanValue) {
                            iECNativeDataEngine5.LJII(System.currentTimeMillis(), str4);
                            if (C01ZB.LIZJ) {
                                MixedMallPreloadUtil mixedMallPreloadUtil2 = MixedMallPreloadUtil.LIZ;
                                String strLIZIZ = this.this$0.LIZLLL().LIZIZ();
                                Map<String, Object> map2 = this.this$0.LIZLLL().LJIILL;
                                mixedMallPreloadUtil2.getClass();
                                if (!MixedMallPreloadUtil.LIZ(strLIZIZ, map2)) {
                                    this.this$0.LJFF();
                                }
                            } else {
                                this.this$0.LJFF();
                            }
                            ActivityResultCaller activityResultCaller = this.this$0.LIZLLL().LJIIIZ;
                            if ((activityResultCaller instanceof InterfaceC593620N9x) && (interfaceC593620N9x = (InterfaceC593620N9x) activityResultCaller) != null) {
                                interfaceC593620N9x.W7(l2, str4);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        if (i == 102) {
            if (LIZLLL().LJI()) {
                MCTFMiddleware mCTFMiddleware2 = LIZLLL().LJIIIIZZ;
                if (mCTFMiddleware2 != null) {
                    bundleLIZ = mCTFMiddleware2.LIZ();
                }
                String str3 = "";
                if ((bundleLIZ != null && (string = bundleLIZ.getString("schema", "")) != null && string.length() != 0) || ((mCTFMiddleware = LIZLLL().LJIIIIZZ) != null && (string = mCTFMiddleware.LJIIJJI) != null)) {
                    str3 = string;
                }
                if (str3.length() > 0) {
                    C593640N9z.LIZ(LIZJ(), str3);
                    MHFMiddleware mHFMiddlewareLIZLLL = LIZLLL();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("schema", str3);
                    linkedHashMap.put("begin_time", String.valueOf(System.currentTimeMillis()));
                    linkedHashMap.put("is_loaded", "false");
                    mHFMiddlewareLIZLLL.LJIILLIIL = linkedHashMap;
                }
                MCTFMiddleware mCTFMiddleware3 = LIZLLL().LJIIIIZZ;
                if (mCTFMiddleware3 != null && (map = LIZLLL().LJIILLIIL) != null && !map.isEmpty() && (str = mCTFMiddleware3.LJJI) != null) {
                    map.put("delivery_session_id", str);
                    IECNativeHomeService iECNativeHomeServiceLJIILJJIL3 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                    if (iECNativeHomeServiceLJIILJJIL3 != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL3.LJ()) != null) {
                        mallDeliveryMonitorLJ.LJIIIIZZ(new C595080NFn("parse_params", str));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 103) {
            ECMallAIPrefetch.LJIIIIZZ = null;
            ECMallAIPrefetch.LJIILJJIL = null;
            ((ConcurrentHashMap) ECMallAIPrefetch.LJIIL.getValue()).clear();
            DataEngineMap dataEngineMap = DataEngineMap.LIZ;
            String str4 = (String) LIZLLL().LJIJ.getValue();
            dataEngineMap.getClass();
            DataEngineMap.LIZIZ(str4);
        }
    }
}
