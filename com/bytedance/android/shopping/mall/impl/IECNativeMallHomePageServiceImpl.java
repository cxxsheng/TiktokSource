package com.bytedance.android.shopping.mall.impl;

import X.C0N18;
import X.C0N3X;
import X.C0NAA;
import X.C0NFI;
import X.C0NFJ;
import X.C582850Mmm;
import X.C583070Mn8;
import X.C583750MoE;
import X.C584780Mpt;
import X.C584880Mq3;
import X.C585780MrV;
import X.C585820MrZ;
import X.C585860Mrd;
import X.C588900MwX;
import X.C589240Mx5;
import X.C593400N9b;
import X.InterfaceC583240MnP;
import X.InterfaceC584010Moe;
import android.content.Context;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.init.MallInitTaskManager;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.MallBehaviorUtil;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.opt.MallOptUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class IECNativeMallHomePageServiceImpl implements IECNativeHomeService {
    public static volatile IECNativeMallHomePageServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(347));

    public static IECNativeMallHomePageServiceImpl LJIILL() {
        if (LIZIZ == null) {
            synchronized (IECNativeMallHomePageServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IECNativeMallHomePageServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final C585860Mrd LIZLLL() {
        return C585860Mrd.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final NativeMallGeckoHelper LJFF() {
        return NativeMallGeckoHelper.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final ECMallFragment getFragment() {
        return new ECMallFragment();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final MallDeliveryMonitor LJ() {
        return (MallDeliveryMonitor) this.LIZ.getValue();
    }

    public static IECNativeHomeService LJIILJJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECNativeHomeService.class, false);
        if (serviceFromMap != null) {
            return (IECNativeHomeService) serviceFromMap;
        }
        return LJIILL();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final MallInitTaskManager LJIIIIZZ() {
        MallInitTaskManager.f.getClass();
        Map<String, MallInitTaskManager> map = MallInitTaskManager.g;
        MallInitTaskManager mallInitTaskManager = (MallInitTaskManager) ((LinkedHashMap) map).get("xtab_homepage");
        if (mallInitTaskManager == null) {
            MallInitTaskManager mallInitTaskManager2 = new MallInitTaskManager();
            map.put("xtab_homepage", mallInitTaskManager2);
            return mallInitTaskManager2;
        }
        return mallInitTaskManager;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String str2 = MallOptUtil.LIZ;
        MallOptUtil.LIZ = str;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final InterfaceC584010Moe LIZJ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C593400N9b.LIZ.getClass();
        return C593400N9b.LIZ(pageName);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final C585820MrZ LJIIJ(final C583070Mn8 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new C585820MrZ(new InterfaceC583240MnP() { // from class: X.0Mn7
            @Override // X.InterfaceC583240MnP
            public final C583100MnB LIZJ() {
                return new C583100MnB(null);
            }

            @Override // X.InterfaceC583240MnP
            public final C583090MnA LIZLLL() {
                return new C583090MnA(null);
            }

            @Override // X.InterfaceC583240MnP
            public final C583080Mn9 LIZIZ() {
                C583070Mn8 c583070Mn8 = config;
                return new C583080Mn9(null, c583070Mn8.LIZIZ, c583070Mn8.LIZ);
            }

            @Override // X.InterfaceC583240MnP
            public final C585840Mrb LIZ() {
                C583070Mn8 c583070Mn8 = config;
                return new C585840Mrb(0, c583070Mn8.LIZ, null, c583070Mn8.LIZJ, 0, null, null);
            }
        });
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final DataEngineWrapper getDataEngine(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        DataEngineMap.LIZ.getClass();
        return DataEngineMap.LIZ(key);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final void LIZIZ(C0NFI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C584880Mq3.f = new WeakReference<>(listener);
        C584780Mpt.e = new WeakReference<>(listener);
        C589240Mx5.f = new WeakReference<>(listener);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final void LJII(C0NFJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C584780Mpt.f = new WeakReference<>(listener);
        C585780MrV.e = new WeakReference<>(listener);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final void LJIIJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C582850Mmm.LIZ = null;
        try {
            String strLIZ = C583750MoE.LIZ(context, null);
            if (strLIZ.length() > 0) {
                C582850Mmm.LIZ = (HomePageDTO) new Gson().fromJson(strLIZ, HomePageDTO.class);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.op.mal28", "pre1locad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final void LJIIL(String str) {
        String str2 = MallOptUtil.LIZ;
        C0N3X c0n3xLJIIJ = ((C0NAA) MallOptUtil.LJFF.getValue()).LJIIJ();
        if (c0n3xLJIIJ != null) {
            if (!c0n3xLJIIJ.LJII() && str.length() != 0) {
                List<String> listLJIIIIZZ = c0n3xLJIIJ.LJIIIIZZ();
                if (listLJIIIIZZ != null) {
                    Iterator<T> it = listLJIIIIZZ.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                            if (ECLynxAnnieXService.LJ()) {
                                ECLynxAnnieXService.LIZ();
                                C0N18.LIZ.getClass();
                                C0N18.LIZIZ();
                                return;
                            } else {
                                C0N18.LIZ.getClass();
                                C0N18.LIZIZ();
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (ECLynxAnnieXService.LJ()) {
                ECLynxAnnieXService.LIZ();
                C0N18.LIZ.getClass();
                C0N18.LIZIZ();
            } else {
                C0N18.LIZ.getClass();
                C0N18.LIZIZ();
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final List<Object> LJIILIIL(String pageName, String schema) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Lazy lazy = MallBehaviorUtil.LIZ;
        return MallBehaviorUtil.LIZ(new C588900MwX(pageName, schema));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeService
    public final void LJI(String url, final Function2<? super String, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
        if (liveForest != null) {
            liveForest.fetchResourceAsync(url, new RequestParams(null, 1, null), new Function1<Response, Unit>() { // from class: com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl$fetchGecko$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                    String str;
                    boolean z;
                    Response response2 = response;
                    Intrinsics.checkNotNullParameter(response2, "response");
                    byte[] bArrProvideBytes = response2.provideBytes();
                    if (bArrProvideBytes != null) {
                        Charset charsetForName = Charset.forName("utf-8");
                        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                        str = new String(bArrProvideBytes, charsetForName);
                    } else {
                        str = null;
                    }
                    if (response2.getFrom() != ResourceFrom.CDN) {
                        z = true;
                    } else {
                        z = false;
                    }
                    callback.invoke(str, Boolean.valueOf(z));
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
