package com.ss.android.ugc.aweme.closefriends.impls;

import X.C019J;
import X.C1764640vud;
import X.C1765560vw7;
import X.C1766040vwt;
import X.C2317371Fga;
import X.InterfaceC1373040lj1;
import android.app.Application;
import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VESDK;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentInitializeServiceImpl implements InterfaceC1373040lj1 {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    @Override // X.InterfaceC1373040lj1
    public final void initDownloadableModel() {
        C2317371Fga.LIZLLL(true);
    }

    @Override // X.InterfaceC1373040lj1
    public final void initVESDK() {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        C2317371Fga.LJ();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.ss.android.ugc.aweme.closefriends.impls.MomentInitializeServiceImpl$initLiteCam$1] */
    @Override // X.InterfaceC1373040lj1
    public final void LIZ() {
        byte b;
        if (!this.LIZIZ.compareAndSet(false, true)) {
            return;
        }
        initVESDK();
        Application application = CukaieManifest.LIZ();
        Intrinsics.checkNotNullParameter(application, "application");
        C1764640vud.LIZIZ = application;
        Gson GSON = C2317371Fga.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(GSON, "GSON");
        VESDKABManager vesdkabManager = C2317371Fga.LJJIIJZLJL;
        Intrinsics.checkNotNullExpressionValue(vesdkabManager, "vesdkabManager");
        ?? r2 = new ResourceFinder() { // from class: com.ss.android.ugc.aweme.closefriends.impls.MomentInitializeServiceImpl$initLiteCam$1
            public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(107));

            @Override // com.bef.effectsdk.ResourceFinder
            public final void release(long j) {
                ((AssetResourceFinder) this.LIZ.getValue()).release(j);
            }

            @Override // com.bef.effectsdk.ResourceFinder
            public final long createNativeResourceFinder(long j) {
                ((AssetResourceFinder) this.LIZ.getValue()).createNativeResourceFinder(j);
                return DownloadableModelSupport.getInstance().getResourceFinder().getNativeResourceFinder();
            }
        };
        C1765560vw7 c1765560vw7LIZ = C2317371Fga.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1765560vw7LIZ, "createVEField(...)");
        C1766040vwt c1766040vwt = new C1766040vwt(GSON, vesdkabManager, r2, c1765560vw7LIZ);
        C1764640vud.LIZ = c1766040vwt;
        c1766040vwt.LJFF.mkdirs();
        if (C019J.LIZ()) {
            b = 15;
        } else {
            b = 7;
        }
        VESDK.setLogLevel(b);
    }
}
