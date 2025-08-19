package com.ss.android.ugc.aweme.message2.onlinelist.fold;

import X.C1750190vXK;
import X.C1852810yCq;
import X.C194400iB;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.schedulers.SingleScheduler;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightFolderRepository {
    public static int LJI = 4;
    public static volatile HashMap<String, String> LJII;
    public C1852810yCq LIZ;
    public HashMap<String, String> LIZIZ;
    public boolean LIZLLL;
    public Disposable LJ;
    public final SingleScheduler LIZJ = new SingleScheduler();
    public final C1852810yCq LJFF = new C1852810yCq("failed", 0, false, new ArrayList(), "");

    public final void LIZ(String str) {
        HashMap<String, String> map = this.LIZIZ;
        HashMap<String, String> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
            map = null;
        }
        map.put("lastTimeClickSkylight", String.valueOf(System.currentTimeMillis()));
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        HashMap<String, String> map3 = this.LIZIZ;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map2 = map3;
        }
        this.LJ = Observable.just(MapsKt__MapsKt.toMutableMap(map2)).observeOn(this.LIZJ).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS137S1100000_12(str, this, 56), 67));
    }

    public final void LIZIZ(boolean z) {
        HashMap<String, String> map = null;
        if (C194400iB.LIZ) {
            if (!z) {
                HashMap<String, String> map2 = this.LIZIZ;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("map");
                    map2 = null;
                }
                map2.put("lastTimeClickSkylight", String.valueOf(System.currentTimeMillis()));
            }
        } else {
            HashMap<String, String> map3 = this.LIZIZ;
            if (map3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("map");
                map3 = null;
            }
            map3.put("lastTimeClickSkylight", String.valueOf(System.currentTimeMillis()));
        }
        HashMap<String, String> map4 = this.LIZIZ;
        if (map4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
            map4 = null;
        }
        map4.put("isFoldSkylightInLastTime", String.valueOf(z));
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        HashMap<String, String> map5 = this.LIZIZ;
        if (map5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map = map5;
        }
        this.LJ = Observable.just(MapsKt__MapsKt.toMutableMap(map)).observeOn(this.LIZJ).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS82S0110000_12(z, this, 15), 67));
    }

    public final void LIZJ(Context context) {
        int iCeil;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            float screenWidth = ScreenUtils.INSTANCE.getScreenWidth(context);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            iCeil = (int) Math.ceil(screenWidth / ZoomUtils.LJI(context, platformAbility.getMoment().LJJIJIL() + (platformAbility.getMoment().LJIJJLI() * 2)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes11.onl2.fol1.sky7", "oc", "java/lang/Exception", ProfileManager.VERSION);
            iCeil = 4;
        }
        LJI = iCeil;
        IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "wyh xxxx onCreate maxSkylightFirsScreenNum is " + LJI, null);
        HashMap<String, String> skylightFolderMap = LJII;
        if (skylightFolderMap == null) {
            IMKevaConfig.Companion.getClass();
            skylightFolderMap = C1750190vXK.LIZ().getSkylightFolderMap();
        }
        this.LIZIZ = skylightFolderMap;
    }

    public final void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        HashMap<String, String> map = this.LIZIZ;
        HashMap<String, String> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
            map = null;
        }
        map.put("lastText", str);
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        HashMap<String, String> map3 = this.LIZIZ;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map2 = map3;
        }
        this.LJ = Observable.just(MapsKt__MapsKt.toMutableMap(map2)).observeOn(this.LIZJ).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS896S0100000_12(this, 554), 67));
    }
}
