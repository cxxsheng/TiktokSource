package com.bytedance.bdp.app.miniapp.pkg.plugin;

import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySdkDao;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PluginMetaInfo {
    public final JSONObject LIZ;
    public final TriggerType LIZIZ;
    public final IndustrySdkDao LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final String LIZ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-md5>(...)");
        return (String) value;
    }

    public final String LIZIZ() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-name>(...)");
        return (String) value;
    }

    public final long LIZJ() {
        return ((Number) this.LJI.getValue()).longValue();
    }

    public final String getVersion() {
        Object value = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-version>(...)");
        return (String) value;
    }

    public PluginMetaInfo(JSONObject originData, TriggerType triggerType, IndustrySdkDao industrySdkDao) {
        Intrinsics.checkNotNullParameter(originData, "originData");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.LIZ = originData;
        this.LIZIZ = triggerType;
        this.LIZJ = industrySdkDao;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 197));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 195));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 198));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 199));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 194));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 196));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 193));
    }
}
