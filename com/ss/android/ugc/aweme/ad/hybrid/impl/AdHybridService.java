package com.ss.android.ugc.aweme.ad.hybrid.impl;

import X.C0W89;
import X.C1489880olT;
import X.C1506170pBk;
import X.C1543110q9K;
import X.C1543860qAX;
import X.C1545460qD7;
import X.C1545480qD9;
import X.C1545490qDA;
import X.C1545540qDF;
import X.C1545590qDK;
import X.C1545610qDM;
import X.C1545620qDN;
import X.C1545650qDQ;
import X.C1553870qQg;
import X.C1555170qSm;
import X.InterfaceC1543750qAM;
import X.InterfaceC1543850qAW;
import X.InterfaceC1545530qDE;
import X.InterfaceC1545570qDI;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulRifleBridgeFilter;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.hybrid.api.settings.RifleJsbListSettings;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdHybridService implements IAdHybridService {
    public static volatile AdHybridService LIZIZ;
    public final C1545650qDQ LIZ = new C1545650qDQ();

    public static AdHybridService LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (AdHybridService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdHybridService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final void LJFF() {
        C1489880olT c1489880olT = C1489880olT.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final void LJII() {
        C1545480qD9 c1545480qD9 = C1545480qD9.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final C1545650qDQ getDepend() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qAX] */
    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final C1543860qAX LIZLLL() {
        return new InterfaceC1543850qAW() { // from class: X.0qAX
            @Override // X.InterfaceC1543850qAW
            public final C1548540qI5 LIZ(Context context, C1548490qI0 c1548490qI0, C1545420qD3 c1545420qD3, C1548510qI2 c1548510qI2) {
                return new C1548540qI5(context, c1548490qI0, c1545420qD3, c1548510qI2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final Bundle LJ(Bundle bundle) {
        C1545610qDM.LIZ(bundle);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final C1555170qSm LIZJ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new C1555170qSm(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final C1553870qQg LIZIZ(Object from) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(from, "from");
        Lazy lazy = AdHybridParamsPacker.LIZ;
        Class<?> clazz = from.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1545530qDE interfaceC1545530qDE = (InterfaceC1545530qDE) ((ConcurrentHashMap) AdHybridParamsPacker.LIZ.getValue()).get(clazz);
        if (interfaceC1545530qDE == null || (bundle = interfaceC1545530qDE.LIZ(from)) == null) {
            bundle = new Bundle();
        }
        return new C1553870qQg(bundle);
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final RifleLoaderBuilder LIZ(RifleLoaderBuilder builder) {
        C1545650qDQ depend;
        String string;
        IRifleUrlInterceptor iRifleUrlInterceptorLIZ;
        ContextProviderFactory contextProviderFactory;
        Bundle bundle;
        C1545460qD7 c1545460qD7;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Bundle bundle2 = builder.LIZ;
        BulletWebViewClient bulletWebViewClientLIZIZ = null;
        if (bundle2 != null) {
            C1545610qDM.LIZ(bundle2);
        } else {
            bundle2 = null;
        }
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            depend = iAdHybridServiceLIZ.getDepend();
        } else {
            depend = null;
        }
        if (bundle2 != null) {
            string = bundle2.getString("preload_channel_name");
        } else {
            string = null;
        }
        if (depend != null) {
            iRifleUrlInterceptorLIZ = new C1545620qDN().LIZ(string);
        } else {
            iRifleUrlInterceptorLIZ = null;
        }
        Bundle bundle3 = builder.LIZ;
        if (bundle3 != null) {
            bundle3.putBoolean("intercept_request", true);
        }
        if (depend != null) {
            contextProviderFactory = depend.LIZ();
        } else {
            contextProviderFactory = new ContextProviderFactory();
        }
        if (bundle2 == null) {
            bundle = new Bundle();
        } else {
            bundle = bundle2;
        }
        contextProviderFactory.registerHolder(InterfaceC1545570qDI.class, new C1545540qDF(bundle));
        builder.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
        builder.LJJIJIL = true;
        builder.params(bundle2);
        builder.LJJIIZ = iRifleUrlInterceptorLIZ;
        IBridgeMethodProvider[] iBridgeMethodProviderArr = new IBridgeMethodProvider[2];
        if (depend != null) {
            c1545460qD7 = new C1545460qD7(depend);
        } else {
            c1545460qD7 = null;
        }
        iBridgeMethodProviderArr[0] = c1545460qD7;
        iBridgeMethodProviderArr[1] = builder.LJIIJJI;
        builder.bridgeMethodProvider(new C1506170pBk(CollectionsKt__CollectionsKt.listOf((Object[]) iBridgeMethodProviderArr)));
        builder.LJIILIIL = new IStatefulRifleBridgeFilter() { // from class: X.0pGS
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulRifleBridgeFilter
            public final boolean filter(String func) {
                Intrinsics.checkNotNullParameter(func, "func");
                return ArraysKt___ArraysKt.contains((String[]) RifleJsbListSettings.LIZIZ.getValue(), func);
            }
        };
        contextProviderFactory.merge(builder.LJ);
        builder.LJ = contextProviderFactory;
        BulletWebViewClient[] bulletWebViewClientArr = new BulletWebViewClient[2];
        bulletWebViewClientArr[0] = builder.LJFF;
        if (depend != null) {
            bulletWebViewClientLIZIZ = depend.LIZIZ();
        }
        bulletWebViewClientArr[1] = bulletWebViewClientLIZIZ;
        builder.LJFF = new C0W89(CollectionsKt__CollectionsKt.listOf((Object[]) bulletWebViewClientArr));
        IResourceLoadDepend c1545490qDA = builder.LJIIJ;
        if (c1545490qDA == null) {
            c1545490qDA = new C1545490qDA();
        }
        builder.resourceLoaderDepend(c1545490qDA);
        C1543110q9K.LIZ(builder, false);
        return builder;
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService
    public final RifleLoaderBuilder LJI(RifleLoaderBuilder builder) {
        C1545650qDQ depend;
        String string;
        IRifleUrlInterceptor iRifleUrlInterceptorLIZ;
        ContextProviderFactory contextProviderFactory;
        Bundle bundle;
        C1545460qD7 c1545460qD7;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Bundle bundle2 = builder.LIZ;
        BulletWebViewClient bulletWebViewClientLIZIZ = null;
        if (bundle2 != null) {
            C1545610qDM.LIZ(bundle2);
        } else {
            bundle2 = null;
        }
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            depend = iAdHybridServiceLIZ.getDepend();
        } else {
            depend = null;
        }
        if (bundle2 != null) {
            string = bundle2.getString("preload_channel_name");
        } else {
            string = null;
        }
        if (depend != null) {
            iRifleUrlInterceptorLIZ = new C1545620qDN().LIZ(string);
        } else {
            iRifleUrlInterceptorLIZ = null;
        }
        Bundle bundle3 = builder.LIZ;
        if (bundle3 != null) {
            bundle3.putBoolean("intercept_request", true);
        }
        if (depend != null) {
            contextProviderFactory = depend.LIZ();
        } else {
            contextProviderFactory = new ContextProviderFactory();
        }
        if (bundle2 == null) {
            bundle = new Bundle();
        } else {
            bundle = bundle2;
        }
        contextProviderFactory.registerHolder(InterfaceC1545570qDI.class, new C1545540qDF(bundle));
        builder.LJ.registerHolder(C1545590qDK.class, new C1545590qDK());
        builder.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
        builder.LJJIJIL = true;
        builder.params(bundle2);
        builder.LJJIIZ = iRifleUrlInterceptorLIZ;
        IBridgeMethodProvider[] iBridgeMethodProviderArr = new IBridgeMethodProvider[2];
        if (depend != null) {
            c1545460qD7 = new C1545460qD7(depend);
        } else {
            c1545460qD7 = null;
        }
        iBridgeMethodProviderArr[0] = c1545460qD7;
        iBridgeMethodProviderArr[1] = builder.LJIIJJI;
        builder.bridgeMethodProvider(new C1506170pBk(CollectionsKt__CollectionsKt.listOf((Object[]) iBridgeMethodProviderArr)));
        builder.LJIILIIL = new IStatefulRifleBridgeFilter() { // from class: X.0pGR
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulRifleBridgeFilter
            public final boolean filter(String func) {
                Intrinsics.checkNotNullParameter(func, "func");
                return ArraysKt___ArraysKt.contains((String[]) RifleJsbListSettings.LIZIZ.getValue(), func);
            }
        };
        contextProviderFactory.merge(builder.LJ);
        builder.LJ = contextProviderFactory;
        BulletWebViewClient[] bulletWebViewClientArr = new BulletWebViewClient[2];
        bulletWebViewClientArr[0] = builder.LJFF;
        if (depend != null) {
            bulletWebViewClientLIZIZ = depend.LIZIZ();
        }
        bulletWebViewClientArr[1] = bulletWebViewClientLIZIZ;
        builder.LJFF = new C0W89(CollectionsKt__CollectionsKt.listOf((Object[]) bulletWebViewClientArr));
        IResourceLoadDepend c1545490qDA = builder.LJIIJ;
        if (c1545490qDA == null) {
            c1545490qDA = new C1545490qDA();
        }
        builder.resourceLoaderDepend(c1545490qDA);
        builder.LJJIL = new InterfaceC1543750qAM() { // from class: X.0qDB
            @Override // X.InterfaceC1543750qAM
            public final C1548600qIB LIZ(Context context, C1544560qBf c1544560qBf, C1543400q9n c1543400q9n, BDXLynxKitModel bDXLynxKitModel, AbsDownloadStatusBarProvider absDownloadStatusBarProvider) {
                return new C1548600qIB(context, c1544560qBf, c1543400q9n, bDXLynxKitModel, absDownloadStatusBarProvider);
            }
        };
        C1543110q9K.LIZ(builder, true);
        return builder;
    }
}
