package com.tt.miniapp;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class DegradeStrategyConfig {
    public final Lazy excludes$delegate;
    public final Lazy maxLevel$delegate;
    public final Lazy negativeAvgLoadInfer$delegate;
    public final Lazy negativePythiaInfer$delegate;
    public final Lazy positiveHighActiveInfer$delegate;
    public final Lazy tasks$delegate;

    public final Set<String> getExcludes() {
        Object value = this.excludes$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-excludes>(...)");
        return (Set) value;
    }

    public final int getMaxLevel() {
        return ((Number) this.maxLevel$delegate.getValue()).intValue();
    }

    public final boolean getNegativeAvgLoadInfer() {
        return ((Boolean) this.negativeAvgLoadInfer$delegate.getValue()).booleanValue();
    }

    public final boolean getNegativePythiaInfer() {
        return ((Boolean) this.negativePythiaInfer$delegate.getValue()).booleanValue();
    }

    public final boolean getPositiveHighActiveInfer() {
        return ((Boolean) this.positiveHighActiveInfer$delegate.getValue()).booleanValue();
    }

    public final Set<String> getTasks() {
        Object value = this.tasks$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tasks>(...)");
        return (Set) value;
    }

    public DegradeStrategyConfig(final JSONObject strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.maxLevel$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tt.miniapp.DegradeStrategyConfig$maxLevel$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(Math.max(0, Math.min(10, strategy.optInt("level", 0))));
            }
        });
        this.tasks$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Set<String>>() { // from class: com.tt.miniapp.DegradeStrategyConfig$tasks$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<String> invoke() {
                JSONArray jSONArrayOptJSONArray = strategy.optJSONArray("tasks");
                if (jSONArrayOptJSONArray == null) {
                    return Collections.emptySet();
                }
                HashSet hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArrayOptJSONArray.optString(i));
                }
                return hashSet;
            }
        });
        this.excludes$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Set<String>>() { // from class: com.tt.miniapp.DegradeStrategyConfig$excludes$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<String> invoke() {
                JSONArray jSONArrayOptJSONArray = strategy.optJSONArray("excludes");
                if (jSONArrayOptJSONArray == null) {
                    return Collections.emptySet();
                }
                HashSet hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArrayOptJSONArray.optString(i));
                }
                return hashSet;
            }
        });
        this.positiveHighActiveInfer$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tt.miniapp.DegradeStrategyConfig$positiveHighActiveInfer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                JSONObject jSONObjectOptJSONObject = strategy.optJSONObject("positiveStrategy");
                boolean zOptBoolean = false;
                if (jSONObjectOptJSONObject != null) {
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("highActiveInfer", false);
                }
                return Boolean.valueOf(zOptBoolean);
            }
        });
        this.negativeAvgLoadInfer$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tt.miniapp.DegradeStrategyConfig$negativeAvgLoadInfer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                JSONObject jSONObjectOptJSONObject = strategy.optJSONObject("negativeStrategy");
                boolean zOptBoolean = false;
                if (jSONObjectOptJSONObject != null) {
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("avgLoadInfer", false);
                }
                return Boolean.valueOf(zOptBoolean);
            }
        });
        this.negativePythiaInfer$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tt.miniapp.DegradeStrategyConfig$negativePythiaInfer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                JSONObject jSONObjectOptJSONObject = strategy.optJSONObject("negativeStrategy");
                boolean zOptBoolean = false;
                if (jSONObjectOptJSONObject != null) {
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("pythiaInfer", false);
                }
                return Boolean.valueOf(zOptBoolean);
            }
        });
    }
}
