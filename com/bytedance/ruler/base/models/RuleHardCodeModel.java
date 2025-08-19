package com.bytedance.ruler.base.models;

import X.C027W;
import X.C719402kf;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RuleHardCodeModel extends C719402kf {
    public final Lazy e;
    public final Function1<C027W, Object> f;

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        String strLIZ = LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" cel = ");
            sb2.append(LIZ());
            sb.append(StringBuilderCache.release(sb2));
        }
        if (LIZIZ() != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" conf = ");
            sb3.append(String.valueOf(LIZIZ()));
            sb.append(StringBuilderCache.release(sb3));
        }
        String key = getKey();
        if (key != null && key.length() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" key = ");
            sb4.append(getKey());
            sb.append(StringBuilderCache.release(sb4));
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RuleHardCodeModel(Function1<? super C027W, ? extends Object> function1) {
        super(null, null, null, null);
        this.f = function1;
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<C719402kf>() { // from class: com.bytedance.ruler.base.models.RuleHardCodeModel$ruleModel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C719402kf invoke() {
                return new C719402kf(null, this.this$0.LIZIZ(), null, this.this$0.LIZJ());
            }
        });
    }

    public RuleHardCodeModel(String str, JsonObject jsonObject, Function1 function1) {
        this(function1);
        LJI(str);
        LJ(jsonObject);
    }

    public RuleHardCodeModel(String str, JsonObject jsonObject, String str2, String str3, Function1<? super C027W, ? extends Object> function1) {
        this(function1);
        LJI(str);
        LJ(jsonObject);
        LIZLLL(str2);
        LJFF(str3);
    }
}
