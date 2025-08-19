package com.bytedance.locallife.cube;

import X.C1276160jCl;
import X.C1516470pSM;
import X.C1521560paZ;
import X.C1533980pub;
import X.C1534120pup;
import X.C1GFA;
import X.InterfaceC1533840puN;
import android.util.LruCache;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.FileLoadOptions;
import com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions;
import com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl;
import com.bytedance.locallife.cube.impl.CubeDelegateManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS57S0100100_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class Cube {
    public static final C1276160jCl<ICubeGlobalListener> LIZ = new C1276160jCl<>();
    public static InterfaceC1533840puN LIZIZ;

    public static void LJIIJJI(IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        CubeDelegateManager.LJIILIIL(iPoiLynxKitDelegate);
    }

    public static String LJFF(String str) {
        C1GFA.LIZ.getClass();
        return C1GFA.LJII(str);
    }

    public static void LJIIIZ(String urlKey) {
        Intrinsics.checkNotNullParameter(urlKey, "urlKey");
        Gson gson = C1521560paZ.LIZ;
        ((ArrayList) C1521560paZ.LIZIZ).add(urlKey);
    }

    public static void LJIIJ(CubeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        CubeDelegateManager.LJIIL(config);
    }

    public static IPoiLynxKitDelegate LIZLLL(CubeConfig config, CubeInternalSchemaModel cubeInternalSchemaModel, long j) {
        Intrinsics.checkNotNullParameter(config, "config");
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJI = CubeDelegateManager.LJI(config, cubeInternalSchemaModel);
        if (iPoiLynxKitDelegateLJI != null) {
            C1534120pup.LIZ(iPoiLynxKitDelegateLJI, new ALambdaS57S0100100_31(j, cubeInternalSchemaModel, 4));
            return iPoiLynxKitDelegateLJI;
        }
        return null;
    }

    public static void LIZ(String str, Map map, Integer num, int i) {
        if (num != null) {
            if (num.intValue() == 0) {
                Gson gson = C1521560paZ.LIZ;
                if (str != null) {
                    C1GFA.LIZ.getClass();
                    String strLJII = C1GFA.LJII(str);
                    if (CollectionsKt___CollectionsKt.contains(C1521560paZ.LIZIZ, strLJII) && strLJII != null) {
                        C1533980pub.LIZLLL().LJIIJJI();
                        C1516470pSM c1516470pSM = C1516470pSM.LIZ;
                        String json = GsonProtectorUtils.toJson(C1521560paZ.LIZ, map);
                        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(data)");
                        c1516470pSM.LIZIZ("cube_cache_model_repo", strLJII, json);
                        return;
                    }
                    return;
                }
                return;
            }
            if (num.intValue() != 1) {
                return;
            }
            Gson gson2 = C1521560paZ.LIZ;
            if (str == null) {
                return;
            }
            C1GFA.LIZ.getClass();
            String strLJII2 = C1GFA.LJII(str);
            if (!CollectionsKt___CollectionsKt.contains(C1521560paZ.LIZIZ, strLJII2)) {
                return;
            }
            LruCache<String, String> lruCache = C1521560paZ.LIZJ;
            if (lruCache == null) {
                if (i <= 0) {
                    i = 20;
                }
                C1521560paZ.LIZJ = new LruCache<>(i);
                return;
            }
            lruCache.put(strLJII2, GsonProtectorUtils.toJson(C1521560paZ.LIZ, map));
        }
    }

    public static void LJIIIIZZ(Map cardInfo, CubeConfig config, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy, Function2 function2) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        CubeDelegateManager.LIZLLL(config, cardInfo, createThreadStrategy, loadThreadStrategy, function2);
    }

    public static void LIZJ(String url, boolean z, FileLoadOptions fileLoadOptions, TemplateBundleBuildOptions templateBundleBuildOptions, boolean z2, int i) {
        boolean z3 = z2;
        FileLoadOptions fileLoadOptions2 = fileLoadOptions;
        TemplateBundleBuildOptions templateBundleBuildOptions2 = null;
        if ((i & 4) != 0) {
            fileLoadOptions2 = new FileLoadOptions(false, false);
        }
        if ((i & 8) == 0) {
            templateBundleBuildOptions2 = templateBundleBuildOptions;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileLoadOptions2, "fileLoadOptions");
        LynxTemplateDecodeImpl.INSTANCE.cacheTemplateBundleByUrl(url, z, fileLoadOptions2, templateBundleBuildOptions2, z3);
    }

    public static void LJI(CubeConfig config, int i, CubeCreateThreadStrategy cubeCreateThreadStrategy, Function2 function2, Function0 function0, int i2) {
        Function0 function02 = function0;
        Function2 function22 = function2;
        CubeCreateThreadStrategy createThreadStrategy = cubeCreateThreadStrategy;
        int i3 = i;
        if ((i2 & 2) != 0) {
            i3 = 1;
        }
        if ((i2 & 4) != 0) {
            createThreadStrategy = CubeCreateThreadStrategy.ON_CALLER_THREAD;
        }
        if ((i2 & 8) != 0) {
            function22 = null;
        }
        if ((i2 & 16) != 0) {
            function02 = null;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        CubeDelegateManager.LIZJ(config, i3, null, createThreadStrategy, createThreadStrategy, function22, false, function02, 64);
    }

    public static void LJII(List schemas, CubeConfig config, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy, Function2 function2, boolean z) {
        Intrinsics.checkNotNullParameter(schemas, "schemas");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        CubeDelegateManager.LIZJ(config, 0, schemas, createThreadStrategy, loadThreadStrategy, function2, z, null, 128);
    }
}
