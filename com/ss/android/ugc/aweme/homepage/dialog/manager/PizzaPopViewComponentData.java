package com.ss.android.ugc.aweme.homepage.dialog.manager;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PizzaPopViewComponentData {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public final long LJ;
    public final Map<String, String> LJFF;
    public final Map<String, String> LJI;
    public final Lazy LJII;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PizzaPopViewComponentData) {
            return CheckNpe.checkEqual(((PizzaPopViewComponentData) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PizzaPopViewComponentData:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Map<String, String> resultMap) {
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        resultMap.put("component_id", this.LIZIZ);
        resultMap.put("enter_from", this.LIZJ);
        resultMap.put("is_new_tc", ProfileManager.VERSION);
        resultMap.put("tc_occasion", this.LIZ);
        if (this.LJII.getValue() != null) {
            Object value = this.LJII.getValue();
            if (value == null) {
                value = "";
            }
            resultMap.put(MiPushMessage.KEY_EXTRA, value);
        }
        for (Map.Entry<String, String> entry : this.LJFF.entrySet()) {
            if (resultMap.containsKey(entry.getKey())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pop_");
                sb.append(entry.getKey());
                resultMap.put(StringBuilderCache.release(sb), entry.getValue());
            } else {
                resultMap.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static final class Companion {
        public static void LIZ(LifecycleOwner lifecycleOwner, String taskId, Map map) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(map, "map");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PIZZA_MOB_PREFIX_");
            sb.append(taskId);
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{StringBuilderCache.release(sb)}, new ALambdaS835S0100000_4(map, (Map<String, String>) 313));
        }

        public static void LIZIZ(LifecycleOwner lifecycleOwner, String taskId, Map map) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(map, "map");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PIZZA_EXTRA_MOB_PREFIX_");
            sb.append(taskId);
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{StringBuilderCache.release(sb)}, new ALambdaS835S0100000_4(map, (Map<String, String>) 314));
        }
    }

    public PizzaPopViewComponentData(String triggerId, String componentId, String showLoc, long j, Map commonMob, Map extraMob) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(showLoc, "showLoc");
        Intrinsics.checkNotNullParameter(commonMob, "commonMob");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        this.LIZ = triggerId;
        this.LIZIZ = componentId;
        this.LIZJ = showLoc;
        this.LIZLLL = true;
        this.LJ = j;
        this.LJFF = commonMob;
        this.LJI = extraMob;
        this.LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS851S0100000_20(this, 445));
    }
}
