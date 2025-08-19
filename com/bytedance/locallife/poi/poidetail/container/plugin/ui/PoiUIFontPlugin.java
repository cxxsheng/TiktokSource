package com.bytedance.locallife.poi.poidetail.container.plugin.ui;

import X.C1906380zbF;
import X.C1913950znS;
import X.InterfaceC1913920znP;
import X.InterfaceC1914000znX;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.poidetail.container.ability.common.CommonPoiDetailUIProvider;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUIFontPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        InterfaceC1913920znP interfaceC1913920znPLJIJI;
        CommonPoiDetailUIProvider commonPoiDetailUIProviderLIZJ;
        CommonPoiDetailUIProvider commonPoiDetailUIProviderLIZJ2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1913920znP interfaceC1913920znPLJIJI2 = LJIJI();
        if (interfaceC1913920znPLJIJI2 != null && (commonPoiDetailUIProviderLIZJ2 = interfaceC1913920znPLJIJI2.LIZJ()) != null) {
            List<String> fontList = commonPoiDetailUIProviderLIZJ2.LIZ();
            InterfaceC1914000znX interfaceC1914000znX = C1913950znS.LIZ;
            Intrinsics.checkNotNullParameter(fontList, "fontList");
            final ArrayList arrayList = new ArrayList();
            for (Object obj : fontList) {
                if (!C1913950znS.LIZIZ.containsKey(obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.076v
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<List<String>> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.onSuccess(arrayList);
                    }
                }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.0znK
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        List<String> list = (List) obj2;
                        Intrinsics.checkNotNullExpressionValue(list, "list");
                        for (String str : list) {
                            InterfaceC1914000znX interfaceC1914000znX2 = C1913950znS.LIZ;
                            String strLJI = HostServiceUtilsKt.LJJJJ().LJI(str);
                            if (!TextUtils.isEmpty(strLJI)) {
                                try {
                                    Typeface typeface = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(strLJI);
                                    ConcurrentHashMap<String, Typeface> concurrentHashMap = C1913950znS.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(typeface, "typeface");
                                    concurrentHashMap.put(str, typeface);
                                    InterfaceC1914000znX interfaceC1914000znX3 = C1913950znS.LIZ;
                                    if (!interfaceC1914000znX3.containsTypeface(str)) {
                                        interfaceC1914000znX3.cacheTypeface(str, 0, typeface);
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.PoiFontCache$init$disposable$2", "accept", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        }
                    }
                }, new Consumer() { // from class: X.08l8
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        HostServiceUtilsKt.LIZ().LIZ((Throwable) obj2);
                    }
                }), "notCachedFontList = muta…on(it)\n                })");
            }
        }
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_enable_cdn_font", 0) == 1 && (interfaceC1913920znPLJIJI = LJIJI()) != null && (commonPoiDetailUIProviderLIZJ = interfaceC1913920znPLJIJI.LIZJ()) != null) {
            commonPoiDetailUIProviderLIZJ.LIZLLL();
        }
    }
}
