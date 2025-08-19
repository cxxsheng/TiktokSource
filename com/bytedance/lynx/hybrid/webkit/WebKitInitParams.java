package com.bytedance.lynx.hybrid.webkit;

import X.C1562630qeo;
import X.C1562830qf8;
import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class WebKitInitParams implements IKitInitParam {
    public static final /* synthetic */ KProperty[] LJIIIZ;
    public Boolean LIZIZ;
    public Integer LIZJ;
    public final Lazy LIZLLL;
    public final Map<String, String> LJ;
    public HybridSchemaParam LJFF;
    public Boolean LJI;
    public Boolean LJII;
    public Uri LJIIIIZZ = null;
    public final HybridKitType LIZ = HybridKitType.WEB;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebKitInitParams.class), "globalProps", "getGlobalProps()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LJIIIZ = new KProperty[]{propertyReference1Impl};
    }

    public final Map<String, Object> LJIILL() {
        Lazy lazy = this.LIZLLL;
        KProperty[] kPropertyArr = LJIIIZ;
        return (Map) lazy.getValue();
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridSchemaParam LIZLLL() {
        return this.LJFF;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Uri getLoadUri() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridKitType getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Map<String, Object> LJIIL() {
        return LJIILL();
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final boolean LIZJ() {
        HybridSchemaParam hybridSchemaParam = this.LJFF;
        if (hybridSchemaParam != null) {
            return hybridSchemaParam.getUseForest();
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.LJIIIIZZ;
        if (uri != null) {
            return uri.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebKitInitParams(loadUri=");
        sb.append(this.LJIIIIZZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public WebKitInitParams() {
        new SparkPrivateWebConfig();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Map<String, Object>>() { // from class: com.bytedance.lynx.hybrid.webkit.WebKitInitParams$globalProps$2
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Object> invoke() {
                Pair[] pairArr = new Pair[8];
                HybridEnvironment.LJI.getClass();
                Application applicationLIZ = C1562830qf8.LIZ().LIZ();
                this.this$0.getClass();
                int iIsPowerSaveMode = 0;
                pairArr[0] = TuplesKt.to("screenWidth", Integer.valueOf(C1562630qeo.LJFF(C1562830qf8.LIZ().LIZ(), C1562630qeo.LIZLLL(applicationLIZ, false))));
                Application applicationLIZ2 = C1562830qf8.LIZ().LIZ();
                this.this$0.getClass();
                pairArr[1] = TuplesKt.to("screenHeight", Integer.valueOf(C1562630qeo.LJFF(C1562830qf8.LIZ().LIZ(), C1562630qeo.LIZIZ(applicationLIZ2, false))));
                pairArr[2] = TuplesKt.to("statusBarHeight", Integer.valueOf(C1562630qeo.LJFF(C1562830qf8.LIZ().LIZ(), C1562630qeo.LJ(C1562830qf8.LIZ().LIZ()))));
                String str = Build.MODEL;
                Intrinsics.checkExpressionValueIsNotNull(str, "Build.MODEL");
                pairArr[3] = TuplesKt.to("deviceModel", str);
                pairArr[4] = TuplesKt.to("os", "android");
                String str2 = Build.VERSION.RELEASE;
                Intrinsics.checkExpressionValueIsNotNull(str2, "Build.VERSION.RELEASE");
                pairArr[5] = TuplesKt.to("osVersion", str2);
                pairArr[6] = TuplesKt.to("language", C1562630qeo.LIZ());
                Object systemService = C1562830qf8.LIZ().LIZ().getSystemService("power");
                if (!(systemService instanceof PowerManager)) {
                    systemService = null;
                }
                PowerManager powerManager = (PowerManager) systemService;
                if (powerManager != null) {
                    iIsPowerSaveMode = powerManager.isPowerSaveMode();
                }
                pairArr[7] = TuplesKt.to("isLowPowerMode", Integer.valueOf(iIsPowerSaveMode));
                return MapsKt__MapsKt.mutableMapOf(pairArr);
            }
        });
        this.LJ = new LinkedHashMap();
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null) {
            LJIILL().putAll(baseInfoConfig);
        }
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setLoadUri(Uri uri) {
        this.LJIIIIZZ = uri;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setGlobalProps(Map<String, ? extends Object> map) {
        if (map != null) {
            LJIILL().putAll(map);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof WebKitInitParams) && Intrinsics.areEqual(this.LJIIIIZZ, ((WebKitInitParams) obj).LJIIIIZZ)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
